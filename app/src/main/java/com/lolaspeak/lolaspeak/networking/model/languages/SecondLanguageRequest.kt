package com.lolaspeak.lolaspeak.networking.model.languages

import com.google.gson.annotations.SerializedName

data class SecondLanguageRequest(
    @SerializedName("second_language")
    val secondLanguage: Int
)
