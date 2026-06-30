package com.lolaspeak.lolaspeak.modules.episodes.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivity
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class EpisodesRouter(
    private val activity: WeakReference<EpisodesActivity>,
) : EpisodesRouterInput {

    override fun goBack() {
        activity.get()?.finish()
    }

    override fun openEpisodeInfo(episodeId: Int) {
        val intent = Intent(activity.get(), EpisodeInfoActivity::class.java)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE_LIST)
        activity.get()?.startActivity(intent)
    }

    override fun openPaywall(source: Source, episodeName: String) {
        val intent = Intent(activity.get(), PaywallActivity::class.java)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", source)
        intent.putExtra("EPISODE_NAME_EXTRA", episodeName)
        activity.get()?.startActivity(intent)
    }

    override fun openWinbackOffer(source: Source, episodeName: String) {
        val intent = Intent(activity.get(), WinbackOfferActivity::class.java)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", source)
        intent.putExtra("EPISODE_NAME_EXTRA", episodeName)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        activity.get()?.startActivity(intent)
    }

    override fun openMoreAboutCourseActivity(courseData: CourseData) {
        val intent = Intent(activity.get(), MoreAboutCourseActivity::class.java)
        intent.putExtra(MoreAboutCourseActivity.COURSE_DATA_EXTRA, courseData)
        activity.get()?.startActivity(intent)
    }

    override fun openLoscarAward(loscarAwardItem: AchievementItem) {
        val intent = Intent(activity.get(), AchievementActivity::class.java)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, loscarAwardItem)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, false)
        activity.get()?.startActivity(intent)
    }
}
