package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.google.gson.annotations.SerializedName

data class HowDidYouFindAndAgeResponse(
    val data: Data,
) {
    data class Data(
        @SerializedName("how_you_find")
        val howYouFind: List<Item>,
        val age: List<Item>,
    )

    data class Item(
        val id: Int,
        val title: String,
        val position: Int,
        val image: String?,
        val published: Boolean,
        val selected: Boolean,
    )
}
