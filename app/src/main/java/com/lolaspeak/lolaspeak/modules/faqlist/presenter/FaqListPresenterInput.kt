package com.lolaspeak.lolaspeak.modules.faqlist.presenter

import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem

interface FaqListPresenterInput {

    fun close(): Unit
    fun presentFaqItem(item: FaqItem): Unit
    fun presentFaqItems(items: List<FaqItem>): Unit
    fun presentGratitudeBanner(): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentSendButtonState(enabled: Boolean): Unit
}
