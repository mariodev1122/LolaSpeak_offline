package com.lolaspeak.lolaspeak.listeners

import android.content.Context
import android.view.MotionEvent
import android.view.View
import android.view.ViewConfiguration
import kotlin.math.abs

class TouchClickListener(
    context: Context,
    private val onTouch: (MotionEvent) -> Unit,
    private val onClick: () -> Unit,
) : View.OnTouchListener {
    private val clickTimeThreshold = 100L
    private val clickPositionThreshold = ViewConfiguration.get(context).scaledTouchSlop
    private var startX = 0f
    private var startY = 0f

    override fun onTouch(view: View, motionEvent: MotionEvent): Boolean {
        onTouch(motionEvent)
        when (motionEvent.action) {
            MotionEvent.ACTION_DOWN -> {
                startX = motionEvent.x
                startY = motionEvent.y
            }
            MotionEvent.ACTION_UP -> {
                if (isAClick(motionEvent)) {
                    onClick()
                }
            }
        }
        return true
    }

    private fun isAClick(event: MotionEvent): Boolean {
        if (event.eventTime - event.downTime < clickTimeThreshold) {
            return true
        }
        return abs(event.x - startX) < clickPositionThreshold &&
            abs(event.y - startY) < clickPositionThreshold
    }
}
