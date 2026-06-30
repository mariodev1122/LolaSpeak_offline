package com.lolaspeak.lolaspeak.modules.readingchatreward

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity
import com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractor
import com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenter
import com.lolaspeak.lolaspeak.modules.readingchatreward.router.ReadingChatRewardRouter
import java.lang.ref.WeakReference

object ReadingChatRewardConfigurator {
    fun configure(activity: ReadingChatRewardActivity) {
        val readingChatRewardRouter = ReadingChatRewardRouter(WeakReference(activity))
        val readingChatRewardPresenter = ReadingChatRewardPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            ReadingChatRewardInteractor(
                readingChatRewardPresenter,
                application.mixpanelAnalytics,
                getQuality(activity),
                getChatId(activity),
                getChallengeId(activity),
                getShowGuidedSpeakingButtons(activity),
            ),
            readingChatRewardRouter,
        )
    }

    private fun getQuality(activity: ReadingChatRewardActivity): Int {
        return activity.intent.getIntExtra("QUALITY_EXTRA", 0)
    }

    private fun getChatId(activity: ReadingChatRewardActivity): Int {
        return activity.intent.getIntExtra("CHAT_ID_EXTRA", 0)
    }

    private fun getChallengeId(activity: ReadingChatRewardActivity): Int? {
        return if (activity.intent.hasExtra("CHALLENGE_ID_EXTRA")) {
            activity.intent.getIntExtra("CHALLENGE_ID_EXTRA", 0)
        } else {
            null
        }
    }

    private fun getShowGuidedSpeakingButtons(activity: ReadingChatRewardActivity): Boolean {
        return activity.intent.getBooleanExtra("CHALLENGE_ID_EXTRA", false)
    }
}
