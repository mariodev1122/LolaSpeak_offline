package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.text.SpannableString
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.util.AttributeSet
import android.util.TypedValue
import android.view.View
import android.widget.TextView
import androidx.appcompat.widget.AppCompatTextView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.UIHelper

class PrivacyAndTermsComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : AppCompatTextView(context, attrs, defStyleAttr) {

    private var privacyPolicyClickListener: (() -> Unit)? = null
    private var termsAndConditionsClickListener: (() -> Unit)? = null

    init {
        val privacyText = resources.getString(R.string.paywall_footer_conditions)
        val termsText = resources.getString(R.string.paywall_footer_terms)
        val spannable = SpannableString("$termsText • $privacyText")
        addClickableSpan(spannable, privacyText) { privacyPolicyClicked() }
        addClickableSpan(spannable, termsText) { termsAndConditionsClicked() }
        setText(spannable, BufferType.SPANNABLE)
        movementMethod = LinkMovementMethod.getInstance()
        highlightColor = 0
        textAlignment = TEXT_ALIGNMENT_CENTER
        letterSpacing = 0.02f
        setTextColor(context.getColor(R.color.text_label03))
        setLineSpacing(UIHelper.dip2px(context, 4f).toFloat(), 1f)
        setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)
    }

    private fun addClickableSpan(
        spannableString: SpannableString,
        spanText: String,
        onClickHandler: () -> Unit,
    ) {
        val span = object : ClickableSpan() {
            override fun updateDrawState(textPaint: TextPaint) {
                super.updateDrawState(textPaint)
                textPaint.isUnderlineText = false
                textPaint.color = context.getColor(R.color.text_label01)
            }

            override fun onClick(view: View) {
                onClickHandler()
            }
        }
        val start = spannableString.indexOf(spanText)
        spannableString.setSpan(span, start, start + spanText.length, SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE)
    }

    private fun privacyPolicyClicked() {
        privacyPolicyClickListener?.invoke()
    }

    private fun termsAndConditionsClicked() {
        termsAndConditionsClickListener?.invoke()
    }

    fun setPrivacyPolicyClickListener(listener: () -> Unit) {
        privacyPolicyClickListener = listener
    }

    fun setTermsAndConditionsClickListener(listener: () -> Unit) {
        termsAndConditionsClickListener = listener
    }
}
