package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.util.AttributeSet
import android.widget.TextView
import androidx.appcompat.widget.AppCompatTextView
import androidx.core.content.ContextCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult

class PronunciationTranscriptionView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : AppCompatTextView(context, attrs, defStyleAttr) {

    init {
        setTextColor(context.getColor(R.color.text_label04))
    }

    fun clearFormatting() {
        text = text.toString()
    }

    fun setTargetSymbols(targetSymbols: List<String>) {
        if (targetSymbols.isEmpty()) {
            return
        }
        val spannableString = SpannableString(text)
        val indices = targetSymbols.flatMap { symbol ->
            Regex(symbol).findAll(text).map { match ->
                WordIndex(match.range.first, match.range.last + 1)
            }
        }
        if (indices.isEmpty()) {
            return
        }
        val color = ContextCompat.getColor(context, R.color.warnings_blue)
        for (wordIndex in indices) {
            spannableString.setSpan(
                ForegroundColorSpan(color),
                wordIndex.start,
                wordIndex.end,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE,
            )
        }
        setText(spannableString, BufferType.SPANNABLE)
    }

    fun setPronunciationResult(result: ProcessedPronunciationResult) {
        val spannableString = SpannableString(result.transcription)
        setSpanWithIndices(
            spannableString,
            result.incorrectIndices,
            ContextCompat.getColor(context, R.color.warnings_red),
        )
        setSpanWithIndices(
            spannableString,
            result.correctIndices,
            ContextCompat.getColor(context, R.color.warnings_green),
        )
        setSpanWithIndices(
            spannableString,
            result.errorIndices,
            ContextCompat.getColor(context, R.color.warnings_yellow),
        )
        setText(spannableString, BufferType.SPANNABLE)
    }

    private fun setSpanWithIndices(
        spannable: Spannable,
        indices: List<WordIndex>,
        color: Int,
    ) {
        for (wordIndex in indices) {
            if (wordIndex.end > spannable.length) {
                wordIndex.end = spannable.length
            }
            spannable.setSpan(
                ForegroundColorSpan(color),
                wordIndex.start,
                wordIndex.end,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE,
            )
        }
    }
}
