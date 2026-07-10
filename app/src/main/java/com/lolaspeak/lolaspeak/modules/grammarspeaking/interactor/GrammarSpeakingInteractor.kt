package com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor

import android.media.AudioAttributes
import android.media.MediaPlayer
import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem
import com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworkingInput
import com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenterInput
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhraseContentKind
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.UUID
import kotlin.math.ceil
import kotlin.math.roundToInt

class GrammarSpeakingInteractor(
    private val presenter: GrammarSpeakingPresenterInput,
    private val networking: GrammarSpeakingNetworkingInput,
    private val localStorage: LocalStorageInput,
    private val recognizer: RecognizerInput,
    private val grammarService: GrammarServiceType,
    remoteConfigService: RemoteConfigServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val grammarSpeakingId: Int,
    private val grammarProgramId: Int,
    private val isAiContent: Boolean,
) : GrammarSpeakingInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private val pronunciationSettings: PronunciationSettings = remoteConfigService.getPronunciationSettings()
    private var userMediaPlayer: MediaPlayer? = null
    private var isUserAudioPlaying: Boolean = false
    private var recordedAudioPath: String = ""
    private var recognizedText: String = ""
    private var currentQualityFromService: Int = 0
    private var practiceSessionId: String = ""
    private var currentTask: GrammarSpeakingPhrase? = null
    private var lastFavoritesPhrase: String = ""
    private var taskItems: MutableList<GrammarSpeakingTaskItem> = mutableListOf()
    private var theoryId: Int? = null
    private var nextPractice: GrammarNextPractice? = null

    override fun checkSecondLanguage() {
        if (localStorage.currentLanguage == UserLanguageHelper.ENG_LANG_CODE &&
            localStorage.secondLanguage.isEmpty() &&
            !localStorage.getSecondLanguageGrammarShown(user.id)
        ) {
            localStorage.setSecondLanguageGrammarShown(user.id, true)
            presenter.presentLanguagesScreen()
            return
        }
        initialize()
    }

    override fun initialize() {
        setRecognizerListener()
        startPractice()
    }

    private fun setRecognizerListener() {
        recognizer.setListener(object : RecognizerInput.Callback {
            override fun onFinalResult(index: Int, hypothesis: String) = Unit
            override fun onRecognized(index: Int, hypothesis: String) = Unit

            override fun onFileRecorded(index: Int, filepath: String) {
                recordedAudioPath = filepath
                presenter.presentRecordingFinished()
                startServiceForContentType()
            }

            override fun onError(error: String) {
                recognizer.cancel()
                presenter.presentRecognitionError()
                cancelUserAnswer()
            }

            override fun onUserIsSpeaking(isSpeaking: Boolean) {
                presenter.presentUserIsSpeaking(isSpeaking)
            }

            override fun onUserSpeechAmplitude(amplitude: Int) {
                presenter.presentUserSpeechAmplitude(amplitude)
            }

            override fun onRecognitionStart() {
                recordedAudioPath = ""
                recognizedText = ""
                currentQualityFromService = 0
            }
        })
    }

    private fun startServiceForContentType() {
        val task = currentTask ?: return
        if (task.contentType != GrammarSpeakingPhraseContentKind.TEXT) return
        launch(Dispatchers.IO) {
            try {
                val text = grammarService.recognizeText(recordedAudioPath, false)
                recognizedText = text
                val compareResult = networking.putGrammarSpeakingCompare(
                    task.id,
                    GrammarSpeakingCompareRequest(text),
                )
                currentQualityFromService = if (compareResult?.grammar == true && compareResult.meaning) 100 else 0
                withContext(Dispatchers.Main) {
                    val isCorrect = currentQualityFromService == 100
                    if (isCorrect) presenter.presentCongratulation()
                    presenter.presentTaskResult(recognizedText, isCorrect)
                    presenter.presentUserAudioPreview(recordedAudioPath)
                }
            } catch (_: Exception) {
                withContext(Dispatchers.Main) {
                    recognizer.cancel()
                    presenter.presentRecognitionError()
                    cancelUserAnswer()
                }
            }
        }
    }

    private fun startPractice() {
        practiceSessionId = UUID.randomUUID().toString()
        launch(Dispatchers.IO) {
            mixpanelAnalytics.GRAMMAR_START_SPEAKING()
            val response = if (isAiContent) {
                networking.getGrammarSpeaking(grammarSpeakingId) as? GrammarSpeakingResponse
            } else {
                networking.postGrammarHistory(
                    GrammarHistoryRequest(grammarProgramId, grammarSpeakingId, GrammarExerciseType.SPEAKING),
                )
                networking.getGrammarSpeaking(grammarSpeakingId, grammarProgramId) as? GrammarSpeakingResponse
            }
            if (response == null) {
                withContext(Dispatchers.Main) { close() }
                return@launch
            }
            theoryId = if (isAiContent) grammarSpeakingId else response.theoryId
            nextPractice = response.nextPractice
            currentTask = response.next
            withContext(Dispatchers.Main) {
                presentPracticeResponse(response)
            }
        }
    }

    private fun presentPracticeResponse(response: GrammarSpeakingResponse) {
        presenter.presentProgressBarTotal(response.totalPhrasesCount)
        taskItems = response.phrases.map { GrammarSpeakingTaskItem(it) }.toMutableList()
        currentTask?.let {
            presenter.presentCurrentTask(it)
            presenter.presentHintButtonState(true)
        } ?: presenter.presentHintButtonState(false)
        presenter.presentEmptyResult()
        presenter.presentTaskItems(taskItems.asReversed())
        presenter.presentProgressBarProgress(taskItems.size + 1)
        if (response.started) {
            if (currentTask == null) presenter.presentTryAgainView() else presenter.presentStartOverView()
        } else {
            presenter.presentUserInputControlsView()
        }
        presenter.presentTheoryButtonState(theoryId != null)
        presenter.presentLoaderState(false)
    }

    override fun onCloseClicked() = close()
    override fun close() = presenter.close()

    override fun onDestroy() {
        stopUserAudio()
        recognizer.destroy()
    }

    override fun toggleUserAudio() {
        if (isUserAudioPlaying) stopUserAudio() else playUserAudio()
    }

    override fun startOverFromReward() = startOverCurrentPractice()
    override fun startOverClicked() = startOverCurrentPractice()

    private fun startOverCurrentPractice() {
        presenter.presentTaskItems(emptyList())
        presenter.presentProgressBarProgress(0)
        presenter.presentContinueViewHidden()
        launch(Dispatchers.IO) {
            networking.deleteGrammarSpeaking(grammarSpeakingId)
            withContext(Dispatchers.Main) { startPractice() }
        }
    }

    override fun requestContinuePractice() {
        presenter.presentContinueViewHidden()
        presenter.presentUserInputControlsView()
    }

    override fun requestWordsCollectionSelector(item: GrammarSpeakingTaskItem) {
        stopUserAudio()
        finishUserAnswer()
        lastFavoritesPhrase = item.recognizedText
        presenter.presentWordsCollectionSelector()
    }

    override fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int) {
        if (lastFavoritesPhrase.isNotEmpty()) {
            presenter.presentFavoritesScreen(lastFavoritesPhrase, wordsCollectionKind, wordsUserPackId)
        }
    }

    override fun startUserAnswer() {
        val task = currentTask ?: return
        presenter.presentHintButtonState(false)
        val durationMs = (ceil(task.content.englishSentence.length / pronunciationSettings.phonemesPerSecond.toDouble()) * 1000).toLong() + 2000
        recognizer.start(
            task.id,
            task.content.englishSentence,
            durationMs,
            pronunciationSettings.endOfSpeechTimeout,
            false,
        )
    }

    override fun finishUserAnswer() = recognizer.stop()

    override fun sendUserAnswer() {
        stopUserAudio()
        presenter.presentEmptyResult()
        presenter.presentChatComponentWaiting()
        val task = currentTask ?: return
        launch(Dispatchers.Main) {
            delay(100)
            if (taskItems.isNotEmpty()) {
                taskItems = taskItems.map { it.copy() }.toMutableList()
                taskItems.add(
                    GrammarSpeakingTaskItem(task).copy(
                        correct = currentQualityFromService == 100,
                        recognizedText = recognizedText,
                    ),
                )
                presenter.presentTaskItems(taskItems.asReversed())
            }
            withContext(Dispatchers.IO) {
                val progressDeferred = async {
                    networking.postGrammarSpeakingProgress(
                        task.id,
                        GrammarSpeakingProgressRequest(
                            recognizedString = recognizedText,
                            quality = currentQualityFromService,
                        ),
                    ) as? GrammarSpeakingProgressResponse
                }
                val delayDeferred = async { delay(400) }
                delayDeferred.await()
                val progressResponse = progressDeferred.await()
                withContext(Dispatchers.Main) {
                    handleProgressResponse(progressResponse)
                    presenter.presentChatComponentReset()
                }
            }
        }
    }

    private fun handleProgressResponse(progressResponse: GrammarSpeakingProgressResponse?) {
        if (progressResponse == null) return
        currentTask = progressResponse.nextAnswer
        if (progressResponse.completed) {
            presenter.presentFinishView()
        } else {
            taskItems = progressResponse.nextPhrases.map { GrammarSpeakingTaskItem(it) }.toMutableList()
            currentTask?.let {
                presenter.presentCurrentTask(it)
                presenter.presentHintButtonState(true)
            } ?: presenter.presentHintButtonState(false)
            presenter.presentEmptyResult()
            presenter.presentTaskItems(taskItems.asReversed())
        }
        presenter.presentProgressBarProgress(taskItems.size + 1)
    }

    override fun cancelUserAnswer() {
        stopUserAudio()
        presenter.presentEmptyResult()
        presenter.presentHintButtonState(true)
    }

    override fun requireRewardScreen() {
        mixpanelAnalytics.GRAMMAR_VIEW_SPEAKING_RESULT()
        val qualities = taskItems.map { if (it.correct) 100 else 0 }
        val average = if (qualities.isEmpty()) 0 else qualities.average().roundToInt()
        val showNextPractice = nextPractice != null && !isAiContent
        presenter.presentRewardScreen(average, showNextPractice)
    }

    override fun requestGrammar() {
        mixpanelAnalytics.GRAMMAR_VIEW_SPEAKING_MISTAKE_DETAILS()
        stopUserAudio()
        val task = currentTask ?: return
        presenter.presentGrammar(
            recognizedText,
            task.content.englishSentence,
            task.content.textSource,
            task.content.textToShow,
        )
    }

    override fun requestIssue() = presenter.presentIssueReportModal(grammarSpeakingId)

    override fun requestTheory() {
        stopUserAudio()
        finishUserAnswer()
        theoryId?.let { presenter.presentTheory(it, isAiContent) }
    }

    override fun requestNextPractice() {
        nextPractice?.let { presenter.presentActivityResult(it) }
        presenter.close()
    }

    private fun playUserAudio() {
        if (recordedAudioPath.isEmpty()) return
        isUserAudioPlaying = true
        presenter.presentReplayUserAudioButtonState(true)
        userMediaPlayer = MediaPlayer().apply {
            setOnCompletionListener {
                isUserAudioPlaying = false
                presenter.presentReplayUserAudioButtonState(false)
            }
            setOnErrorListener { _, _, _ ->
                isUserAudioPlaying = false
                presenter.presentReplayUserAudioButtonState(false)
                false
            }
            setAudioAttributes(
                AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .build(),
            )
            try {
                setDataSource(recordedAudioPath)
                setOnPreparedListener { it.start() }
                prepareAsync()
            } catch (_: Exception) {
                isUserAudioPlaying = false
                presenter.presentReplayUserAudioButtonState(false)
            }
        }
    }

    private fun stopUserAudio() {
        isUserAudioPlaying = false
        presenter.presentReplayUserAudioButtonState(false)
        try {
            userMediaPlayer?.let { player ->
                if (player.isPlaying) player.stop()
                player.reset()
                player.release()
            }
        } catch (_: Exception) {
            userMediaPlayer?.release()
        } finally {
            userMediaPlayer = null
        }
    }
}
