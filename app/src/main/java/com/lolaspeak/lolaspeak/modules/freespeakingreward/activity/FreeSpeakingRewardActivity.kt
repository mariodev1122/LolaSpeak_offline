package com.lolaspeak.lolaspeak.modules.freespeakingreward.activity

import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityFreeSpeakingRewardBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.freespeakingreward.FreeSpeakingRewardConfigurator
import com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractorInput
import com.lolaspeak.lolaspeak.modules.freespeakingreward.router.FreeSpeakingRewardRouterInput
import kotlin.math.roundToLong

class FreeSpeakingRewardActivity : LocalizedActivity(), FreeSpeakingRewardActivityInput {

    private lateinit var interactor: FreeSpeakingRewardInteractorInput
    private lateinit var router: FreeSpeakingRewardRouterInput
    private lateinit var binding: ActivityFreeSpeakingRewardBinding

    private var fillingProgressAudioPlayer: MediaPlayer? = null
    private var fillingProgressCompletedAudioPlayer: MediaPlayer? = null
    private val mainHandler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFreeSpeakingRewardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        FreeSpeakingRewardConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: FreeSpeakingRewardInteractorInput, router: FreeSpeakingRewardRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener { interactor.requestToClose() }
        binding.continueButton.background = BackgroundFactory.INSTANCE.primaryButton(this, 24f, 1f)
        binding.continueButton.setOnClickListener { interactor.requestToClose() }
        binding.startOverButton.background = BackgroundFactory.INSTANCE.secondaryButton(this, 24f, 1f)
        binding.startOverButton.setOnClickListener { interactor.requestToRepeat() }
        fillingProgressAudioPlayer = MediaPlayer.create(this, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success)
    }

    override fun close() {
        router.close()
    }

    override fun displayTryAgain() {
        router.closeAndTryAgain()
    }

    override fun displayScores(score: Int, nativeness: Int, level: String) {
        binding.grammarTextView.text = if (resources.isRtl) "%0" else "0%"
        binding.nativenessTextView.text = if (resources.isRtl) "%0" else "0%"
        binding.levelTextView.text = level
        if (score <= 0 && nativeness <= 0) return

        mainHandler.postDelayed({
            fillingProgressAudioPlayer?.start()
            val duration = (maxOf(score, nativeness) * 2100f / 100f).roundToLong()
            binding.grammarProgress.setProgress(score.toFloat(), duration) { progress ->
                binding.grammarTextView.text = formatPercent(progress)
            }
            binding.nativenessProgress.setProgress(nativeness.toFloat(), duration) { progress ->
                binding.nativenessTextView.text = formatPercent(progress)
            }
            mainHandler.postDelayed({ interactor.notifyProgressAnimationEnd() }, duration)
        }, 500L)
    }

    private fun formatPercent(value: Int): String =
        if (resources.isRtl) "%$value" else "$value%"

    override fun stopProgressAudio() {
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

    override fun displayTasks(totalTasks: Int, completedTasks: Int) {
        binding.goalsCompletedTextView.text =
            getString(R.string.screen_chats_free_speaking_goals_completed, completedTasks, totalTasks)
        binding.tasksProgressComponent.setData(totalTasks, completedTasks)
    }

    override fun displayWordsSpoken(wordsCount: Int) {
        binding.wordsSpoken.setData(wordsCount.toString())
    }

    override fun displayPaywall() {
        router.openPaywall()
    }

    override fun displayWinbackOffer() {
        router.openWinbackOffer()
    }

    override fun onDestroy() {
        super.onDestroy()
        mainHandler.removeCallbacksAndMessages(null)
        stopProgressAudio()
    }

    companion object {
        const val AVAILABLE_EXTRA = "AVAILABLE_EXTRA"
        const val COMPLETED_TASKS_EXTRA = "COMPLETED_TASKS_EXTRA"
        const val LEVEL_EXTRA = "LEVEL_EXTRA"
        const val NATIVENESS_EXTRA = "NATIVENESS_EXTRA"
        const val SCORE_EXTRA = "SCORE_EXTRA"
        const val TOTAL_TASKS_EXTRA = "TOTAL_TASKS_EXTRA"
        const val TRY_AGAIN_EXTRA = "TRY_AGAIN_EXTRA"
        const val WORDS_SPOKEN_EXTRA = "WORDS_SPOKEN_EXTRA"
    }
}
