package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.util.TypedValue
import android.widget.TextView
import androidx.appcompat.widget.AppCompatTextView
import com.lolaspeak.lolaspeak.R

class AdaptiveTextView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : AppCompatTextView(context, attrs, defStyleAttr) {

    private var isTextAdjusted: Boolean = false
    private var minTextSize: Float = 8f

    init {
        context.obtainStyledAttributes(attrs, R.styleable.AdaptiveTextView, defStyleAttr, 0).apply {
            minTextSize = getDimension(R.styleable.AdaptiveTextView_minTextSize, 8f)
            recycle()
        }
    }

    private fun adjustTextSize() {
        if (isTextAdjusted) {
            return
        }
        post {
            val availableWidth = measuredWidth - paddingLeft - paddingRight
            val longestWord = findLongestWord() ?: return@post
            if (paint.measureText(longestWord) <= availableWidth) {
                return@post
            }
            var textSize = getTextSize()
            while (paint.measureText(longestWord) > availableWidth && textSize > minTextSize) {
                textSize -= 1f
                setTextSize(TypedValue.COMPLEX_UNIT_PX, textSize)
                if (textSize <= minTextSize) {
                    break
                }
            }
            isTextAdjusted = true
        }
    }

    private fun findLongestWord(): String? {
        return Regex("\\s+")
            .split(text.toString())
            .maxByOrNull { it.length }
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        adjustTextSize()
    }

    override fun setText(text: CharSequence?, type: BufferType?) {
        super.setText(text, type)
        isTextAdjusted = false
        adjustTextSize()
    }
}
