package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import androidx.appcompat.widget.AppCompatTextView
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback

class WordClickableTextView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : AppCompatTextView(context, attrs, defStyleAttr) {

    private var lastXClickPosition: Float? = null
    private var lastYClickPosition: Float? = null
    private var wordClickListener: ((word: String, index: Int) -> Unit)? = null

    init {
        setOnTouchListener { view, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    if (wordClickListener != null) {
                        lastXClickPosition = event.x
                        lastYClickPosition = event.y
                    }
                }

                MotionEvent.ACTION_UP -> view.performClick()
            }
            true
        }
        setOnClickListener {
            val listener = wordClickListener ?: return@setOnClickListener
            performHapticFeedback()
            val x = lastXClickPosition ?: 0f
            val y = lastYClickPosition ?: 0f
            val result = findWordForRightHanded(getOffsetForPosition(x, y))
            if (result.word.isNotEmpty()) {
                listener(result.word, result.index)
            }
        }
    }

    fun setWordClickListener(listener: (word: String, index: Int) -> Unit) {
        wordClickListener = listener
    }

    private data class ClickResult(val word: String, val index: Int)

    private fun findWordForRightHanded(originalOffset: Int): ClickResult {
        var start = originalOffset
        var end = originalOffset

        if (text.length == start) {
            start--
            end--
        }
        if (start > 0 && text.getOrNull(start) == ' ') {
            start--
            end--
        }

        try {
            while (text[start] != ' ' && text[start] != '\n') {
                start--
            }
        } catch (_: StringIndexOutOfBoundsException) {
            start = 0
        }

        while (text[end] != ' ' && text[end] != '\n') {
            try {
                end++
            } catch (_: StringIndexOutOfBoundsException) {
                end = text.length
            }
        }

        val trailingChar = text.getOrNull(end - 1)
        if (trailingChar in listOf(',', '.', '!', '?', ':', ';')) {
            end--
        }

        return try {
            val word = text.subSequence(start, end).toString().trim()
            val prefix = text.subSequence(0, start).toString().trim()
            val index = if (prefix.isNotEmpty()) prefix.split(' ').size else 0
            ClickResult(word, index)
        } catch (_: Exception) {
            ClickResult("", -1)
        }
    }
}
