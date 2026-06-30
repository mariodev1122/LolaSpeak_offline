package com.lolaspeak.lolaspeak.components

import android.view.View
import android.view.ViewGroup
import androidx.viewpager.widget.PagerAdapter

class ViewPagerAdapter(
    private val pages: List<View>,
    private val isRtl: Boolean,
) : PagerAdapter() {

    override fun instantiateItem(container: ViewGroup, position: Int): Any {
        var index = position
        if (isRtl) {
            index = pages.size - 1 - position
        }
        val view = pages[index]
        container.addView(view)
        return view
    }

    override fun isViewFromObject(arg0: View, arg1: Any): Boolean = arg0 === arg1

    override fun getCount(): Int = pages.size

    override fun destroyItem(container: ViewGroup, position: Int, `object`: Any) {
        container.removeView(`object` as View)
    }
}
