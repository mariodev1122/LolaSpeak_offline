package com.lolaspeak.lolaspeak.modules.freespeaking.router

import android.content.Intent
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class FreeSpeakingRouter(
    private val activity: WeakReference<FreeSpeakingActivity>,
) : FreeSpeakingRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openCategoryTopicItemsList(category: FreeSpeakingCategoryItem) {
        val intent = Intent(activity.get(), FreeSpeakingCategoryActivity::class.java)
        intent.putExtra(FreeSpeakingCategoryActivity.CATEGORY_ID_EXTRA, category.id)
        intent.putExtra(FreeSpeakingCategoryActivity.CATEGORY_NAME_EXTRA, category.name)
        intent.putExtra(FreeSpeakingCategoryActivity.CATEGORY_IMAGE_EXTRA, category.image)
        activity.get()?.startActivity(intent)
    }

    override fun openMyTopicItemsList() {
        val intent = Intent(activity.get(), FreeSpeakingCategoryActivity::class.java)
        intent.putExtra(FreeSpeakingCategoryActivity.IS_MY_TOPICS_EXTRA, true)
        activity.get()?.startActivity(intent)
    }

    override fun openFeedbackModal(topicId: Int) {
        activity.get()?.let { freeSpeakingActivity ->
            FeedbackFragment.INSTANCE.newInstance(
                FeedbackDialogKind.FEEDBACK_FREE_SPEAKING,
                null,
                null,
                topicId,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
            ).show(freeSpeakingActivity.supportFragmentManager, FeedbackFragment.TAG)
        }
    }

    override fun openChatPractice(chatId: Int, chatDifficulty: String) {
        activity.get()?.let { freeSpeakingActivity ->
            val intent = Intent(freeSpeakingActivity, ChatPracticeActivity::class.java)
            intent.putExtra("CHAT_ID_EXTRA", chatId)
            intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, chatDifficulty)
            intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, true)
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_LIST)
            freeSpeakingActivity.startActivity(intent)
        }
    }

    override fun openPaywall() {
        activity.get()?.let { freeSpeakingActivity ->
            val intent = Intent(freeSpeakingActivity, PaywallActivity::class.java)
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_LIST)
            freeSpeakingActivity.startActivity(intent)
        }
    }

    override fun openWinbackOffer() {
        activity.get()?.let { freeSpeakingActivity ->
            val intent = Intent(freeSpeakingActivity, WinbackOfferActivity::class.java)
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_LIST)
            intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
            freeSpeakingActivity.startActivity(intent)
        }
    }

    override fun openLockedContentHint() {
        activity.get()?.let { freeSpeakingActivity ->
            LockedContentHint.INSTANCE.newInstance(
                R.drawable.ic_locked_content_glassy,
                R.string.screen_journey_locked_content_hint_text,
                0,
            ).show(freeSpeakingActivity.supportFragmentManager, LockedContentHint.TAG)
        }
    }
}
