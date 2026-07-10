package com.lolaspeak.lolaspeak.modules.faqlist.interactor

import android.os.Build
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.faqlist.networking.FaqListNetworkingInput
import com.lolaspeak.lolaspeak.modules.faqlist.presenter.FaqListPresenterInput
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FaqListInteractor(
    private val presenter: FaqListPresenterInput,
    private val faqListNetworking: FaqListNetworkingInput,
    private val feedbackNetworking: FeedbackNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
) : FaqListInteractorInput, CoroutineScope by MainScope() {

    override fun initialize() {
        mixpanelAnalytics.FAQ_VIEW()
        launch(Dispatchers.IO) {
            val faqResponse = faqListNetworking.getFaq()
            if (faqResponse != null) {
                withContext(Dispatchers.Main) {
                    presenter.presentFaqItems(faqResponse.data)
                    presenter.presentLoaderState(false)
                }
                internalAnalyticsV2.faqListOpen()
            } else {
                close()
            }
        }
    }

    override fun close() {
        presenter.close()
    }

    override fun requestFaqItem(item: FaqItem) {
        presenter.presentFaqItem(item)
    }

    override fun questionTextChanged(text: String) {
        presenter.presentSendButtonState(text.trim().isNotEmpty())
    }

    override fun sendQuestion(text: String) {
        mixpanelAnalytics.FAQ_QUESTION()
        val deviceModel = "${Build.MANUFACTURER} ${Build.MODEL}"
        val issueRequestData = IssueRequestData(
            appName = "Lola Speak",
            appVersion = BuildConfig.VERSION_NAME,
            contentId = -1,
            deviceModel = deviceModel,
            englishLevel = null,
            extendedContent = null,
            extendedType = null,
            kindOfIssue = IssueReportSource.FAQ.toString(),
            message = text,
            osVersion = Build.VERSION.RELEASE,
            phraseId = null,
            platform = "ANDROID",
            wordId = null,
        )
        launch(Dispatchers.IO) {
            feedbackNetworking.sendIssue(issueRequestData)
        }
        presenter.presentGratitudeBanner()
    }
}
