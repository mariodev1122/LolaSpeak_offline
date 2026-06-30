package com.lolaspeak.lolaspeak.networking.model.grammar

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName

data class GrammarProgramResponse(
    val data: List<GrammarLevel>,
    @SerializedName("last_level")
    val lastLevel: Integer
)
