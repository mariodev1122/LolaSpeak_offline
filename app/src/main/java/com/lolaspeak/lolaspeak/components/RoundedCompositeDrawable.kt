package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.Canvas
import android.graphics.ColorFilter
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.drawable.Drawable
import androidx.core.graphics.drawable.toBitmap
import com.lolaspeak.lolaspeak.extensions.isRtl
import kotlin.math.max

class RoundedCompositeDrawable : Drawable {

    private val strokeWidthDp: Float
    private val borderDrawable: Drawable?
    private val fillDrawable: Drawable?
    private val density: Float
    private val strokeWidthPx: Float
    private val cornerRadiiPx: FloatArray
    private val uniformRadius: Boolean
    private val outerRect = RectF()
    private val innerRect = RectF()
    private val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val borderPath = Path()
    private val fillPath = Path()
    private var lastWidth: Int = -1
    private var lastHeight: Int = -1
    private var borderShaderCache: BitmapShader? = null
    private var fillShaderCache: BitmapShader? = null

    constructor(
        context: Context,
        topStartDp: Float,
        topEndDp: Float,
        bottomEndDp: Float,
        bottomStartDp: Float,
        strokeWidthDp: Float,
        borderDrawable: Drawable?,
        fillDrawable: Drawable?,
    ) {
        this.strokeWidthDp = strokeWidthDp
        this.borderDrawable = borderDrawable
        this.fillDrawable = fillDrawable
        density = context.resources.displayMetrics.density
        strokeWidthPx = strokeWidthDp * density
        cornerRadiiPx = FloatArray(8).also { radii ->
            if (context.resources.isRtl) {
                radii[0] = topEndDp * density
                radii[1] = topEndDp * density
                radii[2] = topStartDp * density
                radii[3] = topStartDp * density
                radii[4] = bottomStartDp * density
                radii[5] = bottomStartDp * density
                radii[6] = bottomEndDp * density
                radii[7] = bottomEndDp * density
            } else {
                radii[0] = topStartDp * density
                radii[1] = topStartDp * density
                radii[2] = topEndDp * density
                radii[3] = topEndDp * density
                radii[4] = bottomEndDp * density
                radii[5] = bottomEndDp * density
                radii[6] = bottomStartDp * density
                radii[7] = bottomStartDp * density
            }
        }
        uniformRadius = cornerRadiiPx.all { it == cornerRadiiPx[0] }
    }

    constructor(
        context: Context,
        radiusDp: Float,
        strokeWidthDp: Float,
        borderDrawable: Drawable?,
        fillDrawable: Drawable?,
    ) : this(context, radiusDp, radiusDp, radiusDp, radiusDp, strokeWidthDp, borderDrawable, fillDrawable)

    override fun getOpacity(): Int = android.graphics.PixelFormat.TRANSLUCENT

    override fun onBoundsChange(bounds: Rect) {
        super.onBoundsChange(bounds)
        val width = bounds.width()
        val height = bounds.height()
        if (width <= 0 || height <= 0) {
            return
        }
        val sizeChanged = width != lastWidth || height != lastHeight
        outerRect.set(bounds.left.toFloat(), bounds.top.toFloat(), bounds.right.toFloat(), bounds.bottom.toFloat())
        innerRect.set(
            bounds.left + strokeWidthPx,
            bounds.top + strokeWidthPx,
            bounds.right - strokeWidthPx,
            bounds.bottom - strokeWidthPx,
        )
        if (sizeChanged) {
            borderPath.reset()
            borderPath.fillType = Path.FillType.EVEN_ODD
            fillPath.reset()
            if (uniformRadius) {
                val radius = cornerRadiiPx[0]
                val innerRadius = max(radius - strokeWidthPx, 0f)
                borderPath.addRoundRect(outerRect, radius, radius, Path.Direction.CW)
                borderPath.addRoundRect(innerRect, innerRadius, innerRadius, Path.Direction.CW)
                fillPath.addRoundRect(outerRect, radius, radius, Path.Direction.CW)
            } else {
                val innerRadii = FloatArray(8) { max(cornerRadiiPx[it] - strokeWidthPx, 0f) }
                borderPath.addRoundRect(outerRect, cornerRadiiPx, Path.Direction.CW)
                borderPath.addRoundRect(innerRect, innerRadii, Path.Direction.CW)
                fillPath.addRoundRect(outerRect, cornerRadiiPx, Path.Direction.CW)
            }
            updateShaders(width, height)
            lastWidth = width
            lastHeight = height
        }
    }

    private fun updateShaders(width: Int, height: Int) {
        val border = borderDrawable
        if (border != null) {
            val bitmap = createOptimizedBitmap(border, width, height)
            borderShaderCache = BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP)
            val scaleX = width.toFloat() / bitmap.width
            val scaleY = height.toFloat() / bitmap.height
            if (scaleX != 1f || scaleY != 1f) {
                Matrix().apply {
                    setScale(scaleX, scaleY)
                    borderShaderCache?.setLocalMatrix(this)
                }
            }
            borderPaint.shader = borderShaderCache
        } else {
            borderPaint.shader = null
            borderShaderCache = null
        }
        val fill = fillDrawable
        if (fill != null) {
            val bitmap = createOptimizedBitmap(fill, width, height)
            fillShaderCache = BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP)
            val scaleX = width.toFloat() / bitmap.width
            val scaleY = height.toFloat() / bitmap.height
            if (scaleX != 1f || scaleY != 1f) {
                Matrix().apply {
                    setScale(scaleX, scaleY)
                    fillShaderCache?.setLocalMatrix(this)
                }
            }
            fillPaint.shader = fillShaderCache
        } else {
            fillPaint.shader = null
            fillShaderCache = null
        }
    }

    private fun createOptimizedBitmap(drawable: Drawable, width: Int, height: Int): Bitmap {
        if (width <= 256 && height <= 256) {
            return drawable.toBitmap(width, height, Bitmap.Config.ARGB_8888)
        }
        val aspectRatio = width.toFloat() / height
        val (targetWidth, targetHeight) = if (aspectRatio > 1f) {
            256 to (256 / aspectRatio).toInt()
        } else {
            (256 * aspectRatio).toInt() to 256
        }
        return drawable.toBitmap(targetWidth, targetHeight, Bitmap.Config.ARGB_8888)
    }

    override fun draw(canvas: Canvas) {
        if (!innerRect.isEmpty && fillDrawable != null) {
            canvas.drawPath(fillPath, fillPaint)
        }
        if (!outerRect.isEmpty && borderDrawable != null) {
            canvas.drawPath(borderPath, borderPaint)
        }
    }

    override fun setAlpha(alpha: Int) {
        borderPaint.alpha = alpha
        fillPaint.alpha = alpha
    }

    override fun setColorFilter(colorFilter: ColorFilter?) {
        borderPaint.colorFilter = colorFilter
        fillPaint.colorFilter = colorFilter
    }
}
