package com.lolaspeak.lolaspeak.listeners

import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.View

abstract class DoubleClickListener : View.OnClickListener {
    private val doubleClickQualificationSpanInMillis = 300L
    private var timestampLastClick = 0L
    private var waitingForSecond = false
    private val handler = Handler(Looper.getMainLooper())

    abstract fun onDoubleClick()
    abstract fun onSingleClick()

    override fun onClick(view: View) {
        if (SystemClock.elapsedRealtime() - timestampLastClick < doubleClickQualificationSpanInMillis) {
            waitingForSecond = false
            handler.removeCallbacksAndMessages(null)
            onDoubleClick()
        } else {
            waitingForSecond = true
            handler.postDelayed({
                if (waitingForSecond) {
                    onSingleClick()
                }
                waitingForSecond = false
            }, doubleClickQualificationSpanInMillis + 5L)
        }
        timestampLastClick = SystemClock.elapsedRealtime()
    }
}
