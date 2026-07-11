package com.lolaspeak.lolaspeak.modules.practice.activity

import android.animation.Animator
import android.animation.ValueAnimator
import android.content.Intent
import android.graphics.BlurMaskFilter
import android.media.MediaPlayer
import android.media.PlaybackParams
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.speech.tts.TextToSpeech
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.text.style.MaskFilterSpan
import android.view.LayoutInflater
import android.view.View
import android.view.WindowManager
import android.view.animation.AccelerateInterpolator
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import com.bumptech.glide.Glide
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.components.ModeChooserComponent
import com.lolaspeak.lolaspeak.components.PracticeCounterComponent
import com.lolaspeak.lolaspeak.databinding.ActivityPracticeBinding
import com.lolaspeak.lolaspeak.databinding.MenuCloseDialogBinding
import com.lolaspeak.lolaspeak.databinding.MenuEpisodeSettingBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.extensions.gone
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.visible
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.listeners.WizardAnimationListener
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.practice.PracticeConfiguration
import com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.router.PracticeRouterInput
import com.lolaspeak.lolaspeak.modules.practice.services.AudioService
import com.lolaspeak.lolaspeak.modules.practice.services.AudioServiceInput
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.modules.practice.services.TitleState
import com.lolaspeak.lolaspeak.modules.practice.services.UIService
import com.lolaspeak.lolaspeak.modules.practice.services.UIServiceInput
import com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult
import com.skydoves.balloon.BalloonAlign
import rm.com.audiowave.OnProgressListener
import java.util.Locale
import java.util.UUID
import kotlin.math.max
import androidx.core.net.toUri
import com.airbnb.lottie.LottieDrawable

class PracticeActivity : LocalizedActivity(), PracticeActivityInput,
    MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener,
    MediaPlayer.OnCompletionListener, MediaPlayer.OnInfoListener {

    private var interactor: PracticeInteractorInput? = null
    private var router: PracticeRouterInput? = null
    private lateinit var binding: ActivityPracticeBinding
    private lateinit var uiService: UIServiceInput

    private var audioService: AudioServiceInput? = null
    private var blurAnimator: ValueAnimator? = null
    private var closeAlertDialog: AlertDialog? = null
    private var settingAlertDialog: AlertDialog? = null
    private var progressUpdateRunnable: Runnable? = null
    private var mediaPlayer: MediaPlayer? = null
    private var congratulateSound: MediaPlayer? = null
    private var textToSpeech: TextToSpeech? = null

    private var progressUpdateHandler = Handler()
    private var lastText = ""
    private var rate = 1f
    private var speakAnimate = false
    private var destroyed = false
    private var readyToPlay = false
    private var favoritesOpen = false
    private var favoritesJustClosed = false

    private val rewardResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val data = result.data
            if (result.resultCode == RESULT_OK && data != null) {
                if (data.getBooleanExtra(RewardActivity.TRY_AGAIN_EXTRA, false)) {
                    interactor?.requestRepeat()
                } else {
                    interactor?.backToEpisodeInfo()
                }
            } else {
                interactor?.backToEpisodeInfo()
            }
        }

    private val wordsCollectionSelectorLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val data = result.data
            if (result.resultCode == RESULT_OK && data != null) {
                val packId = data.getIntExtra(WordsCollectionListActivity.WORDS_USER_PACK_ID_EXTRA, 0)
                val kind = data.getSerializableExtra(WordsCollectionListActivity.WORDS_COLLECTION_KIND_EXTRA)
                val collectionKind = kind as? WordsCollectionKind
                if (collectionKind != null) {
                    interactor?.requestAddToFavorites(collectionKind, packId)
                }
            } else {
                favoritesJustClosed = true
                favoritesOpen = false
            }
        }

    private val favoritesResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            favoritesJustClosed = true
            favoritesOpen = false
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPracticeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        PracticeConfiguration.configure(this)
        configureView()
        interactor?.initialize()
    }

    fun configure(interactor: PracticeInteractorInput, router: PracticeRouterInput) {
        if (this.interactor == null) this.interactor = interactor
        if (this.router == null) this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemInsets = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout(),
            )
            updateTopMargin(binding.settingButton, systemInsets.top + UIHelper.dip2px(this, 24f))
            updateTopMargin(binding.closeButton, systemInsets.top + UIHelper.dip2px(this, 24f))
            updateTopMargin(binding.wizardClose, systemInsets.top + UIHelper.dip2px(this, 24f))
            updateBottomMargin(binding.rewindBack, systemInsets.bottom + UIHelper.dip2px(this, 8f))
            updateBottomMargin(binding.rewindForward, systemInsets.bottom + UIHelper.dip2px(this, 8f))
            updateBottomMargin(binding.pressToSpeakWizardAnimation, systemInsets.bottom + UIHelper.dip2px(this, 110f))
            updateBottomMargin(binding.wizardSpeed, systemInsets.bottom + UIHelper.dip2px(this, 60f))
            binding.modeChooser.setPaddingBottom(systemInsets.bottom)
            insets
        }

        progressUpdateHandler = Handler(Looper.getMainLooper())
        textToSpeech = TextToSpeech(this) { status ->
            if (status == TextToSpeech.ERROR || textToSpeech == null) return@TextToSpeech
            textToSpeech?.language = Locale.US
        }

        binding.favoritesButton.setOnClickListener { interactor?.requestWordsCollectionSelector() }
        binding.subtitleView.setWordClickListener { word, _ -> interactor?.onWordClicked(word) }
        binding.modeChooserButton.setOnClickListener {
            interactor?.requestPause()
            binding.modeChooser.isVisible = true
            interactor?.notifyModeSettingOpened()
        }

        binding.audioWavePlayAnimation.setAnimation("playbutton.json")
        binding.audioWavePlayAnimation.repeatMode = LottieDrawable.RESTART
        binding.audioWavePlayAnimation.repeatCount = LottieDrawable.INFINITE
        binding.audioWavePlayAnimation.playAnimation()

        uiService = UIService(binding)
        setPlayerListeners()
        configureVideo()
        setModeButtonsListeners()
        animationScaleUp()

        binding.micAnimation.setAnimation("DancingDots.json")
        binding.micAnimation.repeatMode = LottieDrawable.RESTART
        binding.micAnimation.repeatCount = LottieDrawable.INFINITE
        binding.micAnimation.addAnimatorListener(object : Animator.AnimatorListener {
            override fun onAnimationStart(animation: Animator) = Unit
            override fun onAnimationEnd(animation: Animator) = Unit
            override fun onAnimationCancel(animation: Animator) = Unit
            override fun onAnimationRepeat(animation: Animator) {
                binding.micAnimation.setAnimation(
                    if (speakAnimate) "Amplitude.json" else "DancingDots.json",
                )
                binding.micAnimation.playAnimation()
            }
        })
        binding.micAnimation.playAnimation()

        binding.pressToSpeakWizardText.text =
            getString(R.string.wizard_practice_press_and_speak, "Hey!")
        binding.subtitlesSettingsWizardAnimation.addAnimatorListener(
            WizardAnimationListener(binding.subtitlesSettingsWizardText),
        )

        binding.audioWaveIndicator.onProgressListener = object : OnProgressListener {
            override fun onProgressChanged(progress: Float, fromUser: Boolean) = Unit
            override fun onStartTracking(progress: Float) = Unit
            override fun onStopTracking(progress: Float) {
                audioService?.seekToPercent(progress)
            }
        }

        binding.playAudioButton.setOnClickListener {
            if (audioService?.isPlaying() == true) return@setOnClickListener
            interactor?.requestPlayAudio()
        }
        binding.audioWavePlayAnimation.setOnClickListener {
            val service = audioService
            if (service != null) {
                if (service.isPlaying()) interactor?.requestPauseAudio() else interactor?.requestPlayAudio()
            }
        }
        binding.audioWaveButton.setOnClickListener {
            val service = audioService
            if (service != null) {
                if (service.isPlaying()) interactor?.requestPauseAudio() else interactor?.requestPlayAudio()
            }
        }
        binding.videoView.setOnClickListener {
            if (binding.videoView.isPlaying) interactor?.requestPause() else interactor?.requestPlay()
        }
        binding.micButton.setOnClickListener {
            if (audioService?.isPlaying() == true) interactor?.requestPauseAudio()
            binding.micButton.performHapticFeedback()
            interactor?.requestRecognition()
        }
        binding.rewindBack.setOnClickListener { interactor?.requestRewindBackward() }
        binding.rewindForward.setOnClickListener { interactor?.requestRewindForward() }
        binding.speedButton.setOnClickListener { interactor?.requestUpdateSpeed() }
        binding.settingButton.setOnClickListener { interactor?.requestToggleSettingMenu() }
        binding.closeButton.setOnClickListener { interactor?.requestToggleCloseMenu() }
        binding.subtitleView.setShadowLayer(20f, 0f, 0f, 0)
        binding.wizardClose.setOnClickListener { interactor?.requestWizardClose() }
        binding.wizardSpeed.setOnClickListener { interactor?.requestWizardSlowSpeed() }
        Glide.with(this).asGif().load(R.drawable.fire_animation).into(binding.fire)
    }

    private fun updateTopMargin(view: View, margin: Int) {
        val params = view.layoutParams as ConstraintLayout.LayoutParams
        params.topMargin = margin
        view.layoutParams = params
    }

    private fun updateBottomMargin(view: View, margin: Int) {
        val params = view.layoutParams as ConstraintLayout.LayoutParams
        params.bottomMargin = margin
        view.layoutParams = params
    }

    override fun textToSpeech(text: String) {
        textToSpeech?.speak(text, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
    }

    override fun setTextToSpeechEnabled(enabled: Boolean?) {
        binding.subtitleView.isEnabled = enabled == true
    }

    private fun destroyAudio() {
        val service = audioService ?: return
        binding.audioWaveButton.isVisible = false
        binding.audioWavePlayAnimation.isVisible = true
        service.stop()
    }

    private fun setPlayerListeners() {
        binding.videoView.setOnErrorListener(this)
        binding.videoView.setOnPreparedListener(this)
        binding.videoView.setOnCompletionListener(this)
        binding.videoView.setOnInfoListener(this)
    }

    private fun configureVideo() {
        progressUpdateRunnable = Runnable {
            if (destroyed) {
                progressUpdateRunnable?.let { progressUpdateHandler.removeCallbacks(it) }
                return@Runnable
            }
            if (binding.videoView.isPlaying) {
                interactor?.setVideoProgress(binding.videoView.currentPosition)
            }
            progressUpdateRunnable?.let { progressUpdateHandler.postDelayed(it, 40L) }
        }
    }

    private fun play() {
        if (binding.videoView.isPlaying) return
        Thread {
            try {
                val params = mediaPlayer?.playbackParams ?: return@Thread
                params.speed = rate
                progressUpdateHandler.post {
                    try {
                        mediaPlayer?.playbackParams = params
                    } catch (_: Exception) {
                    }
                    progressUpdateRunnable?.let { progressUpdateHandler.post(it) }
                }
            } catch (_: Exception) {
            }
        }.start()
    }

    private fun pause() {
        if (!binding.videoView.isPlaying) {
            progressUpdateRunnable?.let { progressUpdateHandler.removeCallbacks(it) }
        } else {
            binding.videoView.pause()
            progressUpdateRunnable?.let { progressUpdateHandler.removeCallbacks(it) }
        }
    }

    private fun setModeButtonsListeners() {
        binding.modeChooser.setCallback(object : ModeChooserComponent.Callback {
            override fun onShuffleModeChanged(enabled: Boolean) {
                if (enabled) binding.modeChooserButton.setImageResource(R.drawable.ic_shuffle_dialog)
                interactor?.toggleShuffleMode()
            }

            override fun onCurrentModeChanged(modeIndex: Int) {
                val mode = PracticeMode.getItem(modeIndex)
                binding.modeChooserButton.setImageResource(modeIcon(mode))
                interactor?.setPracticeMode(mode)
            }

            override fun onCloseRequested() {
                binding.modeChooser.isVisible = false
                interactor?.requestPlay()
            }
        })
    }

    private fun modeIcon(mode: PracticeMode): Int = when (mode) {
        PracticeMode.READ_SPEAK -> R.drawable.ic_read_speak
        PracticeMode.LISTEN_SPEAK -> R.drawable.ic_listen_speak
        PracticeMode.HIDDEN_WORDS -> R.drawable.ic_hidden_words
        else -> R.drawable.ic_read_speak
    }

    private fun animationScaleUp() {
        binding.micButton.animate().scaleX(0.84f).scaleY(0.84f).setDuration(1000L).withEndAction {
            animationScaleDown()
        }
    }

    private fun animationScaleDown() {
        binding.micButton.animate().scaleX(1f).scaleY(1f).setDuration(1000L).withEndAction {
            if (binding.micButton.isVisible) animationScaleUp()
        }
    }

    private fun setPlayerRate(newRate: Float) {
        rate = newRate
        val player = mediaPlayer ?: return
        try {
            if (player.isPlaying) {
                Thread {
                    try {
                        val params = player.playbackParams
                        params.speed = newRate
                        progressUpdateHandler.post {
                            try {
                                player.playbackParams = params
                            } catch (_: Exception) {
                            }
                        }
                    } catch (_: Exception) {
                    }
                }.start()
            }
        } catch (_: Exception) {
        }
    }

    private fun stopBlurAnimation() {
        blurAnimator?.cancel()
        binding.subtitleView.text = binding.subtitleView.text.toString()
    }

    private fun setHiddenWords(indices: List<WordIndex>) {
        stopBlurAnimation()
        val animator = ValueAnimator.ofFloat(0f, 15f).apply {
            interpolator = AccelerateInterpolator()
            repeatCount = ValueAnimator.INFINITE
            repeatMode = ValueAnimator.REVERSE
            duration = 1000L
            addUpdateListener { valueAnimator ->
                val blurRadius = valueAnimator.animatedValue as Float
                if (blurRadius <= 0f) {
                    binding.subtitleView.text = binding.subtitleView.text.toString()
                    return@addUpdateListener
                }
                val blur = BlurMaskFilter(blurRadius, BlurMaskFilter.Blur.NORMAL)
                val spannable = SpannableString(lastText)
                for (index in indices) {
                    if (index.end > lastText.length) return@addUpdateListener
                    spannable.setSpan(MaskFilterSpan(blur), index.start, index.end, SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE)
                    spannable.setSpan(
                        ForegroundColorSpan(ContextCompat.getColor(this@PracticeActivity, R.color.m_subtitles_black_blur)),
                        index.start,
                        index.end,
                        SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE,
                    )
                }
                binding.subtitleView.setText(spannable, TextView.BufferType.SPANNABLE)
            }
        }
        blurAnimator = animator
        animator.start()
    }

    private fun showCloseDialog() {
        val dialogBinding = MenuCloseDialogBinding.inflate(LayoutInflater.from(binding.videoView.context))
        val screenSize = getFullScreenSize()
        val insets = getSystemInsets()
        dialogBinding.root.minimumWidth = screenSize.width
        dialogBinding.root.minimumHeight = screenSize.height
        dialogBinding.root.setPadding(0, insets.top, 0, insets.bottom)
        dialogBinding.dismissCloseMenuButton.setOnClickListener { interactor?.requestToggleCloseMenu() }
        dialogBinding.buttonDismiss.setOnClickListener { interactor?.requestToggleCloseMenu() }
        dialogBinding.leavingEpisode.setOnClickListener { interactor?.requestLeavingEpisode() }
        dialogBinding.leavingEpisode.background = BackgroundFactory.primaryButton(this)

        val dialog = AlertDialog.Builder(this, R.style.FullscreenDialogBlack)
            .setView(dialogBinding.root)
            .create()
        closeAlertDialog = dialog
        dialog.window?.let { window ->
            WindowCompat.enableEdgeToEdge(window)
            val controller = WindowCompat.getInsetsController(window, window.decorView)
            controller.isAppearanceLightStatusBars = false
            controller.isAppearanceLightNavigationBars = false
            window.isNavigationBarContrastEnforced = false
        }
        try {
            dialog.show()
        } catch (_: WindowManager.BadTokenException) {
        }
    }

    private fun showSettingDialog(translations: Boolean, phrases: Boolean, showTranslations: Boolean) {
        val dialogBinding = MenuEpisodeSettingBinding.inflate(LayoutInflater.from(binding.videoView.context))
        val screenSize = getFullScreenSize()
        val insets = getSystemInsets()
        dialogBinding.root.minimumWidth = screenSize.width
        dialogBinding.root.setPadding(0, 0, 0, insets.bottom)
        dialogBinding.switchParentPhrases.isChecked = phrases
        dialogBinding.switchTranslations.isChecked = translations
        dialogBinding.switchParentPhrases.setOnCheckedChangeListener { _, checked ->
            interactor?.switchPhrases(checked)
        }
        dialogBinding.switchTranslations.setOnCheckedChangeListener { _, checked ->
            interactor?.switchTranslations(checked)
        }
        if (!showTranslations) {
            dialogBinding.translationContainer.isVisible = false
            dialogBinding.dividerTop.isVisible = false
        }
        dialogBinding.issueContainer.setOnClickListener { interactor?.reportIssue() }

        val dialog = AlertDialog.Builder(this, R.style.SettingAlertDialog)
            .setView(dialogBinding.root)
            .create()
        settingAlertDialog = dialog
        dialog.window?.let { window ->
            WindowCompat.enableEdgeToEdge(window)
            val controller = WindowCompat.getInsetsController(window, window.decorView)
            controller.isAppearanceLightStatusBars = false
            controller.isAppearanceLightNavigationBars = false
            window.isNavigationBarContrastEnforced = false
        }
        dialog.setOnDismissListener { interactor?.notifySettingMenuDismissed() }
        try {
            dialog.show()
            dialog.window?.setGravity(android.view.Gravity.BOTTOM)
            dialog.window?.setLayout(ConstraintLayout.LayoutParams.MATCH_PARENT, ConstraintLayout.LayoutParams.WRAP_CONTENT)
        } catch (_: WindowManager.BadTokenException) {
        }
    }

    private fun showPermissionsAlertDialog() {
        AlertDialog.Builder(this, R.style.Dialog)
            .setMessage(getString(R.string.screen_onboarding_permissions_alert_message))
            .setTitle(R.string.screen_onboarding_permissions_alert_title_android)
            .setCancelable(false)
            .setPositiveButton(R.string.screen_setting_title) { _, _ ->
                startActivity(
                    Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                        data = Uri.fromParts("package", packageName, null)
                    },
                )
                interactor?.requestLeavingEpisode()
            }
            .setNegativeButton(R.string.common_cancel) { _, _ -> interactor?.requestLeavingEpisode() }
            .create()
            .show()
    }

    override fun onError(mp: MediaPlayer?, what: Int, extra: Int): Boolean = false
    override fun onInfo(mp: MediaPlayer?, what: Int, extra: Int): Boolean = false

    override fun onCompletion(mp: MediaPlayer?) {
        pause()
        interactor?.destroyServices()
        interactor?.setVideoCompleted()
    }

    override fun onPrepared(mp: MediaPlayer?) {
        val player = mp ?: return

        binding.videoView.post {
            val videoWidth = player.videoWidth
            val videoHeight = player.videoHeight
            val viewWidth = binding.videoView.width
            val viewHeight = binding.videoView.height
            if (videoWidth <= 0 || videoHeight <= 0 || viewWidth <= 0 || viewHeight <= 0) return@post
            val videoRatio = videoWidth.toFloat() / videoHeight
            val viewRatio = viewWidth.toFloat() / viewHeight
            val scale = videoRatio / viewRatio
            if (!scale.isFinite()) return@post
            if (scale >= 1f) binding.videoView.scaleX = scale else binding.videoView.scaleY = 1f / scale
        }
        mediaPlayer = player
        player.setOnSeekCompleteListener { interactor?.notifySeekingCompleted() }
        if (!binding.counter.isVisible && !favoritesOpen) {
            if (favoritesJustClosed) {
                favoritesJustClosed = false
                interactor?.favoritesClosed()
            } else {
                play()
            }
        }
        readyToPlay = true
    }

    override fun displayVideo(url: String) {
        try {
            binding.videoView.setVideoURI(url.toUri())
        } catch (_: Exception) {
        }
    }

    override fun displayFirstEpisodeLocalVideo() {
        try {
            binding.videoView.setVideoURI("android.resource://$packageName/${R.raw.remember_yesterday_16mb}".toUri())
        } catch (_: Exception) {
        }
    }

    override fun displayCurrentProgress(progress: Int) {
        binding.linearProgressBar.progress = progress
    }

    override fun displayMode(mode: PracticeMode) {
        uiService.setMode(mode)
        binding.modeChooser.setMode(mode.modeIndex)
        when (mode) {
            PracticeMode.READ_SPEAK ->
                binding.modeChooserButton.setImageResource(R.drawable.ic_read_speak)
            PracticeMode.LISTEN_SPEAK ->
                binding.modeChooserButton.setImageResource(R.drawable.ic_listen_speak)
            PracticeMode.HIDDEN_WORDS ->
                binding.modeChooserButton.setImageResource(R.drawable.ic_hidden_words)
            else -> Unit
        }
    }

    override fun displayModeLabel(mode: PracticeMode) {
        uiService.setMode(mode)
    }

    override fun displaySubtitles(subtitles: SubtitlesService.Subtitles) {
        stopBlurAnimation()
        lastText = subtitles.original
        binding.subtitleView.text = subtitles.original
        binding.subtitleTranslation.text = subtitles.translation
        val titleState = when {
            subtitles.original.isNotEmpty() && subtitles.isInteractive -> TitleState.USER
            subtitles.original.isNotEmpty() -> TitleState.PARENT
            else -> TitleState.HIDDEN
        }
        val translationState = if (subtitles.translation.isNotEmpty()) TitleState.USER else TitleState.HIDDEN
        uiService.setSubtitlesState(titleState, translationState)
    }

    override fun congratulate() {
        binding.fire.isVisible = true
        binding.fire.performHapticFeedback()
        if (congratulateSound == null) congratulateSound = MediaPlayer.create(this, R.raw.fire_sound)
        congratulateSound?.start()
        congratulateSound?.setOnCompletionListener { binding.fire.isVisible = false }
    }

    override fun backToEpisodeInfo() {
        router?.finishEpisode()
    }

    override fun displayRewardActivity(
        episodeId: Int,
        episodeTitle: String,
        quality: Int,
        tryAgainAvailable: Boolean,
        nextEpisodeAvailable: Boolean,
        correctWords: Int,
        totalWords: Int,
        episodeImage: String,
        streakDays: Int,
        streakGoal: Int,
        streakProgress: Int,
    ) {
        router?.goToReward(
            rewardResultLauncher,
            episodeId,
            episodeTitle,
            quality,
            tryAgainAvailable,
            nextEpisodeAvailable,
            correctWords,
            totalWords,
            episodeImage,
            streakDays,
            streakGoal,
            streakProgress,
        )
    }

    override fun displayCounter(title: String, subtitle: String) {
        binding.counter.start(
            title,
            subtitle,
            "android.resource://$packageName/${R.raw.start_counter}",
            object : PracticeCounterComponent.Callback {
                override fun onSkipClicked() {
                    binding.counter.isVisible = false
                    if (readyToPlay) play()
                }

                override fun onCloseClicked() {
                    interactor?.requestLeavingEpisode()
                }

                override fun onCompleted() {
                    binding.counter.isVisible = false
                    if (readyToPlay) play()
                }
            },
        )
    }

    override fun repeatEpisode() = recreate()

    override fun displayTooFastWizard(visible: Boolean) {
        binding.tooFastWizard.isVisible = visible
    }

    override fun displayIssueReportModal(episodeId: Int) {
        router?.openIssueReportModal(episodeId)
    }

    override fun displayPressToSpeakWizard(visible: Boolean) {
        if (visible) {
            val x = max(
                binding.subtitleTranslation.x + binding.subtitleTranslation.width + UIHelper.dip2px(this, 12f),
                binding.subtitleContainer.x + binding.subtitleContainer.width + UIHelper.dip2px(this, 24f),
            )
            binding.pressToSpeakWizardText.x = x
            binding.pressToSpeakWizardAnimation.x = x
            binding.pressToSpeakWizard.visible()
            binding.pressToSpeakWizardAnimation.setAnimation("PressButtonArrow.json")
            binding.micButton.elevation = 10f
            binding.subtitleTranslation.elevation = 10f
            binding.subtitleContainer.elevation = 10f
            binding.playAudioButton.elevation = 10f
            binding.pressToSpeakWizard.postDelayed({
                binding.pressToSpeakWizardAnimation.playAnimation()
            }, 200L)
        } else if (binding.pressToSpeakWizard.isVisible) {
            binding.pressToSpeakWizard.gone()
            binding.pressToSpeakWizard.postDelayed({
                binding.micButton.elevation = 0f
                binding.subtitleTranslation.elevation = 0f
                binding.subtitleContainer.elevation = 0f
                binding.playAudioButton.elevation = 0f
            }, 200L)
        }
    }

    override fun displaySubtitlesSettingsWizard() {
        binding.subtitlesSettingsWizardAnimation.setAnimation("SettingsArrow.json")
        binding.subtitlesSettingsWizardAnimation.playAnimation()
    }

    override fun displayAlignedText(length: Int) {
        if (length > lastText.length) return
        val spannable = SpannableString(lastText)
        spannable.setSpan(
            ForegroundColorSpan(ContextCompat.getColor(this, R.color.text_label01)),
            0,
            length,
            SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE,
        )
        binding.subtitleView.setText(spannable, TextView.BufferType.SPANNABLE)
    }

    override fun displayFavoritesScreen(
        phraseId: Int,
        phraseText: String,
        phraseTranslation: String,
        source: FavoritesWordsAddedSource,
        episodeId: Int,
        courseName: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int,
    ) {
        router?.openFavoritesScreen(
            favoritesResultLauncher,
            phraseId,
            phraseText,
            phraseTranslation,
            source,
            episodeId,
            courseName,
            wordsCollectionKind,
            wordsUserPackId,
        )
    }

    override fun displayFavoritesButton(visible: Boolean) {
        binding.favoritesButton.isVisible = visible
    }

    override fun displayActivityResult(quality: Int) {
        setResult(RESULT_OK, Intent().putExtra(EPISODE_QUALITY_EXTRA, quality))
    }

    override fun displayPracticeModeTooltip() {
        ModalTextTooltip(
            this,
            this,
            binding.modeChooserButton,
            BalloonAlign.TOP,
            200,
            ModalTextTooltip.HighlightShape.OVAL,
            ModalTextTooltip.AnchorActionType.CLICK,
            R.string.video_hint_training_setting,
        ).setOnDismissListener { anchorTouched ->
            if (!anchorTouched) interactor?.requestPlay()
        }.show()
    }

    override fun displayWordsCollectionSelector() {
        favoritesOpen = true
        router?.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }

    override fun displayCurrentState(state: PracticeState, mode: PracticeMode) {
        if (audioService != null) destroyAudio()
        try {
            when {
                state == PracticeState.RECOGNITION && binding.videoView.isEnabled ->
                    mediaPlayer?.setVolume(0.01f, 0.01f)
                binding.videoView.isEnabled -> mediaPlayer?.setVolume(1f, 1f)
            }
        } catch (_: IllegalStateException) {
        } catch (_: NullPointerException) {
        }
        val paused = state == PracticeState.PAUSED || state == PracticeState.WAITING_FOR_RECOGNITION
        if (binding.videoView.isPlaying && paused) pause()
        if (!binding.videoView.isPlaying && !paused) play()
        uiService.setState(state)
    }

    override fun displaySegmentProgress(progress: Float) {
        binding.arcProgress.progress = progress
    }

    override fun seekVideoTo(position: Int) {
        try {
            mediaPlayer?.seekTo(position.toLong(), MediaPlayer.SEEK_CLOSEST)
                ?: binding.videoView.seekTo(position)
        } catch (_: Exception) {
        }
    }

    override fun displayRecognitionPhrase(correct: List<WordIndex>, all: List<WordIndex>) {
        stopBlurAnimation()
        val spannable = SpannableString(lastText)
        val blur = BlurMaskFilter(15f, BlurMaskFilter.Blur.NORMAL)
        for (index in all) {
            if (index.end <= lastText.length && !correct.contains(index)) {
                spannable.setSpan(MaskFilterSpan(blur), index.start, index.end, SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE)
                spannable.setSpan(
                    ForegroundColorSpan(ContextCompat.getColor(this, R.color.m_black_80)),
                    index.start,
                    index.end,
                    SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE,
                )
            }
        }
        for (index in correct) {
            if (index.end > lastText.length) return
            spannable.setSpan(
                ForegroundColorSpan(ContextCompat.getColor(this, R.color.m_green)),
                index.start,
                index.end,
                SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE,
            )
        }
        binding.subtitleView.setText(spannable, TextView.BufferType.SPANNABLE)
    }

    override fun displaySpeakAnimation(enabled: Boolean) {
        speakAnimate = enabled
    }

    override fun displayRateState(slow: Boolean) {
        if (slow) {
            binding.speedButton.setImageResource(R.drawable.ic_75x)
            setPlayerRate(0.75f)
        } else {
            binding.speedButton.setImageResource(R.drawable.ic_1x)
            setPlayerRate(1f)
        }
    }

    override fun playAudio(trackId: Int) {
        val service = audioService ?: return
        service.play(trackId)
        binding.audioWaveButton.isVisible = true
        binding.audioWavePlayAnimation.isVisible = false
    }

    override fun displayAudioWave(trackId: Int) {
        audioService?.drawWave(binding.audioWaveIndicator, trackId)
    }

    override fun pauseAudio() {
        val service = audioService ?: return
        service.pause()
        binding.audioWaveButton.isVisible = false
        binding.audioWavePlayAnimation.isVisible = true
    }

    override fun displayAudioProgress(progress: Int) {
        var clamped = progress
        if (clamped > 100) clamped = 100
        if (clamped < 0) clamped = 0
        binding.audioWaveIndicator.progress = clamped.toFloat()
    }

    override fun displayHiddenWords(indices: List<WordIndex>) = setHiddenWords(indices)

    override fun displayCloseMenu(visible: Boolean) {
        if (visible) {
            if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) showCloseDialog()
        } else {
            closeAlertDialog?.let {
                binding.counter.isVisible = false
                it.dismiss()
                closeAlertDialog = null
            }
        }
    }

    override fun displaySettingMenu(visible: Boolean, translations: Boolean, phrases: Boolean, showTranslations: Boolean) {
        if (visible) {
            if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                showSettingDialog(translations, phrases, showTranslations)
            }
        } else {
            settingAlertDialog?.dismiss()
            settingAlertDialog = null
        }
    }

    override fun leaveEpisode() {
        displayCloseMenu(false)
        pause()
        router?.finishEpisode()
    }

    override fun displayModesSetting(visible: Boolean) {
        if (visible) {
            binding.modeChooserButton.visible()
            binding.modeLabel.visible()
        } else {
            binding.modeChooserButton.gone()
            binding.modeLabel.gone()
        }
    }

    override fun destroy() {
        pause()
        destroyAudio()
        destroyed = true
    }

    override fun prepareAudioTracks(tracks: Map<Int, String>) {
        audioService = AudioService(
            tracks,
            binding.playAudioButton,
            object : AudioServiceInput.Callback {
                override fun onProgress(trackId: Int, progress: Int) {
                    interactor?.setProgressAudio(trackId, progress)
                }

                override fun onCompleted() {
                    interactor?.requestPauseAudio()
                    binding.audioWaveIndicator.progress = 0f
                }
            },
        )
    }

    override fun displayShuffleMode(enabled: Boolean) {
        binding.modeChooser.setShuffle(enabled)
        if (enabled) binding.modeChooserButton.setImageResource(R.drawable.ic_shuffle_dialog)
    }

    override fun onPause() {
        super.onPause()
        stopBlurAnimation()
        interactor?.setActivityPaused()
    }

    override fun onResume() {
        super.onResume()
        interactor?.setActivityResume()
        destroyed = false
    }

    override fun onStop() {
        super.onStop()
        interactor?.setActivityStop()
    }

    override fun onDestroy() {
        super.onDestroy()
        textToSpeech?.stop()
        textToSpeech?.shutdown()
        textToSpeech = null
        closeAlertDialog?.dismiss()
        closeAlertDialog = null
        settingAlertDialog?.dismiss()
        settingAlertDialog = null
    }

    @Deprecated("Deprecated in Java")
    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode != 1) return
        for (i in permissions.indices) {
            if (grantResults[i] == 0) {
                interactor?.trackMicrophonePermissionsResult(PermissionsResult.GRANTED)
            } else {
                interactor?.trackMicrophonePermissionsResult(PermissionsResult.DENIED)
                showPermissionsAlertDialog()
            }
        }
    }

    companion object {
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA"
        const val EPISODE_QUALITY_EXTRA = "EPISODE_QUALITY_EXTRA"
        const val IMPROVE_EPISODES_PRONUNCIATION_EXTRA = "IMPROVE_EPISODES_PRONUNCIATION_EXTRA"
        const val NON_PAUSE_MODE_EXTRA = "NON_PAUSE_MODE_EXTRA"
        const val UNIT_ID_EXTRA = "UNIT_ID_EXTRA"
        const val USE_READ_AND_SPEAK_MODE_EXTRA = "USE_READ_AND_SPEAK_MODE_EXTRA"
    }
}
