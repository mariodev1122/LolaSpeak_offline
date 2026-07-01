package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.widget.ImageView
import com.google.android.flexbox.FlexboxLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.UIHelper

class ImageViewProgressComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FlexboxLayout(context, attrs, defStyleAttr) {

    private var total: Int = 0
    private var completed: Int = 0
    private val imageViews = mutableListOf<ImageView>()
    private var imageSize: Int = UIHelper.dip2px(context, 24f)
    private var imageMargin: Int = UIHelper.dip2px(context, 8f)
    private var filledDrawableRes: Int = R.drawable.ic_star_24_yellow
    private var emptyDrawableRes: Int = R.drawable.ic_star_24_border

    init {
        context.obtainStyledAttributes(attrs, R.styleable.ImageViewProgressComponent, 0, 0).apply {
            try {
                imageSize = getDimensionPixelSize(R.styleable.ImageViewProgressComponent_imageSize, imageSize)
                imageMargin = getDimensionPixelSize(R.styleable.ImageViewProgressComponent_imageMargin, imageMargin)
                filledDrawableRes = getResourceId(R.styleable.ImageViewProgressComponent_filledDrawable, filledDrawableRes)
                emptyDrawableRes = getResourceId(R.styleable.ImageViewProgressComponent_emptyDrawable, emptyDrawableRes)
                total = getInt(R.styleable.ImageViewProgressComponent_total, total)
                completed = getInt(R.styleable.ImageViewProgressComponent_completed, completed)
            } finally {
                recycle()
            }
        }
        setFlexWrap(1)
        setJustifyContent(2)
        updateViews()
    }

    fun setData(total: Int, completed: Int) {
        this.total = total
        this.completed = completed
        updateViews()
    }

    private fun updateViews() {
        removeAllViews()
        imageViews.clear()
        repeat(total) { index ->
            val imageView = ImageView(context).apply {
                scaleType = ImageView.ScaleType.FIT_CENTER
                layoutParams = LayoutParams(imageSize, imageSize).apply {
                    setMargins(imageMargin, imageMargin, imageMargin, imageMargin)
                }
                setImageResource(if (index < completed) filledDrawableRes else emptyDrawableRes)
            }
            imageViews.add(imageView)
            addView(imageView)
        }
    }
}
