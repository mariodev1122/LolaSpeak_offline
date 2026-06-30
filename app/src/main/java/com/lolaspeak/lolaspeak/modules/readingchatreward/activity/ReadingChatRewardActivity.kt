package com.lolaspeak.lolaspeak.modules.readingchatreward.activity

import android.animation.ObjectAnimator
import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.doOnLayout
import androidx.core.view.isVisible
import com.facebook.login.widget.ToolTipPopup
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RewardProgress
import com.lolaspeak.lolaspeak.databinding.ActivityChatRewardBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.readingchatreward.ReadingChatRewardConfigurator
import com.lolaspeak.lolaspeak.modules.readingchatreward.components.GuidedSpeakingBalloon
import com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractorInput
import com.lolaspeak.lolaspeak.modules.readingchatreward.router.ReadingChatRewardRouterInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import com.skydoves.balloon.Balloon
import com.skydoves.balloon.showAlignTop

class ReadingChatRewardActivity : LocalizedActivity(), ReadingChatRewardActivityInput {

    private lateinit var interactor: ReadingChatRewardInteractorInput
    private lateinit var router: ReadingChatRewardRouterInput
    private lateinit var binding: ActivityChatRewardBinding

    private var fillingProgressAudioPlayer: MediaPlayer? = null
    private var fillingProgressCompletedAudioPlayer: MediaPlayer? = null

    private val guidedSpeakingBalloon: Balloon by lazy {
        GuidedSpeakingBalloon.INSTANCE.create(this, this)
    }

    private val mainHandler by lazy { Handler(Looper.getMainLooper()) }

    private val feedbackResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                interactor.requestGratitudeBanner()
            }
            interactor.requestContinueButton()
        }

    private val progressAnimationListener = RewardProgress.OnRewardProgressListener { x, y ->
        interactor.notifyProgressAnimationEnd(x, y)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatRewardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ReadingChatRewardConfigurator.configure(this)
        configureView()
        interactor.requestInitialData()
    }

    fun configure(interactor: ReadingChatRewardInteractorInput, router: ReadingChatRewardRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener { interactor.requestToCloseActivity() }
        binding.tryAgain.setOnClickListener { interactor.requestToRepeat() }
        binding.continueButton.background = BackgroundFactory.INSTANCE.primaryButton(this, 0f, 0f)
        binding.continueButton.setOnClickListener { interactor.requestToCloseActivity() }
        binding.skipTextView.setOnClickListener { interactor.requestToCloseActivity() }
        binding.guidedChatButton.background = BackgroundFactory.INSTANCE.primaryButton(this, 0f, 0f)
        binding.guidedChatButton.setOnClickListener { interactor.requestToRepeatWithGuidedSpeaking() }
        fillingProgressAudioPlayer = MediaPlayer.create(this, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success)
        supportFragmentManager.setFragmentResultListener(
            FiveStarRateModal.FIVE_STAR_RATE_MODAL_RESULT_KEY,
            this,
        ) { _, bundle ->
            val rate = bundle.getInt(FiveStarRateModal.RATE_RESULT_PARAM, 1)
            interactor.processFiveStarRateResult(rate)
        }
    }

    override fun displayQuality(quality: Int) {
        binding.progressBar.apply {
            setListener(progressAnimationListener)
            duration = 2100
            setProgress(quality)
        }
        fillingProgressAudioPlayer?.start()
    }

    override fun displayTitle(title: String) {
        binding.titleLabel.apply {
            text = title
            isVisible = true
            ObjectAnimator.ofFloat(this, View.SCALE_X, 0.5f, 1f).setDuration(1000L).start()
            ObjectAnimator.ofFloat(this, View.SCALE_Y, 0.5f, 1f).setDuration(1000L).start()
            ObjectAnimator.ofFloat(this, View.ALPHA, 0f, 1f).setDuration(1000L).start()
            ObjectAnimator.ofFloat(this, View.TRANSLATION_Y, 100f, 0f).setDuration(1000L).start()
        }
    }

    override fun closeActivity() {
        mainHandler.removeCallbacksAndMessages(null)
        if (guidedSpeakingBalloon.isShowing) {
            guidedSpeakingBalloon.dismiss()
        }
        router.close()
    }

    override fun displayTryAgain() {
        mainHandler.removeCallbacksAndMessages(null)
        if (guidedSpeakingBalloon.isShowing) {
            guidedSpeakingBalloon.dismiss()
        }
        router.closeAndTryAgain()
    }

    override fun stopProgressAudio() {
        binding.progressBar.setListener(null)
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

    override fun displayFiveStarRateModal() {
        FiveStarRateModal.newInstance(
            false,
            FiveStarRateModal.JourneyItemTypeSettingsMode.HIDDEN,
            null,
        ).show(supportFragmentManager, FiveStarRateModal.TAG)
    }

    override fun displayFeedbackScreen(
        rate: Int,
        itemId: Int,
        containerId: Integer,
        feedbackKind: FeedbackKind,
        reasons: Array<UserComplaintReason>,
    ) {
        router.openFeedbackScreen(
            feedbackResultLauncher,
            rate,
            itemId,
            containerId,
            feedbackKind,
            reasons,
        )
    }

    override fun displayGratitudeBanner() {
        InnerNotificationBanner.Builder(this)
            .type(InnerNotificationBanner.NotificationType.SUCCESS)
            .duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME)
            .title(getString(R.string.screen_winback_gratitude_title))
            .message(getString(R.string.screen_winback_gratitude_subtitle))
            .show()
    }

    override fun displayRepeatWithGuidedSpeaking() {
        mainHandler.removeCallbacksAndMessages(null)
        if (guidedSpeakingBalloon.isShowing) {
            guidedSpeakingBalloon.dismiss()
        }
        router.closeRepeatWithGuidedSpeaking()
    }

    override fun displayGuidedSpeakingButtons() {
        binding.guidedChatButton.isVisible = true
        binding.skipTextView.isVisible = true
        val showBalloon = {
            mainHandler.postDelayed({
                guidedSpeakingBalloon.showAlignTop(binding.guidedChatButton)
            }, 750L)
        }
        if (binding.guidedChatButton.isLaidOut && !binding.guidedChatButton.isLayoutRequested) {
            showBalloon()
        } else {
            binding.guidedChatButton.doOnLayout { showBalloon() }
        }
    }

    override fun displayContinueButton() {
        binding.continueButton.isVisible = true
    }

    override fun onDestroy() {
        super.onDestroy()
        stopProgressAudio()
    }

    companion object {
        const val CHALLENGE_ID_EXTRA = "CHALLENGE_ID_EXTRA"
        const val CHAT_ID_EXTRA = "CHAT_ID_EXTRA"
        const val QUALITY_EXTRA = "QUALITY_EXTRA"
        const val SHOW_GUIDED_SPEAKING_BUTTONS_EXTRA = "CHALLENGE_ID_EXTRA"
        const val TAG = "RewardActivity"
        const val TRY_AGAIN_EXTRA = "TRY_AGAIN_EXTRA"
        const val TRY_GUIDED_EXTRA = "TRY_GUIDED_EXTRA"
    }
}
