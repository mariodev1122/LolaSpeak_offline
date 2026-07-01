package com.lolaspeak.lolaspeak.services.pronunciation

import com.google.common.net.HttpHeaders
import com.google.gson.Gson
import com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse
import java.io.File
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.Credentials
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.asRequestBody

class PronunciationService(
    private var isBeginnerModel: Boolean,
) : PronunciationServiceType, CoroutineScope by kotlinx.coroutines.MainScope() {

    private var listener: PronunciationServiceType.PronunciationListener? = null
    private var waitingForRecognitionResult = false
    private var serverUrl: String = PronunciationServiceType.SERVICE_PATH

    override fun setServerUrl(url: String) {
        serverUrl = url.ifEmpty { PronunciationServiceType.SERVICE_PATH }
    }

    override fun recognize(filepath: String, target: String) {
        waitingForRecognitionResult = true
        val preparedFilepath = filepath.replace(".wav", "-prepared.wav")
        val exe = " -i $filepath -ar 16000 -b:a 16k -ac 1 -y $preparedFilepath"
        launch(Dispatchers.IO) {
            com.arthenica.ffmpegkit.FFmpegKit.execute(exe)
            startServerSideRecognition(preparedFilepath, target)
        }
    }

    private suspend fun startServerSideRecognition(preparedFilepath: String, target: String) {
        try {
            val responseResult = withContext(Dispatchers.IO) {
                val preparedFile = File(preparedFilepath)
                val staging = File(preparedFile.parentFile, PronunciationServiceType.OUTPUT_FILE_NAME)
                preparedFile.copyTo(staging, overwrite = true)
                val audioType = "audio/*".toMediaType()
                val requestBody = MultipartBody.Builder()
                    .setType(MultipartBody.FORM)
                    .addFormDataPart(
                        "file",
                        staging.name,
                        staging.asRequestBody(audioType),
                    )
                    .addFormDataPart(
                        "target",
                        target,
                    )
                    .build()
                val credential = Credentials.basic(
                    PronunciationServiceType.SERVICE_USER_NAME,
                    PronunciationServiceType.SERVICE_PASSWORD,
                )
                val url = if (isBeginnerModel) {
                    "$serverUrl$BEGINNER_PREDICT_PATH"
                } else {
                    "$serverUrl$PREDICT_PATH"
                }
                val okHttpClient = OkHttpClient.Builder()
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(2, TimeUnit.MINUTES)
                    .writeTimeout(2, TimeUnit.MINUTES)
                    .build()
                val request = Request.Builder()
                    .url(url)
                    .addHeader(HttpHeaders.AUTHORIZATION, credential)
                    .post(requestBody)
                    .build()
                val response = okHttpClient.newCall(request).execute()
                if (!response.isSuccessful) {
                    throw Exception(response.message)
                }
                Gson().fromJson(response.body?.string(), PronunciationResponse::class.java)
            }
            if (!waitingForRecognitionResult) return
            withContext(Dispatchers.Main) {
                listener?.pronunciationOnRecognized(responseResult, preparedFilepath)
            }
        } catch (e: Exception) {
            if (!waitingForRecognitionResult) return
            withContext(Dispatchers.Main) {
                listener?.pronunciationOnError(e)
            }
        }
    }

    override fun cancel() {
        waitingForRecognitionResult = false
    }

    override fun setListener(listener: PronunciationServiceType.PronunciationListener) {
        this.listener = listener
    }

    override fun setIsBeginnerModel(value: Boolean) {
        isBeginnerModel = value
    }

    private companion object {
        // Inferred from PronunciationResponse.pred field + bytecode coroutine structure.
        private const val PREDICT_PATH = "/predict"
        private const val BEGINNER_PREDICT_PATH = "/predict_beginner"
    }
}
