package com.lolaspeak.lolaspeak.networking.model.journey_v4

import com.google.gson.annotations.SerializedName

data class JourneySaveItemTypesRequest(
    @SerializedName("item_types")
    val itemTypes: List<String>
)
