package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.DisplayMetrics
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.LinearSnapHelper
import androidx.recyclerview.widget.RecyclerView
import kotlin.math.abs
import kotlin.math.min

class SliderLayoutManager(
    context: Context?,
    private val onItemSelected: (Int) -> Unit,
) : LinearLayoutManager(context) {

    private lateinit var recyclerView: RecyclerView
    private var lastSelectedPosition = -1

    init {
        orientation = HORIZONTAL
    }

    override fun onAttachedToWindow(view: RecyclerView) {
        super.onAttachedToWindow(view)
        recyclerView = view
        LinearSnapHelper().attachToRecyclerView(recyclerView)
    }

    override fun onLayoutChildren(recycler: RecyclerView.Recycler?, state: RecyclerView.State) {
        super.onLayoutChildren(recycler, state)
        scaleDownView()
    }

    override fun scrollHorizontallyBy(
        dx: Int,
        recycler: RecyclerView.Recycler?,
        state: RecyclerView.State,
    ): Int {
        if (orientation != HORIZONTAL) {
            return 0
        }
        val scrolled = super.scrollHorizontallyBy(dx, recycler, state)
        scaleDownView()
        return scrolled
    }

    private fun scaleDownView() {
        val centerX = width / 2f
        val maxDistance = 0.95f * centerX
        for (i in 0 until childCount) {
            val child = getChildAt(i) ?: return
            val childCenter = (getDecoratedLeft(child) + getDecoratedRight(child)) / 2f
            val distance = abs(centerX - childCenter)
            val normalized = min(maxDistance, distance) / maxDistance
            child.scaleX = 1f - normalized
            child.scaleY = 1f - normalized * 0.4f
            child.alpha = 1f - normalized
        }
    }

    override fun onScrollStateChanged(state: Int) {
        super.onScrollStateChanged(state)
        if (state != RecyclerView.SCROLL_STATE_IDLE) {
            return
        }
        val centerX = recyclerViewCenterX
        var closestDistance = recyclerView.width
        var closestPosition = -1
        for (i in 0 until recyclerView.childCount) {
            val child = recyclerView.getChildAt(i)
            val childCenter = getDecoratedLeft(child) + (getDecoratedRight(child) - getDecoratedLeft(child)) / 2
            val distance = abs(childCenter - centerX)
            if (distance < closestDistance) {
                closestPosition = recyclerView.getChildLayoutPosition(child)
                closestDistance = distance
            }
        }
        if (lastSelectedPosition != closestPosition) {
            lastSelectedPosition = closestPosition
            onItemSelected(closestPosition)
        }
    }

    private val recyclerViewCenterX: Int
        get() = (recyclerView.right - recyclerView.left) / 2 + recyclerView.left

    override fun smoothScrollToPosition(
        recyclerView: RecyclerView,
        state: RecyclerView.State?,
        position: Int,
    ) {
        val linearSmoothScroller = object : LinearSmoothScroller(recyclerView.context) {
            override fun getHorizontalSnapPreference(): Int = SNAP_TO_START

            override fun calculateSpeedPerPixel(displayMetrics: DisplayMetrics): Float {
                return 100f / displayMetrics.densityDpi
            }
        }
        linearSmoothScroller.targetPosition = position
        startSmoothScroll(linearSmoothScroller)
    }
}
