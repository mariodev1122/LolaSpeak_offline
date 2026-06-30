package com.lolaspeak.lolaspeak.modules.studybuddyreward.model

import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
import kotlinx.parcelize.Parcelize

@Parcelize
data class StudyBuddyResultItem(
    val isCorrect: Boolean,
    val text: String
) : Parcelable
