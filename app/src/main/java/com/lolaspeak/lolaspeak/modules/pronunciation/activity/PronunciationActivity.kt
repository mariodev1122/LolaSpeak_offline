package com.lolaspeak.lolaspeak.modules.pronunciation.activity

import android.Manifest
import android.animation.Animator
import android.content.Intent
import android.graphics.drawable.Drawable
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.view.View
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.animation.LayoutTransition
import android.widget.FrameLayout
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.doOnLayout
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.airbnb.lottie.LottieDrawable
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar
import com.lolaspeak.lolaspeak.databinding.ActivityPronunciationBinding
import com.lolaspeak.lolaspeak.extensions.groupEnabled
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.listeners.LongTapAndReleaseListener
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.pronunciation.PronunciationConfigurator
import com.lolaspeak.lolaspeak.modules.pronunciation.adapters.PronunciationPhrasesAdapter
import com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem
import com.lolaspeak.lolaspeak.modules.pronunciation.router.PronunciationRouterInput
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import com.skydoves.balloon.BalloonAlign
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.ArrayList
import java.util.Locale
import java.util.UUID
import kotlin.math.abs
import kotlin.math.roundToInt

class PronunciationActivity : LocalizedActivity(), PronunciationActivityInput {

    private lateinit var interactor: PronunciationInteractorInput
    private lateinit var router: PronunciationRouterInput
    private lateinit var binding: ActivityPronunciationBinding
    private lateinit var scale: Animation

    private var adapter = PronunciationPhrasesAdapter(emptyList(), true)
    private var player: ExoPlayer? = null
    private var textToSpeech: TextToSpeech? = null
    private var yellowButtonBackground: Drawable? = null
    private var gradientButtonBackground: Drawable? = null
    private var congratulationAudioPlayer: MediaPlayer? = null

    private var speechAnimationActive = false
    private var micAnimationAmplitude = false

    private val congratulationHandler = Handler(Looper.getMainLooper())

    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) {
                interactor.initialize()
            } else {
                interactor.close()
            }
        }

    private val wordsCollectionSelectorLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val data = result.data
            if (result.resultCode != RESULT_OK || data == null) return@registerForActivityResult
            val packId = data.getIntExtra(WordsCollectionListActivity.WORDS_USER_PACK_ID_EXTRA, 0)
            val kind = data.getSerializableExtra(WordsCollectionListActivity.WORDS_COLLECTION_KIND_EXTRA)
            val collectionKind = kind as? WordsCollectionKind ?: return@registerForActivityResult
            interactor.requestFavoritesAdd(collectionKind, packId)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPronunciationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        PronunciationConfigurator.configure(this)
        configureView()
        checkPermission()
    }

    fun configure(interactor: PronunciationInteractorInput, router: PronunciationRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun checkPermission() {
        requestPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
    }

    private fun configureView() {
        yellowButtonBackground = BackgroundFactory.INSTANCE.primaryButton(this, 36f, 2f)
        gradientButtonBackground = BackgroundFactory.INSTANCE.gradientButton(this, 36f, 1f)

        player = ExoPlayer.Builder(this).build().also { exoPlayer ->
            exoPlayer.repeatMode = Player.REPEAT_MODE_ONE
            exoPlayer.volume = 0f
        }

        textToSpeech = TextToSpeech(this) { status ->
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech?.language = Locale.US
            }
        }

        scale = AnimationUtils.loadAnimation(this, R.anim.pulse_animation)

        val segmentedProgressNormal = BackgroundFactory.INSTANCE.segmentedProgressNormal(this, 0f, 0f)
        val segmentedProgressCurrent = BackgroundFactory.INSTANCE.segmentedProgressCurrent(this, 0f, 0f)
        binding.segmentedProgressBar.setNormalBackground(segmentedProgressNormal)
        binding.segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent)
        binding.segmentedProgressBar.setPassedBackground(segmentedProgressCurrent)

        binding.closeButton.setOnClickListener { interactor.requestClose() }
        binding.issueButton.setOnClickListener { interactor.reportIssue() }

        binding.phrasePager.offscreenPageLimit = 1
        binding.phrasePager.isUserInputEnabled = false
        binding.phrasePager.setPageTransformer(
            MarginPageTransformer((16 * resources.displayMetrics.density).toInt()),
        )
        binding.phrasePager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                interactor.setCurrentPhraseIndex(position)
            }
        })

        binding.bottomButtonsContainer.layoutTransition.enableTransitionType(LayoutTransition.CHANGING)

        binding.nextButton.background = BackgroundFactory.INSTANCE.primaryButton(this, 0f, 0f)
        binding.nextButton.setOnClickListener { interactor.requestNextPhrase() }

        binding.prevButton.background = BackgroundFactory.INSTANCE.secondaryButton(this, 0f, 0f)
        binding.prevButton.setOnClickListener { interactor.requestPrevPhrase() }

        binding.recordButton.background = yellowButtonBackground
        binding.recordButton.setOnClickListener { interactor.toggleRecording() }
        binding.recordButton.setOnTouchListener(object : LongTapAndReleaseListener() {
            override fun onActionStart() {
                interactor.startRecording()
            }

            override fun onActionEnd() {
                interactor.stopCurrentRecording()
            }
        })

        binding.replayButtonPlay.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.playRecordedAudio()
        }
        binding.replayButtonStop.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.stopRecordedAudio()
        }

        binding.micAnimation.setAnimation("DancingDots_Black.json")
        binding.micAnimation.repeatMode = LottieDrawable.RESTART
        binding.micAnimation.repeatCount = LottieDrawable.INFINITE
        binding.micAnimation.addAnimatorListener(object : Animator.AnimatorListener {
            override fun onAnimationStart(animator: Animator) = Unit
            override fun onAnimationEnd(animator: Animator) = Unit
            override fun onAnimationCancel(animator: Animator) = Unit

            override fun onAnimationRepeat(animator: Animator) {
                if (speechAnimationActive) {
                    binding.micAnimation.setAnimation("Amplitude_Black.json")
                } else {
                    binding.micAnimation.setAnimation("DancingDots_Black.json")
                }
                micAnimationAmplitude = speechAnimationActive
                binding.micAnimation.playAnimation()
            }
        })
        binding.micAnimation.playAnimation()

        binding.congratulationAnimation.setAnimation("Pronunciation_Congratulations.json")
        binding.congratulationAnimation.doOnLayout { view ->
            val layoutParams = view.layoutParams as ConstraintLayout.LayoutParams
            layoutParams.topMargin = (view.measuredHeight * -0.58 + UIHelper.dip2px(this, 118f)).roundToInt()
            view.layoutParams = layoutParams
        }

        binding.regularDifficultyView.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestDifficulty(true)
        }
        binding.advancedDifficultyView.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestDifficulty(false)
        }
        binding.wizardClose.setOnClickListener { interactor.requestDifficultyWizardClose() }
        binding.wizardButton.setOnClickListener { interactor.requestNormalDifficultyWizard() }
        binding.wizardButton.background = BackgroundFactory.INSTANCE.listItemNormal(this, 16f, 1f)
        binding.detailsButton.setOnClickListener {
            binding.detailsButton.clearAnimation()
            interactor.requestPronunciationDetails()
        }
    }

    override fun displayTooDifficultWizard(visible: Boolean) {
        binding.tooDifficultWizard.isVisible = visible
    }

    override fun displayDetailsButton(visible: Boolean, active: Boolean) {
        binding.detailsButton.isVisible = visible
        if (active) {
            binding.detailsButton.startAnimation(scale)
        } else {
            binding.detailsButton.clearAnimation()
        }
    }

    override fun displayPronunciationDetails(
        phraseText: String,
        phraseId: Int,
        phraseTranscription: String,
        pronunciationResults: List<Float>,
        sensitivity: Int,
        transcriptionElements: ArrayList<TranscriptionElement>,
    ) {
        router.openPronunciationDetails(
            phraseText,
            phraseId,
            phraseTranscription,
            pronunciationResults,
            sensitivity,
            transcriptionElements,
        )
    }

    override fun stopCongratulation() {
        congratulationHandler.removeCallbacksAndMessages(null)
        congratulationHandler.post {
            binding.congratulationAnimation.isVisible = false
            binding.congratulationAnimation.cancelAnimation()
        }
        try {
            congratulationAudioPlayer?.stop()
            congratulationAudioPlayer?.release()
        } catch (_: Exception) {
        }
    }

    private fun getViewHolder(position: Int): PronunciationPhrasesAdapter.ViewHolder? {
        val recyclerView = binding.phrasePager.getChildAt(0) as? RecyclerView ?: return null
        return recyclerView.findViewHolderForAdapterPosition(position) as? PronunciationPhrasesAdapter.ViewHolder
    }

    override fun displayRecognitionPhrase(phrase: String, indices: List<WordIndex>) {
        getViewHolder(binding.phrasePager.currentItem)?.setRecognitionPhrase(phrase, indices)
    }

    override fun displayFavoritesAdd(
        phraseId: Int,
        phraseText: String,
        translation: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        packId: Int,
        episodeId: Int,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int,
    ) {
        router.openFavoritesAdd(
            phraseId,
            phraseText,
            translation,
            wordsAddedSource,
            packId,
            episodeId,
            wordsCollectionKind,
            wordsUserPackId,
        )
    }

    override fun displayWordsCollectionSelector() {
        router.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }

    override fun stopVideo() {
        player?.clearVideoSurface()
        player?.stop()
    }

    override fun playVideo(coverVideo: String) {
        val videoTexture = getViewHolder(binding.phrasePager.currentItem)?.videoTexture ?: return
        videoTexture.isVisible = true
        player?.setVideoTextureView(videoTexture)
        player?.setMediaItem(MediaItem.fromUri(Uri.parse(coverVideo)))
        player?.prepare()
        player?.play()
    }

    override fun playLocalVideo(index: Int) {
        val rawRes = if (index % 2 == 0) R.raw.video_mouth_even else R.raw.video_mouth_odd
        val uri = Uri.Builder()
            .scheme("android.resource")
            .path(rawRes.toString())
            .build()
            .toString()
        playVideo(uri)
    }

    override fun displayTapAndSpeakTooltip() {
        ModalTextTooltip(
            this,
            this,
            binding.recordButton,
            BalloonAlign.TOP,
            ModalTextTooltip.WRAP_CONTENT,
            ModalTextTooltip.HighlightShape.OVAL,
            ModalTextTooltip.AnchorActionType.CLICK,
            R.string.screen_pronunciation_tooltips_mic_tooltip,
        ).show()
    }

    override fun displayFirstResultTooltips() {
        lifecycleScope.launch {
            val transcriptionView = getViewHolder(binding.phrasePager.currentItem)?.transcriptionView
            if (transcriptionView != null) {
                ModalTextTooltip(
                    this@PronunciationActivity,
                    this@PronunciationActivity,
                    transcriptionView,
                    BalloonAlign.TOP,
                    ModalTextTooltip.WRAP_CONTENT,
                    ModalTextTooltip.HighlightShape.ROUND_RECT,
                    ModalTextTooltip.AnchorActionType.CLICK,
                    R.string.screen_pronunciation_tooltips_pronunciation_tooltip,
                ).await()
            }
            ModalTextTooltip(
                this@PronunciationActivity,
                this@PronunciationActivity,
                binding.detailsButton,
                BalloonAlign.START,
                200,
                ModalTextTooltip.HighlightShape.OVAL,
                ModalTextTooltip.AnchorActionType.CLICK,
                R.string.screen_pronunciation_tooltips_details_tooltip,
            ).await()
        }
    }

    override fun displaySecondPhraseTooltips(translationsEnabled: Boolean) {
        lifecycleScope.launch {
            delay(300)
            val viewHolder = getViewHolder(binding.phrasePager.currentItem) ?: return@launch
            ModalTextTooltip(
                this@PronunciationActivity,
                this@PronunciationActivity,
                viewHolder.favoritesButton,
                BalloonAlign.END,
                200,
                ModalTextTooltip.HighlightShape.OVAL,
                ModalTextTooltip.AnchorActionType.CLICK,
                R.string.screen_pronunciation_tooltips_favorites_tooltip,
            ).await()
            if (translationsEnabled) {
                ModalTextTooltip(
                    this@PronunciationActivity,
                    this@PronunciationActivity,
                    viewHolder.translateButton,
                    BalloonAlign.START,
                    200,
                    ModalTextTooltip.HighlightShape.OVAL,
                    ModalTextTooltip.AnchorActionType.TOUCH,
                    R.string.screen_pronunciation_tooltips_translation_tooltip,
                ).await()
            }
        }
    }

    override fun displayReplayButtonTooltip() {
        ModalTextTooltip(
            this,
            this,
            binding.replayButtonPlay,
            BalloonAlign.END,
            200,
            ModalTextTooltip.HighlightShape.OVAL,
            ModalTextTooltip.AnchorActionType.CLICK,
            R.string.screen_pronunciation_tooltips_listen_record_tooltip,
        ).show()
    }

    override fun releaseResources() {
        for (i in 0 until adapter.itemCount) {
            getViewHolder(i)?.releaseResources()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        textToSpeech?.stop()
        textToSpeech?.shutdown()
        textToSpeech = null
        player?.stop()
        player?.release()
        player = null
        stopCongratulation()
    }

    override fun close() {
        router.close()
    }

    override fun displayPhases(phrases: List<PronunciationPhraseItem>, translationsEnabled: Boolean) {
        adapter = PronunciationPhrasesAdapter(phrases, translationsEnabled).also { phrasesAdapter ->
            phrasesAdapter.setOnFavoritesClicked { interactor.requestWordsCollectionSelector() }
            phrasesAdapter.setOnNativeSpeakerNormal { interactor.onNativeSpeakerNormal() }
            phrasesAdapter.setOnNativeSpeakerSlow { interactor.onNativeSpeakerSlow() }
            phrasesAdapter.setOnTranslationViewed { interactor.onTranslationViewed() }
            phrasesAdapter.setOnWordClicked { word -> interactor.onWordClicked(word) }
        }
        binding.phrasePager.adapter = adapter
        binding.segmentedProgressBar.initialize(phrases.size, 0)
    }

    override fun stopNativeSpeakerPlayer() {
        for (i in 0 until adapter.itemCount) {
            getViewHolder(i)?.stopAudioPlayer()
        }
    }

    override fun displayRecognitionResult(recognitionResult: ProcessedPronunciationResult) {
        getViewHolder(binding.phrasePager.currentItem)?.setTranscriptionResult(recognitionResult)
    }

    override fun displayInitialState() {
        binding.recordButton.performHapticFeedback()
        binding.scalingAmplitudeCirclesView.stopAnimation()
        binding.micAnimation.isVisible = false
        binding.recordButton.setImageResource(R.drawable.ic_mic)
        binding.recordButton.background = yellowButtonBackground
        binding.recordButtonProgress.isVisible = false
        setPronunciationCardSoundsEnabled(true)
        binding.nextButton.groupEnabled = false
        binding.prevButton.isEnabled = true
    }

    override fun displayStoppedState() {
        binding.recordButton.performHapticFeedback()
        binding.scalingAmplitudeCirclesView.stopAnimation()
        binding.micAnimation.isVisible = false
        binding.recordButton.setImageResource(R.drawable.ic_arrow_undo_black)
        binding.recordButton.background = gradientButtonBackground
        binding.recordButtonProgress.isVisible = false
        setPronunciationCardSoundsEnabled(true)
        binding.nextButton.groupEnabled = true
        binding.prevButton.isEnabled = true
    }

    override fun setPronunciationCardSoundsEnabled(value: Boolean) {
        for (i in 0 until adapter.itemCount) {
            getViewHolder(i)?.setPronunciationCardSoundsEnabled(value)
        }
        if (!value) {
            textToSpeech?.stop()
        }
    }

    override fun setActivityResult(pronunciationScore: Int, completedCount: Int) {
        setResult(
            RESULT_OK,
            Intent().apply {
                putExtra(PRONUNCIATION_SCORE_EXTRA, pronunciationScore)
                putExtra(COMPLETED_PHRASES_COUNT_EXTRA, completedCount)
            },
        )
    }

    override fun displayScrollProgress(progress: Int) {
        binding.segmentedProgressBar.setProgress(progress)
    }

    override fun displayNextPhrase() {
        binding.phrasePager.currentItem = binding.phrasePager.currentItem + 1
    }

    override fun displayPrevPhrase() {
        binding.phrasePager.currentItem = binding.phrasePager.currentItem - 1
    }

    override fun displayNextButtonText(isLast: Boolean) {
        binding.nextButtonText.setText(
            if (isLast) {
                R.string.screen_practice_modal_exit_button_close
            } else {
                R.string.screen_practice_guide_control_next
            },
        )
    }

    override fun displayBottomButtons(isFirst: Boolean) {
        val margin = UIHelper.dip2px(this, 10f)
        if (isFirst) {
            updateButtonConstraints(
                binding.nextButton,
                startToStart = binding.bottomButtonsContainer.id,
                marginStart = 0,
            )
            binding.prevButton.alpha = 0f
            updateButtonConstraints(
                binding.prevButton,
                endToEnd = binding.bottomButtonsContainer.id,
                marginEnd = 0,
            )
        } else {
            updateButtonConstraints(
                binding.nextButton,
                startToStart = binding.bottomButtonsGuideLine.id,
                marginStart = margin,
            )
            binding.prevButton.alpha = 1f
            updateButtonConstraints(
                binding.prevButton,
                endToEnd = binding.bottomButtonsGuideLine.id,
                marginEnd = margin,
            )
        }
    }

    private fun updateButtonConstraints(
        button: FrameLayout,
        startToStart: Int? = null,
        endToEnd: Int? = null,
        marginStart: Int = 0,
        marginEnd: Int = 0,
    ) {
        val layoutParams = button.layoutParams as ConstraintLayout.LayoutParams
        if (startToStart != null) {
            layoutParams.startToStart = startToStart
            layoutParams.marginStart = marginStart
        }
        if (endToEnd != null) {
            layoutParams.endToEnd = endToEnd
            layoutParams.marginEnd = marginEnd
        }
        button.layoutParams = layoutParams
    }

    override fun textToSpeech(word: String) {
        textToSpeech?.speak(word, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
    }

    override fun displayCongratulation(progressDelta: Int) {
        val delayMs = (progressDelta * PROGRESS_ANIMATION_DURATION) / 100L
        congratulationHandler.postDelayed({
            congratulationAudioPlayer = MediaPlayer.create(this, R.raw.pronunciation_success)?.also { player ->
                player.setVolume(0.1f, 0.1f)
                player.start()
            }
        }, delayMs)
        congratulationHandler.postDelayed({
            binding.congratulationAnimation.isVisible = true
            binding.congratulationAnimation.playAnimation()
        }, delayMs + 200)
    }

    override fun displayIssueReportModal(phraseId: Int) {
        router.openIssueReportModal(phraseId)
    }

    override fun displayDifficulty(isBeginnerModel: Boolean) {
        if (isBeginnerModel) {
            binding.regularDifficultyView.setTextColor(getColor(R.color.interface_int02))
            binding.regularDifficultyView.background = BackgroundFactory.INSTANCE.listItemSelected(this, 16f, 1f)
            binding.advancedDifficultyView.setTextColor(getColor(R.color.interface_int03))
            binding.advancedDifficultyView.background = BackgroundFactory.INSTANCE.listItemNormal(this, 16f, 1f)
        } else {
            binding.regularDifficultyView.setTextColor(getColor(R.color.interface_int03))
            binding.regularDifficultyView.background = BackgroundFactory.INSTANCE.listItemNormal(this, 16f, 1f)
            binding.advancedDifficultyView.setTextColor(getColor(R.color.interface_int02))
            binding.advancedDifficultyView.background = BackgroundFactory.INSTANCE.listItemSelected(this, 16f, 1f)
        }
    }

    override fun displayRecordingState() {
        binding.recordButton.performHapticFeedback()
        binding.scalingAmplitudeCirclesView.startAnimation()
        binding.micAnimation.isVisible = true
        binding.recordButton.setImageResource(R.color.transparent)
        binding.recordButton.background = gradientButtonBackground
        binding.recordButtonProgress.isVisible = false
        setPronunciationCardSoundsEnabled(false)
        hideResults()
        binding.nextButton.groupEnabled = false
        binding.prevButton.isEnabled = false
    }

    private fun hideResults() {
        hideReplayButtonPlay()
        hideReplayButtonStop()
        getViewHolder(binding.phrasePager.currentItem)?.clearTranscriptionFormatting()
    }

    override fun displayRecognitionState() {
        binding.recordButton.performHapticFeedback()
        binding.scalingAmplitudeCirclesView.stopAnimation()
        binding.micAnimation.isVisible = false
        binding.recordButton.setImageResource(R.color.transparent)
        binding.recordButton.background = gradientButtonBackground
        binding.recordButtonProgress.isVisible = true
        clearRecognitionPhraseFormatting()
        binding.nextButton.groupEnabled = false
        binding.prevButton.isEnabled = false
    }

    private fun clearRecognitionPhraseFormatting() {
        for (i in 0 until adapter.itemCount) {
            getViewHolder(i)?.clearRecognitionPhraseFormatting()
        }
    }

    override fun displayScoreResult(score: Int, previousScore: Int) {
        val duration = (abs(score - previousScore) * PROGRESS_ANIMATION_DURATION) / 100
        getViewHolder(binding.phrasePager.currentItem)?.showPronunciationProgress(score, duration)
    }

    override fun displayUserIsSpeaking(value: Boolean) {
        speechAnimationActive = value
        if (!value || micAnimationAmplitude) return
        micAnimationAmplitude = true
        binding.micAnimation.setAnimation("Amplitude_Black.json")
        binding.micAnimation.playAnimation()
    }

    override fun displayUserSpeechAmplitude(value: Int) {
        binding.scalingAmplitudeCirclesView.setAmplitude(value)
    }

    override fun displayReplayButtonPlay() {
        binding.replayButtonPlay.isVisible = true
    }

    override fun hideReplayButtonPlay() {
        binding.replayButtonPlay.isVisible = false
    }

    override fun displayReplayButtonStop() {
        binding.replayButtonStop.isVisible = true
    }

    override fun hideReplayButtonStop() {
        binding.replayButtonStop.isVisible = false
    }

    override fun showLoader() {
        binding.loader.isVisible = true
    }

    override fun hideLoader() {
        binding.loader.isVisible = false
    }

    companion object {
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val COMPLETED_PHRASES_COUNT_EXTRA = "COMPLETED_PHRASES_COUNT_EXTRA"
        const val EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA"
        const val IS_AI_CONTENT_EXTRA = "IS_AI_CONTENT_EXTRA"
        const val PACK_ID_EXTRA = "PACK_ID_EXTRA"
        const val PRONUNCIATION_SCORE_EXTRA = "PRONUNCIATION_SCORE_EXTRA"
        const val UNIT_ID_EXTRA = "UNIT_ID_EXTRA"

        private const val PROGRESS_ANIMATION_DURATION = 1500
    }
}
