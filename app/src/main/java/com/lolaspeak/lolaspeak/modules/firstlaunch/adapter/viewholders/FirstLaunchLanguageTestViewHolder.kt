package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import androidx.core.content.ContextCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FirstLaunchLanguageTestViewBinding
import com.lolaspeak.lolaspeak.extensions.isSmallScreen
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter

class FirstLaunchLanguageTestViewHolder(
    binding: FirstLaunchLanguageTestViewBinding,
) : FirstLaunchPageAdapter.FirstLaunchPageViewHolder(binding.root) {

    init {
        val timeText = binding.timeTextView.text?.toString().orEmpty()
        val newlineIndex = timeText.indexOf('\n')
        if (newlineIndex != -1 && newlineIndex < timeText.length - 1) {
            val spannable = SpannableString(timeText)
            val colorStart = newlineIndex + 1
            val color = ContextCompat.getColor(binding.root.context, R.color.warnings_blue)
            spannable.setSpan(
                ForegroundColorSpan(color),
                colorStart,
                timeText.length,
                SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE,
            )
            binding.timeTextView.text = spannable
        }
        itemView.context?.let { context ->
            val sizeDp = if (context.isSmallScreen()) 220f else 280f
            val sizePx = UIHelper.dip2px(context, sizeDp)
            binding.logoImage.layoutParams = binding.logoImage.layoutParams.apply {
                height = sizePx
                width = sizePx
            }
        }
    }
}
