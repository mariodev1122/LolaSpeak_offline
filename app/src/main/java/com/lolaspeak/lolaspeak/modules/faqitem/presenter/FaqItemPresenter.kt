package com.lolaspeak.lolaspeak.modules.faqitem.presenter

import java.lang.ref.WeakReference
import com.lolaspeak.lolaspeak.modules.faqitem.activity.FaqItemActivityInput
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem

class FaqItemPresenter(
    private val activity: WeakReference<FaqItemActivityInput>,
) : FaqItemPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentFaqItem(item: FaqItem) {
        activity.get()?.displayFaqItem(item)
    }
}
