package com.lolaspeak.lolaspeak.services.grammardetails

import com.google.common.net.HttpHeaders
import com.google.gson.GsonBuilder
import com.google.gson.annotations.SerializedName
import com.google.gson.reflect.TypeToken
import com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.coroutineScope
import okhttp3.Credentials
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

class GrammarDetailsService : GrammarDetailsServiceType {

    override suspend fun getGrammarDetails(
        sentence: String,
        targetSentence: String,
        language: String,
        task: String?,
        assignmentText: String?,
    ): List<GrammarDetailsItem>? = coroutineScope {
        val request = GrammarDetailsRequest(
            sentence = sentence,
            targetSentence = targetSentence,
            language = language,
            task = task,
            assignmentText = assignmentText,
        )
        cachedGrammarDetails[request]?.let { return@coroutineScope it }

        val gson = GsonBuilder().create()
        val json = gson.toJson(request)
        try {
            val response = OkHttpClient.Builder()
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(2, TimeUnit.MINUTES)
                .writeTimeout(2, TimeUnit.MINUTES)
                .build()
                .newCall(
                    Request.Builder()
                        .url(GrammarDetailsServiceType.SERVICE_GRAMMAR_DETAILS_PATH)
                        .addHeader(
                            HttpHeaders.AUTHORIZATION,
                            Credentials.basic(
                                GrammarDetailsServiceType.SERVICE_GRAMMAR_DETAILS_USER_NAME,
                                GrammarDetailsServiceType.SERVICE_GRAMMAR_DETAILS_PASSWORD,
                            ),
                        )
                        .post(json.toRequestBody("application/json; charset=utf-8".toMediaType()))
                        .build(),
                )
                .execute()
            val listType = object : TypeToken<List<GrammarDetailsItem>>() {}.type
            val result: List<GrammarDetailsItem> = gson.fromJson(response.body?.string(), listType)
            cachedGrammarDetails[request] = result
            result
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private data class GrammarDetailsRequest(
        val sentence: String,
        val targetSentence: String,
        val language: String,
        val task: String?,
        @SerializedName("assignment_text")
        val assignmentText: String?,
    )

    companion object {
        private val cachedGrammarDetails = LinkedHashMap<GrammarDetailsRequest, List<GrammarDetailsItem>>()
    }
}
