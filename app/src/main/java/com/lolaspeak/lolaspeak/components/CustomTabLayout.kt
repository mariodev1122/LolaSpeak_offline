package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.annotation.LayoutRes
import com.lolaspeak.lolaspeak.R

class CustomTabLayout @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr) {

    data class TabItem(
        val title: String = "",
        val iconNormal: Int = 0,
        val iconSelected: Int = 0,
        val tag: Any? = null,
        val alphaNormal: Float = 1f,
        val alphaSelected: Float = 1f,
    )

    val tabViews: MutableList<View> = mutableListOf()
    private val tabs: MutableList<TabItem> = mutableListOf()

    private var selectedTab = 0
    private var onTabSelectedListener: ((position: Int, tab: TabItem) -> Unit)? = null
    private var onSelectedTabClickListener: ((position: Int, tab: TabItem) -> Unit)? = null

    private var tabItemLayoutRes = R.layout.ai_tab_layout_item
    private var tabIndicatorLayoutRes = R.layout.ai_tab_layout_indicator
    private var indicatorView: View? = null
    private val tabContainer: LinearLayout

    init {
        tabContainer = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            layoutParams = LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT)
        }
        addView(tabContainer)

        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.CustomTabLayout)
        try {
            tabItemLayoutRes = typedArray.getResourceId(
                R.styleable.CustomTabLayout_tabItemLayout,
                R.layout.ai_tab_layout_item,
            )
            tabIndicatorLayoutRes = typedArray.getResourceId(
                R.styleable.CustomTabLayout_tabIndicatorLayout,
                R.layout.ai_tab_layout_indicator,
            )
        } finally {
            typedArray.recycle()
        }
    }

    override fun onFinishInflate() {
        super.onFinishInflate()
        val tabItems = ArrayList<View>()
        for (i in 0 until childCount) {
            val child = getChildAt(i)
            if (child is CustomTabItem) {
                tabItems.add(child)
            }
        }
        for (tabItem in tabItems) {
            removeView(tabItem)
        }
        for (tabItem in tabItems) {
            addTab((tabItem as CustomTabItem).toTabItemData())
        }
    }

    fun setTabItemLayout(@LayoutRes layoutRes: Int) {
        tabItemLayoutRes = layoutRes
        refreshTabs()
    }

    fun setTabIndicatorLayout(@LayoutRes layoutRes: Int) {
        tabIndicatorLayoutRes = layoutRes
        refreshIndicator()
    }

    fun addTab(tab: TabItem) {
        tabs.add(tab)
        addTabView(tab, tabs.lastIndex)
    }

    fun addTabs(tabList: List<TabItem>) {
        tabList.forEach { addTab(it) }
    }

    fun setOnTabSelectedListener(listener: (position: Int, tab: TabItem) -> Unit) {
        onTabSelectedListener = listener
    }

    fun setOnSelectedTabClickListener(listener: (position: Int, tab: TabItem) -> Unit) {
        onSelectedTabClickListener = listener
    }

    @JvmOverloads
    fun selectTab(position: Int, animate: Boolean = true, withListener: Boolean = true) {
        if (position < 0 || position >= tabs.size || position == selectedTab) {
            return
        }
        updateTabSelection(selectedTab, false)
        selectedTab = position
        updateTabSelection(position, true)
        moveIndicator(position, animate)
        if (withListener) {
            onTabSelectedListener?.invoke(position, tabs[position])
        }
    }

    fun getCurrentTab(): Int = selectedTab

    override fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {
        super.onLayout(changed, left, top, right, bottom)
        if (changed && tabs.isNotEmpty() && tabViews.isNotEmpty()) {
            setupIndicator()
        }
    }

    private fun addTabView(tab: TabItem, position: Int) {
        val tabView = LayoutInflater.from(context)
            .inflate(tabItemLayoutRes, tabContainer, false)
        tabView.findViewById<TextView>(R.id.tabTitle)?.text = tab.title
        tabView.findViewById<ImageView>(R.id.tabIcon)?.apply {
            if (tab.iconNormal != 0) {
                setImageResource(tab.iconNormal)
                visibility = VISIBLE
            } else {
                visibility = GONE
            }
        }
        (tabView.layoutParams as LinearLayout.LayoutParams).weight = 1f
        tabView.setOnClickListener {
            if (position == selectedTab) {
                onSelectedTabClickListener?.invoke(position, tabs[position])
            } else {
                selectTab(position)
            }
        }
        tabViews.add(tabView)
        tabContainer.addView(tabView)
        updateTabSelection(position, position == selectedTab)
    }

    private fun setupIndicator() {
        if (indicatorView == null && tabs.isNotEmpty() && tabViews.isNotEmpty()) {
            indicatorView = LayoutInflater.from(context)
                .inflate(tabIndicatorLayoutRes, this, false)
                ?.also { indicator ->
                    indicator.visibility = INVISIBLE
                    addView(indicator, 0)
                }
        }

        val indicator = indicatorView ?: return
        if (tabViews.isEmpty() || tabViews[0].width <= 0) {
            return
        }
        val selectedTabView = tabViews.getOrNull(selectedTab) ?: return
        if (selectedTabView.width <= 0 || selectedTabView.height <= 0) {
            return
        }

        indicator.layoutParams = indicator.layoutParams.apply {
            width = selectedTabView.width
            height = selectedTabView.height
        }
        indicator.animate()
            .x(tabContainer.x + selectedTabView.x)
            .y(tabContainer.y + selectedTabView.y)
            .setDuration(0)
            .withEndAction { indicator.visibility = VISIBLE }
            .start()
    }

    private fun updateTabSelection(position: Int, isSelected: Boolean) {
        if (position < 0 || position >= tabViews.size) {
            return
        }
        val tabView = tabViews[position]
        val tabItem = tabs[position]
        tabView.isSelected = isSelected
        tabView.alpha = if (isSelected) tabItem.alphaSelected else tabItem.alphaNormal
        tabView.findViewById<ImageView>(R.id.tabIcon)?.apply {
            when {
                isSelected && tabItem.iconSelected != 0 -> {
                    setImageResource(tabItem.iconSelected)
                    visibility = VISIBLE
                }

                tabItem.iconNormal != 0 -> {
                    setImageResource(tabItem.iconNormal)
                    visibility = VISIBLE
                }

                else -> visibility = GONE
            }
            this.isSelected = isSelected
        }
        tabView.findViewById<TextView>(R.id.tabTitle)?.isSelected = isSelected
    }

    private fun moveIndicator(position: Int, animate: Boolean) {
        val indicator = indicatorView ?: return
        if (position < 0 || position >= tabViews.size) {
            return
        }
        val tabView = tabViews[position]
        if (tabView.width <= 0 || tabView.height <= 0) {
            return
        }

        indicator.layoutParams = indicator.layoutParams.apply {
            width = tabView.width
            height = tabView.height
        }
        val x = tabContainer.x + tabView.x
        val y = tabContainer.y + tabView.y
        if (animate) {
            indicator.animate().x(x).y(y).setDuration(200).start()
        } else {
            indicator.x = x
            indicator.y = y
        }
    }

    private fun refreshTabs() {
        tabViews.clear()
        tabContainer.removeAllViews()
        tabs.forEachIndexed { index, tab -> addTabView(tab, index) }
    }

    private fun refreshIndicator() {
        indicatorView?.let { removeView(it) }
        indicatorView = null
        if (tabs.isNotEmpty()) {
            setupIndicator()
        }
    }
}
