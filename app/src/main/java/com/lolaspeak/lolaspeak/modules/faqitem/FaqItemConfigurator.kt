package com.lolaspeak.lolaspeak.modules.faqitem

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.faqitem.activity.FaqItemActivity
import com.lolaspeak.lolaspeak.modules.faqitem.interactor.FaqItemInteractor
import com.lolaspeak.lolaspeak.modules.faqitem.presenter.FaqItemPresenter
import com.lolaspeak.lolaspeak.modules.faqitem.router.FaqItemRouter
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import java.lang.ref.WeakReference

object FaqItemConfigurator {
    fun configure(activity: FaqItemActivity) {
        val faqItemRouter = FaqItemRouter(WeakReference(activity))
        val faqItemPresenter = FaqItemPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            FaqItemInteractor(
                faqItemPresenter,
                application.mixpanelAnalytics,
                InternalAnalyticsV2(WeakReference(activity)),
                getFaqItem(activity),
            ),
            faqItemRouter,
        )
    }

    private fun getFaqItem(activity: FaqItemActivity): FaqItem? {
        return activity.intent.getParcelableExtra(FaqItemActivity.FAQ_ITEM_EXTRA)
    }
}
