package com.lolaspeak.lolaspeak.services.recognizer

interface RecognizerInput {

    interface Callback {
        fun onError(error: String)
        fun onFileRecorded(index: Int, filepath: String)
        fun onFinalResult(index: Int, hypothesis: String)
        fun onRecognitionStart()
        fun onRecognized(index: Int, hypothesis: String)
        fun onUserIsSpeaking(isSpeaking: Boolean)
        fun onUserSpeechAmplitude(amplitude: Int)
    }

    fun start(fileName: String, index: Int, rateIsSlower: Boolean, phrase: String)
    fun start(phraseId: Int, phrase: String, phraseTimeout: Long, endOfSpeechTimeout: Long, withRecognition: Boolean)
    fun stop()
    fun cancel()
    fun destroy()
    fun setListener(callback: Callback)
}
