package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.graphics.Bitmap
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.animation.LinearInterpolator
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.core.graphics.drawable.toBitmap
import com.lolaspeak.lolaspeak.R

class AutoScrollingImageView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr) {

    private var bitmap: Bitmap? = null
    private var firstImage: ImageView? = null
    private var secondImage: ImageView? = null
    private var duration: Long = 0L
    private var bitmapWidth: Float = 0f
    private var spacing: Int = 0
    private var autoPlay: Boolean = true
    private var layoutHeight: Int = 0

    init {
        context.obtainStyledAttributes(attrs, intArrayOf(android.R.attr.layout_height)).apply {
            layoutHeight = getDimensionPixelSize(0, 0)
            recycle()
        }
        if (attrs != null) {
            context.obtainStyledAttributes(attrs, R.styleable.AutoScrollingImageView, defStyleAttr, 0).apply {
                duration = getInt(R.styleable.AutoScrollingImageView_duration, 0).toLong()
                autoPlay = getBoolean(R.styleable.AutoScrollingImageView_autoPlay, true)
                spacing = getDimensionPixelSize(R.styleable.AutoScrollingImageView_spacing, 0)
                getDrawable(R.styleable.AutoScrollingImageView_autoScrollingDrawable)?.let { setDrawable(it) }
                recycle()
            }
        }
    }

    fun setDrawableHeight(height: Int) {
        layoutHeight = height
    }

    fun setDrawable(drawable: Drawable) {
        val scale = if (layoutHeight != 0) {
            layoutHeight.toFloat() / drawable.intrinsicHeight
        } else {
            1f
        }
        val width = drawable.intrinsicWidth * scale
        val height = drawable.intrinsicHeight * scale
        val bitmap = drawable.toBitmap(width.toInt(), height.toInt())
        this.bitmap = bitmap
        bitmapWidth = width
        firstImage = ImageView(context).apply {
            setImageBitmap(bitmap)
            layoutParams = LayoutParams(bitmap.width, bitmap.height)
            translationX = spacing.toFloat()
        }
        secondImage = ImageView(context).apply {
            setImageBitmap(bitmap)
            layoutParams = LayoutParams(bitmap.width, bitmap.height)
            translationX = bitmap.width + spacing * 2f
        }
        addView(firstImage)
        addView(secondImage)
        if (autoPlay) {
            play()
        }
    }

    fun play() {
        val width = bitmap?.width?.toFloat() ?: 0f
        startScrolling(firstImage, -width - spacing, duration)
        startScrolling(secondImage, (-2 * width) - (spacing * 2), duration * 2)
    }

    fun stop() {
        firstImage?.animate()?.cancel()
        secondImage?.animate()?.cancel()
    }

    private fun startScrolling(image: ImageView?, transitionBy: Float, duration: Long) {
        image?.animate()
            ?.translationXBy(transitionBy)
            ?.setDuration(duration)
            ?.setInterpolator(LinearInterpolator())
            ?.withLayer()
            ?.withEndAction { loopScrolling(image) }
    }

    private fun loopScrolling(image: ImageView?) {
        image?.translationX = bitmapWidth + spacing * 2f
        image?.animate()
            ?.translationXBy((-2 * bitmapWidth) - (spacing * 2))
            ?.setDuration(duration * 2)
            ?.setInterpolator(LinearInterpolator())
            ?.withLayer()
            ?.withEndAction { loopScrolling(image) }
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        stop()
        firstImage?.setImageBitmap(null)
        secondImage?.setImageBitmap(null)
        bitmap?.recycle()
        bitmap = null
    }
}
