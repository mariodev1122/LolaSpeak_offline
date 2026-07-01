package com.lolaspeak.lolaspeak.helpers

import android.content.Context
import org.vosk.Model
import org.vosk.android.StorageService
import java.io.IOException

object VoskModelHelper {
    @JvmField
    var recognitionModel: Model? = null

    @JvmOverloads
    fun initModel(context: Context, onError: ((IOException) -> Unit)? = null) {
        if (recognitionModel != null) {
            return
        }
        StorageService.unpack(
            context,
            "model-en-us",
            "model",
            { model -> recognitionModel = model as Model },
            { exception ->
                onError?.invoke(exception as IOException)
            },
        )
    }
}
