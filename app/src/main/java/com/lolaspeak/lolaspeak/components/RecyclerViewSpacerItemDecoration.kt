package com.lolaspeak.lolaspeak.components

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.extensions.isRtl

class RecyclerViewSpacerItemDecoration @JvmOverloads constructor(
    private val verticalSpacing: Int = 0,
    private val horizontalSpacing: Int = 0,
    private val skipFirstItem: Boolean = false,
) : RecyclerView.ItemDecoration() {

    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State,
    ) {
        super.getItemOffsets(outRect, view, parent, state)
        val itemCount = parent.adapter?.itemCount ?: 0
        val position = parent.getChildAdapterPosition(view)
        if (position != itemCount - 1) {
            if (skipFirstItem && position == 0) {
                return
            }
            outRect.bottom = verticalSpacing
            if (view.resources.isRtl) {
                outRect.left = horizontalSpacing
            } else {
                outRect.right = horizontalSpacing
            }
        }
    }
}
