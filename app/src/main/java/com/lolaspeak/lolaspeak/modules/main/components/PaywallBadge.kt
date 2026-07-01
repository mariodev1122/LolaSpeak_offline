package com.lolaspeak.lolaspeak.modules.main.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import androidx.core.view.isVisible
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.PaywallBadgeBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType

class PaywallBadge @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr) {

    private val binding: PaywallBadgeBinding =
        PaywallBadgeBinding.inflate(LayoutInflater.from(context), this, true)

    init {
        binding.root.background = BackgroundFactory.paywallBadge(context, 0f, 0f)
    }

    @JvmOverloads
    fun setData(
        paywallType: PaywallType,
        trialAvailable: Boolean = false,
        expiresMillis: Long = 0,
        discount: Int = 0,
    ) {
        when (paywallType) {
            PaywallType.SPECIAL_OFFER, PaywallType.WINBACK_OFFER -> {
                binding.giftForYouImage.isVisible = false
                binding.giftForYouText.isVisible = false
                val text = when (paywallType) {
                    PaywallType.WINBACK_OFFER -> resources.getString(R.string.common_special_offer)
                    else -> resources.getString(R.string.banner_paywall_discount_offer, discount)
                }
                if (expiresMillis != 0L) {
                    binding.badgeTextLeft.isVisible = true
                    binding.timerTextView.isVisible = true
                    binding.iconView.isVisible = false
                    binding.badgeTextCenter.isVisible = false
                    binding.badgeTextLeft.text = text
                } else {
                    binding.timerTextView.isVisible = false
                    binding.badgeTextLeft.isVisible = false
                    binding.iconView.isVisible = true
                    binding.badgeTextCenter.isVisible = true
                    binding.iconView.setBackgroundResource(R.drawable.ic_crown)
                    binding.badgeTextCenter.text = text
                }
            }
            PaywallType.BEST_OFFER -> {
                binding.timerTextView.isVisible = false
                binding.badgeTextCenter.isVisible = false
                binding.badgeTextLeft.isVisible = false
                binding.iconView.isVisible = false
                binding.giftForYouImage.isVisible = true
                binding.giftForYouText.isVisible = true
            }
            else -> {
                binding.timerTextView.isVisible = false
                binding.giftForYouImage.isVisible = false
                binding.giftForYouText.isVisible = false
                binding.badgeTextLeft.isVisible = false
                binding.iconView.isVisible = true
                binding.badgeTextCenter.isVisible = true
                if (trialAvailable) {
                    binding.iconView.setBackgroundResource(R.drawable.ic_rocket)
                    binding.badgeTextCenter.setText(R.string.banner_paywall_free_trial)
                } else {
                    binding.iconView.setBackgroundResource(R.drawable.ic_crown)
                    binding.badgeTextCenter.setText(R.string.banner_paywall_unlimited_access)
                }
            }
        }
    }

    fun updateTimer(hours: String, minutes: String, seconds: String, warning: Boolean) {
        binding.timerTextView.text = if (hours == "00") {
            "$minutes : $seconds"
        } else {
            "$hours : $minutes : $seconds"
        }
        val colorRes = if (warning) R.color.warnings_red else R.color.text_label02
        binding.timerTextView.setTextColor(context.getColor(colorRes))
    }
}
