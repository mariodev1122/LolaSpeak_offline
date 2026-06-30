package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity

import android.animation.ValueAnimator
import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import android.view.animation.LinearInterpolator
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityGuidedSpeakingRewardBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.GuidedSpeakingRewardConfigurator
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor.GuidedSpeakingRewardInteractorInput
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.router.GuidedSpeakingRewardRouterInput
import kotlin.math.roundToInt
import kotlin.math.roundToLong

class GuidedSpeakingRewardActivity : LocalizedActivity(), GuidedSpeakingRewardActivityInput {

    private lateinit var interactor: GuidedSpeakingRewardInteractorInput
    private lateinit var router: GuidedSpeakingRewardRouterInput
    private lateinit var binding: ActivityGuidedSpeakingRewardBinding

    private var fillingProgressAudioPlayer: MediaPlayer? = null
    private var fillingProgressCompletedAudioPlayer: MediaPlayer? = null
    private var progressAnimation: ValueAnimator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGuidedSpeakingRewardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        GuidedSpeakingRewardConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: GuidedSpeakingRewardInteractorInput, router: GuidedSpeakingRewardRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener { interactor.requestToClose() }
        binding.continueButton.background = BackgroundFactory.INSTANCE.primaryButton(this, 24f, 1f)
        binding.continueButton.setOnClickListener { interactor.requestToClose() }
        binding.tryAgain.setOnClickListener { interactor.requestToRepeat() }
        fillingProgressAudioPlayer = MediaPlayer.create(this, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success)
    }

    override fun close() {
        router.close()
    }

    override fun displayTryAgain() {
        router.closeAndTryAgain()
    }

    override fun displayInitialData(phrasesCount: Int) {
        binding.meaningScore.text = formatFraction(0, phrasesCount)
        binding.grammarScore.text = formatFraction(0, phrasesCount)
        binding.totalScore.text = if (resources.isRtl) "%0" else "0%"
    }

    override fun displayScore(score: Int, phrasesCount: Int, correctMeaning: Int, correctGrammar: Int) {
        val duration = (score * 2100f / 100f).roundToLong()
        val phrasesCountFloat = phrasesCount.toFloat()
        binding.meaningProgress.setProgress(
            correctMeaning / phrasesCountFloat * 100f,
            duration,
        ) { progress ->
            binding.meaningScore.text = formatFraction(
                (progress * phrasesCount / 100f).roundToInt(),
                phrasesCount,
            )
        }
        binding.grammarProgress.setProgress(
            correctGrammar / phrasesCountFloat * 100f,
            duration,
        ) { progress ->
            binding.grammarScore.text = formatFraction(
                (progress * phrasesCount / 100f).roundToInt(),
                phrasesCount,
            )
        }
        progressAnimation = ValueAnimator.ofFloat(0f, score.toFloat()).apply {
            interpolator = LinearInterpolator()
            this.duration = duration
            addUpdateListener { animator ->
                val animatedScore = animator.animatedValue as Float
                binding.totalProgress.setProgress(animatedScore)
                val rounded = animatedScore.roundToInt()
                binding.totalScore.text = if (resources.isRtl) "%$rounded" else "$rounded%"
            }
            addListener(object : android.animation.Animator.AnimatorListener {
                override fun onAnimationStart(animation: android.animation.Animator) = Unit
                override fun onAnimationCancel(animation: android.animation.Animator) = Unit
                override fun onAnimationRepeat(animation: android.animation.Animator) = Unit
                override fun onAnimationEnd(animation: android.animation.Animator) {
                    interactor.notifyProgressAnimationEnd()
                }
            })
            start()
        }
        fillingProgressAudioPlayer?.start()
    }

    private fun formatFraction(numerator: Int, denominator: Int): String =
        if (resources.isRtl) "$denominator/$numerator" else "$numerator/$denominator"

    override fun stopProgressAudio() {
        progressAnimation?.cancel()
        progressAnimation = null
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
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success)?.also { it.start() }
    }

    override fun onDestroy() {
        super.onDestroy()
        stopProgressAudio()
    }

    companion object {
        const val CORRECT_GRAMMAR_EXTRA = "CORRECT_GRAMMAR_EXTRA"
        const val CORRECT_MEANING_EXTRA = "CORRECT_MEANING_EXTRA"
        const val PHRASES_COUNT_EXTRA = "PHRASES_COUNT_EXTRA"
        const val SCORE_EXTRA = "SCORE_EXTRA"
        const val TRY_AGAIN_EXTRA = "TRY_AGAIN_EXTRA"
    }
}
