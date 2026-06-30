package com.lolaspeak.lolaspeak.services.linking

import com.lolaspeak.lolaspeak.services.linking.model.LinkingResponse

interface LinkingServiceType {

    fun setListener(listener: LinkingListener)

    fun recognize(filepath: String)

    interface LinkingListener {
        fun onError(exception: Exception)
        fun onRecognized(response: LinkingResponse)
    }

    companion object {
        const val SERVICE_PATH = "http://157.245.24.198:81/linking"
        const val SERVICE_USER_NAME = "ipa-recognizer-user"
        const val SERVICE_PASSWORD = "ip@-r3c0gn!z3r-p\$\$swd"
    }
}
