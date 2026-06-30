package com.lolaspeak.lolaspeak.modules.reward.activity

import android.animation.ObjectAnimator
import android.content.res.Resources
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Spannable
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.media3.exoplayer.ExoPlayer
import com.google.android.gms.common.ConnectionResult
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RewardProgress
import com.lolaspeak.lolaspeak.databinding.ActivityRewardBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.reward.RewardConfigurator
import com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio
import com.lolaspeak.lolaspeak.modules.reward.router.RewardRouterInput
import java.io.IOException

class RewardActivity : LocalizedActivity(), RewardActivityInput {

    private lateinit var interactor: RewardInteractorInput
    private lateinit var router: RewardRouterInput
    private lateinit var binding: ActivityRewardBinding

    private var exampleMediaPlayer: MediaPlayer? = null
    private var oscarProgressAudioPlayer: MediaPlayer? = null
    private var fillingProgressAudioPlayer: MediaPlayer? = null
    private var fillingProgressCompletedAudioPlayer: MediaPlayer? = null

    private val windowWidth: Int
        get() = Resources.getSystem().displayMetrics.widthPixels

    private val pronunciationResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { activityResult ->
            if (activityResult.resultCode == RESULT_OK && activityResult.data != null) {
                val score = activityResult.data!!.getIntExtra(PRONUNCIATION_SCORE_EXTRA, 0)
                interactor.requestNewPronunciationScore(score)
            }
            interactor.requestUpdatedPronunciationScoreScreen()
        }

    private val progressAnimationListener = RewardProgress.OnRewardProgressListener { x, y ->
        interactor.notifyProgressAnimationEnd(x, y)
    }

    private val pronunciationProgressAnimationListener = RewardProgress.OnRewardProgressListener { x, y ->
        interactor.notifyPronunciationProgressAnimationEnd(x, y)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRewardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        configureView()
        RewardConfigurator.configure(this)
    }

    fun configure(interactor: RewardInteractorInput, router: RewardRouterInput) {
        this.interactor = interactor
        this.router = router
        interactor.requestInitialData()
    }

    private fun configureView() {
        oscarProgressAudioPlayer = MediaPlayer.create(this, R.raw.drums)
        fillingProgressAudioPlayer = MediaPlayer.create(this, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success)

        binding.apply {
            closeButton.setOnClickListener { interactor.requestToCloseActivity() }
            tryAgain.setOnClickListener { interactor.requestToRepeat() }

            correctWordsScreen.apply {
                negativeVideoView.setVideoURI(
                    Uri.parse("android.resource://$packageName/${R.raw.smoke_black}")
                )
                videoView.setVideoURI(
                    Uri.parse("android.resource://$packageName/${R.raw.explosion_with_audio}")
                )
                oscarProgress.post { calculateVideoBackgroundPosition() }
                correctWordsContinueArrow.setOnClickListener { interactor.requestSmoothnessIntonationScreen() }
            }

            smoothnessIntonationScreen.apply {
                smoothnessIntonationContinueButton.setOnClickListener { interactor.requestPronunciationScoreScreen() }
                choppyButton.setOnClickListener { onAudioButtonClick(it, SmoothnessIntonationAudio.CHOPPY) }
                fluentButton.setOnClickListener { onAudioButtonClick(it, SmoothnessIntonationAudio.FLUENT) }
                monotoneButton.setOnClickListener { onAudioButtonClick(it, SmoothnessIntonationAudio.MONOTONE) }
                expressiveButton.setOnClickListener { onAudioButtonClick(it, SmoothnessIntonationAudio.EXPRESSIVE) }
            }

            pronunciationScoreScreen.apply {
                skipPronunciationTextView.setOnClickListener { interactor.requestToSkipPronunciation() }
                improvePronunciationButton.background =
                    BackgroundFactory.INSTANCE.primaryButton(this@RewardActivity, 24f, 1f)
                improvePronunciationButton.setOnClickListener { interactor.openPronunciation() }
                pronunciationScoreContinueButton.setOnClickListener { interactor.requestToCloseActivity() }
            }
        }
    }

    private fun onAudioButtonClick(button: View, audio: SmoothnessIntonationAudio) {
        if (button.isSelected) {
            interactor.requestStopExampleAudio()
        } else {
            interactor.requestPlayExampleAudio(audio)
        }
    }

    private fun animateTexts() {
        binding.correctWordsScreen.apply {
            description.visibility = View.VISIBLE
            ObjectAnimator.ofFloat(description, View.ALPHA, 0f, 1f).setDuration(1500L).start()
            ObjectAnimator.ofFloat(description, View.TRANSLATION_Y, 100f, 0f).setDuration(1500L).start()
        }
    }

    private fun setOscarProgress(percent: Int, withAnimation: Boolean) {
        binding.correctWordsScreen.apply {
            if (withAnimation) {
                oscarProgress.setProgress(percent, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED)
                reflectionProgressComponent.setProgress(percent, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED)
            } else {
                oscarProgress.setProgress(percent)
                reflectionProgressComponent.setProgress(percent)
            }
        }
    }

    private fun calculateVideoBackgroundPosition() {
        binding.correctWordsScreen.apply {
            val layoutParams = negativeVideoView.layoutParams
            val oscarLayoutParams = oscarProgress.layoutParams
            val marginStart = if (oscarLayoutParams is ViewGroup.MarginLayoutParams) {
                oscarLayoutParams.marginStart
            } else {
                0
            }
            val width = windowWidth - (oscarProgress.width / 2 - marginStart)
            layoutParams.width = width * 2
            layoutParams.height = width * 20 / 12
            negativeVideoView.layoutParams = layoutParams
        }
    }

    override fun displayQuality(quality: Int, isOscarMode: Boolean) {
        binding.correctWordsScreen.apply {
            progressBar.setListener(progressAnimationListener)
            progressBar.duration = 2100
            progressBar.setProgress(quality)
            if (isOscarMode) {
                oscarProgressAudioPlayer?.start()
            } else {
                fillingProgressAudioPlayer?.start()
            }
            if (isOscarMode && quality < 80) {
                titleLabel.setTextAppearance(R.style.heading01)
            }
        }
    }

    override fun displayPronunciationScore(score: Int) {
        fillingProgressAudioPlayer = MediaPlayer.create(this, R.raw.filling_progress).also { it.start() }
        binding.pronunciationScoreScreen.apply {
            pronunciationScore.setListener(pronunciationProgressAnimationListener)
            pronunciationScore.duration = 2100
            pronunciationScore.setProgress(score)
        }
    }

    override fun displayNewPronunciationScore(newScore: Int) {
        binding.pronunciationScoreScreen.apply {
            val abs = kotlin.math.abs(pronunciationScore.get_progress() - newScore)
            val max = Integer.max((2000 * (abs / 100)), 1000)
            if (abs > 0) {
                fillingProgressAudioPlayer = MediaPlayer.create(this@RewardActivity, R.raw.filling_progress).also {
                    it.start()
                }
                pronunciationScore.duration = max
                pronunciationScore.setProgress(newScore)
            }
        }
    }

    override fun displayModuleAsPracticeReward() {
        binding.correctWordsScreen.apply {
            root.setBackgroundResource(R.drawable.background_radial_gradient_bottom_right_black)
            val layoutParams = progressBar.layoutParams as? ConstraintLayout.LayoutParams
                ?: throw NullPointerException(
                    "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
                )
            layoutParams.topMargin = 0
            layoutParams.bottomToBottom = ConstraintLayout.LayoutParams.PARENT_ID
            videoView.layoutParams = layoutParams
            progressBar.layoutParams = layoutParams
            oscarProgress.visibility = View.GONE
            reflectionProgressComponent.visibility = View.GONE
            description.visibility = View.GONE
        }
    }

    override fun displayTitle(title: String) {
        binding.correctWordsScreen.titleLabel.apply {
            text = title
            visibility = View.VISIBLE
            ObjectAnimator.ofFloat(this, View.SCALE_X, 0.5f, 1f).setDuration(1000L).start()
            ObjectAnimator.ofFloat(this, View.SCALE_Y, 0.5f, 1f).setDuration(1000L).start()
            ObjectAnimator.ofFloat(this, View.ALPHA, 0f, 1f).setDuration(1000L).start()
            ObjectAnimator.ofFloat(this, View.TRANSLATION_Y, 100f, 0f).setDuration(1000L).start()
        }
    }

    override fun displayOscarProgress(progress: Int, withAnimation: Boolean) {
        setOscarProgress(progress, withAnimation)
    }

    override fun animateNegativeScript(spannable: Spannable) {
        binding.correctWordsScreen.apply {
            description.setText(spannable, TextView.BufferType.SPANNABLE)
            negativeVideoView.visibility = View.VISIBLE
            videoView.visibility = View.GONE
            negativeVideoView.start()
            Handler(Looper.getMainLooper()).postDelayed({
                oscarProgress.visibility = View.INVISIBLE
                reflectionProgressComponent.visibility = View.INVISIBLE
            }, 200L)
            Handler(Looper.getMainLooper()).postDelayed({
                ObjectAnimator.ofFloat(oscarProgress, View.ALPHA, 0f, 1f).setDuration(1000L).start()
                ObjectAnimator.ofFloat(reflectionProgressComponent, View.ALPHA, 0f, 1f).setDuration(1000L).start()
                oscarProgress.visibility = View.VISIBLE
                reflectionProgressComponent.visibility = View.VISIBLE
            }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS)
        }
        animateTexts()
    }

    override fun animatePositiveScript(
        spannable: Spannable,
        animationPositionX: Double,
        animationPositionY: Double,
    ) {
        binding.correctWordsScreen.apply {
            description.setText(spannable, TextView.BufferType.SPANNABLE)
            val marginLayoutParams = videoView.layoutParams as ViewGroup.MarginLayoutParams
            marginLayoutParams.setMargins(
                (progressBar.x - videoView.width / 2 + animationPositionX).toInt(),
                (progressBar.y - videoView.height / 2 + animationPositionY).toInt(),
                0,
                0,
            )
            videoView.layoutParams = marginLayoutParams
            videoView.visibility = View.VISIBLE
            videoView.start()
        }
        animateTexts()
    }

    override fun closeActivity() {
        router.close()
    }

    override fun displayTryAgain() {
        router.closeAndTryAgain()
    }

    override fun displayCongratulationVideo() {
        binding.correctWordsScreen.apply {
            progressBar.visibility = View.GONE
            videoView.visibility = View.GONE
            negativeVideoView.visibility = View.GONE
            oscarProgress.visibility = View.GONE
            reflectionProgressComponent.visibility = View.GONE
            description.visibility = View.GONE
            congratulationVideoView.visibility = View.VISIBLE
            congratulationVideoView.setOnPreparedListener { mediaPlayer ->
                val videoWidth =
                    (mediaPlayer.videoWidth.toFloat() / mediaPlayer.videoHeight) /
                        (congratulationVideoView.width.toFloat() / congratulationVideoView.height)
                if (videoWidth >= 1.0f) {
                    congratulationVideoView.scaleX = videoWidth
                } else {
                    congratulationVideoView.scaleY = 1.0f / videoWidth
                }
                mediaPlayer.start()
            }
            congratulationVideoView.setOnCompletionListener { mediaPlayer ->
                mediaPlayer.setVolume(0f, 0f)
                mediaPlayer.start()
            }
            congratulationVideoView.setVideoURI(
                Uri.parse("android.resource://$packageName/${R.raw.oscar_congratulation_v1}")
            )
        }
    }

    override fun displaySmoothnessIntonationScreen(smoothness: Int, intonation: Int) {
        binding.viewPager.currentItem = RewardScreen.SMOOTHNESS_INTONATION.position
        binding.smoothnessIntonationScreen.smoothnessProgress.setProgress(smoothness) {
            binding.smoothnessIntonationScreen.intonationProgress.setProgress(intonation, null)
        }
    }

    override fun displayPronunciationScoreScreen() {
        binding.viewPager.currentItem = RewardScreen.PRONUNCIATION_SCORE.position
    }

    override fun displayUpdatedPronunciationScoreScreen() {
        binding.pronunciationScoreScreen.apply {
            skipPronunciationTextView.visibility = View.GONE
            improvePronunciationButton.visibility = View.GONE
            pronunciationScoreContinueButton.visibility = View.VISIBLE
        }
    }

    override fun displayStopExampleAudio() {
        binding.smoothnessIntonationScreen.apply {
            choppyButton.isSelected = false
            fluentButton.isSelected = false
            monotoneButton.isSelected = false
            expressiveButton.isSelected = false
        }
        try {
            exampleMediaPlayer?.let { player ->
                if (player.isPlaying) {
                    player.stop()
                }
                player.reset()
                player.release()
            }
            exampleMediaPlayer = null
        } catch (_: Exception) {
        }
    }

    override fun displayPlayingChoppyState() {
        binding.smoothnessIntonationScreen.choppyButton.isSelected = true
        playExampleAudio(SmoothnessIntonationAudio.CHOPPY)
    }

    override fun displayPlayingFluentState() {
        binding.smoothnessIntonationScreen.fluentButton.isSelected = true
        playExampleAudio(SmoothnessIntonationAudio.FLUENT)
    }

    override fun displayPlayingMonotoneState() {
        binding.smoothnessIntonationScreen.monotoneButton.isSelected = true
        playExampleAudio(SmoothnessIntonationAudio.MONOTONE)
    }

    override fun displayPlayingExpressiveState() {
        binding.smoothnessIntonationScreen.expressiveButton.isSelected = true
        playExampleAudio(SmoothnessIntonationAudio.EXPRESSIVE)
    }

    private fun playExampleAudio(audio: SmoothnessIntonationAudio) {
        exampleMediaPlayer = MediaPlayer.create(this, audio.resId)?.also { player ->
            player.setOnCompletionListener { displayStopExampleAudio() }
            player.setOnErrorListener { _, _, _ ->
                displayStopExampleAudio()
                false
            }
            try {
                player.start()
            } catch (_: IOException) {
                displayStopExampleAudio()
            }
        }
    }

    override fun displayPronunciation(episodeId: Int) {
        router.openPronunciation(pronunciationResultLauncher, episodeId)
    }

    override fun stopProgressAudio() {
        binding.correctWordsScreen.progressBar.setListener(null)
        try {
            oscarProgressAudioPlayer?.stop()
        } catch (_: Exception) {
        }
        binding.pronunciationScoreScreen.pronunciationScore.setListener(null)
        try {
            fillingProgressAudioPlayer?.stop()
        } catch (_: Exception) {
        }
        try {
            fillingProgressCompletedAudioPlayer?.stop()
        } catch (_: Exception) {
        }
    }

    override fun playProgressCompletedAudio() {
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success).also { it.start() }
    }

    override fun onDestroy() {
        super.onDestroy()
        stopProgressAudio()
        displayStopExampleAudio()
    }

    enum class RewardScreen(val position: Int) {
        CORRECT_WORDS(0),
        SMOOTHNESS_INTONATION(1),
        PRONUNCIATION_SCORE(2),
    }

    companion object {
        const val TAG = "RewardActivity"
        const val QUALITY_EXTRA = "QUALITY_EXTRA"
        const val PRONUNCIATION_SCORE_EXTRA = "PRONUNCIATION_SCORE_EXTRA"
        const val SMOOTHNESS_EXTRA = "SMOOTHNESS_EXTRA"
        const val INTONATION_EXTRA = "INTONATION_EXTRA"
        const val FINISHED_EPISODES_COUNT_EXTRA = "FINISHED_EPISODES_COUNT_EXTRA"
        const val EPISODES_COUNT_EXTRA = "EPISODES_COUNT_EXTRA"
        const val IS_OSCAR_MODE_EXTRA = "IS_OSCAR_MODE_EXTRA"
        const val IMPROVE_EPISODES_PRONUNCIATION_EXTRA = "IMPROVE_EPISODES_PRONUNCIATION_EXTRA"
        const val EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA"
        const val EPISODE_NAME_EXTRA = "EPISODE_NAME_EXTRA"
        const val COURSE_TITLE_EXTRA = "COURSE_TITLE_EXTRA"
        const val TRY_AGAIN_EXTRA = "TRY_AGAIN_EXTRA"
    }
}
