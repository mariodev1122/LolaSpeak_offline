package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import android.view.ViewConfiguration
import android.widget.FrameLayout
import androidx.viewpager2.widget.ViewPager2
import kotlin.math.abs
import kotlin.math.sign

open class NestedScrollableHost @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : FrameLayout(context, attrs) {

    private var touchSlop: Int = ViewConfiguration.get(context).scaledTouchSlop
    private var initialX: Float = 0f
    private var initialY: Float = 0f

    private val parentViewPager: ViewPager2?
        get() {
            var view: View? = this
            while (view != null && view !is ViewPager2) {
                view = view.parent as? View
            }
            return view as? ViewPager2
        }

    private val scrollableChild: View?
        get() = if (childCount > 0) getChildAt(0) else null

    private fun canChildScroll(orientation: Int, delta: Float): Boolean {
        val direction = -delta.sign.toInt()
        return when (orientation) {
            ViewPager2.ORIENTATION_HORIZONTAL ->
                scrollableChild?.canScrollHorizontally(direction) == true
            ViewPager2.ORIENTATION_VERTICAL ->
                scrollableChild?.canScrollVertically(direction) == true
            else -> throw IllegalArgumentException()
        }
    }

    override fun onInterceptTouchEvent(e: MotionEvent): Boolean {
        handleInterceptTouchEvent(e)
        return super.onInterceptTouchEvent(e)
    }

    private fun handleInterceptTouchEvent(e: MotionEvent) {
        val viewPager = parentViewPager ?: return
        val orientation = viewPager.orientation
        if (!canChildScroll(orientation, -1f) && !canChildScroll(orientation, 1f)) {
            return
        }
        when (e.action) {
            MotionEvent.ACTION_DOWN -> {
                initialX = e.x
                initialY = e.y
                parent.requestDisallowInterceptTouchEvent(true)
            }
            MotionEvent.ACTION_MOVE -> {
                val dx = e.x - initialX
                val dy = e.y - initialY
                val isHorizontal = orientation == ViewPager2.ORIENTATION_HORIZONTAL
                val scaledDx = abs(dx) * if (isHorizontal) 0.5f else 1f
                val scaledDy = abs(dy) * if (isHorizontal) 1f else 0.5f
                if (scaledDx > touchSlop || scaledDy > touchSlop) {
                    if (isHorizontal == (scaledDy > scaledDx)) {
                        parent.requestDisallowInterceptTouchEvent(false)
                    } else {
                        val delta = if (isHorizontal) dx else dy
                        if (canChildScroll(orientation, delta)) {
                            parent.requestDisallowInterceptTouchEvent(true)
                        }
                    }
                }
            }
        }
    }
}
