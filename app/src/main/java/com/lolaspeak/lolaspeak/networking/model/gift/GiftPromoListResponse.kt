package com.lolaspeak.lolaspeak.networking.model.gift

import androidx.core.app.NotificationCompat
import com.google.gson.annotations.SerializedName

data class GiftPromoListResponse(
    @SerializedName(NotificationCompat.CATEGORY_PROMO)
    val giftPromoList: List<GiftPromo>
)
