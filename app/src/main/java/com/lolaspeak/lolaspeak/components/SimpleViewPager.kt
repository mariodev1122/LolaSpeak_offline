package com.lolaspeak.lolaspeak.components

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.widget.FrameLayout

abstract class SimpleViewPager<T> @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr) {

    private var currentItemIndex: Int = 0
    private var items: List<T> = emptyList()
    private var currentView: View? = null

    protected abstract val itemBinder: (T, Context) -> View

    fun setItems(data: List<T>) {
        items = data
        if (data.isEmpty()) {
            currentItemIndex = 0
            removeAllViews()
            currentView = null
            return
        }
        val currentItem = items.getOrNull(currentItemIndex)
        val newIndex = if (currentItem != null) {
            data.indexOf(currentItem).takeIf { it >= 0 } ?: 0
        } else {
            0
        }
        currentItemIndex = newIndex
        displayItem(newIndex, animate = false, toLeft = false)
    }

    fun nextItem() {
        if (items.isEmpty()) {
            return
        }
        displayItem((currentItemIndex + 1) % items.size, animate = true, toLeft = false)
    }

    fun previousItem() {
        if (items.isEmpty()) {
            return
        }
        val index = if (currentItemIndex - 1 < 0) items.size else currentItemIndex
        displayItem(index - 1, animate = true, toLeft = true)
    }

    private fun displayItem(index: Int, animate: Boolean, toLeft: Boolean) {
        val view = itemBinder(items[index], context)
        addView(view)
        val oldView = currentView
        if (animate && oldView != null) {
            animateTransition(oldView, view, toLeft)
        } else {
            removeAllViews()
            addView(view)
        }
        currentView = view
        currentItemIndex = index
    }

    private fun animateTransition(oldView: View, newView: View, toLeft: Boolean) {
        var slideLeft = toLeft
        if (resources.configuration.layoutDirection == LAYOUT_DIRECTION_RTL) {
            slideLeft = !slideLeft
        }
        val width = if (slideLeft) -getWidth().toFloat() else getWidth().toFloat()
        newView.translationX = width
        AnimatorSet().apply {
            playTogether(
                ObjectAnimator.ofFloat(oldView, "translationX", 0f, -width),
                ObjectAnimator.ofFloat(newView, "translationX", width, 0f),
            )
            duration = 200L
            addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    removeView(oldView)
                }
            })
            start()
        }
    }
}
