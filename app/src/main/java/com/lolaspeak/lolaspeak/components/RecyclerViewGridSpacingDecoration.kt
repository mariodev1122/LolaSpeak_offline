package com.lolaspeak.lolaspeak.components

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.extensions.layoutDirectionSign

class RecyclerViewGridSpacingDecoration(
    private val spanCount: Int,
    private val verticalSpacing: Int,
    private val horizontalSpacing: Int,
) : RecyclerView.ItemDecoration() {

    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State,
    ) {
        val position = parent.getChildAdapterPosition(view)
        if (position == -1) {
            return
        }
        val column = position % spanCount
        val leftSpacing = column * horizontalSpacing / spanCount
        val rightSpacing = horizontalSpacing - (column + 1) * horizontalSpacing / spanCount
        if (view.resources.layoutDirectionSign == 1) {
            outRect.left = leftSpacing
            outRect.right = rightSpacing
        } else {
            outRect.left = rightSpacing
            outRect.right = leftSpacing
        }
        if (position >= spanCount) {
            outRect.top = verticalSpacing
        }
    }
}
