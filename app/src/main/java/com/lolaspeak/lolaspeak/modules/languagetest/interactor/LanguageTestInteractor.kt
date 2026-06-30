package com.lolaspeak.lolaspeak.modules.languagetest.interactor

import androidx.media3.common.PlaybackException
import com.google.android.gms.common.ConnectionResult
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestState
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestWordsLevel
import com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworkingInput
import com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestAnswer
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestWord
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LanguageTestInteractor(
    private val presenter: LanguageTestPresenterInput,
    private val vocabularyTestNetworking: LanguageTestNetworkingInput,
    private val wordsToLearnNetworking: WordsToLearnNetworkingInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val startPracticeAfter: Boolean,
    private val showExtendedTest: Boolean,
    private val showPrepareScreen: Boolean,
) : LanguageTestInteractorInput, CoroutineScope by MainScope() {

    private var currentTestState: LanguageTestState = LanguageTestState.VOCABULARY_TEST
    private var currentVocabularyPageIndex: Int = 0
    private var totalVocabularyPageCount: Int = 0
    private var currentGrammarPageIndex: Int = 0
    private var totalGrammarPageCount: Int = 0
    private var currentLexicalPageIndex: Int = 0
    private var totalLexicalPageCount: Int = 0
    private var beginnerVocabularyAnswers: List<VocabularyTestAnswer> = emptyList()
    private var intermediateVocabularyAnswers: List<VocabularyTestAnswer> = emptyList()
    private var advancedVocabularyAnswers: List<VocabularyTestAnswer> = emptyList()
    private var grammarAnswers: MutableMap<Int, Boolean> = linkedMapOf()
    private var lexicalAnswers: MutableMap<Int, Boolean> = linkedMapOf()

    override fun initialize() {
        launch(Dispatchers.IO) {
            val vocabularyTestData =
                vocabularyTestNetworking.getVocabularyTestData() as? VocabularyTestDataResponse ?: return@launch
            val vocabularyTestPages = listOf(
                createVocabularyTestPage(VocabularyTestWordsLevel.A1_A2, vocabularyTestData.beginner),
                createVocabularyTestPage(VocabularyTestWordsLevel.B1_B2, vocabularyTestData.intermediate),
                createVocabularyTestPage(VocabularyTestWordsLevel.C1_C2, vocabularyTestData.advanced),
            )
            totalVocabularyPageCount = vocabularyTestPages.size
            withContext(Dispatchers.Main) {
                presenter.presentVocabularyPages(vocabularyTestPages)
                presenter.presentLoaderState(false)
            }
            if (showExtendedTest) {
                val grammarTestData =
                    vocabularyTestNetworking.getGrammarTestData() as? GrammarTestDataResponse
                if (grammarTestData != null) {
                    totalGrammarPageCount = grammarTestData.grammarTest.size
                    withContext(Dispatchers.Main) {
                        presenter.presentGrammarPages(grammarTestData.grammarTest)
                    }
                }
                val lexicalTestData =
                    vocabularyTestNetworking.getLexicalTestData() as? LexicalTestDataResponse
                if (lexicalTestData != null) {
                    totalLexicalPageCount = lexicalTestData.data.size
                    withContext(Dispatchers.Main) {
                        presenter.presentLexicalPages(lexicalTestData.data)
                    }
                }
            }
        }
    }

    private fun createVocabularyTestPage(
        level: VocabularyTestWordsLevel,
        words: List<VocabularyTestWord>,
    ): VocabularyTestPage {
        val items = words.map { word ->
            FirstLaunchListItem(
                id = word.id,
                value = word.title,
                label = word.title,
                labelResource = 0,
                selected = false,
                iconUrl = "",
                iconResource = 0,
                centerText = false,
                showCheckBox = true,
                showIcon = false,
            )
        }
        return VocabularyTestPage(level, items)
    }

    override fun requestToClose() {
        when (currentTestState) {
            LanguageTestState.VOCABULARY_TEST -> {
                mixpanelAnalytics.VOCABULARY_TEST_SKIP()
                presenter.presentVocabularyTestResultHidden()
                continueAfterVocabularyTestResult()
            }
            LanguageTestState.VOCABULARY_RESULT -> continueAfterVocabularyTestResult()
            LanguageTestState.GRAMMAR_INVITATION, LanguageTestState.GRAMMAR_TEST -> {
                mixpanelAnalytics.GRAMMAR_TEST_PRESS_CLOSE()
                skipGrammarTest()
            }
            LanguageTestState.GRAMMAR_RESULT -> {
                mixpanelAnalytics.GRAMMAR_TEST_PRESS_CLOSE()
                showLexicalTestInvitation()
            }
            LanguageTestState.LEXICAL_INVITATION, LanguageTestState.LEXICAL_TEST -> {
                mixpanelAnalytics.LEXICAL_TEST_PRESS_CLOSE()
                skipLexicalTest()
            }
            LanguageTestState.LEXICAL_RESULT -> {
                mixpanelAnalytics.LEXICAL_TEST_PRESS_CLOSE()
                close(ignorePracticeAfter = true)
            }
        }
    }

    private fun close(ignorePracticeAfter: Boolean) {
        presenter.presentStartPracticeAfterResult(startPracticeAfter && !ignorePracticeAfter)
        presenter.close()
    }

    override fun onSelectionChanged(level: VocabularyTestWordsLevel, items: List<FirstLaunchListItem>) {
        val answers = items.map { VocabularyTestAnswer(know = it.selected, word = it.id) }
        when (level) {
            VocabularyTestWordsLevel.A1_A2 -> beginnerVocabularyAnswers = answers
            VocabularyTestWordsLevel.B1_B2 -> intermediateVocabularyAnswers = answers
            VocabularyTestWordsLevel.C1_C2 -> advancedVocabularyAnswers = answers
        }
    }

    override fun requestNextPage() {
        when (currentTestState) {
            LanguageTestState.VOCABULARY_TEST -> {
                if (currentVocabularyPageIndex < totalVocabularyPageCount - 1) {
                    currentVocabularyPageIndex++
                    presenter.presentVocabularyPage(currentVocabularyPageIndex)
                } else {
                    showVocabularyTestResult()
                }
            }
            LanguageTestState.VOCABULARY_RESULT -> {
                mixpanelAnalytics.VOCABULARY_TEST_COMPLETE()
                continueAfterVocabularyTestResult()
            }
            LanguageTestState.GRAMMAR_INVITATION -> startGrammarTest()
            LanguageTestState.GRAMMAR_TEST -> {
                if (currentGrammarPageIndex < totalGrammarPageCount - 1) {
                    currentGrammarPageIndex++
                    presenter.presentGrammarPage(currentGrammarPageIndex)
                } else {
                    showGrammarTestResult()
                }
            }
            LanguageTestState.GRAMMAR_RESULT -> showLexicalTestInvitation()
            LanguageTestState.LEXICAL_INVITATION -> startLexicalTest()
            LanguageTestState.LEXICAL_TEST -> {
                if (currentLexicalPageIndex < totalLexicalPageCount - 1) {
                    currentLexicalPageIndex++
                    presenter.presentLexicalPage(currentLexicalPageIndex)
                } else {
                    presenter.presentStopLexicalTestTimer()
                }
            }
            LanguageTestState.LEXICAL_RESULT -> close(ignorePracticeAfter = false)
        }
    }

    override fun requestSkipPage() {
        when (currentTestState) {
            LanguageTestState.GRAMMAR_INVITATION -> {
                mixpanelAnalytics.GRAMMAR_TEST_SKIP()
                skipGrammarTest()
            }
            LanguageTestState.LEXICAL_INVITATION -> {
                mixpanelAnalytics.LEXICAL_TEST_SKIP()
                skipLexicalTest()
            }
            else -> requestNextPage()
        }
    }

    private fun showVocabularyTestResult() {
        currentTestState = LanguageTestState.VOCABULARY_RESULT
        presenter.presentTestCompletedActivityResult()
        launch(Dispatchers.IO) {
            vocabularyTestNetworking.saveVocabularyTestResult(
                VocabularyTestResult(
                    result = beginnerVocabularyAnswers + intermediateVocabularyAnswers + advancedVocabularyAnswers,
                ),
            )
            withContext(Dispatchers.Main) {
                val vocabSize = calculateVocabSize()
                if (vocabSize != null) {
                    mixpanelAnalytics.VOCABULARY_TEST_VIEW_RESULT()
                    presenter.presentVocabularyTestResult(vocabSize.first, vocabSize.second)
                } else {
                    presenter.presentVocabularyTestResultHidden()
                    continueAfterVocabularyTestResult()
                }
            }
        }
    }

    private fun calculateVocabSize(): Pair<Int, Int>? {
        val advancedKnown = advancedVocabularyAnswers.filter { it.know }.map { it.word }
        val intermediateKnown = intermediateVocabularyAnswers.filter { it.know }.map { it.word }
        val beginnerKnown = beginnerVocabularyAnswers.filter { it.know }.map { it.word }
        val allKnown = advancedKnown + intermediateKnown + beginnerKnown
        if (allKnown.size < 2) return null

        val sample = allKnown.take(6)
        val advancedCount = sample.count { advancedKnown.contains(it) }
        val intermediateCount = sample.count { intermediateKnown.contains(it) }
        val beginnerCount = sample.count { beginnerKnown.contains(it) }

        return when {
            advancedCount == 6 -> PlaybackException.ERROR_CODE_DRM_UNSPECIFIED to 6250
            advancedCount >= 4 -> 5000 to 5250
            advancedCount >= 2 -> 4000 to 4250
            advancedCount == 1 || intermediateCount >= 4 -> 3500 to 3750
            intermediateCount >= 2 -> 2500 to 2750
            intermediateCount == 1 || beginnerCount >= 4 ->
                ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED to 1600
            beginnerCount >= 2 -> 500 to 600
            else -> null
        }
    }

    private fun continueAfterVocabularyTestResult() {
        when {
            showExtendedTest -> {
                showGrammarTestInvitation()
                launch(Dispatchers.IO) { getWordsToLearn() }
            }
            !showPrepareScreen -> {
                launch(Dispatchers.IO) { getWordsToLearn() }
                close(ignorePracticeAfter = false)
            }
            else -> {
                presenter.presentPrepareScreen()
                launch(Dispatchers.IO) {
                    getWordsToLearn()
                    close(ignorePracticeAfter = false)
                }
            }
        }
    }

    private suspend fun getWordsToLearn() {
        wordsToLearnNetworking.getWordsToLearn(false, NewOldTestVariant.OLD)
    }

    private fun showGrammarTestInvitation() {
        currentTestState = LanguageTestState.GRAMMAR_INVITATION
        presenter.presentGrammarTestInvitation()
    }

    private fun startGrammarTest() {
        currentTestState = LanguageTestState.GRAMMAR_TEST
        mixpanelAnalytics.GRAMMAR_TEST_START()
        presenter.presentGrammarTest()
    }

    private fun skipGrammarTest() {
        if (currentTestState == LanguageTestState.GRAMMAR_INVITATION) {
            presenter.presentGrammarTestHidden()
        }
        presenter.presentGrammarTestResultHidden()
        showLexicalTestInvitation()
    }

    private fun showGrammarTestResult() {
        currentTestState = LanguageTestState.GRAMMAR_RESULT
        val (levelToday, levelNext) = calculateGrammarLevel()
        mixpanelAnalytics.GRAMMAR_TEST_VIEW_RESULT(levelToday)
        presenter.presentGrammarTestResult(levelToday, levelNext)
    }

    private fun calculateGrammarLevel(): Pair<String, String> {
        val correctCount = grammarAnswers.values.count { it }
        var levelToday = "A1"
        var levelNext = "A2"
        when {
            correctCount in 0..4 -> Unit
            correctCount in 5..6 -> {
                levelToday = "A2"
                levelNext = "B1"
            }
            correctCount == 7 -> {
                levelToday = "B1"
                levelNext = "B2"
            }
            correctCount in 8..10 -> {
                levelToday = "B2"
                levelNext = "C1"
            }
            correctCount >= 11 -> {
                levelToday = "C1"
                levelNext = "C1+"
            }
        }
        return levelToday to levelNext
    }

    private fun showLexicalTestInvitation() {
        currentTestState = LanguageTestState.LEXICAL_INVITATION
        presenter.presentLexicalTestInvitation()
    }

    private fun startLexicalTest() {
        currentTestState = LanguageTestState.LEXICAL_TEST
        mixpanelAnalytics.LEXICAL_TEST_START()
        presenter.presentLexicalTest()
    }

    private fun skipLexicalTest() {
        close(ignorePracticeAfter = false)
    }

    override fun requestLexicalTestResult(seconds: Int) {
        currentTestState = LanguageTestState.LEXICAL_RESULT
        val correctCount = lexicalAnswers.values.count { it }
        val accuracy = correctCount.toFloat() / lexicalAnswers.size
        val speedScore = seconds / (accuracy + 0.01)
        val percentage = when {
            speedScore < 40.0 -> "97"
            speedScore < 60.0 -> "89"
            speedScore < 70.0 -> "79"
            speedScore <= 120.0 -> "69"
            else -> ""
        }
        val quality = (accuracy * 100).toInt()
        mixpanelAnalytics.LEXICAL_TEST_VIEW_RESULT(seconds, quality)
        presenter.presentLexicalTestResult(quality, percentage, seconds)
    }

    override fun onGrammarResultReceived(itemId: Int, result: Boolean) {
        grammarAnswers[itemId] = result
    }

    override fun onLexicalResultReceived(itemId: Int, result: Boolean) {
        lexicalAnswers[itemId] = result
    }
}
