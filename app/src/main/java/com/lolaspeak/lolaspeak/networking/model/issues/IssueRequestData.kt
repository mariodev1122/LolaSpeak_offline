package com.lolaspeak.lolaspeak.networking.model.issues

import com.google.gson.annotations.SerializedName

data class IssueRequestData(
    @SerializedName("kind_of_issue")
    val kindOfIssue: String,
    val message: String,
    @SerializedName("os_version")
    val osVersion: String,
    @SerializedName("app_version")
    val appVersion: String,
    @SerializedName("app_name")
    val appName: String,
    @SerializedName("device_model")
    val deviceModel: String,
    val contentId: Int? = null,
    @SerializedName("english_level")
    val englishLevel: String? = null,
    @SerializedName("extended_type")
    val extendedType: String? = null,
    @SerializedName("extended_content")
    val extendedContent: String? = null,
    @SerializedName("word_id")
    val wordId: Int? = null,
    @SerializedName("phrase_id")
    val phraseId: Int? = null,
    val platform: String = "ANDROID",
)
