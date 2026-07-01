package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.google.gson.annotations.SerializedName

data class HowDidYouFindRequest(
    @SerializedName("how_you_find")
    val howYouFind: Int,
)
