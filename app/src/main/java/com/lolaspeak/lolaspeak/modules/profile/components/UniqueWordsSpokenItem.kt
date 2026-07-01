package com.lolaspeak.lolaspeak.modules.profile.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.UniqueWordsSpokenItemBinding

class UniqueWordsSpokenItem @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr) {

    private val binding: UniqueWordsSpokenItemBinding =
        UniqueWordsSpokenItemBinding.inflate(LayoutInflater.from(context), this, true)

    init {
        context.obtainStyledAttributes(attrs, R.styleable.UniqueWordsSpokenItem, defStyleAttr, 0).apply {
            binding.itemLabel.text = getString(R.styleable.UniqueWordsSpokenItem_itemLabel)
            binding.itemProgress.setGradientDrawable(
                getResourceId(R.styleable.UniqueWordsSpokenItem_itemProgressDrawable, 0),
            )
            recycle()
        }
    }

    fun setData(value: Int, total: Int) {
        binding.itemValue.text = value.toString()
        binding.itemTotal.text = total.toString()
        binding.itemProgress.setProgress((value.toFloat() / total) * 100, 1000L)
    }
}
