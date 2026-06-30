package com.lolaspeak.lolaspeak.helpers

import android.view.View
import androidx.recyclerview.widget.RecyclerView

object RecyclerViewCollapsingHeaderHelper {

    private enum class MovementDirection {
        DOWN,
        UP,
        NONE,
    }

    @JvmOverloads
    fun setup(
        recyclerView: RecyclerView,
        expandedHeader: View,
        collapsedHeader: View,
        collapsedTriggerHeight: Int? = null,
    ) {
        if (collapsedHeader.isLaidOut && !collapsedHeader.isLayoutRequested) {
            collapsedHeader.translationY = -collapsedHeader.height.toFloat()
        } else {
            collapsedHeader.addOnLayoutChangeListener(
                object : View.OnLayoutChangeListener {
                    override fun onLayoutChange(
                        view: View,
                        left: Int,
                        top: Int,
                        right: Int,
                        bottom: Int,
                        oldLeft: Int,
                        oldTop: Int,
                        oldRight: Int,
                        oldBottom: Int,
                    ) {
                        view.removeOnLayoutChangeListener(this)
                        collapsedHeader.translationY = -view.height.toFloat()
                    }
                },
            )
        }

        recyclerView.addOnScrollListener(
            object : RecyclerView.OnScrollListener() {
                private var movementDirection = MovementDirection.NONE
                private var totalDy = 0f

                override fun onScrolled(rv: RecyclerView, dx: Int, dy: Int) {
                    totalDy += dy
                    val expandedHeight = expandedHeader.height.toFloat()
                    val collapsedHeight = collapsedHeader.height.toFloat()
                    val triggerHeight = expandedHeight - (collapsedTriggerHeight?.toFloat() ?: collapsedHeight)

                    if (expandedHeight == 0f || collapsedHeight == 0f) {
                        return
                    }

                    if (totalDy >= triggerHeight) {
                        if (movementDirection != MovementDirection.DOWN) {
                            movementDirection = MovementDirection.DOWN
                            collapsedHeader.animate().cancel()
                            collapsedHeader.animate()
                                .setDuration(300L)
                                .translationY(0f)
                                .withEndAction { movementDirection = MovementDirection.NONE }
                                .withLayer()
                                .start()
                        }
                    } else if (movementDirection != MovementDirection.UP) {
                        movementDirection = MovementDirection.UP
                        collapsedHeader.animate()
                            .setDuration(300L)
                            .translationY(-collapsedHeight)
                            .withEndAction { movementDirection = MovementDirection.NONE }
                            .withLayer()
                            .start()
                    }

                    expandedHeader.translationY = if (totalDy >= expandedHeight) {
                        -expandedHeight
                    } else {
                        -totalDy
                    }
                }
            },
        )
    }
}
