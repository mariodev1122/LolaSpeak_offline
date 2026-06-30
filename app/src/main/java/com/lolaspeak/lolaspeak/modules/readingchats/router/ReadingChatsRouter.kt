package com.lolaspeak.lolaspeak.modules.readingchats.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity
import com.lolaspeak.lolaspeak.modules.readingchats.components.ChatDifficultySelector
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class ReadingChatsRouter(
    private val activity: WeakReference<ReadingChatsActivity>,
) : ReadingChatsRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openChatPractice(chatId: Int, chatDifficulty: String) {
        activity.get()?.let { readingChatsActivity ->
            val intent = Intent(readingChatsActivity, ChatPracticeActivity::class.java).apply {
                putExtra("CHAT_ID_EXTRA", chatId)
                putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, chatDifficulty)
                putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, false)
                putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHATS)
            }
            readingChatsActivity.startActivity(intent)
        }
    }

    override fun openFeedbackModal(feedbackKind: FeedbackDialogKind, chatId: Int, chatDifficulty: String) {
        activity.get()?.let { readingChatsActivity ->
            FeedbackFragment.INSTANCE.newInstance(
                feedbackKind,
                null,
                null,
                chatId,
                null,
                null,
                chatDifficulty,
                null,
                null,
                null,
                null,
                null,
            ).show(readingChatsActivity.supportFragmentManager, FeedbackFragment.TAG)
        }
    }

    override fun openPaywall() {
        activity.get()?.let { readingChatsActivity ->
            val intent = Intent(readingChatsActivity, PaywallActivity::class.java).apply {
                putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHATS)
            }
            readingChatsActivity.startActivity(intent)
        }
    }

    override fun openWinbackOffer() {
        activity.get()?.let { readingChatsActivity ->
            val intent = Intent(readingChatsActivity, WinbackOfferActivity::class.java).apply {
                putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHATS)
                putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
            }
            readingChatsActivity.startActivity(intent)
        }
    }

    override fun openChatDifficultySelector(difficulty: ChatDifficulty) {
        activity.get()?.let { readingChatsActivity ->
            ChatDifficultySelector.INSTANCE.newInstance(difficulty)
                .show(readingChatsActivity.supportFragmentManager, ChatDifficultySelector.TAG)
        }
    }
}
