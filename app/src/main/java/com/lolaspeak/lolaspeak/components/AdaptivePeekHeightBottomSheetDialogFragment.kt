package com.lolaspeak.lolaspeak.components

import android.app.Dialog
import android.os.Bundle
import android.view.View
import com.google.android.material.R
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.getSystemInsets

abstract class AdaptivePeekHeightBottomSheetDialogFragment : EdgeToEdgeBottomSheetDialogFragment() {

    protected var availableScreenHeight: Int = 0
        private set
    protected var normalViewHeight: Int = 0
        private set

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initializeHeightParams(view)
    }

    private fun initializeHeightParams(rootView: View) {
        val activity = activity
        val screenHeight = activity?.getFullScreenSize()?.height ?: 0
        val statusBarTop = activity?.getSystemInsets()?.top ?: 0
        availableScreenHeight = screenHeight - statusBarTop
        if (rootView.isLaidOut && !rootView.isLayoutRequested) {
            normalViewHeight = rootView.height
            adjustPeekHeight(normalViewHeight)
        } else {
            rootView.addOnLayoutChangeListener(object : View.OnLayoutChangeListener {
                override fun onLayoutChange(
                    v: View,
                    left: Int,
                    top: Int,
                    right: Int,
                    bottom: Int,
                    oldLeft: Int,
                    oldTop: Int,
                    oldRight: Int,
                    oldBottom: Int,
                ) {
                    v.removeOnLayoutChangeListener(this)
                    normalViewHeight = rootView.height
                    adjustPeekHeight(normalViewHeight)
                }
            })
        }
    }

    protected fun adjustPeekHeight(peekHeight: Int) {
        if (peekHeight <= 0) return
        val bottomSheet = dialog?.findViewById<View>(R.id.design_bottom_sheet) ?: return
        val behavior = BottomSheetBehavior.from(bottomSheet)
        behavior.peekHeight = peekHeight
    }
}
