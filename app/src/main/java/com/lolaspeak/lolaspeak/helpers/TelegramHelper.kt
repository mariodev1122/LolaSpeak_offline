package com.lolaspeak.lolaspeak.helpers

import android.content.Context
import android.content.Intent
import android.net.Uri

class TelegramHelper private constructor() {
    companion object {
        fun displayTelegram(context: Context, src: String) {
            val intent = try {
                try {
                    context.packageManager.getPackageInfo("org.telegram.messenger", 0)
                } catch (_: Exception) {
                    context.packageManager.getPackageInfo("org.thunderdog.challegram", 0)
                }
                Intent(Intent.ACTION_VIEW, Uri.parse("tg://resolve?domain=$src"))
            } catch (_: Exception) {
                Intent(Intent.ACTION_VIEW, Uri.parse("https://www.telegram.me/$src"))
            }
            context.startActivity(intent)
        }
    }
}
