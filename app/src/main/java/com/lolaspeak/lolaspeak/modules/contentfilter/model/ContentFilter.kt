package com.lolaspeak.lolaspeak.modules.contentfilter.model

import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
import kotlinx.parcelize.Parcelize

@Parcelize
data class ContentFilter(
    val categoryId: String,
    val id: String,
    val imageResId: Int,
    val imageUrl: String,
    val kind: ContentFilterKind,
    val titleResId: Int,
    val titleText: String
) : Parcelable
