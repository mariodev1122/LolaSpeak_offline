package com.lolaspeak.lolaspeak.components

import android.app.Dialog
import android.os.Bundle
import androidx.core.view.WindowCompat
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.lolaspeak.lolaspeak.R

open class EdgeToEdgeBottomSheetDialogFragment : BottomSheetDialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val context = requireContext()
        return object : BottomSheetDialog(context, R.style.BottomSheetDialogTheme) {
            override fun onAttachedToWindow() {
                super.onAttachedToWindow()
                window?.let { w ->
                    WindowCompat.enableEdgeToEdge(w)
                    val controller = WindowCompat.getInsetsController(w, w.decorView)
                    controller.isAppearanceLightStatusBars = false
                    controller.isAppearanceLightNavigationBars = false
                }
            }
        }
    }
}
