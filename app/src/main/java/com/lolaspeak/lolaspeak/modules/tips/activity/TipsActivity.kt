package com.lolaspeak.lolaspeak.modules.tips.activity

import android.Manifest
import android.animation.Animator
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.text.Spannable
import android.view.Gravity
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.WindowCompat
import androidx.core.view.isVisible
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.VideoSize
import androidx.media3.exoplayer.ExoPlayer
import com.airbnb.lottie.LottieDrawable
import com.bumptech.glide.Glide
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.databinding.ActivityTipsBinding
import com.lolaspeak.lolaspeak.databinding.MenuEpisodeSettingBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.extensions.layoutDirectionSign
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.tips.TipsConfigurator
import com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
import com.lolaspeak.lolaspeak.modules.tips.model.TipsPlaybackSpeed
import com.lolaspeak.lolaspeak.modules.tips.router.TipsRouterInput
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo
import com.lolaspeak.lolaspeak.utils.ExoPlayerFactory
import com.permissionx.guolindev.PermissionX
import com.permissionx.guolindev.callback.ExplainReasonCallback
import com.permissionx.guolindev.callback.ForwardToSettingsCallback
import com.permissionx.guolindev.callback.RequestCallback
import com.skydoves.balloon.BalloonAlign
import java.util.Date
import java.util.Locale
import java.util.UUID

class TipsActivity : LocalizedActivity(), TipsActivityInput, FeedbackFragment.DismissListener {

    private lateinit var interactor: TipsInteractorInput
    private lateinit var router: TipsRouterInput
    private lateinit var binding: ActivityTipsBinding

    private var settingAlertDialog: AlertDialog? = null
    private var player: ExoPlayer? = null
    private val progressUpdateHandler = Handler(Looper.getMainLooper())
    private var congratulateSound: MediaPlayer? = null
    private var nextVideButtonAnimator: ObjectAnimator? = null
    private var speakAnimate = false
    private var subtitleText = ""
    private var seekByTouchingScreenSides = false
    private var textToSpeech: TextToSpeech? = null
    private var favoritesOpen = false
    private var favoritesJustClosed = false
    private var lastTouchMillis = 0L

    private val wordsCollectionSelectorLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val data = result.data
            if (result.resultCode == RESULT_OK && data != null) {
                val packId = data.getIntExtra(WordsCollectionListActivity.WORDS_USER_PACK_ID_EXTRA, 0)
                val kind = data.getSerializableExtra(WordsCollectionListActivity.WORDS_COLLECTION_KIND_EXTRA)
                val collectionKind = kind as? WordsCollectionKind
                if (collectionKind != null) {
                    interactor.requestAddToFavorites(collectionKind, packId)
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
        binding = ActivityTipsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        TipsConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: TipsInteractorInput, router: TipsRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        textToSpeech = TextToSpeech(this) { status ->
            if (status != TextToSpeech.ERROR) {
                textToSpeech?.language = Locale.US
            }
        }

        binding.apply {
            favoritesButton.setOnClickListener { interactor.requestWordsCollectionSelector() }
            subtitle.setWordClickListener { word, _ -> interactor.onWordClicked(word) }
            speedButton.setOnClickListener { interactor.requestUpdateSpeed() }
            closeButton.setOnClickListener { interactor.closeButtonClicked() }
            settingButton.setOnClickListener { interactor.requestSettingsMenu() }
            mic.setOnClickListener { interactor.requestRecognition() }
            rewindBack.setOnClickListener { interactor.requestRewindBackward() }
            rewindForward.setOnClickListener { interactor.requestRewindForward() }

            Glide.with(this@TipsActivity).asGif().load(R.drawable.fire_animation).into(fire)

            videoSurfaceView.setOnTouchListener { view, event ->
                if (loader.isVisible) return@setOnTouchListener true
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        lastTouchMillis = Date().time
                        interactor.requestPause()
                    }
                    MotionEvent.ACTION_UP -> {
                        interactor.requestPlay()
                        if (seekByTouchingScreenSides &&
                            Date().time - lastTouchMillis < TOUCH_DELAY
                        ) {
                            val widthDelta = (view.width / 2f) - event.x
                            if (widthDelta * resources.layoutDirectionSign > 0f) {
                                interactor.requestPrevVideo()
                            } else {
                                interactor.requestNextVideo()
                            }
                        }
                    }
                }
                true
            }

            player = ExoPlayerFactory.INSTANCE.create(this@TipsActivity).also { exoPlayer ->
                exoPlayer.setVideoSurfaceView(videoSurfaceView)
                exoPlayer.addListener(object : Player.Listener {
                    override fun onIsPlayingChanged(isPlaying: Boolean) {
                        if (isPlaying) {
                            getCurrentPlayerPosition()
                        } else {
                            progressUpdateHandler.removeCallbacksAndMessages(null)
                        }
                    }

                    override fun onPlaybackStateChanged(playbackState: Int) {
                        when (playbackState) {
                            Player.STATE_READY -> {
                                videoSurfaceView.alpha = 1f
                                loader.visibility = View.GONE
                                loader.background = null
                                interactor.requestPlay()
                            }
                            Player.STATE_ENDED -> interactor.requestNextVideo()
                        }
                    }

                    override fun onVideoSizeChanged(videoSize: VideoSize) {
                        super.onVideoSizeChanged(videoSize)
                        val viewRatio = videoSurfaceView.width.toFloat() / videoSurfaceView.height
                        val width = (videoSize.width * videoSize.pixelWidthHeightRatio) /
                            videoSize.height / viewRatio
                        try {
                            if (width >= 1f) {
                                videoSurfaceView.scaleX = width
                            } else {
                                videoSurfaceView.scaleY = 1f / width
                            }
                        } catch (_: Exception) {
                        }
                    }
                })
            }

            micAnimation.setAnimation("DancingDots.json")
            micAnimation.repeatMode = LottieDrawable.RESTART
            micAnimation.repeatCount = LottieDrawable.INFINITE
            micAnimation.addAnimatorListener(object : Animator.AnimatorListener {
                override fun onAnimationStart(animation: Animator) = Unit
                override fun onAnimationEnd(animation: Animator) = Unit
                override fun onAnimationCancel(animation: Animator) = Unit
                override fun onAnimationRepeat(animation: Animator) {
                    micAnimation.setAnimation(
                        if (speakAnimate) "Amplitude.json" else "DancingDots.json",
                    )
                    micAnimation.playAnimation()
                }
            })
            micAnimation.playAnimation()

            nextVideoContainer.playAgainButton.setOnClickListener { interactor.playAgain() }
            nextVideoContainer.nextVideoPlayButton.setOnClickListener {
                interactor.requestNextRecommendedVideo()
            }
        }
    }

    private fun getCurrentPlayerPosition() {
        val exoPlayer = player ?: return
        if (!exoPlayer.isPlaying || exoPlayer.duration <= 0) return
        interactor.setProgress(
            exoPlayer.currentPosition.toInt(),
            exoPlayer.duration.toInt(),
        )
        progressUpdateHandler.postDelayed(
            { getCurrentPlayerPosition() },
            POLL_INTERVAL_MS,
        )
    }

    override fun displayTipsCount(count: Int) {
        binding.progressBar.isVisible = true
        binding.progressBar.configure(count)
    }

    override fun displayProgress(idx: Int, progress: Int) {
        binding.progressBar.setProgress(idx, progress)
        binding.progressBottom.setProgress(progress)
    }

    override fun displayTitle(title: String) {
        binding.titleLabel.text = title
    }

    override fun setSeekByTouchingScreenSides(enabled: Boolean) {
        seekByTouchingScreenSides = enabled
    }

    override fun play() {
        val exoPlayer = player ?: return
        if (!exoPlayer.isPlaying) {
            exoPlayer.play()
        }
    }

    override fun pause() {
        val exoPlayer = player ?: return
        if (exoPlayer.isPlaying) {
            exoPlayer.pause()
        }
    }

    override fun closeModule() {
        router.closeModule()
    }

    override fun displayMicButtonState(visibility: Int) {
        binding.mic.visibility = visibility
    }

    override fun displayRecognitionProgressState(visibility: Int) {
        binding.recognitionProgressContainer.visibility = visibility
        binding.micAnimationContainer.visibility = visibility
    }

    override fun displaySubtitleText(text: String) {
        subtitleText = text
        binding.subtitle.text = text
    }

    override fun displaySubtitleState(visibility: Int) {
        binding.subtitleContainer.visibility = visibility
    }

    override fun displayTranslationText(text: String) {
        binding.subtitleTranslation.text = text
    }

    override fun displayTranslationState(visibility: Int) {
        binding.subtitleTranslation.visibility = visibility
    }

    override fun displaySubtitleStyles(color: Int, background: Int, favoritesButtonRes: Int) {
        binding.subtitleContainer.setBackgroundResource(background)
        binding.subtitle.setTextColor(color)
        binding.favoritesButton.setImageResource(favoritesButtonRes)
    }

    override fun displayFavoritesButtonState(enabled: Boolean) {
        binding.favoritesButton.isEnabled = enabled
        if (!enabled) {
            binding.favoritesButton.setImageResource(R.drawable.ic_favorites_add_practice_gray_24)
        }
    }

    override fun displayRecognitionProgress(progress: Float) {
        binding.arcProgress.progress = progress
    }

    override fun displayRecognitionAnimation(isHear: Boolean) {
        speakAnimate = isHear
    }

    override fun displayRecognitionPhrases(spannable: Spannable) {
        binding.subtitle.setText(spannable, TextView.BufferType.SPANNABLE)
    }

    override fun seekVideoTo(millis: Int) {
        player?.seekTo(millis.toLong())
    }

    override fun displayRateState(playbackSpeed: TipsPlaybackSpeed) {
        binding.speedButton.setText(playbackSpeed.textRes)
        binding.speedButton.setCompoundDrawablesRelativeWithIntrinsicBounds(
            0,
            0,
            playbackSpeed.iconRes,
            0,
        )
        player?.setPlaybackSpeed(playbackSpeed.value)
    }

    override fun displaySettingsMenu(
        subtitles: Boolean,
        translations: Boolean,
        translationIsNeeded: Boolean,
    ) {
        val dialogBinding = MenuEpisodeSettingBinding.inflate(LayoutInflater.from(this))
        dialogBinding.root.minimumWidth = getFullScreenSize().width
        dialogBinding.root.setPadding(
            dialogBinding.root.paddingLeft,
            dialogBinding.root.paddingTop,
            dialogBinding.root.paddingRight,
            getSystemInsets().bottom,
        )
        dialogBinding.switchParentPhrases.isChecked = subtitles
        dialogBinding.switchTranslations.isChecked = translations
        dialogBinding.switchParentPhrases.setOnCheckedChangeListener { _, checked ->
            interactor.requestChangeSubtitlesState(checked)
        }
        dialogBinding.switchTranslations.setOnCheckedChangeListener { _, checked ->
            interactor.requestChangeTranslationsState(checked)
        }
        if (!translationIsNeeded) {
            dialogBinding.translationContainer.isVisible = false
            dialogBinding.dividerTop.isVisible = false
        }
        dialogBinding.issueContainer.setOnClickListener { interactor.reportIssue() }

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
        try {
            dialog.show()
            dialog.window?.attributes = dialog.window?.attributes?.apply {
                gravity = Gravity.BOTTOM
            }
            dialog.window?.setLayout(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
            )
            dialog.setOnCancelListener {
                interactor.requestPlay()
                interactor.requestStartNextVideoTimer()
            }
        } catch (_: WindowManager.BadTokenException) {
        }
    }

    override fun congratulate() {
        binding.fire.isVisible = true
        binding.fire.performHapticFeedback()
        if (congratulateSound == null) {
            congratulateSound = MediaPlayer.create(this, R.raw.fire_sound)
        }
        congratulateSound?.start()
        congratulateSound?.setOnCompletionListener {
            binding.fire.isVisible = false
        }
    }

    override fun textToSpeech(word: String) {
        textToSpeech?.speak(word, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
    }

    override fun setTextToSpeechEnabled(value: Boolean) {
        binding.subtitle.isEnabled = value
    }

    override fun displayIssueReportModal(tipId: Int, contentType: IssueReportSource) {
        settingAlertDialog?.dismiss()
        settingAlertDialog = null
        router.openIssueReportModal(tipId, contentType)
    }

    override fun displayPermissionsRequest() {
        checkPermission(Manifest.permission.RECORD_AUDIO) { granted ->
            if (granted) {
                interactor.onPermissionsGranted()
            } else {
                interactor.closeModule()
            }
        }
    }

    override fun displaySettingsButton(visible: Boolean) {
        binding.settingButton.isVisible = visible
    }

    override fun displayFavoritesButton(visible: Boolean) {
        binding.favoritesButton.isVisible = visible
    }

    override fun setFinishedTipsCountResult(count: Int) {
        setResult(RESULT_OK, Intent().putExtra(FINISHED_TIPS_COUNT_EXTRA, count))
    }

    override fun showNextVideoModal() {
        binding.videoSurfaceView.alpha = 0f
        binding.nextVideoContainer.root.isVisible = true
    }

    override fun hideNextVideoModal() {
        binding.nextVideoContainer.root.isVisible = false
    }

    override fun bindNextVideoModalData(nextVideo: TipsNextVideo) {
        DownloadImageTask.preload(this, nextVideo.coverImage)
        DownloadImageTask(binding.nextVideoContainer.nextVideoCoverImage)
            .execute(nextVideo.coverImage, false, null)
        binding.nextVideoContainer.nextVideoPackTitle.text = nextVideo.packTitle
        binding.nextVideoContainer.nextVideoName.text = nextVideo.name
    }

    override fun startNextVideoTimer() {
        stopNextVideoTimer()
        nextVideButtonAnimator = ObjectAnimator.ofInt(
            binding.nextVideoContainer.nextVideButtonProgress,
            "progress",
            0,
            1000,
        ).apply {
            duration = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS
            addListener(object : Animator.AnimatorListener {
                override fun onAnimationStart(animation: Animator) = Unit
                override fun onAnimationEnd(animation: Animator) {
                    interactor.requestNextRecommendedVideo()
                }
                override fun onAnimationCancel(animation: Animator) = Unit
                override fun onAnimationRepeat(animation: Animator) = Unit
            })
            start()
        }
    }

    override fun stopNextVideoTimer() {
        nextVideButtonAnimator?.removeAllListeners()
        nextVideButtonAnimator?.cancel()
        nextVideButtonAnimator = null
        binding.nextVideoContainer.nextVideButtonProgress.progress = 0
    }

    override fun displayFavoritesScreen(
        phraseId: Int,
        phraseText: String,
        phraseTranslation: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        tipId: Int,
        episodeId: Int,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int,
    ) {
        router.openFavoritesScreen(
            favoritesResultLauncher,
            phraseId,
            phraseText,
            phraseTranslation,
            wordsAddedSource,
            tipId,
            episodeId,
            wordsCollectionKind,
            wordsUserPackId,
        )
    }

    override fun displaySlowDownTooltip() {
        ModalTextTooltip(
            this,
            this,
            binding.speedButton,
            BalloonAlign.TOP,
            ViewGroup.LayoutParams.WRAP_CONTENT,
            ModalTextTooltip.HighlightShape.ROUND_RECT,
            ModalTextTooltip.AnchorActionType.CLICK,
            R.string.video_hint_slow_down,
        ).setOnDismissListener {
            interactor.requestPlay()
        }.show()
    }

    override fun displayWordsCollectionSelector() {
        favoritesOpen = true
        router.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }

    private fun checkPermission(permission: String, result: (Boolean) -> Unit) {
        try {
            PermissionX.init(this)
                .permissions(permission)
                .onExplainRequestReason(ExplainReasonCallback { scope, deniedList ->
                    scope.showRequestReasonDialog(
                        deniedList,
                        getString(R.string.screen_chats_enable_permissions),
                        getString(R.string.common_ok),
                        getString(R.string.common_cancel),
                    )
                })
                .onForwardToSettings(ForwardToSettingsCallback { scope, deniedList ->
                    scope.showForwardToSettingsDialog(
                        deniedList,
                        getString(R.string.screen_chats_enable_permissions_in_settings),
                        getString(R.string.common_settings),
                        getString(R.string.common_cancel),
                    )
                })
                .request(RequestCallback { granted, _, _ ->
                    result(granted)
                })
        } catch (_: Exception) {
            result(false)
        }
    }

    override fun displayLoaderState(showLoader: Boolean) {
        binding.loader.isVisible = showLoader
    }

    override fun displayVideo(src: String) {
        val mediaItem = MediaItem.fromUri(Uri.parse(src))
        player?.apply {
            playWhenReady = false
            setMediaItem(mediaItem)
            prepare()
        }
    }

    override fun onPause() {
        super.onPause()
        interactor.requestStopNextVideoTimer()
        interactor.requestPause()
    }

    override fun onResume() {
        super.onResume()
        if (favoritesOpen) return
        interactor.requestStartNextVideoTimer()
        if (favoritesJustClosed) {
            favoritesJustClosed = false
            interactor.favoritesClosed()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        textToSpeech?.stop()
        textToSpeech?.shutdown()
        textToSpeech = null
        interactor.requestPause()
        player?.stop()
        player?.release()
        player = null
    }

    override fun onFeedbackDialogDismissed() {
        interactor.requestPlay()
        interactor.requestStartNextVideoTimer()
    }

    companion object {
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA"
        const val FINISHED_TIPS_COUNT_EXTRA = "FINISHED_TIPS_COUNT_EXTRA"
        const val SHOW_FAVORITES_EXTRA = "SHOW_FAVORITES_EXTRA"
        const val SHOW_SETTINGS_EXTRA = "SHOW_SETTINGS_EXTRA"
        const val TAG = "TipsActivity"
        const val TIPS_DATA_EXTRA = "TIPS_DATA_EXTRA"
        const val TIPS_SOURCE_EXTRA = "TIPS_SOURCE_EXTRA"
        const val TIP_ID_EXTRA = "TIP_ID_EXTRA"
        const val UNIT_ID_EXTRA = "UNIT_ID_EXTRA"

        private const val POLL_INTERVAL_MS = 40L
        private const val TOUCH_DELAY = 500L
    }
}
