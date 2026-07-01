package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.LabeledContainerBinding

class LabeledContainer @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : LinearLayout(context, attrs, defStyleAttr) {

    private val binding: LabeledContainerBinding =
        LabeledContainerBinding.inflate(LayoutInflater.from(context), this, true)

    var label: CharSequence
        get() = binding.label.text ?: ""
        set(value) {
            binding.label.text = value
        }

    init {
        context.obtainStyledAttributes(attrs, R.styleable.LabeledContainer, defStyleAttr, 0).apply {
            label = getString(R.styleable.LabeledContainer_label) ?: ""
            recycle()
        }
    }

    override fun addView(child: View?, index: Int, params: ViewGroup.LayoutParams?) {
        binding.content.addView(child, index, params)
    }
}
