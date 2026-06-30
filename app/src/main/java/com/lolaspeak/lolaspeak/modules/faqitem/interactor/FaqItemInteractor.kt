package com.lolaspeak.lolaspeak.modules.faqitem.interactor

import com.lolaspeak.lolaspeak.modules.faqitem.presenter.FaqItemPresenterInput
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class FaqItemInteractor(
    private val presenter: FaqItemPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val faqItem: FaqItem?,
) : FaqItemInteractorInput, CoroutineScope by MainScope() {

    override fun initialize() {
        val item = faqItem ?: run {
            close()
            return
        }
        launch(Dispatchers.IO) {
            mixpanelAnalytics.FAQ_TOPIC(item.id)
            internalAnalyticsV2.faqTopicOpen(item.id)
        }
        presenter.presentFaqItem(item)
    }

    override fun close() {
        presenter.close()
    }
}
