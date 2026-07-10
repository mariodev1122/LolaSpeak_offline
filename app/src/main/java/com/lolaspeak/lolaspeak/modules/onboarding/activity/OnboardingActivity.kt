package com.lolaspeak.lolaspeak.modules.onboarding.activity

import android.Manifest
import android.animation.Animator
import android.content.pm.PackageManager
import android.graphics.Color
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityOnboardingBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.visible
import com.lolaspeak.lolaspeak.extensions.gone
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.onboarding.OnboardingConfigurator
import com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
import com.lolaspeak.lolaspeak.modules.onboarding.router.OnboardingRouterInput
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult
import java.io.File
import java.io.FileOutputStream

class OnboardingActivity :
    LocalizedActivity(),
    OnboardingActivityInput,
    MediaPlayer.OnPreparedListener,
    MediaPlayer.OnErrorListener,
    MediaPlayer.OnCompletionListener,
    MediaPlayer.OnInfoListener {

    private lateinit var interactor: OnboardingInteractorInput
    private lateinit var router: OnboardingRouterInput
    private lateinit var binding: ActivityOnboardingBinding

    private var congratulateSound: MediaPlayer? = null
    private var mediaPlayer: MediaPlayer? = null
    private var progressUpdateRunnable: Runnable? = null
    private var progressUpdateHandler = Handler(Looper.getMainLooper())
    private val progressUpdateInterval = 40
    private var lastText = ""
    private var speakAnimate = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        OnboardingConfigurator.configure(this)
        configureView()
        progressUpdateRunnable = Runnable {
            val currentPosition = binding.videoView.currentPosition
            val duration = binding.videoView.duration
            interactor.setVideoProgress(currentPosition, duration)
            progressUpdateRunnable?.let {
                progressUpdateHandler.postDelayed(it, progressUpdateInterval.toLong())
            }
        }
        interactor.initialize()
    }

    fun configure(interactor: OnboardingInteractorInput, router: OnboardingRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout(),
            )
            (binding.closeButton.layoutParams as ViewGroup.MarginLayoutParams).topMargin =
                systemBars.top + UIHelper.dip2px(this, 24f)
            (binding.rewindForward.layoutParams as ViewGroup.MarginLayoutParams).bottomMargin =
                systemBars.bottom + UIHelper.dip2px(this, 8f)
            (binding.pressToSpeakWizardAnimation.layoutParams as ViewGroup.MarginLayoutParams).bottomMargin =
                systemBars.bottom + UIHelper.dip2px(this, 110f)
            insets
        }
        progressUpdateHandler = Handler(Looper.getMainLooper())
        binding.rewindForward.setOnClickListener { interactor.requestRewindForward() }
        binding.pressToSpeakWizardText.text =
            getString(R.string.wizard_practice_press_and_speak, "Let\u2019s go!")
        binding.videoView.setOnErrorListener(this)
        binding.videoView.setOnPreparedListener(this)
        binding.videoView.setOnCompletionListener(this)
        binding.videoView.setOnInfoListener(this)
        binding.mic.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestRecognition()
        }
        binding.videoView.setOnClickListener {
            if (binding.videoView.isPlaying) {
                interactor.requestPause()
            } else {
                interactor.requestPlay()
            }
        }
        binding.closeButton.setOnClickListener { interactor.requestClose() }
        binding.micAnimation.setAnimation("DancingDots.json")
        binding.micAnimation.repeatMode = 1
        binding.micAnimation.repeatCount = -1
        binding.micAnimation.addAnimatorListener(object : Animator.AnimatorListener {
            override fun onAnimationStart(animation: Animator) = Unit
            override fun onAnimationEnd(animation: Animator) = Unit
            override fun onAnimationCancel(animation: Animator) = Unit
            override fun onAnimationRepeat(animation: Animator) {
                binding.micAnimation.setAnimation(if (speakAnimate) "Amplitude.json" else "DancingDots.json")
                binding.micAnimation.playAnimation()
            }
        })
        binding.micAnimation.playAnimation()
        Glide.with(this).asGif().load(R.drawable.fire_animation).into(binding.fire)
        setupBackPressedHandler()
    }

    private fun setupBackPressedHandler() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() = Unit
        })
    }

    private fun play() {
        if (binding.videoView.isPlaying) return
        binding.videoView.start()
        progressUpdateRunnable?.let { progressUpdateHandler.post(it) }
    }

    private fun pause() {
        if (binding.videoView.isPlaying) {
            binding.videoView.pause()
            progressUpdateRunnable?.let { progressUpdateHandler.removeCallbacks(it) }
        }
    }

    override fun onCompletion(mp: MediaPlayer?) {
        binding.videoView.pause()
        progressUpdateRunnable?.let { progressUpdateHandler.removeCallbacks(it) }
        interactor.setVideoCompleted()
        binding.loader.visibility = View.VISIBLE
    }

    override fun onError(mp: MediaPlayer?, what: Int, extra: Int) = false

    override fun onInfo(mp: MediaPlayer?, what: Int, extra: Int) = false

    override fun onPrepared(mp: MediaPlayer) {
        val scale = (mp.videoWidth.toFloat() / mp.videoHeight) /
            (binding.videoView.width.toFloat() / binding.videoView.height)
        if (scale >= 1f) {
            binding.videoView.scaleX = scale
        } else {
            binding.videoView.scaleY = 1f / scale
        }
        mediaPlayer = mp
        interactor.requestPlay()
        binding.loader.visibility = View.GONE
        mp.setOnSeekCompleteListener { interactor.notifySeekingCompleted() }
        binding.rewindForward.visibility = View.VISIBLE
    }

    override fun displayVideo(rawId: Int) {
        val uri = Uri.parse("android.resource://$packageName/$rawId")
        binding.videoView.setVideoURI(uri)
    }

    override fun displayVideo(uri: Uri) {
        binding.videoView.setVideoURI(uri)
    }

    override fun displayCurrentProgress(percents: Int) {
        binding.progressHorizontal.progress = percents
    }

    override fun congratulate() {
        binding.fire.visibility = View.VISIBLE
        binding.fire.performHapticFeedback()
        if (congratulateSound == null) {
            congratulateSound = MediaPlayer.create(this, R.raw.fire_sound)
        }
        congratulateSound?.start()
        congratulateSound?.setOnCompletionListener {
            binding.fire.visibility = View.GONE
        }
    }

    override fun hideRewindForwardButton() {
        binding.rewindForward.visibility = View.INVISIBLE
    }

    override fun displayFirstLaunchScreen() {
        router.openFirstLaunchScreen()
    }

    override fun displayPermissionsRequest() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
            != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.RECORD_AUDIO), 1)
        } else {
            interactor.requestPlay()
        }
    }

    override fun displayPressToSpeakTooltip(visible: Boolean) {
        if (visible) {
            binding.pressToSpeakWizard.visible(animate = false)
            binding.pressToSpeakWizardAnimation.setAnimation("PressButtonArrow.json")
            binding.recognitionProgressContainer.elevation = 10f
            binding.subtitle.elevation = 10f
            binding.pressToSpeakWizard.postDelayed({
                binding.pressToSpeakWizardAnimation.playAnimation()
            }, 200L)
        } else {
            binding.pressToSpeakWizard.gone(animate = false)
            binding.pressToSpeakWizard.postDelayed({
                binding.recognitionProgressContainer.elevation = 0f
                binding.subtitle.elevation = 0f
            }, 200L)
        }
    }

    fun getVideoFilePath(name: Int): String {
        return try {
            val path = "${externalCacheDir!!.absolutePath}/review-onboard.mp4"
            resources.openRawResource(name).use { input ->
                FileOutputStream(path).use { output ->
                    val buffer = ByteArray(1024)
                    var read = input.read(buffer)
                    while (read > 0) {
                        output.write(buffer, 0, read)
                        read = input.read(buffer)
                    }
                }
            }
            path
        } catch (_: Exception) {
            ""
        }
    }

    override fun displaySubtitles(subtitles: SubtitlesService.Subtitles) {
        lastText = subtitles.original
        binding.subtitle.text = subtitles.original
        if (subtitles.original.isEmpty()) {
            binding.subtitle.visibility = View.GONE
            return
        }
        if (subtitles.isInteractive) {
            binding.subtitle.setBackgroundResource(R.drawable.subtitles_background_white)
            binding.subtitle.setTextColor(Color.parseColor("#121212"))
        } else {
            binding.subtitle.setBackgroundResource(R.drawable.subtitles_background_black)
            binding.subtitle.setTextColor(Color.WHITE)
        }
        binding.subtitle.visibility = View.VISIBLE
    }

    override fun displayCurrentState(state: PracticeState) {
        when (state) {
            PracticeState.PLAYING -> {
                binding.arcProgress.visibility = View.GONE
                binding.micAnimationContainer.visibility = View.GONE
                binding.mic.visibility = View.GONE
                play()
            }
            PracticeState.WAITING_FOR_RECOGNITION -> {
                binding.arcProgress.visibility = View.GONE
                binding.micAnimationContainer.visibility = View.GONE
                binding.mic.visibility = View.VISIBLE
                pause()
            }
            PracticeState.RECOGNITION -> {
                binding.arcProgress.visibility = View.VISIBLE
                binding.micAnimationContainer.visibility = View.VISIBLE
                binding.mic.visibility = View.GONE
                play()
            }
            PracticeState.PAUSED -> {
                binding.arcProgress.visibility = View.GONE
                binding.micAnimationContainer.visibility = View.GONE
                binding.mic.visibility = View.GONE
                pause()
            }
        }
    }

    override fun displaySegmentProgress(percent: Float) {
        binding.arcProgress.progress = percent
    }

    override fun seekVideoTo(milliseconds: Int) {
        try {
            mediaPlayer?.seekTo(milliseconds.toLong(), MediaPlayer.SEEK_CLOSEST)
                ?: binding.videoView.seekTo(milliseconds)
        } catch (_: Exception) {
        }
    }

    override fun displayRecognitionPhrase(indices: List<WordIndex>) {
        val spannable = SpannableString(lastText)
        for (index in indices) {
            if (index.end > lastText.length) return
            spannable.setSpan(
                ForegroundColorSpan(ContextCompat.getColor(this, R.color.m_green)),
                index.start,
                index.end,
                SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE,
            )
        }
        binding.subtitle.setText(spannable, TextView.BufferType.SPANNABLE)
    }

    override fun displaySpeakAnimation(active: Boolean) {
        speakAnimate = active
    }

    override fun mute() {
        mediaPlayer?.setVolume(0f, 0f)
    }

    override fun unMute() {
        mediaPlayer?.setVolume(1f, 1f)
    }

    override fun stop() {
        binding.closeButton.isEnabled = false
        binding.videoView.pause()
        progressUpdateRunnable?.let { progressUpdateHandler.removeCallbacks(it) }
    }

    override fun toggleWatchingReviewLabel(visible: Boolean) {
        binding.watchingReviewLabel.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray,
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode != 1) return
        for (result in grantResults) {
            if (result != PackageManager.PERMISSION_GRANTED) {
                interactor.trackMicrophonePermissionsResult(PermissionsResult.DENIED)
                interactor.requestClose()
                return
            }
        }
        interactor.trackMicrophonePermissionsResult(PermissionsResult.GRANTED)
        interactor.requestPlay()
    }
}
