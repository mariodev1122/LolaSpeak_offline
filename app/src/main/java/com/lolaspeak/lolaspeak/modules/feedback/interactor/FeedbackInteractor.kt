package com.lolaspeak.lolaspeak.modules.feedback.interactor

import android.os.Build
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.helpers.ValidationHelper
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackEmoji
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworkingInput
import com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UniversalFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData
import com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class FeedbackInteractor(
    private val presenter: FeedbackPresenterInput,
    private val feedbackNetworking: FeedbackNetworkingInput,
    private val universalFeedbackNetworking: UniversalFeedbackNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val dialogKind: FeedbackDialogKind,
    private val episodeId: Int?,
    private val courseId: Int?,
    private val chatId: Int?,
    private val contentType: IssueReportSource?,
    private val contentId: Int?,
    private val englishLevel: String?,
    private val extendedType: String?,
    private val extendedContent: String?,
    private val newJourneyItemFeedback: NewJourneyItemFeedback?,
    private val wordId: Int?,
    private val phraseId: Int?,
) : FeedbackInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()

    override fun initialize() {
        when (dialogKind) {
            FeedbackDialogKind.FEEDBACK_EPISODE -> presenter.presentFeedbackEpisodeUI()
            FeedbackDialogKind.FEEDBACK_WORDS -> presenter.presentFeedbackWordsUI()
            FeedbackDialogKind.FEEDBACK_STUDY_BUDDY -> presenter.presentFeedbackStudyBuddyUI()
            FeedbackDialogKind.FEEDBACK_GRAMMAR -> presenter.presentFeedbackGrammarUI()
            FeedbackDialogKind.FEEDBACK_COURSE -> presenter.presentFeedbackCourseUI()
            FeedbackDialogKind.FEEDBACK_CHAT,
            FeedbackDialogKind.FEEDBACK_FREE_SPEAKING -> presenter.presentFeedbackChatUI()
            FeedbackDialogKind.FEEDBACK_NEW_JOURNEY -> presenter.presentFeedbackNewJourneyUI()
            FeedbackDialogKind.REPORT -> {
                presenter.setSkipOnDismiss(true)
                presenter.presentReportIssueUI()
            }
            FeedbackDialogKind.EMAIL -> {
                presenter.setSkipOnDismiss(true)
                presenter.presentEmailUI()
            }
        }
    }

    override fun sendFeedback(selectedReaction: FeedbackEmoji?, message: String, closeOnComplete: Boolean) {
        when (dialogKind) {
            FeedbackDialogKind.FEEDBACK_EPISODE -> {
                val id = episodeId ?: return
                if (selectedReaction == null && message.isEmpty()) return
                launch(Dispatchers.IO) {
                    feedbackNetworking.sendEpisodeFeedback(
                        EpisodeFeedbackRequestData(
                            episodeId = id,
                            rate = selectedReaction?.value,
                            text = message,
                        ),
                    )
                }
                onFeedbackSent(selectedReaction, closeOnComplete)
            }
            FeedbackDialogKind.FEEDBACK_WORDS -> {
                if (selectedReaction == null && message.isEmpty()) return
                launch(Dispatchers.IO) { sendUniversalFeedback(selectedReaction, message, FeedbackKind.UNSPEAKABLE, contentId ?: 0) }
                onFeedbackSent(selectedReaction, closeOnComplete)
            }
            FeedbackDialogKind.FEEDBACK_STUDY_BUDDY -> {
                if (selectedReaction == null && message.isEmpty()) return
                launch(Dispatchers.IO) { sendUniversalFeedback(selectedReaction, message, FeedbackKind.STUDY_BUDDY, 0) }
                onFeedbackSent(selectedReaction, closeOnComplete)
            }
            FeedbackDialogKind.FEEDBACK_GRAMMAR -> {
                if (selectedReaction == null && message.isEmpty()) return
                launch(Dispatchers.IO) { sendUniversalFeedback(selectedReaction, message, FeedbackKind.GRAMMAR, 0) }
                onFeedbackSent(selectedReaction, closeOnComplete)
            }
            FeedbackDialogKind.FEEDBACK_COURSE -> {
                val id = courseId ?: return
                if (selectedReaction == null && message.isEmpty()) return
                launch(Dispatchers.IO) {
                    feedbackNetworking.sendCourseFeedback(
                        CourseFeedbackRequestData(
                            courseId = id,
                            rate = selectedReaction?.value,
                            text = message,
                        ),
                    )
                }
                onFeedbackSent(selectedReaction, closeOnComplete)
            }
            FeedbackDialogKind.FEEDBACK_CHAT -> {
                val id = chatId ?: return
                val level = englishLevel ?: return
                if (selectedReaction == null && message.isEmpty()) return
                launch(Dispatchers.IO) {
                    feedbackNetworking.sendChatFeedback(
                        ChatFeedbackRequestData(
                            appName = "Lola Speak",
                            appVersion = BuildConfig.VERSION_NAME,
                            chatId = id,
                            englishLevel = level,
                            platform = "ANDROID",
                            rate = selectedReaction?.value,
                            text = message,
                        ),
                    )
                }
                onFeedbackSent(selectedReaction, closeOnComplete)
            }
            FeedbackDialogKind.FEEDBACK_FREE_SPEAKING -> {
                val id = chatId ?: return
                if (selectedReaction == null && message.isEmpty()) return
                launch(Dispatchers.IO) { sendUniversalFeedback(selectedReaction, message, FeedbackKind.FREE_SPEAKING, id) }
                onFeedbackSent(selectedReaction, closeOnComplete)
            }
            FeedbackDialogKind.FEEDBACK_NEW_JOURNEY -> {
                val feedback = newJourneyItemFeedback ?: return
                if (closeOnComplete && message.isEmpty()) return
                launch(Dispatchers.IO) {
                    feedbackNetworking.sendNewJourneyItemFeedback(
                        NewJourneyItemFeedbackRequestData(
                            unit = feedback.unitId,
                            item = feedback.itemId,
                            text = message.ifEmpty { null },
                            rate = feedback.rate,
                            currentGlobalPosition = feedback.currentGlobalPosition,
                            episodeTips = feedback.episodeTips,
                            skipped = false,
                            appVersion = BuildConfig.VERSION_NAME,
                            appName = "Lola Speak",
                        ),
                    )
                }
                onFeedbackSent(selectedReaction, closeOnComplete)
            }
            FeedbackDialogKind.REPORT -> {
                if (message.isNotEmpty()) {
                    sendIssueReportModel(getIssueRequestData(message))
                }
            }
            FeedbackDialogKind.EMAIL -> updateUserEmail(message)
        }
    }

    private suspend fun sendUniversalFeedback(
        selectedReaction: FeedbackEmoji?,
        message: String,
        kind: FeedbackKind,
        itemId: Int,
    ) {
        val rate = if (selectedReaction != null) (selectedReaction.value * 2) + 1 else 0
        val deviceModel = "${Build.MANUFACTURER} ${Build.MODEL}"
        universalFeedbackNetworking.sendFeedback(
            UniversalFeedbackRequestData(
                appVersion = BuildConfig.VERSION_NAME,
                containerId = 0,
                deviceModel = deviceModel,
                itemId = itemId,
                kind = kind.toString(),
                osVersion = Build.VERSION.RELEASE,
                platform = "android",
                rate = rate,
                reasons = emptyList(),
                text = message,
            ),
        )
    }

    private fun sendIssueReportModel(issueRequestData: IssueRequestData) {
        presenter.setSkipOnDismiss(true)
        launch(Dispatchers.IO) {
            feedbackNetworking.sendIssue(issueRequestData)
        }
        presenter.presentGratitudeBanner()
        if (user.email.isEmpty()) {
            presenter.presentEmailDialog()
        }
        close()
    }

    private fun updateUserEmail(email: String) {
        if (ValidationHelper.isValidEmail(email)) {
            launch(Dispatchers.IO) {
                feedbackNetworking.sendEmail(UsersEmailRequestData(email))
            }
            close()
        } else {
            presenter.presentIncorrectEmailBanner()
        }
    }

    private fun getIssueRequestData(message: String): IssueRequestData {
        val deviceModel = "${Build.MANUFACTURER} ${Build.MODEL}"
        return IssueRequestData(
            appName = "Lola Speak",
            appVersion = BuildConfig.VERSION_NAME,
            contentId = contentId,
            deviceModel = deviceModel,
            englishLevel = englishLevel,
            extendedContent = extendedContent,
            extendedType = extendedType,
            kindOfIssue = contentType?.toString().orEmpty(),
            message = message,
            osVersion = Build.VERSION.RELEASE,
            phraseId = phraseId,
            platform = "ANDROID",
            wordId = wordId,
        )
    }

    private fun onFeedbackSent(selectedReaction: FeedbackEmoji?, closeOnComplete: Boolean) {
        presenter.setSkipOnDismiss(true)
        if (selectedReaction == FeedbackEmoji.SUPER) {
            presenter.presentInAppReview()
        }
        if (closeOnComplete) {
            close()
        }
    }

    override fun skipFeedback(selectedReaction: FeedbackEmoji?, message: String) {
        if (dialogKind != FeedbackDialogKind.FEEDBACK_NEW_JOURNEY) {
            presenter.setSkipOnDismiss(true)
        }
        close()
    }

    override fun close() {
        presenter.close()
    }
}
