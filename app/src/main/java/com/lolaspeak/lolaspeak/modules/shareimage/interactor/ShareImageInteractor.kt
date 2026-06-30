package com.lolaspeak.lolaspeak.modules.shareimage.interactor

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import com.arthenica.ffmpegkit.FFmpegKit
import com.arthenica.ffmpegkit.ReturnCode
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.extensions.copyRawFileToInternalStorage
import com.lolaspeak.lolaspeak.modules.shareimage.presenter.ShareImagePresenterInput
import java.io.File
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import okio.buffer
import okio.sink

class ShareImageInteractor(
    private val presenter: ShareImagePresenterInput,
    private val imageUrl: String,
    private val streakCount: String,
) : ShareImageInteractorInput, CoroutineScope by MainScope() {

    private var imageUri: Uri? = null

    override fun initialize(context: Context) {
        launch(Dispatchers.IO) {
            try {
                if (imageUrl.isNotEmpty()) {
                    imageUri = downloadImage(context, imageUrl)
                    if (imageUri != null) {
                        withContext(Dispatchers.Main) {
                            presenter.presentImage(imageUri!!)
                        }
                    } else {
                        close()
                    }
                } else if (streakCount.isNotEmpty()) {
                    val resultFile = File(context.filesDir, "achievement.jpg").apply { deleteOnExit() }
                    val fontFile = File.createTempFile("sfpro", ".ttf").apply { deleteOnExit() }
                    val imageFile = File.createTempFile("template_image", ".jpg").apply { deleteOnExit() }

                    val fontFileResult = context.copyRawFileToInternalStorage(
                        R.raw.sfpro_text_bold,
                        fontFile.absolutePath,
                    )
                    val imageFileResult = context.copyRawFileToInternalStorage(
                        R.raw.streak_image,
                        imageFile.absolutePath,
                    )

                    if (fontFileResult && imageFileResult) {
                        val command = buildString {
                            append("-i ${imageFile.absolutePath}")
                            append(" -vf drawtext=text='$streakCount':fontfile=${fontFile.absolutePath}")
                            append(":fontcolor=white:fontsize=168:x=72:y=210: -y ${resultFile.absolutePath}")
                        }
                        val session = FFmpegKit.execute(command)
                        if (ReturnCode.isSuccess(session.returnCode)) {
                            imageUri = FileProvider.getUriForFile(context, context.packageName, resultFile)
                            withContext(Dispatchers.Main) {
                                presenter.presentImage(imageUri!!)
                            }
                        } else {
                            close()
                        }
                    } else {
                        close()
                    }
                } else {
                    close()
                }
            } catch (_: Exception) {
                close()
            }
        }
    }

    override fun requestShareImage() {
        imageUri?.let { presenter.presentShareImage(it) }
    }

    private fun downloadImage(context: Context, url: String): Uri? {
        return try {
            val file = File(context.filesDir, "achievement.webp").apply { deleteOnExit() }
            val body = OkHttpClient().newCall(Request.Builder().url(url).build()).execute().body
            body?.source()?.use { source ->
                file.sink().buffer().use { sink -> sink.writeAll(source) }
            }
            FileProvider.getUriForFile(context, context.packageName, file)
        } catch (_: Exception) {
            null
        }
    }

    override fun close() {
        presenter.close()
    }
}
