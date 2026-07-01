package com.lolaspeak.lolaspeak.listeners

import android.content.Context
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.View
import kotlin.math.abs

open class OnSwipeTouchListener(context: Context) : View.OnTouchListener {
    private val gestureDetector = GestureDetector(context, GestureListener())

    open fun onSingleTap(motionEvent: MotionEvent) = Unit
    open fun onSwipeBottom() = Unit
    open fun onSwipeLeft() = Unit
    open fun onSwipeRight() = Unit
    open fun onSwipeTop() = Unit

    override fun onTouch(view: View, motionEvent: MotionEvent): Boolean =
        gestureDetector.onTouchEvent(motionEvent)

    private inner class GestureListener : GestureDetector.SimpleOnGestureListener() {
        override fun onDown(motionEvent: MotionEvent): Boolean = true

        override fun onSingleTapUp(motionEvent: MotionEvent): Boolean {
            onSingleTap(motionEvent)
            return true
        }

        override fun onFling(
            e1: MotionEvent?,
            e2: MotionEvent,
            velocityX: Float,
            velocityY: Float,
        ): Boolean {
            if (e1 == null) {
                return false
            }
            return try {
                val deltaY = e2.y - e1.y
                val deltaX = e2.x - e1.x
                if (abs(deltaX) > abs(deltaY)) {
                    if (abs(deltaX) <= SWIPE_THRESHOLD || abs(velocityX) <= SWIPE_VELOCITY_THRESHOLD) {
                        return false
                    }
                    if (deltaX > 0) {
                        onSwipeRight()
                    } else {
                        onSwipeLeft()
                    }
                    true
                } else {
                    if (abs(deltaY) <= SWIPE_THRESHOLD || abs(velocityY) <= SWIPE_VELOCITY_THRESHOLD) {
                        return false
                    }
                    if (deltaY > 0) {
                        onSwipeBottom()
                    } else {
                        onSwipeTop()
                    }
                    true
                }
            } catch (_: Exception) {
                false
            }
        }
    }

    private companion object {
        const val SWIPE_THRESHOLD = 100
        const val SWIPE_VELOCITY_THRESHOLD = 100
    }
}
