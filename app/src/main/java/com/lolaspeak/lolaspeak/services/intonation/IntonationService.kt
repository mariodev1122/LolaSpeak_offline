package com.lolaspeak.lolaspeak.services.intonation

import com.google.common.net.HttpHeaders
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
import okio.buffer
import okio.sink

class IntonationService : IntonationServiceType, CoroutineScope by kotlinx.coroutines.MainScope() {

    private var listener: IntonationServiceType.IntonationListener? = null

    override fun setListener(listener: IntonationServiceType.IntonationListener) {
        this.listener = listener
    }

    override fun recognize(filepath: String, target: String) {
        val preparedFilepath = filepath.replace(".wav", "-prepared.wav")
        val exe = " -i $filepath -ar 16000 -b:a 16k -ac 1 -y $preparedFilepath"
        launch(Dispatchers.IO) {
            com.arthenica.ffmpegkit.FFmpegKit.execute(exe)
            startIntonationRecognition(preparedFilepath, target)
        }
    }

    private suspend fun startIntonationRecognition(preparedFilepath: String, target: String) {
        try {
            val response = withContext(Dispatchers.IO) {
                val preparedFile = File(preparedFilepath)
                val staging = File(preparedFile.parentFile, preparedFile.name)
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
                    IntonationServiceType.SERVICE_USER_NAME,
                    IntonationServiceType.SERVICE_PASSWORD,
                )
                val okHttpClient = OkHttpClient.Builder()
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(2, TimeUnit.MINUTES)
                    .writeTimeout(2, TimeUnit.MINUTES)
                    .build()
                val request = Request.Builder()
                    .url(IntonationServiceType.SERVICE_PATH)
                    .addHeader(HttpHeaders.AUTHORIZATION, credential)
                    .post(requestBody)
                    .build()
                okHttpClient.newCall(request).execute()
            }
            if (!response.isSuccessful) {
                withContext(Dispatchers.Main) {
                    listener?.onError(Exception(response.message))
                }
                return
            }
            val resultFile = withContext(Dispatchers.IO) {
                val file = File(preparedFilepath.replace("-prepared.wav", "-intonation.png"))
                response.body?.source()?.use { source ->
                    file.sink().buffer().use { sink ->
                        sink.writeAll(source)
                    }
                } ?: throw Exception("Empty response body")
                file
            }
            withContext(Dispatchers.Main) {
                listener?.onRecognized(resultFile.absolutePath)
            }
        } catch (e: Exception) {
            withContext(Dispatchers.Main) {
                listener?.onError(e)
            }
        }
    }
}
