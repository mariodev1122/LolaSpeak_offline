package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import android.widget.ImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.SemicircleProgressBinding
import kotlin.math.roundToInt

class SemicircleProgress @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr) {

    private val binding = SemicircleProgressBinding.inflate(LayoutInflater.from(context), this)
    private val rectF = RectF()
    private var paint: Paint? = null
    private var gradient: LinearGradient? = null
    private var progressColor: Int = DEFAULT_PROGRESS_COLOR
    private var progressGradientStartColor: Int = -1
    private var progressGradientCenterColor: Int = -1
    private var progressGradientEndColor: Int = -1
    private var trackColor: Int = DEFAULT_TRACK_COLOR
    private var strokeWidth: Float = DEFAULT_STROKE_WIDTH
    private var max: Int = DEFAULT_MAX
    var progress: Float = 0f
        set(value) {
            if (value >= 0f) {
                field = value
                applyIndicatorRotation()
                invalidate()
            }
        }

    init {
        setWillNotDraw(false)
        context.theme.obtainStyledAttributes(attrs, R.styleable.SemicircleProgress, defStyleAttr, 0).apply {
            initByAttributes(this)
            recycle()
        }
        initPainters()
    }

    private fun initByAttributes(attributes: android.content.res.TypedArray) {
        progressColor = attributes.getColor(R.styleable.SemicircleProgress_spProgressColor, DEFAULT_PROGRESS_COLOR)
        trackColor = attributes.getColor(R.styleable.SemicircleProgress_spTrackColor, DEFAULT_TRACK_COLOR)
        progressGradientStartColor = attributes.getColor(R.styleable.SemicircleProgress_spProgressGradientStart, -1)
        progressGradientCenterColor = attributes.getColor(R.styleable.SemicircleProgress_spProgressGradientCenter, -1)
        progressGradientEndColor = attributes.getColor(R.styleable.SemicircleProgress_spProgressGradientEnd, -1)
        strokeWidth = attributes.getDimension(R.styleable.SemicircleProgress_spStrokeWidth, DEFAULT_STROKE_WIDTH)
        binding.indicatorImageView.layoutParams =
            (binding.indicatorImageView.layoutParams as LayoutParams).apply {
                height = (strokeWidth / 3f).roundToInt()
            }
        max = attributes.getInt(R.styleable.SemicircleProgress_spMax, DEFAULT_MAX)
        progress = attributes.getFloat(R.styleable.SemicircleProgress_spProgress, 0f)
    }

    private fun initPainters() {
        paint = Paint().apply {
            color = trackColor
            isAntiAlias = true
            this.strokeWidth = this@SemicircleProgress.strokeWidth
            style = Paint.Style.STROKE
        }
    }

    fun setMax(value: Int) {
        if (value > 0) {
            max = value
            invalidate()
        }
    }

    fun getMax(): Int = max

    private fun applyIndicatorRotation() {
        binding.indicatorImageView.rotation = (progress / max) * 180f
    }

    override fun invalidate() {
        initPainters()
        super.invalidate()
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        val halfStroke = strokeWidth / 2f
        rectF.set(halfStroke, halfStroke, width - halfStroke, height - halfStroke)
        initGradientShader()
    }

    private fun initGradientShader() {
        val start = progressGradientStartColor
        val end = progressGradientEndColor
        if (width <= 0 || start == -1 || end == -1) {
            return
        }
        val center = progressGradientCenterColor
        val (colors, positions) = if (center != -1) {
            intArrayOf(start, center, end) to floatArrayOf(0f, 0.5f, 1f)
        } else {
            intArrayOf(start, end) to floatArrayOf(0f, 1f)
        }
        gradient = LinearGradient(0f, 0f, width.toFloat(), 0f, colors, positions, Shader.TileMode.CLAMP)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val arcPaint = paint ?: return
        val sweepAngle = (progress / max) * 180f
        arcPaint.shader = null
        arcPaint.color = trackColor
        canvas.drawArc(rectF, 180f, 180f, false, arcPaint)
        arcPaint.shader = gradient
        arcPaint.color = progressColor
        canvas.drawArc(rectF, 180f, sweepAngle, false, arcPaint)
    }

    companion object {
        private const val DEFAULT_MAX = 100
        private const val DEFAULT_STROKE_WIDTH = 10f
        private val DEFAULT_PROGRESS_COLOR = Color.rgb(215, 255, 25)
        private val DEFAULT_TRACK_COLOR = Color.rgb(40, 41, 49)
    }
}
