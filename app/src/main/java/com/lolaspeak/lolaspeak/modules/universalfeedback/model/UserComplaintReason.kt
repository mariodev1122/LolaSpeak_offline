package com.lolaspeak.lolaspeak.modules.universalfeedback.model

import androidx.annotation.StringRes
import com.lolaspeak.lolaspeak.R

enum class UserComplaintReason(@StringRes val title: Int) {
    TOO_DIFFICULT(R.string.screen_settings_cancel_subscription_collection_option_1),
    DOESNT_UNDERSTAND_ME(R.string.screen_settings_cancel_subscription_collection_option_2),
    OTHER(R.string.screen_settings_cancel_subscription_collection_option_3),
    SUBSCRIBED_ACCIDENTALLY(R.string.screen_settings_cancel_subscription_collection_option_4),
    TOO_EXPENSIVE(R.string.screen_settings_cancel_subscription_collection_option_5),
    NOT_VALUABLE(R.string.screen_settings_cancel_subscription_collection_option_6),
    FOUND_BETTER(R.string.screen_settings_cancel_subscription_collection_option_7),
    DID_NOT_LIKE_THE_QUALITY(R.string.screen_settings_cancel_subscription_collection_option_8),
    NOT_READY_TO_SUBSCRIBE(R.string.screen_settings_cancel_subscription_collection_option_9),
    TECHNICAL_ISSUES(R.string.screen_settings_cancel_subscription_collection_option_10),
    LESSON_IS_TOO_LONG(R.string.user_complaint_reason_lesson_is_too_long),
    LACK_OF_CLARITY(R.string.user_complaint_reason_lack_of_clarity),
    SPEECH_RECOGNITION_ISSUES(R.string.user_complaint_reason_speech_recognition_issues),
    TOO_EASY(R.string.user_complaint_reason_too_easy)
}
