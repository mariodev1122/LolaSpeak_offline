package com.lolaspeak.lolaspeak.services.grammar

import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult

interface GrammarServiceType {

    fun setListener(listener: GrammarListener)

    fun recognizeWithCallback(
        filepath: String,
        target: String?,
        withNativeness: Boolean,
        goalText: String?,
        isNewRecognition: Boolean,
    )

    suspend fun recognizeText(filepath: String, isNewRecognition: Boolean): String

    suspend fun recognizeText(wavData: ByteArray): String

    suspend fun recognizeGrammar(
        recognizedText: String,
        target: String?,
        withNativeness: Boolean,
        goalText: String?,
    ): GrammarResult

    interface GrammarListener {
        fun onError(exception: Exception)
        fun onRecognized(
            textResult: String,
            grammarResult: GrammarResult,
            recognitionDurationSeconds: Float,
        )
    }

    companion object {
        const val SERVICE_RECOGNIZE_PATH = "https://masha.app:8881/recognize"
        const val SERVICE_RECOGNIZE_PATH_NEW = "https://masha.app:8880/recognize"
        const val SERVICE_RECOGNIZE_USER_NAME = "asr-service-user-31"
        const val SERVICE_RECOGNIZE_PASSWORD = "asr-service-user-31-pswd"
        const val SERVICE_COMPARE_PATH = "https://masha.app:8882/compare"
        const val SERVICE_COMPARE_NATIVENESS_PATH = "https://masha.app:8882/compare_nativeness"
        const val SERVICE_COMPARE_USER_NAME = "free-speaking-user-13"
        const val SERVICE_COMPARE_PASSWORD = "free-speaking-user-13-pswd"
    }
}
