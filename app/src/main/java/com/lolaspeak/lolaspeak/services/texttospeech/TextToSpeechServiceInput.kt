package com.lolaspeak.lolaspeak.services.texttospeech

import java.io.File

interface TextToSpeechServiceInput {

    suspend fun getAudioFile(text: String, voice: String): File?
}
