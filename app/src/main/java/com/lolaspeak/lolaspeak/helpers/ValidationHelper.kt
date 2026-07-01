package com.lolaspeak.lolaspeak.helpers

import android.util.Patterns

object ValidationHelper {
    fun isValidEmail(email: String): Boolean =
        email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
}
