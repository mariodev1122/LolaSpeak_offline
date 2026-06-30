package com.lolaspeak.lolaspeak.modules.episodeinfo.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivity
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity
import com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class EpisodeInfoRouter(
    private val activity: WeakReference<EpisodeInfoActivity>,
) : EpisodeInfoRouterInput {

    override fun openPractice(episodeId: Int, source: Source) {
        val intent = Intent(activity.get(), PracticeActivity::class.java)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra(PracticeActivity.NON_PAUSE_MODE_EXTRA, false)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", source)
        activity.get()?.startActivity(intent)
    }

    override fun openTips(episodeId: Int) {
        if (activity.get() == null) {
            return
        }
        val intent = Intent(activity.get(), TipsActivity::class.java)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE_INFO)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.EPISODE_TIPS)
        activity.get()?.startActivity(intent)
    }

    override fun openOscar(episodeId: Int) {
        val intent = Intent(activity.get(), PracticeActivity::class.java)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra(PracticeActivity.NON_PAUSE_MODE_EXTRA, true)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE_INFO)
        activity.get()?.startActivity(intent)
    }

    override fun openReview(episode: EpisodeInfoData) {
        val intent = Intent(activity.get(), ReviewActivity::class.java)
        intent.putExtra(ReviewActivity.EPISODE_EXTRA, episode)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE_INFO)
        intent.putExtra(ReviewActivity.EPISODE_MODE_EXTRA, EpisodeMode.UNKNOWN)
        activity.get()?.startActivity(intent)
    }

    override fun close() {
        activity.get()?.finish()
    }

    override fun openPronunciation(episodeId: Int) {
        val intent = Intent(activity.get(), PronunciationActivity::class.java)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE_INFO)
        activity.get()?.startActivity(intent)
    }

    override fun openAchievement(item: AchievementItem) {
        activity.get()?.let { episodeInfoActivity ->
            val intent = Intent(episodeInfoActivity, AchievementActivity::class.java)
            intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, item)
            intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true)
            episodeInfoActivity.startActivity(intent)
        }
    }

    override fun openStreakDayCompleted(streakProgress: StreakProgress) {
        activity.get()?.let { episodeInfoActivity ->
            val intent = Intent(episodeInfoActivity, StreakDayCompletedActivity::class.java)
            intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
            episodeInfoActivity.startActivity(intent)
        }
    }

    override fun openFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int) {
        activity.get()?.let { episodeInfoActivity ->
            FeedbackFragment.INSTANCE.newInstance(
                dialogKind,
                episodeId,
                courseId,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
            ).show(episodeInfoActivity.supportFragmentManager, FeedbackFragment.TAG)
        }
    }
}
