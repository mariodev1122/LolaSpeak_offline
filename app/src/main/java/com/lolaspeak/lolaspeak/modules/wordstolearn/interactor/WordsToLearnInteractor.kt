package com.lolaspeak.lolaspeak.modules.wordstolearn.interactor

import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenterInput
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.random.Random
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WordsToLearnInteractor(
    private val presenter: WordsToLearnPresenterInput,
    private val wordsToLearnNetworking: WordsToLearnNetworkingInput,
    private val wordsNetworking: WordsNetworkingInput,
    private val localStorage: LocalStorageInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val journeyItemId: Int,
    private val aiContentId: Int,
    private val useWordFromWidget: Boolean,
) : WordsToLearnInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private val selectedWords: MutableSet<Int> = linkedSetOf()
    private val skippedWords: MutableSet<Int> = linkedSetOf()
    private val wordSelectionAnswers: MutableList<WordSelectionAnswer> = mutableListOf()
    private var wordsToLearn: List<WordsToLearnItem> = emptyList()
    private var currentWordIndex = 0
    private var desiredWordsCount = DEFAULT_WORDS_COUNT
    private var isLoading = AtomicBoolean(false)
    @Suppress("unused")
    private val showTranslation =
        localStorage.currentLanguage != UserLanguageHelper.ENG_LANG_CODE
    private val wordAlgoModel = NewOldTestVariant.entries.random(Random)

    private val currentWord: WordsToLearnItem?
        get() = wordsToLearn.getOrNull(currentWordIndex)

    override fun initialize() {
        launch(Dispatchers.IO) {
            presenter.presentLoaderState(true)
            val result = when {
                aiContentId != 0 -> {
                    val wordsUpdateDataDeferred = async { wordsNetworking.getWordsUpdateData() }
                    val resultDeferred = async { wordsToLearnNetworking.getAiWordsToLearn(aiContentId) }
                    wordsUpdateDataDeferred.await()?.let { wordsUpdateData ->
                        desiredWordsCount = wordsUpdateData.unspeakableWordsCount
                    }
                    resultDeferred.await()
                }
                journeyItemId != 0 -> {
                    var journeyResult = wordsToLearnNetworking.getJourneyWordsToLearn(journeyItemId)
                    journeyResult?.let { desiredWordsCount = it.unspeakableWordsCount }
                    if (journeyResult?.data.isNullOrEmpty()) {
                        journeyResult = wordsToLearnNetworking.getWordsToLearn(
                            false,
                            NewOldTestVariant.OLD,
                        )
                        if (desiredWordsCount == 0) {
                            journeyResult?.let { desiredWordsCount = it.unspeakableWordsCount }
                        }
                    }
                    journeyResult
                }
                useWordFromWidget -> {
                    wordsToLearnNetworking.getWordsToLearn(true, NewOldTestVariant.OLD)?.also { response ->
                        desiredWordsCount = response.unspeakableWordsCount
                    }
                }
                else -> {
                    wordsToLearnNetworking.getWordsToLearn(false, wordAlgoModel)?.also { response ->
                        desiredWordsCount = response.unspeakableWordsCount
                    }
                }
            }
            if (result != null) {
                wordsToLearn = result.data
                    .filterNotNull()
                    .map { WordsToLearnItem(it, showTranslation) }
            } else {
                requestToClose()
                return@launch
            }
            withContext(Dispatchers.Main) {
                presenter.presentTotalWordsCount(desiredWordsCount)
                presenter.presentSelectedWordsCount(0)
                if (wordsToLearn.isEmpty()) {
                    if (aiContentId != 0) {
                        requestToClose()
                    } else {
                        presenter.presentNoMoreWordsModal()
                    }
                } else {
                    presenter.presentWordsToLearn(wordsToLearn)
                    if (!localStorage.getWordsToLearnTooltipsShown(user.id)) {
                        localStorage.setWordsToLearnTooltipsShown(user.id, true)
                        val showTranslationTooltip =
                            localStorage.currentLanguage != UserLanguageHelper.ENG_LANG_CODE
                        presenter.presentWordsToLearnTooltips(showTranslationTooltip)
                    }
                }
                presenter.presentLoaderState(false)
            }
        }
    }

    override fun requestToClose() {
        launch(Dispatchers.IO) {
            if (wordSelectionAnswers.isNotEmpty()) {
                wordsToLearnNetworking.saveSelectedWords(wordSelectionAnswers, false)
            }
            withContext(Dispatchers.Main) {
                presenter.close()
            }
        }
    }

    override fun reportIssue() {
        currentWord?.let { presenter.presentIssueReportModal(it.id) }
    }

    override fun skipCurrentWord() {
        if (isLoading.get()) return
        currentWord?.let { word ->
            skippedWords.add(word.id)
            wordSelectionAnswers.add(WordSelectionAnswer(word.id, true))
        }
        showNextWord()
    }

    override fun learnCurrentWord() {
        if (isLoading.get()) return
        currentWord?.let { word ->
            selectedWords.add(word.id)
            wordSelectionAnswers.add(WordSelectionAnswer(word.id, false))
        }
        presenter.presentSelectedWordsCount(selectedWords.size)
        if (selectedWords.size == desiredWordsCount) {
            finishWithSelectedWords()
        } else {
            showNextWord()
        }
    }

    override fun playCurrentWordSound() {
        val word = currentWord ?: return
        if (word.audio.isNotEmpty()) {
            presenter.presentWordSoundPlay(word.audio)
        }
    }

    override fun stopCurrentWordSound() {
        presenter.presentWordSoundStop()
    }

    override fun requestScrollToCurrentWord() {
        presenter.presentWordItem(currentWordIndex)
    }

    override fun requestPracticeIfNoMoreWords() {
        if (selectedWords.isNotEmpty()) {
            finishWithSelectedWords()
        } else {
            finishWithAlreadyLearnedWords()
        }
    }

    private fun finishWithSelectedWords() {
        isLoading.set(true)
        presenter.presentButtonsEnabledState(false)
        launch(Dispatchers.IO) {
            internalAnalyticsV2.wordsAddToPractice(selectedWords.toList())
            if (journeyItemId == 0 && !useWordFromWidget) {
                val totalWordsShown = skippedWords.size + selectedWords.size
                if (totalWordsShown > 0) {
                    val skipRate = skippedWords.size.toFloat() / totalWordsShown
                    internalAnalyticsV2.wordAlgoTest(wordAlgoModel, skipRate)
                }
            }
        }
        launch(Dispatchers.IO) {
            if (journeyItemId != 0) {
                wordsToLearnNetworking.saveJourneyWordsState(
                    journeyItemId,
                    JourneyWordsProgressRequest(
                        JourneyWordsProgressRequest.TYPE_WORDS,
                        JourneyWordsProgressRequest.ACTION_STARTED,
                        selectedWords.toList(),
                    ),
                )
            }
            withContext(Dispatchers.Main) {
                presenter.presentSelectedWordsResult(selectedWords, useWordFromWidget)
                requestToClose()
            }
        }
    }

    private fun finishWithAlreadyLearnedWords() {
        launch(Dispatchers.IO) {
            if (journeyItemId != 0) {
                wordsToLearnNetworking.saveJourneyWordsState(
                    journeyItemId,
                    JourneyWordsProgressRequest(
                        JourneyWordsProgressRequest.TYPE_WORDS,
                        JourneyWordsProgressRequest.ACTION_COMPLETED,
                        null,
                    ),
                )
            }
            withContext(Dispatchers.Main) {
                presenter.presentAlreadyLearnedWordsResult()
                requestToClose()
            }
        }
    }

    private fun showNextWord() {
        stopCurrentWordSound()
        val newWordIndex = currentWordIndex + 1
        if (newWordIndex < wordsToLearn.size) {
            currentWordIndex = newWordIndex
            requestScrollToCurrentWord()
        } else {
            if (aiContentId != 0) {
                finishWithSelectedWords()
                return
            }
            isLoading.set(true)
            presenter.presentButtonsEnabledState(false)
            launch(Dispatchers.IO) {
                if (wordSelectionAnswers.isNotEmpty()) {
                    wordsToLearnNetworking.saveSelectedWords(wordSelectionAnswers, true)
                }
                val algo = if (useWordFromWidget) NewOldTestVariant.OLD else wordAlgoModel
                val result = wordsToLearnNetworking.getWordsToLearn(useWordFromWidget, algo)
                var moreWordsToLearn = emptyList<WordsToLearnItem>()
                if (result != null) {
                    wordSelectionAnswers.clear()
                    moreWordsToLearn = result.data
                        .filterNotNull()
                        .map { WordsToLearnItem(it, showTranslation) }
                    if (moreWordsToLearn.isNotEmpty()) {
                        wordsToLearn = wordsToLearn + moreWordsToLearn
                    }
                }
                withContext(Dispatchers.Main) {
                    if (moreWordsToLearn.isEmpty()) {
                        presenter.presentNoMoreWordsModal()
                    } else {
                        currentWordIndex = newWordIndex
                        presenter.presentWordsToLearn(wordsToLearn)
                    }
                }
                isLoading.set(false)
                withContext(Dispatchers.Main) {
                    presenter.presentButtonsEnabledState(true)
                }
            }
        }
    }

    private companion object {
        const val DEFAULT_WORDS_COUNT = 2
    }
}
