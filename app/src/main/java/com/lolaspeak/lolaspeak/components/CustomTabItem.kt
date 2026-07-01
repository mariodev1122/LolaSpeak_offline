package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.view.View
import com.lolaspeak.lolaspeak.R

class CustomTabItem @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : View(context, attrs, defStyleAttr) {

    var tabTitle: String? = null
        private set
    var tabIconNormal: Int = 0
        private set
    var tabIconSelected: Int = 0
        private set
    var tabTag: String? = null
        private set
    var tabAlphaNormal: Float = 1f
        private set
    var tabAlphaSelected: Float = 1f
        private set

    init {
        context.obtainStyledAttributes(attrs, R.styleable.CustomTabItem, defStyleAttr, 0).apply {
            try {
                tabTitle = getString(R.styleable.CustomTabItem_tabText)
                tabIconNormal = getResourceId(R.styleable.CustomTabItem_tabIconNormal, 0)
                tabIconSelected = getResourceId(R.styleable.CustomTabItem_tabIconSelected, 0)
                tabTag = getString(R.styleable.CustomTabItem_tabTag)
                tabAlphaNormal = getFloat(R.styleable.CustomTabItem_tabAlphaNormal, 1f)
                tabAlphaSelected = getFloat(R.styleable.CustomTabItem_tabAlphaSelected, 1f)
            } finally {
                recycle()
            }
        }
        visibility = GONE
    }

    fun toTabItemData(): CustomTabLayout.TabItem {
        return CustomTabLayout.TabItem(
            title = tabTitle ?: "",
            iconNormal = tabIconNormal,
            iconSelected = tabIconSelected,
            tag = tabTag,
            alphaNormal = tabAlphaNormal,
            alphaSelected = tabAlphaSelected,
        )
    }
}
