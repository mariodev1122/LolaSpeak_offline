package com.lolaspeak.lolaspeak.networking.model.speak

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName

data class PhrasePacksResponse(
    @SerializedName("pronunciation")
    val phrasePacks: List<PhrasePack>,
    @SerializedName("phrases_packs_categories")
    val phrasesPacksCategories: List<SpeakPhrasesPacksCategory>
)
