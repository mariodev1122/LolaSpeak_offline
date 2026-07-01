package com.lolaspeak.lolaspeak.services.simplerecognizer

import android.content.Context
import android.util.Log
import com.lolaspeak.lolaspeak.helpers.VoskModelHelper
import kotlin.jvm.functions.Function1
import org.json.JSONException
import org.json.JSONObject
import org.vosk.Recognizer
import org.vosk.android.RecognitionListener
import org.vosk.android.SpeechService

class SimpleRecognizer(context: Context) : SimpleRecognizerType {

    private var speechService: SpeechService? = null
    private var recognizer: Recognizer? = null
    private var onRecognitionHypothesisListener: ((String) -> Unit)? = null

    private val speechListener = object : RecognitionListener {
        override fun onError(exception: Exception) = Unit

        override fun onPartialResult(hypothesis: String) = Unit

        override fun onTimeout() = Unit

        override fun onResult(hypothesis: String) {
            processVoskResult(hypothesis)
        }

        override fun onFinalResult(hypothesis: String) {
            processVoskResult(hypothesis)
        }
    }

    init {
        VoskModelHelper.initModel(context, null)
    }

    override fun setOnRecognitionHypothesisListener(listener: Function1<String, Unit>) {
        onRecognitionHypothesisListener = { listener.invoke(it) }
    }

    override fun start(targetWords: List<String>) {
        performStart(targetWords)
    }

    override fun start() {
        performStart(emptyList())
    }

    private fun performStart(targetWords: List<String>) {
        try {
            recognizer = if (targetWords.isNotEmpty()) {
                Recognizer(
                    VoskModelHelper.recognitionModel,
                    16000.0f,
                    getGrammar(targetWords),
                )
            } else {
                Recognizer(VoskModelHelper.recognitionModel, 16000.0f)
            }
            speechService = SpeechService(recognizer, 16000.0f).also {
                it.startListening(speechListener)
            }
        } catch (_: Exception) {
        }
    }

    private fun processVoskResult(hypothesis: String) {
        val text = parseVoskJsonToText(hypothesis)
        if (text.isNotEmpty()) {
            onRecognitionHypothesisListener?.invoke(text)
        }
    }

    override fun stop() {
        speechService?.stop()
    }

    override fun cancel() {
        speechService?.cancel()
    }

    override fun release() {
        cancel()
        speechService?.shutdown()
        speechService = null
    }

    private fun parseVoskJsonToText(jsonString: String): String {
        val trimmed = jsonString.trim()
        if (!trimmed.startsWith("{") || !trimmed.endsWith("}")) {
            Log.d("VoskParse", "Input string does not look like a JSON object, returning empty: '$trimmed'")
            return ""
        }
        return try {
            val json = JSONObject(trimmed)
            val text = json.optString("text")
            if (text.isNotEmpty()) {
                return text
            }
            val partial = json.optString("partial")
            if (partial.isNotEmpty()) {
                return partial
            }
            Log.d("VoskParse", "Neither 'text' nor 'partial' key found with non-empty string in JSON, returning empty: $trimmed")
            ""
        } catch (e: JSONException) {
            Log.e("VoskParse", "Error parsing JSON string, returning empty: '$trimmed'", e)
            ""
        }
    }

    private fun getGrammar(words: List<String>): String {
        val seen = mutableSetOf<String>()
        val builder = StringBuilder("[")
        for (word in words) {
            if (word.isNotEmpty() && seen.add(word)) {
                builder.append("\"$word\", ")
            }
        }
        builder.append("\"[unk]\"]")
        return builder.toString()
    }
}
