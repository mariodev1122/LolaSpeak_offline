package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Shader
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView
import androidx.core.view.ViewCompat
import com.lolaspeak.lolaspeak.R

class GradientTextView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : AppCompatTextView(context, attrs, defStyleAttr) {

    private var gradientShader: LinearGradient? = null
    private var startColor: Int = ViewCompat.MEASURED_STATE_MASK
    private var endColor: Int = Int.MIN_VALUE

    init {
        context.theme.obtainStyledAttributes(attrs, R.styleable.GradientTextView, defStyleAttr, 0).apply {
            try {
                startColor = getColor(R.styleable.GradientTextView_gtvStartColor, startColor)
                endColor = getColor(R.styleable.GradientTextView_gtvEndColor, endColor)
            } finally {
                recycle()
            }
        }
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        if (w <= 0 || h <= 0) {
            return
        }
        gradientShader = LinearGradient(
            0f, 0f, 0f, h.toFloat(),
            startColor, endColor,
            Shader.TileMode.CLAMP,
        )
        paint.shader = gradientShader
    }

    override fun onDraw(canvas: Canvas) {
        paint.shader = gradientShader
        super.onDraw(canvas)
    }
}
