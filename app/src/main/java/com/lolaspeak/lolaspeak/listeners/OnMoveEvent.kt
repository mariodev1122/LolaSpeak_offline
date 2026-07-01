package com.lolaspeak.lolaspeak.listeners

import android.view.MotionEvent
import android.view.View

class OnMoveEvent(private val callback: Callback) : View.OnTouchListener {
    interface Callback {
        fun onMove(dx: Float, dy: Float)
        fun onMoveEnd(x: Float, y: Float)
    }

    private var startPositionX: Float? = null
    private var startPositionY: Float? = null

    fun breakMotion() {
        startPositionX = null
        startPositionY = null
    }

    override fun onTouch(view: View, motionEvent: MotionEvent): Boolean {
        when (motionEvent.action) {
            MotionEvent.ACTION_DOWN -> {
                startPositionY = motionEvent.y
                startPositionX = motionEvent.x
            }
            MotionEvent.ACTION_UP -> {
                startPositionY = null
                startPositionX = null
                callback.onMoveEnd(motionEvent.x, motionEvent.y)
            }
            MotionEvent.ACTION_MOVE -> {
                val startX = startPositionX
                val startY = startPositionY
                if (startX != null && startY != null) {
                    val x = motionEvent.x
                    val y = motionEvent.y
                    callback.onMove(startX - x, startY - y)
                    startPositionX = x
                    startPositionY = y
                }
            }
        }
        return true
    }
}
