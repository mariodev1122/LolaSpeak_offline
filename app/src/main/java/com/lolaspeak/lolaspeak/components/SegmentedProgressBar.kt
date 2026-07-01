package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.View
import android.widget.LinearLayout
import androidx.core.view.children
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.UIHelper

class SegmentedProgressBar @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : LinearLayout(context, attrs, defStyleAttr) {

    private var maxSegments: Int = 0
    private var progress: Int = 0
    private var segmentSpacing: Int = UIHelper.dip2px(context, 4f)
    private var normalBackground: Drawable? = null
    private var currentBackground: Drawable? = null
    private var passedBackground: Drawable? = null

    init {
        context.obtainStyledAttributes(attrs, R.styleable.SegmentedProgressBar, 0, 0).apply {
            segmentSpacing = getDimensionPixelSize(R.styleable.SegmentedProgressBar_segmentSpacing, segmentSpacing)
            recycle()
        }
        val halfSpacing = segmentSpacing / 2
        setPadding(-halfSpacing, 0, -halfSpacing, 0)
    }

    fun setNormalBackground(drawable: Drawable?) {
        normalBackground = drawable
        refreshSegmentBackgrounds()
    }

    fun setCurrentBackground(drawable: Drawable?) {
        currentBackground = drawable
        refreshSegmentBackgrounds()
    }

    fun setPassedBackground(drawable: Drawable?) {
        passedBackground = drawable
        refreshSegmentBackgrounds()
    }

    private fun refreshSegmentBackgrounds() {
        if (maxSegments > 0) {
            setProgress(progress)
        }
    }

    @JvmOverloads
    fun initialize(maxSegments: Int, progress: Int = 0) {
        this.maxSegments = maxSegments
        this.progress = progress
        createSegments()
        setProgress(progress)
    }

    private fun createSegments() {
        removeAllViews()
        repeat(maxSegments) {
            val segment = View(context).apply {
                layoutParams = LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT, 1f).apply {
                    marginStart = segmentSpacing / 2
                    marginEnd = segmentSpacing / 2
                }
                background = normalBackground ?: context.getDrawable(R.drawable.segmented_progress_bar_segment_normal)
            }
            addView(segment)
        }
    }

    fun setProgress(progress: Int) {
        this.progress = when {
            progress >= maxSegments -> maxSegments
            progress < 0 -> 0
            else -> progress
        }
        val segments = children.toList()
        segments.forEachIndexed { index, segment ->
            val backgroundDrawable = when {
                index > this.progress - 1 -> normalBackground
                    ?: context.getDrawable(R.drawable.segmented_progress_bar_segment_normal)
                index == this.progress - 1 -> currentBackground
                    ?: context.getDrawable(R.drawable.segmented_progress_bar_segment_current)
                else -> passedBackground
                    ?: context.getDrawable(R.drawable.segmented_progress_bar_segment_passed)
            }
            segment.background = backgroundDrawable
        }
    }
}
