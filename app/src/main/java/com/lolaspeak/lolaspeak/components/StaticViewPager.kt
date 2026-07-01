package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.viewpager.widget.PagerAdapter
import com.lolaspeak.lolaspeak.extensions.isRtl

class StaticViewPager @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : RtlViewPager(context, attrs) {

    override fun onInterceptTouchEvent(ev: MotionEvent?): Boolean = false

    override fun onTouchEvent(ev: MotionEvent?): Boolean = false

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        val childrenCount = childCount
        offscreenPageLimit = childrenCount - 1
        adapter = object : PagerAdapter() {
            override fun destroyItem(container: ViewGroup, position: Int, `object`: Any) = Unit

            override fun isViewFromObject(arg0: View, arg1: Any): Boolean = arg0 === arg1

            override fun instantiateItem(container: ViewGroup, position: Int): Any {
                var adjustedPosition = position
                if (resources.isRtl) {
                    adjustedPosition = childrenCount - 1 - position
                }
                return container.getChildAt(adjustedPosition)
            }

            override fun getCount(): Int = childrenCount
        }
        currentItem = 0
    }
}
