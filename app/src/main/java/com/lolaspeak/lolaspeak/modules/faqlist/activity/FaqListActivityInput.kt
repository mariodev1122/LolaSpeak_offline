package com.lolaspeak.lolaspeak.modules.faqlist.activity

import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem

interface FaqListActivityInput {

    fun close(): Unit
    fun displayFaqItem(item: FaqItem): Unit
    fun displayFaqItems(items: List<FaqItem>): Unit
    fun displayGratitudeBanner(): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displaySendButtonState(enabled: Boolean): Unit
}
