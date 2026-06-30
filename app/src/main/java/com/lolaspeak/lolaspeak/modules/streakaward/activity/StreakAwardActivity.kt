package com.lolaspeak.lolaspeak.modules.streakaward.activity

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.LinearInterpolator
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityStreakAwardBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper
import com.lolaspeak.lolaspeak.modules.streakaward.StreakAwardConfigurator
import com.lolaspeak.lolaspeak.modules.streakaward.interactor.StreakAwardInteractorInput
import com.lolaspeak.lolaspeak.modules.streakaward.model.StreaksReachedGoalType
import com.lolaspeak.lolaspeak.modules.streakaward.router.StreakAwardRouterInput

class StreakAwardActivity : LocalizedActivity(), StreakAwardActivityInput {

    private lateinit var interactor: StreakAwardInteractorInput
    private lateinit var router: StreakAwardRouterInput
    private lateinit var binding: ActivityStreakAwardBinding

    private var starImageAnimator: ObjectAnimator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStreakAwardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        StreakAwardConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: StreakAwardInteractorInput, router: StreakAwardRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener { interactor.close() }
        binding.continueButton.background = BackgroundFactory.INSTANCE.primaryButton(this, 24f, 1f)
        binding.continueButton.setOnClickListener { interactor.requestContinue() }
    }

    override fun close() {
        router.close()
    }

    override fun displayStreakDay(goal: Int) {
        binding.streakDayText.text = goal.toString()
    }

    override fun displayStarImage(visible: Boolean) {
        if (visible) {
            binding.starImage.visibility = View.VISIBLE
            starImageAnimator = ObjectAnimator.ofFloat(binding.starImage, View.ROTATION, 0f, 360f).apply {
                duration = 30_000L
                repeatCount = ObjectAnimator.INFINITE
                interpolator = LinearInterpolator()
                start()
            }
        } else {
            binding.starImage.visibility = View.GONE
        }
    }

    override fun displayGiftText(type: StreaksReachedGoalType, count: Int) {
        binding.giftTextView.text = when (type) {
            StreaksReachedGoalType.VIDEOS ->
                getString(R.string.achievements_streak_exclusive_content_unlocked)
            StreaksReachedGoalType.ICONS ->
                getString(R.string.achievements_streak_new_icon_unlocked)
            StreaksReachedGoalType.FREEZES ->
                resources.getQuantityString(R.plurals.achievements_plural_streak_freezes, count, count)
        }
    }

    override fun displayGiftImage(type: StreaksReachedGoalType, count: Int, iconId: Int) {
        when (type) {
            StreaksReachedGoalType.VIDEOS -> {
                binding.giftImageView.setImageResource(R.drawable.ic_gift_video)
                binding.giftImageView.layoutParams = binding.giftImageView.layoutParams.apply {
                    width = UIHelper.dip2px(this@StreakAwardActivity, 250f)
                    height = UIHelper.dip2px(this@StreakAwardActivity, 100f)
                }
            }
            StreaksReachedGoalType.ICONS -> {
                val iconRes = if (AppIconSelectorHelper.INSTANCE.hasIcon(iconId)) {
                    AppIconSelectorHelper.INSTANCE.getIconData(iconId).iconResource
                } else {
                    R.drawable.icon_lola_unknown
                }
                binding.giftImageView.setImageResource(iconRes)
                binding.giftImageView.layoutParams = binding.giftImageView.layoutParams.apply {
                    width = UIHelper.dip2px(this@StreakAwardActivity, 100f)
                    height = UIHelper.dip2px(this@StreakAwardActivity, 100f)
                }
            }
            StreaksReachedGoalType.FREEZES -> {
                val freezeRes = when (count) {
                    1 -> R.drawable.ic_freeze_one
                    2 -> R.drawable.ic_freeze_two
                    else -> R.drawable.ic_freeze_three
                }
                binding.giftImageView.setImageResource(freezeRes)
            }
        }
    }

    override fun displayContinueButton(type: StreaksReachedGoalType) {
        binding.continueButton.setText(
            when (type) {
                StreaksReachedGoalType.VIDEOS -> R.string.achievements_streak_see_exclusive_content
                StreaksReachedGoalType.ICONS -> R.string.achievements_streak_choose_icon
                StreaksReachedGoalType.FREEZES -> R.string.common_continue
            },
        )
    }

    override fun displayContinueBroadcast(type: StreaksReachedGoalType) {
        LocalBroadcastManager.getInstance(this).sendBroadcast(
            Intent(STREAK_AWARD_CONTINUE_ACTION).putExtra(STREAK_AWARD_TYPE, type),
        )
    }

    override fun displayUpdateModal() {
        router.openUpdateModal()
    }

    override fun onDestroy() {
        super.onDestroy()
        starImageAnimator?.cancel()
    }

    companion object {
        const val REACHED_GOAL_EXTRA = "REACHED_GOAL_EXTRA"
        const val STREAK_AWARD_CONTINUE_ACTION = "STREAK_AWARD_CONTINUE_ACTION"
        const val STREAK_AWARD_TYPE = "STREAK_AWARD_TYPE"
    }
}
