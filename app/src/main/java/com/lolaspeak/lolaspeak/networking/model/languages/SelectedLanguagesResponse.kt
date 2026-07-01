package com.lolaspeak.lolaspeak.networking.model.languages

import com.google.gson.annotations.SerializedName

data class SelectedLanguagesResponse(
    val language: UsersLanguage?,
    @SerializedName("second_language")
    val secondLanguage: UsersLanguage?,
)
