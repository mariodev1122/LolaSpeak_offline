package com.lolaspeak.lolaspeak.modules.pronunciation.interactor

import android.media.AudioAttributes
import android.media.MediaPlayer
import com.danikula.videocache.HttpProxyCacheServer
import com.google.firebase.auth.FirebaseAuth
import com.lolaspeak.lolaspeak.extensions.cleaned
import com.lolaspeak.lolaspeak.extensions.getRecognizedWordsIndices
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationState
import com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworkingInput
import com.lolaspeak.lolaspeak.modules.pronunciation.presenter.PronunciationPresenterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.UploadService
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrasesData
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import java.util.UUID
import java.util.concurrent.atomic.AtomicBoolean
import java.lang.Integer
import kotlin.math.ceil
import kotlin.math.roundToInt
import kotlin.random.Random
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PronunciationInteractor(
    private val presenter: PronunciationPresenterInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val episodeId: Int,
    private val packId: Int,
    private val unitId: Int?,
    private val isAiContent: Boolean,
    private val recognizer: RecognizerInput,
    private val pronunciationService: PronunciationServiceType,
    private val pronunciationNetworking: PronunciationNetworkingInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val localStorage: LocalStorageInput,
    @Suppress("unused")
    private val proxy: HttpProxyCacheServer,
    private val source: Source,
) : PronunciationInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var currentPhraseIndex: Int = 0
    private var phrases: List<PronunciationPhraseItem> = emptyList()
    private var globalTranscriptionElements: List<TranscriptionElement> = emptyList()
    private var results: MutableMap<Int, PronunciationProgressRequestData> = linkedMapOf()
    private var analyticsResults: MutableMap<String, Int> = linkedMapOf()
    private var mediaPlayer: MediaPlayer? = null
    private var state: PronunciationState = PronunciationState.INITIAL
    private val pronunciationSettings: PronunciationSettings = remoteConfigService.getPronunciationSettings()
    private val translationsEnabled: Boolean =
        localStorage.currentLanguage != UserLanguageHelper.ENG_LANG_CODE
    private var closeModuleRequested: AtomicBoolean = AtomicBoolean(false)
    private var networkRequestInProgress: AtomicBoolean = AtomicBoolean(false)
    private var resultsBelow100Count: Int = 0
    private var lastFullyRecognizedIndex: Int? = null
    private val practiceSessionId: String = UUID.randomUUID().toString()
    private var recordedFileUploadSuccessCallback: (() -> Unit)? = null

    private val currentPhrase: PronunciationPhraseItem?
        get() = phrases.getOrNull(currentPhraseIndex)

    private fun setState(state: PronunciationState) {
        this.state = state
        presenter.presentState(state)
    }

    override fun initialize() {
        presenter.presentDifficulty(localStorage.isBeginnerModel)
        val serverUrl = (remoteConfigService as? RemoteConfigService)
            ?.getAndroidPronunciationServers()
            ?.randomOrNull(Random)
            .orEmpty()
        pronunciationService.setServerUrl(serverUrl)
        launch(Dispatchers.IO) {
            val pronunciationData = when {
                isAiContent ->
                    pronunciationNetworking.getAiPronunciationList(packId) as? PronunciationPhrasesData
                episodeId != 0 ->
                    pronunciationNetworking.getPhrasesByEpisode(episodeId) as? PronunciationPhrasesData
                else ->
                    pronunciationNetworking.getPhrasesByPack(packId) as? PronunciationPhrasesData
            }
            if (pronunciationData == null || pronunciationData.data.isEmpty()) {
                withContext(Dispatchers.Main) {
                    close()
                }
                return@launch
            }
            processPronunciationData(pronunciationData)
            internalAnalyticsV2.pronunciationStart(
                Integer(episodeId),
                Integer(packId),
                practiceSessionId,
                source == Source.JOURNEY,
            )
            withContext(Dispatchers.Main) {
                setRecognizerListener()
                setPronunciationListener()
                presenter.presentPhrases(phrases, translationsEnabled)
                presenter.hideLoader()
            }
        }
    }

    private fun processPronunciationData(pronunciationData: PronunciationPhrasesData) {
        globalTranscriptionElements = pronunciationData.transcriptionElements
        phrases = pronunciationData.data.map { phrase ->
            PronunciationPhraseItem(phrase).also { item ->
                val progress = phrase.progress
                if (progress.pronunciationQuality > 0f) {
                    val sensitivity = if (progress.englishLevel == EnglishLevel.INTERMEDIATE.toString()) {
                        pronunciationSettings.beginnerSensitivity
                    } else {
                        pronunciationSettings.sensitivity
                    }
                    item.processedResult = PronunciationServiceType.processRecognitionResult(
                        phrase.transcription.cleaned,
                        sensitivity,
                        progress.phonemesProbabilities,
                    )
                    results[phrase.id] = PronunciationProgressRequestData(
                        audioFile = progress.audioFile.orEmpty(),
                        phraseID = phrase.id,
                        quality = progress.pronunciationQuality,
                        journeyUnitId = unitId,
                        results = progress.results,
                        phonemesProbabilities = progress.phonemesProbabilities,
                        englishLevel = progress.englishLevel,
                    )
                    analyticsResults[phrase.text] = progress.pronunciationQuality.roundToInt()
                }
            }
        }
        mixpanelAnalytics.PRONUNCIATION_OPENED(
            pronunciationData.data.map { it.text },
            source,
        )
    }

    private fun setRecognizerListener() {
        recognizer.setListener(object : RecognizerInput.Callback {
            override fun onFinalResult(index: Int, hypothesis: String) = Unit

            override fun onRecognized(index: Int, hypothesis: String) {
                val phrase = currentPhrase ?: return
                if (phrase.model.id != index) return
                val text = phrase.model.text
                val recognizedWordsIndices = text.getRecognizedWordsIndices(hypothesis)
                presenter.presentRecognitionPhrase(text, recognizedWordsIndices)
                val wordCount = text.trim().split(" ").size
                if (recognizedWordsIndices.size == wordCount) {
                    if (lastFullyRecognizedIndex == index) return
                    lastFullyRecognizedIndex = index
                }
            }

            override fun onFileRecorded(index: Int, filepath: String) {
                val phrase = currentPhrase ?: return
                if (phrase.model.id != index) return
                setState(PronunciationState.RECOGNITION)
                val transcription = phrase.model.transcription.cleaned
                pronunciationService.recognize(filepath, transcription)
            }

            override fun onError(error: String) {
                setStoppedOrInitialState()
            }

            override fun onUserIsSpeaking(isSpeaking: Boolean) {
                presenter.presentUserIsSpeaking(isSpeaking)
            }

            override fun onUserSpeechAmplitude(amplitude: Int) {
                presenter.presentUserSpeechAmplitude(amplitude)
            }

            override fun onRecognitionStart() {
                lastFullyRecognizedIndex = null
            }
        })
    }

    private fun setPronunciationListener() {
        pronunciationService.setListener(object : PronunciationServiceType.PronunciationListener {
            override fun pronunciationOnRecognized(response: PronunciationResponse, filePath: String) {
                val phrase = currentPhrase ?: return
                setState(PronunciationState.STOPPED)
                val englishLevel = if (localStorage.isBeginnerModel) {
                    EnglishLevel.INTERMEDIATE
                } else {
                    EnglishLevel.ADVANCED
                }
                val englishLevelText = englishLevel.toString()
                if (results[phrase.model.id] == null) {
                    results[phrase.model.id] = PronunciationProgressRequestData(
                        phraseID = phrase.model.id,
                        journeyUnitId = unitId,
                        englishLevel = englishLevelText,
                    )
                }
                val sensitivity = if (localStorage.isBeginnerModel) {
                    pronunciationSettings.beginnerSensitivity
                } else {
                    pronunciationSettings.sensitivity
                }
                val processedResult = PronunciationServiceType.processRecognitionResult(
                    phrase.model.transcription.cleaned,
                    sensitivity,
                    response.charLevelsProbs,
                )
                val previousScore = phrase.processedResult?.score ?: 0f
                val score = processedResult.score
                results[phrase.model.id]?.apply {
                    quality = score
                    this.englishLevel = englishLevelText
                    results = response.result
                    phonemesProbabilities = response.charLevelsProbs
                    fluencyQuality = response.fluency
                    intonationQuality = response.intonation
                    charsPerSecond = response.charsPerSecond
                }
                updateDetailsButton(processedResult)
                presenter.presentRecognitionResult(processedResult)
                presenter.presentScoreResult(score.roundToInt(), previousScore.roundToInt())
                presenter.stopVideo()
                if (currentPhraseIndex == 0 &&
                    !localStorage.getPhrasesFirstResultTooltipsShown(user.id)
                ) {
                    localStorage.setPhrasesFirstResultTooltipsShown(user.id, true)
                    presenter.presentFirstResultTooltips()
                }
                phrase.processedResult = processedResult
                if (results[phrase.model.id]?.quality == 100f) {
                    presenter.presentCongratulation((100f - previousScore).roundToInt())
                } else if (!localStorage.isBeginnerModel) {
                    resultsBelow100Count++
                    if (resultsBelow100Count >= 3 &&
                        !localStorage.getPronunciationDifficultyWizardShown(user.id)
                    ) {
                        localStorage.setPronunciationDifficultyWizardShown(user.id, true)
                        showPronunciationDifficultyWizard()
                    }
                }
                val phraseProgress = results[phrase.model.id] ?: return
                saveRecognitionResult(phraseProgress, filePath)
                ScheduledNotificationContentHelper.updateLastActivity(localStorage)
                results[phrase.model.id]?.let { progress ->
                    analyticsResults[phrase.model.text] = progress.quality.roundToInt()
                    launch(Dispatchers.IO) {
                        internalAnalytics.eventPhraseFinished(progress.quality)
                    }
                }
            }

            override fun pronunciationOnError(exception: Exception) {
                setStoppedOrInitialState()
            }
        })
    }

    private fun setActivityResult() {
        if (results.isEmpty()) return
        val averageQuality = results.values.map { it.quality }.average()
        presenter.setActivityResult(
            if (averageQuality.isNaN()) 0 else averageQuality.roundToInt(),
            analyticsResults.size,
        )
    }

    override fun toggleRecording() {
        when (state) {
            PronunciationState.STOPPED, PronunciationState.INITIAL -> startNewRecording()
            PronunciationState.RECORDING -> recognizer.stop()
            PronunciationState.RECOGNITION -> Unit
        }
    }

    override fun startRecording() {
        if (state == PronunciationState.STOPPED || state == PronunciationState.INITIAL) {
            startNewRecording()
        }
    }

    private fun startNewRecording() {
        recordedFileUploadSuccessCallback = null
        stopPlayingAllAudio()
        val phrase = currentPhrase ?: return
        setState(PronunciationState.RECORDING)
        recognizer.start(
            phrase.model.id,
            phrase.model.text,
            calculatePhraseTimeout(),
            pronunciationSettings.endOfSpeechTimeout,
            false,
        )
    }

    override fun stopCurrentRecording() {
        if (state == PronunciationState.RECORDING) {
            recognizer.stop()
        }
    }

    private fun calculatePhraseTimeout(): Long {
        val phrase = currentPhrase ?: return 0L
        return (ceil(phrase.model.transcription.cleaned.length / pronunciationSettings.phonemesPerSecond.toDouble()) * 1000)
            .toLong() + 2000
    }

    override fun close() {
        setActivityResult()
        stopPlayingAllAudio()
        pronunciationService.cancel()
        recognizer.destroy()
        presenter.releaseResources()
        if (networkRequestInProgress.get()) {
            closeModuleRequested.set(true)
            presenter.showLoader()
        } else {
            presenter.close()
        }
        if (analyticsResults.isNotEmpty()) {
            val qualities = HashMap<String, java.lang.Integer>(analyticsResults.size)
            analyticsResults.forEach { (phrase, quality) ->
                qualities[phrase] = java.lang.Integer(quality)
            }
            mixpanelAnalytics.PRONUNCIATION_CLOSED(qualities, source)
        }
    }

    override fun setCurrentPhraseIndex(index: Int) {
        currentPhraseIndex = index
        stopPlayingAllAudio()
        pronunciationService.cancel()
        launch(Dispatchers.IO) {
            recognizer.cancel()
        }
        recordedFileUploadSuccessCallback = null
        setStoppedOrInitialState()
        val phrase = currentPhrase ?: return
        val audioFile = results[phrase.model.id]?.audioFile.orEmpty()
        if (audioFile.isEmpty()) {
            presenter.hideReplayButton()
        } else {
            presenter.presentReplayButtonPlay()
        }
        updateDetailsButton(phrase.processedResult)
        presenter.presentScrollProgress(currentPhraseIndex + 1)
        presenter.presentNextButtonText(currentPhraseIndex == phrases.size - 1)
        presenter.presentBottomButtons(currentPhraseIndex == 0)
        presenter.stopVideo()
        if (phrase.processedResult == null) {
            val coverVideo = phrase.model.coverVideo
            if (!coverVideo.isNullOrEmpty()) {
                presenter.playVideo(coverVideo)
            } else if (phrase.model.coverImage.isNullOrEmpty()) {
                presenter.playLocalVideo(index)
            }
        }
        if (currentPhraseIndex == 0 && !localStorage.getPhrasesTapAndSpeakTooltipShown(user.id)) {
            localStorage.setPhrasesTapAndSpeakTooltipShown(user.id, true)
            presenter.presentTapAndSpeakTooltip()
        }
        if (currentPhraseIndex == 1 && !localStorage.getPhrasesSecondPhraseTooltipsShown(user.id)) {
            localStorage.setPhrasesSecondPhraseTooltipsShown(user.id, true)
            presenter.presentSecondPhraseTooltips(translationsEnabled)
        }
    }

    private fun setStoppedOrInitialState() {
        setState(
            if (currentPhrase?.processedResult != null) {
                PronunciationState.STOPPED
            } else {
                PronunciationState.INITIAL
            },
        )
    }

    private fun stopPlayingAllAudio() {
        presenter.stopNativeSpeakerPlayer()
        presenter.stopCongratulation()
        stopRecordedAudio()
    }

    private fun updateDetailsButton(result: ProcessedPronunciationResult?) {
        when {
            result == null -> presenter.presentDetailsButton(false, false)
            result.score == 100f -> presenter.presentDetailsButton(true, false)
            else -> presenter.presentDetailsButton(true, true)
        }
    }

    private fun showPronunciationDifficultyWizard() {
        presenter.presentTooDifficultWizard(true)
    }

    private fun saveRecognitionResult(phraseProgress: PronunciationProgressRequestData, filePath: String) {
        recordedFileUploadSuccessCallback = ::onRecordedFileUploadSuccess
        networkRequestInProgress.set(true)
        launch(Dispatchers.IO) {
            val uid = FirebaseAuth.getInstance().uid.orEmpty()
            val destinationPath = "audio-files/$uid/pronunciation/${phraseProgress.phraseID}.wav"
            val uploadedUrl = UploadService.INSTANCE.uploadFile(filePath, destinationPath) as? String
            if (uploadedUrl != null) {
                phraseProgress.audioFile = uploadedUrl
                withContext(Dispatchers.Main) {
                    recordedFileUploadSuccessCallback?.invoke()
                }
                pronunciationNetworking.savePhraseProgress(phraseProgress)
            }
            networkRequestInProgress.set(false)
            if (closeModuleRequested.get()) {
                withContext(Dispatchers.Main) {
                    presenter.close()
                }
            }
        }
    }

    private fun onRecordedFileUploadSuccess() {
        presenter.presentReplayButtonPlay()
        if (currentPhraseIndex > 0 && !localStorage.getPhrasesReplayButtonTooltipShown(user.id)) {
            localStorage.setPhrasesReplayButtonTooltipShown(user.id, true)
            presenter.presentReplayButtonTooltip()
        }
    }

    override fun playRecordedAudio() {
        val phrase = currentPhrase ?: return
        presenter.stopNativeSpeakerPlayer()
        presenter.setPronunciationCardSoundsEnabled(false)
        presenter.presentReplayButtonStop()
        val audioFile = results[phrase.model.id]?.audioFile.orEmpty()
        val player = MediaPlayer().apply {
            setOnCompletionListener {
                presenter.setPronunciationCardSoundsEnabled(true)
                presenter.presentReplayButtonPlay()
            }
            setOnErrorListener { _, _, _ ->
                presenter.setPronunciationCardSoundsEnabled(true)
                presenter.presentReplayButtonPlay()
                false
            }
            setAudioAttributes(
                AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .build(),
            )
            try {
                setDataSource(audioFile)
                setOnPreparedListener { it.start() }
                prepareAsync()
            } catch (_: Exception) {
            }
        }
        mediaPlayer = player
        mixpanelAnalytics.PRONUNCIATION_RECORD_LISTENED(phrase.model.text)
    }

    override fun stopRecordedAudio() {
        var audioFile = ""
        presenter.setPronunciationCardSoundsEnabled(true)
        try {
            mediaPlayer?.let { player ->
                if (player.isPlaying) {
                    player.stop()
                }
                player.reset()
                player.release()
            }
        } catch (_: Exception) {
            mediaPlayer?.release()
        } finally {
            mediaPlayer = null
        }
        try {
            val phraseId = currentPhrase?.model?.id
            audioFile = results[phraseId]?.audioFile.orEmpty()
        } catch (_: Exception) {
        }
        if (audioFile.isEmpty()) {
            presenter.hideReplayButton()
        } else {
            presenter.presentReplayButtonPlay()
        }
    }

    override fun onNativeSpeakerNormal() = Unit

    override fun onNativeSpeakerSlow() = Unit

    override fun onTranslationViewed() {
        currentPhrase?.model?.text?.let { mixpanelAnalytics.PRONUNCIATION_TRANSLATION_VIEWED(it) }
    }

    override fun requestNextPhrase() {
        if (currentPhraseIndex == phrases.size - 1) {
            requestClose()
        } else {
            presenter.presentNextPhrase()
        }
    }

    override fun requestPrevPhrase() {
        if (currentPhraseIndex > 0) {
            presenter.presentPrevPhrase()
        }
    }

    override fun requestClose() {
        launch(Dispatchers.IO) {
            val averageQuality = results.values.map { it.quality }.average().toFloat()
            val qualityResult = if (averageQuality.isNaN()) null else averageQuality / 100f
            val completionRate = if (phrases.isNotEmpty()) {
                results.size.toFloat() / phrases.size
            } else {
                0f
            }
            if (results.size == phrases.size) {
                internalAnalyticsV2.pronunciationFinish(
                    practiceSessionId,
                    qualityResult ?: 0f,
                )
            } else {
                internalAnalyticsV2.pronunciationClose(
                    practiceSessionId,
                    completionRate,
                    qualityResult ?: 0f,
                )
            }
        }
        close()
    }

    override fun onWordClicked(word: String) {
        presenter.presentTextToSpeech(word)
    }

    override fun reportIssue() {
        presenter.presentIssueReportModal(currentPhrase?.model?.id ?: 0)
    }

    override fun requestDifficulty(isBeginnerModel: Boolean) {
        localStorage.isBeginnerModel = isBeginnerModel
        pronunciationService.setIsBeginnerModel(isBeginnerModel)
        presenter.presentDifficulty(localStorage.isBeginnerModel)
    }

    override fun requestDifficultyWizardClose() {
        presenter.presentTooDifficultWizard(false)
    }

    override fun requestNormalDifficultyWizard() {
        requestDifficultyWizardClose()
        requestDifficulty(true)
    }

    override fun requestPronunciationDetails() {
        val phrase = currentPhrase ?: return
        val phraseProgress = results[phrase.model.id]
        val phonemesProbabilities = phraseProgress?.phonemesProbabilities.orEmpty()
        val sensitivity = if (phraseProgress?.englishLevel == EnglishLevel.INTERMEDIATE.toString()) {
            pronunciationSettings.beginnerSensitivity
        } else {
            pronunciationSettings.sensitivity
        }
        presenter.presentPronunciationDetails(
            phrase.model.text,
            phrase.model.id,
            phrase.model.transcription.cleaned,
            phonemesProbabilities,
            sensitivity,
            ArrayList(globalTranscriptionElements),
        )
    }

    override fun requestFavoritesAdd(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int) {
        val phrase = currentPhrase ?: return
        val favoritesWordsAddedSource = when (source) {
            Source.JOURNEY -> FavoritesWordsAddedSource.JOURNEY_PRONUNCIATION
            Source.SPEAK, Source.PHRASE_PACK_LIST, Source.SEARCH_HISTORY ->
                FavoritesWordsAddedSource.SPEAK_PRONUNCIATION
            else -> FavoritesWordsAddedSource.SPEAK_EPISODE_PRONUNCIATION
        }
        presenter.presentFavoritesAdd(
            phrase.model.id,
            phrase.model.text,
            phrase.model.translation,
            favoritesWordsAddedSource,
            packId,
            episodeId,
            wordsCollectionKind,
            wordsUserPackId,
        )
    }

    override fun requestWordsCollectionSelector() {
        presenter.presentWordsCollectionSelector()
    }
}
