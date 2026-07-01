package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.graphics.BitmapShader
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.View
import androidx.core.graphics.drawable.toBitmap
import com.lolaspeak.lolaspeak.R

class GradientBorderView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : View(context, attrs, defStyleAttr) {

    private val borderPaint = Paint().apply {
        style = Paint.Style.STROKE
        isAntiAlias = true
    }
    private val rect = RectF()
    private var cornerRadius: Float = 0f
    private var shaderDrawable: Drawable? = null

    init {
        if (attrs != null) {
            context.obtainStyledAttributes(attrs, R.styleable.GradientBorderView, defStyleAttr, 0).apply {
                shaderDrawable = getDrawable(R.styleable.GradientBorderView_gradientBitmap)
                borderPaint.strokeWidth =
                    getDimensionPixelSize(R.styleable.GradientBorderView_strokeWidth, 4).toFloat()
                cornerRadius = getDimension(R.styleable.GradientBorderView_cornerRadius, 16f)
                recycle()
            }
        }
    }

    fun setBorderDrawable(drawable: Drawable?) {
        shaderDrawable = drawable
        updateBorderPaint(width, height)
        invalidate()
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        updateBorderPaint(w, h)
    }

    private fun updateBorderPaint(w: Int, h: Int) {
        val drawable = shaderDrawable ?: return
        if (w <= 0 || h <= 0) {
            return
        }
        val halfStroke = borderPaint.strokeWidth / 2f
        rect.set(halfStroke, halfStroke, w - halfStroke, h - halfStroke)
        borderPaint.shader = BitmapShader(
            drawable.toBitmap(w, h),
            Shader.TileMode.CLAMP,
            Shader.TileMode.CLAMP,
        )
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val adjustedRadius = cornerRadius - borderPaint.strokeWidth / 2f
        canvas.drawRoundRect(rect, adjustedRadius, adjustedRadius, borderPaint)
    }
}
