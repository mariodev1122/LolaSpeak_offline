package com.lolaspeak.lolaspeak.modules.studybuddyreward.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class StudyBuddyRewardRouter(
    private val activity: WeakReference<StudyBuddyRewardActivity>,
) : StudyBuddyRewardRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openPaywall() {
        val studyBuddyRewardActivity = activity.get() ?: return
        val intent = Intent(studyBuddyRewardActivity, PaywallActivity::class.java).apply {
            putExtra("ACTIVITY_SOURCE_EXTRA", Source.BUDDY)
        }
        studyBuddyRewardActivity.startActivity(intent)
    }

    override fun openWinbackOffer() {
        val studyBuddyRewardActivity = activity.get() ?: return
        val intent = Intent(studyBuddyRewardActivity, WinbackOfferActivity::class.java).apply {
            putExtra("ACTIVITY_SOURCE_EXTRA", Source.BUDDY)
            putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        }
        studyBuddyRewardActivity.startActivity(intent)
    }

    override fun openIssueReportModal() {
        val studyBuddyRewardActivity = activity.get() ?: return
        FeedbackFragment.INSTANCE.newInstance(
            FeedbackDialogKind.REPORT,
            null,
            null,
            null,
            IssueReportSource.BUDDY,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
        ).show(studyBuddyRewardActivity.supportFragmentManager, FeedbackFragment.TAG)
    }

    override fun openFeedbackModal() {
        val studyBuddyRewardActivity = activity.get() ?: return
        FeedbackFragment.INSTANCE.newInstance(
            FeedbackDialogKind.FEEDBACK_STUDY_BUDDY,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
        ).show(studyBuddyRewardActivity.supportFragmentManager, FeedbackFragment.TAG)
    }
}
