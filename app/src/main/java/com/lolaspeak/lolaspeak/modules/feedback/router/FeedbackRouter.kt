package com.lolaspeak.lolaspeak.modules.feedback.router

import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import java.lang.ref.WeakReference

class FeedbackRouter(
    private val fragment: WeakReference<FeedbackFragment>,
) : FeedbackRouterInput {

    override fun close() {
        fragment.get()?.dismiss()
    }

    override fun openEmailDialog() {
        fragment.get()?.let { feedbackFragment ->
            FeedbackFragment.INSTANCE.newInstance(
                FeedbackDialogKind.EMAIL,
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
            ).show(feedbackFragment.parentFragmentManager, FeedbackFragment.TAG)
        }
    }
}
