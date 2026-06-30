package com.lolaspeak.lolaspeak.services.intonation

interface IntonationServiceType {

    fun setListener(listener: IntonationListener)

    fun recognize(filepath: String, target: String)

    interface IntonationListener {
        fun onError(exception: Exception)
        fun onRecognized(resultFilePath: String)
    }

    companion object {
        const val SERVICE_PATH = "http://178.128.143.1:8000/intonations/"
        const val SERVICE_USER_NAME = "intonation-user-01"
        const val SERVICE_PASSWORD = "i-ntonation-u-pswd-707"
    }
}
