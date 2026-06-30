package com.lolaspeak.lolaspeak.modules.studybuddy.components

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RadialGradient
import android.graphics.Shader
import android.util.AttributeSet
import android.view.View
import kotlin.math.max

class RadialGradientView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : View(context, attrs) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        val gradient = RadialGradient(
            w / 2f,
            h.toFloat(),
            max(w, h) * 1.25f,
            intArrayOf(
                Color.parseColor("#FF31BDBB"),
                Color.parseColor("#FF195975"),
                Color.parseColor("#FF112738"),
                Color.parseColor("#FF000000"),
            ),
            floatArrayOf(0f, 0.49f, 0.78f, 1f),
            Shader.TileMode.CLAMP,
        )
        paint.shader = gradient
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), paint)
    }
}
