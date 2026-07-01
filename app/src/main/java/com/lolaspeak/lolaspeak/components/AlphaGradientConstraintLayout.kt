package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.Shader
import android.util.AttributeSet
import android.util.TypedValue
import android.view.View
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.extensions.getSystemInsets

class AlphaGradientConstraintLayout @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private var topGradientSize: Float = 0f
    private var bottomGradientSize: Float = 0f
    private var startGradientSize: Float = 0f
    private var endGradientSize: Float = 0f
    private val gradientPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        xfermode = PorterDuffXfermode(PorterDuff.Mode.DST_OUT)
    }

    init {
        if (attrs != null) {
            context.obtainStyledAttributes(attrs, R.styleable.AlphaGradientConstraintLayout, defStyleAttr, 0).apply {
                topGradientSize = parseGradientSize(this, R.styleable.AlphaGradientConstraintLayout_topGradientSize)
                bottomGradientSize = parseGradientSize(this, R.styleable.AlphaGradientConstraintLayout_bottomGradientSize)
                startGradientSize = parseGradientSize(this, R.styleable.AlphaGradientConstraintLayout_startGradientSize)
                endGradientSize = parseGradientSize(this, R.styleable.AlphaGradientConstraintLayout_endGradientSize)
                recycle()
            }
        }
        setLayerType(LAYER_TYPE_HARDWARE, null)
        if (!isInEditMode) {
            setGradientSizesForInsets(context.getSystemInsets())
        }
        updateGradientSizesForInsets()
    }

    override fun dispatchDraw(canvas: Canvas) {
        val saveLayer = canvas.saveLayer(0f, 0f, width.toFloat(), height.toFloat(), null)
        super.dispatchDraw(canvas)
        applyGradients(canvas)
        canvas.restoreToCount(saveLayer)
    }

    private fun parseGradientSize(typedArray: TypedArray, index: Int): Float {
        val value = typedArray.peekValue(index) ?: return 0f
        return when (value.type) {
            TypedValue.TYPE_DIMENSION -> typedArray.getDimension(index, 0f)
            TypedValue.TYPE_INT_DEC, TypedValue.TYPE_INT_HEX ->
                if (typedArray.getInt(index, 0) == -1) SYSTEM_INSET else 0f
            else -> 0f
        }
    }

    private fun setGradientSizesForInsets(systemInsets: Insets) {
        if (topGradientSize == SYSTEM_INSET) {
            topGradientSize = systemInsets.top.toFloat()
        }
        if (bottomGradientSize == SYSTEM_INSET) {
            bottomGradientSize = systemInsets.bottom.toFloat()
        }
        if (startGradientSize == SYSTEM_INSET) {
            startGradientSize = systemInsets.left.toFloat()
        }
        if (endGradientSize == SYSTEM_INSET) {
            endGradientSize = systemInsets.right.toFloat()
        }
    }

    private fun updateGradientSizesForInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(this) { _, insets ->
            val systemInsets = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout(),
            )
            setGradientSizesForInsets(systemInsets)
            invalidate()
            insets
        }
    }

    private fun applyGradients(canvas: Canvas) {
        val width = width.toFloat()
        val height = height.toFloat()
        val top = if (topGradientSize == SYSTEM_INSET) 0f else topGradientSize
        val bottom = if (bottomGradientSize == SYSTEM_INSET) 0f else bottomGradientSize
        val start = if (startGradientSize == SYSTEM_INSET) 0f else startGradientSize
        val end = if (endGradientSize == SYSTEM_INSET) 0f else endGradientSize
        val isRtl = layoutDirection == LAYOUT_DIRECTION_RTL
        val startSize = if (isRtl) end else start
        val endSize = if (isRtl) start else end

        if (top > 0f) {
            gradientPaint.shader = LinearGradient(
                0f, 0f, 0f, top,
                ViewCompat.MEASURED_STATE_MASK, 0,
                Shader.TileMode.CLAMP,
            )
            canvas.drawRect(0f, 0f, width, top, gradientPaint)
        }
        if (bottom > 0f) {
            val topY = height - bottom
            gradientPaint.shader = LinearGradient(
                0f, topY, 0f, height,
                0, ViewCompat.MEASURED_STATE_MASK,
                Shader.TileMode.CLAMP,
            )
            canvas.drawRect(0f, topY, width, height, gradientPaint)
        }
        if (startSize > 0f) {
            gradientPaint.shader = LinearGradient(
                0f, 0f, startSize, 0f,
                ViewCompat.MEASURED_STATE_MASK, 0,
                Shader.TileMode.CLAMP,
            )
            canvas.drawRect(0f, 0f, startSize, height, gradientPaint)
        }
        if (endSize > 0f) {
            val leftX = width - endSize
            gradientPaint.shader = LinearGradient(
                leftX, 0f, width, 0f,
                0, ViewCompat.MEASURED_STATE_MASK,
                Shader.TileMode.CLAMP,
            )
            canvas.drawRect(leftX, 0f, width, height, gradientPaint)
        }
    }

    fun setGradientSizes(
        top: Float = topGradientSize,
        bottom: Float = bottomGradientSize,
        start: Float = startGradientSize,
        end: Float = endGradientSize,
    ) {
        topGradientSize = top
        bottomGradientSize = bottom
        startGradientSize = start
        endGradientSize = end
        invalidate()
    }

    companion object {
        const val SYSTEM_INSET: Float = -1f
    }
}
