package com.lolaspeak.lolaspeak.components

import android.view.View
import android.view.ViewGroup

abstract class KeyboardAwareBottomSheetDialogFragment : AdaptivePeekHeightBottomSheetDialogFragment() {

    protected fun handleKeyboardHeightChange(
        rootView: View,
        imeOverlayBottom: Int,
        imeHeight: Int,
        navBarHeight: Int,
    ) {
        val paddingBottom = rootView.paddingBottom
        if (imeHeight > 0 && paddingBottom == 0) {
            adjustPeekHeight(availableScreenHeight)
            val keyboardPadding = imeHeight - imeOverlayBottom - navBarHeight
            val topMarginOffset =
                (availableScreenHeight - rootView.height - keyboardPadding) - navBarHeight
            if (topMarginOffset < 0) {
                try {
                    val params = rootView.layoutParams as? ViewGroup.MarginLayoutParams
                    if (params != null) {
                        params.topMargin = topMarginOffset
                        rootView.layoutParams = params
                    }
                } catch (_: Exception) {
                }
            }
            rootView.setPadding(0, 0, 0, keyboardPadding)
        }
        if (imeHeight == 0) {
            rootView.setPadding(0, 0, 0, 0)
            try {
                val params = rootView.layoutParams as? ViewGroup.MarginLayoutParams
                if (params != null) {
                    params.topMargin = 0
                    rootView.layoutParams = params
                    adjustPeekHeight(normalViewHeight)
                }
            } catch (_: Exception) {
            }
        }
    }
}
