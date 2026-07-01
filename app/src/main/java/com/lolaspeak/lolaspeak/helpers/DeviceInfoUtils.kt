package com.lolaspeak.lolaspeak.helpers

import android.content.Context
import android.graphics.PointF
import android.graphics.Rect
import android.net.ConnectivityManager
import android.os.Build
import android.util.DisplayMetrics
import android.view.WindowManager
import java.io.File

class DeviceInfoUtils(private val context: Context) {
    fun hasHdrSupport(): Boolean =
        try {
            val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
            windowManager.defaultDisplay.hdrCapabilities.supportedHdrTypes.isNotEmpty()
        } catch (_: Exception) {
            false
        }

    fun getScreenDiagonalInInches(): Float =
        try {
            val screenSize = getScreenSizeInInches()
            kotlin.math.sqrt(screenSize.x * screenSize.x + screenSize.y * screenSize.y)
        } catch (_: Exception) {
            0f
        }

    fun getScreenSizeInInches(): PointF =
        try {
            val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
            val displayMetrics = DisplayMetrics()
            val (widthPixels, heightPixels) = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                val bounds = windowManager.currentWindowMetrics.bounds
                context.display?.getRealMetrics(displayMetrics)
                bounds.width() to bounds.height()
            } else {
                @Suppress("DEPRECATION")
                windowManager.defaultDisplay.getMetrics(displayMetrics)
                displayMetrics.widthPixels to displayMetrics.heightPixels
            }
            PointF(
                widthPixels / displayMetrics.xdpi,
                heightPixels / displayMetrics.ydpi,
            )
        } catch (_: Exception) {
            PointF()
        }

    fun getCpuCoresInfo(): List<Int> {
        val cores = mutableListOf<Int>()
        var index = 0
        while (true) {
            val file = File("/sys/devices/system/cpu/cpu$index/cpufreq/cpuinfo_max_freq")
            if (!file.exists()) {
                return cores
            }
            try {
                file.readText().trim().toIntOrNull()?.let(cores::add)
            } catch (_: Exception) {
            }
            index++
        }
    }

    fun getNetworkType(): String =
        try {
            val connectivityManager =
                context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
            val networkCapabilities = connectivityManager.activeNetwork?.let {
                connectivityManager.getNetworkCapabilities(it)
            } ?: return ""
            when {
                networkCapabilities.hasTransport(android.net.NetworkCapabilities.TRANSPORT_WIFI) -> "WIFI"
                networkCapabilities.hasTransport(android.net.NetworkCapabilities.TRANSPORT_CELLULAR) -> "MOBILE"
                else -> ""
            }
        } catch (_: Exception) {
            ""
        }
}
