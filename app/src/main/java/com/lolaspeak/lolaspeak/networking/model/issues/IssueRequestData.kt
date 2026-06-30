package com.lolaspeak.lolaspeak.networking.model.issues

import com.google.gson.annotations.SerializedName

data class IssueRequestData(
    @SerializedName("app_name")
    val appName: String,
    @SerializedName("app_version")
    val appVersion: String,
    @SerializedName("content_id")
    val contentId: Int,
    @SerializedName("device_model")
    val deviceModel: String,
    @SerializedName("english_level")
    val englishLevel: String,
    @SerializedName("extended_content")
    val extendedContent: String,
    @SerializedName("extended_type")
    val extendedType: String,
    @SerializedName("kind_of_issue")
    val kindOfIssue: String,
    val message: String,
    @SerializedName("os_version")
    val osVersion: String,
    @SerializedName("phrase_id")
    val phraseId: Int,
    val platform: String,
    @SerializedName("word_id")
    val wordId: Int
)
