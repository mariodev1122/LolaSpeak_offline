package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.google.gson.annotations.SerializedName

data class LexicalTestItem(
    val id: Int,
    val image: String?,
    val images: List<String>?,
    @SerializedName("is_positive")
    val isPositive: Boolean?,
    val options: List<LexicalTestItemOption>?,
    val title: String,
    val type: LexicalTestItemType,
    val word: String?
)
