package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import android.widget.TextView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ScalingHeaderViewBigBinding
import com.lolaspeak.lolaspeak.databinding.ScalingHeaderViewSmallBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import kotlin.math.max
import kotlin.math.min

class ScalingHeaderView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr) {

    enum class TextStyle(val value: Int) {
        BIG(0),
        SMALL(1),
    }

    private var titleTextView: TextView? = null

    init {
        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.ScalingHeaderView, 0, 0)
        val styleValue = typedArray.getInt(R.styleable.ScalingHeaderView_textStyle, TextStyle.BIG.value)
        typedArray.recycle()

        val textStyle = TextStyle.entries.find { it.value == styleValue } ?: TextStyle.SMALL
        setTextStyle(textStyle)
    }

    fun setTitleText(value: String) {
        titleTextView?.text = value
    }

    private fun setTextStyle(textStyle: TextStyle) {
        titleTextView = when (textStyle) {
            TextStyle.BIG -> {
                val binding = ScalingHeaderViewBigBinding.inflate(
                    LayoutInflater.from(context),
                    this,
                    true,
                )
                binding.titleTextView
            }

            TextStyle.SMALL -> {
                val binding = ScalingHeaderViewSmallBinding.inflate(
                    LayoutInflater.from(context),
                    this,
                    true,
                )
                binding.titleTextView
            }
        }
    }

    fun onScrolled(currentOffset: Int) {
        val textView = titleTextView ?: return
        val dip2px = UIHelper.dip2px(context, 48f)
        val scale = min(
            1f,
            max(
                0f,
                1f - (currentOffset * 0.75f) / (dip2px + textView.height),
            ),
        )
        textView.pivotX = textView.width / 2f
        textView.pivotY = textView.height.toFloat()
        textView.scaleX = scale
        textView.scaleY = scale
    }
}
