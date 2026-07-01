package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import androidx.viewpager.widget.ViewPager
import com.lolaspeak.lolaspeak.extensions.isRtl

open class RtlViewPager @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : ViewPager(context, attrs) {

    override fun setCurrentItem(item: Int) {
        var adjustedItem = item
        if (resources.isRtl) {
            adjustedItem = childCount - 1 - item
        }
        super.setCurrentItem(adjustedItem)
    }

    override fun setCurrentItem(item: Int, smoothScroll: Boolean) {
        var adjustedItem = item
        if (resources.isRtl) {
            adjustedItem = childCount - 1 - item
        }
        super.setCurrentItem(adjustedItem, smoothScroll)
    }
}
