package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.graphics.Canvas
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.PathEffect
import android.graphics.Shader
import android.util.AttributeSet
import android.view.View
import androidx.annotation.ColorRes
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.extensions.layoutDirectionSign
import kotlin.math.max
import kotlin.math.min

class DashedCircularProgressView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : View(context, attrs, defStyleAttr) {

    private val arcPaint = Paint()
    private val gradientPositions = floatArrayOf(0f, 1f)
    private var centerX = 0f
    private var centerY = 0f
    private var radius = 0f
    private var dashLength = 20f
    private var progressDashWidth = 20f
    private var bgDashWidth = 20f
    private var dashCount = 10
    private var angularOffset = 0f
    private var progressGradientColors = intArrayOf(0, 0)
    private var bgGradientColors = intArrayOf(0, 0)
    private lateinit var dashPathEffect: PathEffect
    private lateinit var progressGradient: LinearGradient
    private lateinit var bgGradient: LinearGradient
    private var topElement = TopElement.DASH
    private var gapLength = 10f
    private var progressValue = 0

    private val gapLengthForDrawing: Float
        get() = if (dashCount == 1) 0f else gapLength

    init {
        scaleX = context.resources.layoutDirectionSign.toFloat()
        context.obtainStyledAttributes(attrs, R.styleable.DashedCircularProgressView).apply {
            val topElementIndex = getInt(R.styleable.DashedCircularProgressView_topElement, -1)
            topElement = if (topElementIndex >= 0) {
                TopElement.entries[topElementIndex]
            } else {
                TopElement.DASH
            }
            gapLength = getDimensionPixelSize(R.styleable.DashedCircularProgressView_gapLength, 10).toFloat()
            progressDashWidth = getDimensionPixelSize(
                R.styleable.DashedCircularProgressView_progressDashWidth,
                20,
            ).toFloat()
            bgDashWidth = getDimensionPixelSize(
                R.styleable.DashedCircularProgressView_bgDashWidth,
                20,
            ).toFloat()
            dashCount = getInt(R.styleable.DashedCircularProgressView_dashCount, 10)
            progressGradientColors = intArrayOf(
                getColor(
                    R.styleable.DashedCircularProgressView_progressGradientStartColor,
                    context.getColor(R.color.text_label07),
                ),
                getColor(
                    R.styleable.DashedCircularProgressView_progressGradientEndColor,
                    context.getColor(R.color.text_label07),
                ),
            )
            bgGradientColors = intArrayOf(
                getColor(R.styleable.DashedCircularProgressView_bgGradientStartColor, -0xccb0a0),
                getColor(R.styleable.DashedCircularProgressView_bgGradientEndColor, -0xd9c0a0),
            )
            recycle()
        }
        arcPaint.isAntiAlias = true
        arcPaint.style = Paint.Style.STROKE
        arcPaint.strokeWidth = bgDashWidth
        arcPaint.color = -0xffff01
    }

    fun setProgress(value: Int) {
        progressValue = max(value, 0)
        invalidate()
    }

    fun setDashCount(count: Int) {
        if (count > 0) {
            dashCount = count
        }
        calculateGeometry()
        invalidate()
    }

    fun setBgGradientColors(startColor: Int, endColor: Int) {
        bgGradientColors[0] = startColor
        bgGradientColors[1] = endColor
        calculateGeometry()
        invalidate()
    }

    fun setBgGradientColorsRes(@ColorRes startColorRes: Int, @ColorRes endColorRes: Int) {
        bgGradientColors[0] = context.getColor(startColorRes)
        bgGradientColors[1] = context.getColor(endColorRes)
        calculateGeometry()
        invalidate()
    }

    fun setProgressGradientColors(startColor: Int, endColor: Int) {
        progressGradientColors[0] = startColor
        progressGradientColors[1] = endColor
        calculateGeometry()
        invalidate()
    }

    fun setProgressGradientColorsRes(@ColorRes startColorRes: Int, @ColorRes endColorRes: Int) {
        progressGradientColors[0] = context.getColor(startColorRes)
        progressGradientColors[1] = context.getColor(endColorRes)
        calculateGeometry()
        invalidate()
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        calculateGeometry()
    }

    private fun calculateGeometry() {
        if (width <= 0 || height <= 0) return

        centerX = width / 2f
        centerY = height / 2f
        radius = min(centerX, centerY) - max(progressDashWidth, bgDashWidth) / 2f
        dashLength = (radius * TWO_PI / dashCount) - gapLengthForDrawing
        dashPathEffect = DashPathEffect(floatArrayOf(dashLength, gapLengthForDrawing), 0f)

        val left = centerX - radius
        val right = centerX + radius
        progressGradient = LinearGradient(
            left,
            centerY,
            right,
            centerY,
            progressGradientColors,
            gradientPositions,
            Shader.TileMode.CLAMP,
        )
        bgGradient = LinearGradient(
            left,
            centerY,
            right,
            centerY,
            bgGradientColors,
            gradientPositions,
            Shader.TileMode.CLAMP,
        )

        val circumference = radius * TWO_PI
        angularOffset = when (topElement) {
            TopElement.DASH -> -90f - (360f / circumference * (dashLength / 2f))
            TopElement.GAP -> (360f / circumference * (gapLengthForDrawing / 2f)) - 90f
        }
        rotation = angularOffset * context.resources.layoutDirectionSign
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        arcPaint.pathEffect = dashPathEffect
        arcPaint.shader = bgGradient
        arcPaint.strokeWidth = bgDashWidth
        canvas.drawArc(
            centerX - radius,
            centerY - radius,
            centerX + radius,
            centerY + radius,
            0f,
            360f,
            false,
            arcPaint,
        )

        arcPaint.shader = progressGradient
        arcPaint.strokeWidth = progressDashWidth
        val progressDashes = min(progressValue, dashCount)
        val sweepAngle = (360f / (radius * TWO_PI)) *
            (dashLength * progressDashes + gapLengthForDrawing * max(progressDashes - 1, 0).toFloat())
        canvas.drawArc(
            centerX - radius,
            centerY - radius,
            centerX + radius,
            centerY + radius,
            0f,
            sweepAngle,
            false,
            arcPaint,
        )
    }

    private enum class TopElement {
        DASH,
        GAP,
    }

    companion object {
        private const val TWO_PI = 6.2831855f
    }
}
