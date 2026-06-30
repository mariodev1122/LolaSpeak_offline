package com.lolaspeak.lolaspeak.networking.model.grammar

import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
import kotlinx.parcelize.Parcelize

@Parcelize
data class GrammarCefrLevel(
    val id: Int,
    val name: String
) : Parcelable
