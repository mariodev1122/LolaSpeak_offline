package com.lolaspeak.lolaspeak.networking.model.gift

import com.google.gson.annotations.SerializedName

data class GiftPromoListResponse(
    @SerializedName("promo")
    val giftPromoList: List<GiftPromo>
)
