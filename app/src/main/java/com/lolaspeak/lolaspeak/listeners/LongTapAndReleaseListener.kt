package com.lolaspeak.lolaspeak.listeners

import android.os.Handler
import android.os.Looper
import android.view.MotionEvent
import android.view.View

abstract class LongTapAndReleaseListener : View.OnTouchListener {
    private val clickThreshold = 200L
    private val handler = Handler(Looper.getMainLooper())

    abstract fun onActionStart()
    abstract fun onActionEnd()

    override fun onTouch(view: View, event: MotionEvent): Boolean {
        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                handler.removeCallbacksAndMessages(null)
                handler.postDelayed({ onActionStart() }, clickThreshold)
            }
            MotionEvent.ACTION_UP -> {
                if (isAClick(event)) {
                    handler.removeCallbacksAndMessages(null)
                    view.performClick()
                } else {
                    onActionEnd()
                }
            }
        }
        return true
    }

    private fun isAClick(event: MotionEvent): Boolean =
        event.eventTime - event.downTime < clickThreshold
}
