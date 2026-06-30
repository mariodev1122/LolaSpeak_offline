package com.lolaspeak.lolaspeak.modules.streakdaycompleted.interactor

import com.lolaspeak.lolaspeak.modules.streakdaycompleted.presenter.StreakDayCompletedPresenterInput
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput

class StreakDayCompletedInteractor(
    private val presenter: StreakDayCompletedPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val streakProgress: StreakProgress?,
) : StreakDayCompletedInteractorInput {

    override fun initialize() {
        val progress = streakProgress ?: return
        presenter.presentUserStreak(
            progress.currentStreaksCount,
            progress.lastWeek,
            progress.challengeStreaksDays.map { Integer.valueOf(it) },
            progress.challengeStreaksProgress,
        )
    }

    override fun requestShareStreak() {
        val progress = streakProgress ?: return
        presenter.presentShareStreak(progress.currentStreaksCount)
    }

    override fun requestContinue() {
        streakProgress?.reachedGoal?.let { presenter.presentStreakAward(it) }
        close()
    }

    override fun close() {
        presenter.close()
    }
}
