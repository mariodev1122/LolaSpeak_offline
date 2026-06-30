package com.aitsuki.swipe

import android.content.Context
import android.util.AttributeSet
import android.widget.FrameLayout

class SwipeLayout @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr) {

    fun openEndMenu(animated: Boolean) = Unit
}
