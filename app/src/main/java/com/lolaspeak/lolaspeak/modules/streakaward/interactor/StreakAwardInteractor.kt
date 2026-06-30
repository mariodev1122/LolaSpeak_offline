package com.lolaspeak.lolaspeak.modules.streakaward.interactor

import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper
import com.lolaspeak.lolaspeak.modules.streakaward.model.StreaksReachedGoalType
import com.lolaspeak.lolaspeak.modules.streakaward.presenter.StreakAwardPresenterInput
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput

class StreakAwardInteractor(
    private val presenter: StreakAwardPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val streaksReachedGoal: StreaksReachedGoal?,
) : StreakAwardInteractorInput {

    private var streaksReachedGoalType: StreaksReachedGoalType = StreaksReachedGoalType.FREEZES

    override fun initialize() {
        val goal = streaksReachedGoal ?: run {
            close()
            return
        }
        streaksReachedGoalType = parseStreaksReachedGoalType(goal.type)
        presenter.presentStreakDay(goal.goal)
        presenter.presentStarImage(goal.type != StreaksReachedGoalType.VIDEOS.toString())
        presenter.presentGiftText(streaksReachedGoalType, goal.count)
        presenter.presentGiftImage(
            streaksReachedGoalType,
            goal.count,
            goal.id?.toInt() ?: -1,
        )
        presenter.presentContinueButton(streaksReachedGoalType)
    }

    override fun requestContinue() {
        if (streaksReachedGoalType == StreaksReachedGoalType.ICONS) {
            val iconId = streaksReachedGoal?.id?.toInt() ?: -1
            if (!AppIconSelectorHelper.INSTANCE.hasIcon(iconId)) {
                presenter.presentUpdateModal()
                return
            }
        }
        presenter.presentContinueBroadcast(streaksReachedGoalType)
        close()
    }

    override fun close() {
        presenter.close()
    }

    private fun parseStreaksReachedGoalType(type: String): StreaksReachedGoalType {
        return StreaksReachedGoalType.entries.find { it.name == type } ?: StreaksReachedGoalType.FREEZES
    }
}
