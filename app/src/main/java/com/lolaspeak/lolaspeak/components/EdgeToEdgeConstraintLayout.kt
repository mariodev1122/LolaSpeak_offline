package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.view.View
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.lolaspeak.lolaspeak.R

class EdgeToEdgeConstraintLayout @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private var insetsMode: Int = INSETS_FLAG_ALL

    init {
        if (attrs != null) {
            context.obtainStyledAttributes(attrs, R.styleable.EdgeToEdgeConstraintLayout, defStyleAttr, 0).apply {
                insetsMode = getInt(R.styleable.EdgeToEdgeConstraintLayout_insetsMode, INSETS_FLAG_ALL)
                recycle()
            }
        }
        setupInsets()
    }

    private fun setupInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(this) { _, insets ->
            val systemInsets = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout(),
            )
            val paddingLeft = if (insetsMode and INSETS_FLAG_LEFT != 0) systemInsets.left else paddingLeft
            val paddingTop = if (insetsMode and INSETS_FLAG_TOP != 0) systemInsets.top else paddingTop
            val paddingRight = if (insetsMode and INSETS_FLAG_RIGHT != 0) systemInsets.right else paddingRight
            val paddingBottom = if (insetsMode and INSETS_FLAG_BOTTOM != 0) systemInsets.bottom else paddingBottom
            setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom)
            insets
        }
    }

    fun setInsetsMode(mode: Int) {
        insetsMode = mode
        setupInsets()
    }

    companion object {
        private const val INSETS_FLAG_TOP = 1
        private const val INSETS_FLAG_RIGHT = 2
        private const val INSETS_FLAG_BOTTOM = 4
        private const val INSETS_FLAG_LEFT = 8
        private const val INSETS_FLAG_ALL = 15
    }
}
