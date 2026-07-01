package com.lolaspeak.lolaspeak.networking

import android.net.Uri
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import java.io.File

object UploadService {
    val INSTANCE: UploadService get() = this

    suspend fun uploadFile(sourcePath: String, destinationPath: String): String? =
        try {
            val staging = FirebaseStorage.getInstance().reference.child(destinationPath)
            staging.putFile(Uri.fromFile(File(sourcePath))).await()
            staging.downloadUrl.await().toString()
        } catch (_: Exception) {
            null
        }
}
