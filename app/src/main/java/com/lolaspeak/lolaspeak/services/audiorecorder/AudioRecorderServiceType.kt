package com.lolaspeak.lolaspeak.services.audiorecorder

interface AudioRecorderServiceType {

    fun setListener(callback: Callback)

    fun initialize()

    fun start(startOfSpeechTimeout: Long, endOfSpeechTimeout: Long, wholeSpeechTimeout: Long)

    fun stop()

    fun cancel()

    fun release()

    fun getWavData(): ByteArray

    interface Callback {
        fun onRecordingFinished(): Unit
        fun onSlidingWindowResult(floatWindow: Array<Float>): Unit
        fun onUserIsSpeaking(isSpeaking: Boolean): Unit
        fun onUserSpeechAmplitude(amplitude: Int): Unit
    }
}
