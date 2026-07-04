package com.lolaspeak.lolaspeak.modules.achievement.interactor

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput

class AchievementInteractor(
    private val presenter: AchievementPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val achievementItem: AchievementItem?,
    private val isNewAchievement: Boolean,
) : AchievementInteractorInput {

    override fun initialize() {
        val item = achievementItem ?: return
        presenter.presentTitle(isNewAchievement)
        if (item.kind == AchievementKind.LOSCAR_AWARDS) {
            presenter.presentLogo(R.drawable.loscar_gold)
            presenter.presentCourseLogo(item.image)
            presenter.presentResult(R.string.screen_episodes_modal_episode_oscar_progress_description_completed)
        } else {
            presenter.presentLogo(item.bigImage)
            presenter.presentKind(item.kind)
            presenter.presentLevel(item.level)
            presenter.presentResult(item.kind, item.totalAmount)
        }
    }

    override fun share() {
        val item = achievementItem ?: return
        presenter.shareAchievement(item.shareImage)
        if (item.kind == AchievementKind.LOSCAR_AWARDS) {
            mixpanelAnalytics.ACHIEVEMENTS_SHARE_LOSCAR(item.courseId.toString())
        } else {
            mixpanelAnalytics.ACHIEVEMENTS_SHARE_ACHIEVEMENT(item.kind)
        }
    }

    override fun close() {
        presenter.close()
    }
}
