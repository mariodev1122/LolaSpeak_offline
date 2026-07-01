package com.lolaspeak.lolaspeak.components

import android.R
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ProgressBar
import com.google.android.flexbox.FlexboxLayout
import com.lolaspeak.lolaspeak.databinding.MultiProgressLineBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import androidx.media3.extractor.AacUtil

class MultiProgressLine @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : LinearLayout(context, attrs, defStyleAttr) {

    private val binding: MultiProgressLineBinding =
        MultiProgressLineBinding.inflate(LayoutInflater.from(context), this, true)
    private var children: Array<ProgressBar> = emptyArray()

    fun setProgress(idx: Int, progress: Int) {
        if (idx < 0 || idx > children.lastIndex) {
            return
        }
        children.forEachIndexed { index, bar ->
            bar.progress = when {
                index < idx -> PROGRESS_MAX
                index == idx -> progress
                else -> 0
            }
        }
    }

    fun configure(count: Int) {
        val bars = mutableListOf<ProgressBar>()
        for (i in 1..count) {
            val progressBar = ProgressBar(context, null, R.attr.progressBarStyleHorizontal).apply {
                id = i
                val theme = resources.newTheme().apply {
                    applyStyle(R.attr.progressBarStyleHorizontal, true)
                }
                progressDrawable = resources.getDrawable(
                    com.lolaspeak.lolaspeak.R.drawable.multi_progress_drawable,
                    theme,
                )
                max = PROGRESS_MAX
            }
            bars.add(progressBar)
            binding.multiplyProgressContainer.addView(progressBar)
            setupView(progressBar)
        }
        children = bars.toTypedArray()
    }

    private fun setupView(view: View) {
        view.setBackgroundColor(-1)
        val layoutParams = view.layoutParams as FlexboxLayout.LayoutParams
        layoutParams.height = ViewGroup.LayoutParams.MATCH_PARENT
        layoutParams.width = ViewGroup.LayoutParams.MATCH_PARENT
        layoutParams.marginStart = UIHelper.dip2px(context, 4f)
        layoutParams.marginEnd = UIHelper.dip2px(context, 4f)
        view.layoutParams = layoutParams
    }

    companion object {
        const val TAG = "MultiProgressLine"
        private val PROGRESS_MAX = AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND
    }
}
