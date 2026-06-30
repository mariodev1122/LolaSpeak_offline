package com.lolaspeak.lolaspeak.modules.universalfeedback.interactor

import android.os.Build
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworkingInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.presenter.UniversalFeedbackPresenterInput
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UniversalFeedbackRequestData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class UniversalFeedbackInteractor(
    private val presenter: UniversalFeedbackPresenterInput,
    private val networking: UniversalFeedbackNetworkingInput,
    private val rate: Int,
    private val itemId: Int,
    private val containerId: Int?,
    private val feedbackKind: FeedbackKind,
    reasons: List<UserComplaintReason>,
) : UniversalFeedbackInteractorInput, CoroutineScope by MainScope() {

    private var userComplaintReasons: List<UserComplaintReasonItem> =
        reasons.map { UserComplaintReasonItem(it, selected = false) }
    private var reasonText: String = ""

    override fun initialize() {
        if (userComplaintReasons.isNotEmpty()) {
            presenter.presentUserComplaintReasons(userComplaintReasons)
        } else {
            presenter.presentNoComplaintReasons()
        }
    }

    override fun reasonSelected(model: UserComplaintReasonItem) {
        userComplaintReasons = userComplaintReasons.map { item ->
            if (item.reason == model.reason) {
                item.copy(selected = !model.selected)
            } else {
                item.copy(selected = false)
            }
        }
        presenter.presentUserComplaintReasons(userComplaintReasons)
        checkContinueButton()
    }

    override fun reasonTextChanged(text: String) {
        reasonText = text
        checkContinueButton()
    }

    override fun sendFeedback() {
        launch(Dispatchers.IO) {
            val selectedReasons = userComplaintReasons
                .filter { it.selected }
                .map { it.reason.toString() }
            val deviceInfo = "${Build.MANUFACTURER} ${Build.MODEL}"
            val feedbackData = UniversalFeedbackRequestData(
                appVersion = BuildConfig.VERSION_NAME,
                containerId = containerId ?: 0,
                deviceModel = deviceInfo,
                itemId = itemId,
                kind = feedbackKind.toString(),
                osVersion = Build.VERSION.RELEASE,
                platform = "android",
                rate = rate,
                reasons = selectedReasons,
                text = reasonText,
            )
            networking.sendFeedback(feedbackData)
        }
        presenter.presentActivityResult()
        close()
    }

    private fun checkContinueButton() {
        val enabled = reasonText.trim().isNotEmpty() ||
            userComplaintReasons.any { it.selected }
        presenter.presentContinueButtonState(enabled)
    }

    override fun close() {
        presenter.close()
    }
}
