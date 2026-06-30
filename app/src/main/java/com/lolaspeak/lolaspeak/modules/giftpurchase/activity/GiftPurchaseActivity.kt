package com.lolaspeak.lolaspeak.modules.giftpurchase.activity

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.ClipData
import android.content.ClipboardManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.animation.LinearInterpolator
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.FileProvider
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GradientBorderView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityGiftPurchaseBinding
import com.lolaspeak.lolaspeak.extensions.copyRawFileToFile
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.giftpurchase.GiftPurchaseConfigurator
import com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractorInput
import com.lolaspeak.lolaspeak.modules.giftpurchase.router.GiftPurchaseRouterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import java.io.File

class GiftPurchaseActivity : LocalizedActivity(), GiftPurchaseActivityInput {

    private lateinit var interactor: GiftPurchaseInteractorInput
    private lateinit var router: GiftPurchaseRouterInput
    private lateinit var binding: ActivityGiftPurchaseBinding
    private var starImageAnimator: ObjectAnimator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGiftPurchaseBinding.inflate(layoutInflater)
        setContentView(binding.root)
        GiftPurchaseConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: GiftPurchaseInteractorInput, router: GiftPurchaseRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.giftPurchaseScreen.apply {
            purchaseCloseButton.setOnClickListener { interactor.requestToClose() }
            twelveMonthsOption.setOnClickListener {
                twelveMonthsOption.performHapticFeedback()
                interactor.requestOfferByDuration(OfferDuration.ANNUAL)
            }
            threeMonthsOption.setOnClickListener {
                threeMonthsOption.performHapticFeedback()
                interactor.requestOfferByDuration(OfferDuration.THREE_MONTH)
            }
            continueButton.background = BackgroundFactory.INSTANCE.primaryButton(this@GiftPurchaseActivity, 0f, 0f)
            continueButton.setOnClickListener {
                continueButton.performHapticFeedback()
                interactor.requestPayment(this@GiftPurchaseActivity)
            }
        }
        binding.giftShareScreen.apply {
            shareCloseButton.setOnClickListener { interactor.close() }
            copyIcon.background = BackgroundFactory.INSTANCE.normalTextInput(this@GiftPurchaseActivity, 12f, 1f)
            copyCodeButton.background = BackgroundFactory.INSTANCE.secondaryButton(this@GiftPurchaseActivity, 0f, 0f)
            copyCodeButton.setOnClickListener { interactor.requestActivationCodeCopy() }
            shareButton.background = BackgroundFactory.INSTANCE.primaryButton(this@GiftPurchaseActivity, 0f, 0f)
            shareButton.setOnClickListener { interactor.requestActivationCodeShare() }
        }
    }

    override fun close() = router.close()

    override fun displayRepeatTap() = interactor.requestPayment(this)

    override fun displayPriceData(annualPrice: String, threeMonthPrice: String) {
        binding.giftPurchaseScreen.apply {
            twelveMonthsPeriodText.text = resources.getQuantityString(R.plurals.common_plural_months, 12, 12)
            threeMonthsPeriodText.text = resources.getQuantityString(R.plurals.common_plural_months, 3, 3)
            twelveMonthsPriceText.text = annualPrice
            threeMonthsPriceText.text = threeMonthPrice
        }
    }

    override fun displayOptionsAnimation(currentOfferDuration: OfferDuration) {
        when (currentOfferDuration) {
            OfferDuration.ANNUAL -> {
                animateOption(OfferDuration.ANNUAL, selected = true)
                animateOption(OfferDuration.THREE_MONTH, selected = false)
            }
            OfferDuration.THREE_MONTH -> {
                animateOption(OfferDuration.THREE_MONTH, selected = true)
                animateOption(OfferDuration.ANNUAL, selected = false)
            }
            OfferDuration.WEEKLY, OfferDuration.MONTHLY -> Unit
        }
    }

    override fun displayCloseAlert() {
        AlertDialog.Builder(this, R.style.Dialog)
            .setMessage(R.string.screen_gift_purchase_available_in_profile)
            .setCancelable(false)
            .setPositiveButton(R.string.common_got_it) { _, _ -> interactor.close() }
            .create()
            .show()
    }

    override fun displayPurchaseCompleted(purchasedDuration: Int, generatedGiftCode: String) {
        binding.giftShareScreen.apply {
            when (purchasedDuration) {
                3 -> giftLogo.setImageResource(R.drawable.gift_purchase_completed_box)
                12 -> giftLogo.setImageResource(R.drawable.gift_purchase_completed_heart)
            }
            purchasedPeriodText.text = resources.getQuantityString(
                R.plurals.common_plural_months_of_premium,
                purchasedDuration,
                purchasedDuration,
            )
            starImageAnimator = ObjectAnimator.ofFloat(starImage, View.ROTATION, 0f, 360f).apply {
                duration = 30_000L
                repeatCount = ObjectAnimator.INFINITE
                interpolator = LinearInterpolator()
                start()
            }
            activationCodeText.text = generatedGiftCode
        }
        binding.viewPager.currentItem = 1
    }

    override fun displayActivationCodeCopy(generatedGiftCode: String) {
        val clipboard = getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("Generated Gift Code", generatedGiftCode))
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.S_V2) {
            android.widget.Toast.makeText(this, R.string.common_copied_to_clipboard, android.widget.Toast.LENGTH_SHORT).show()
        }
    }

    override fun displayActivationCodeShare(purchasedDuration: Int, generatedGiftCode: String) {
        val file = File(filesDir, "gift_image.jpg").apply { deleteOnExit() }
        val copied = when (purchasedDuration) {
            3 -> copyRawFileToFile(R.raw.gift_3_months_image, file.absolutePath)
            12 -> copyRawFileToFile(R.raw.gift_12_months_image, file.absolutePath)
            else -> false
        }
        if (copied) {
            val uri = FileProvider.getUriForFile(this, packageName, file)
            val months = resources.getQuantityString(R.plurals.common_plural_months, purchasedDuration, purchasedDuration)
            val text = getString(R.string.screen_gift_purchase_share_text_content, months, generatedGiftCode)
            router.openActivationCodeShare(uri, text)
        }
    }

    override fun displayContinueButtonState(loading: Boolean) {
        binding.giftPurchaseScreen.apply {
            if (loading) {
                continueButtonProgress.visibility = View.VISIBLE
                continueButton.text = ""
            } else {
                continueButtonProgress.visibility = View.GONE
                continueButton.setText(R.string.common_continue)
            }
        }
    }

    private fun animateOption(offerDuration: OfferDuration, selected: Boolean) {
        val screen = binding.giftPurchaseScreen
        val optionBox = if (offerDuration == OfferDuration.ANNUAL) screen.twelveMonthsOptionBox else screen.threeMonthsOptionBox
        val bgSelected = if (offerDuration == OfferDuration.ANNUAL) screen.twelveMonthsBgSelected else screen.threeMonthsBgSelected
        val borderSelected = if (offerDuration == OfferDuration.ANNUAL) screen.twelveMonthsBorderSelected else screen.threeMonthsBorderSelected
        val borderDeselected = if (offerDuration == OfferDuration.ANNUAL) screen.twelveMonthsBorderDeselected else screen.threeMonthsBorderDeselected
        val selectedIcon = if (offerDuration == OfferDuration.ANNUAL) screen.twelveMonthsSelectedIcon else screen.threeMonthsSelectedIcon
        val logo = if (offerDuration == OfferDuration.ANNUAL) screen.twelveMonthsLogo else screen.threeMonthsLogo
        val targetHeight = UIHelper.dip2px(this, if (selected) 240f else 216f)
        ValueAnimator.ofInt(optionBox.height, targetHeight).apply {
            interpolator = LinearInterpolator()
            duration = 250L
            addUpdateListener { animator ->
                optionBox.layoutParams = optionBox.layoutParams.apply {
                    height = animator.animatedValue as Int
                }
            }
            start()
        }
        val alpha = if (selected) 1f else 0f
        bgSelected.animate().alpha(alpha).setDuration(250L).withLayer().start()
        borderSelected.animate().alpha(alpha).setDuration(250L).withLayer().start()
        borderDeselected.animate().alpha(1f - alpha).setDuration(250L).withLayer().start()
        selectedIcon.animate().alpha(alpha).setDuration(250L).withLayer().start()
        val scale = if (selected) 1f else 0.8f
        logo.animate().scaleX(scale).scaleY(scale).setDuration(250L).withLayer().start()
    }

    override fun onDestroy() {
        super.onDestroy()
        starImageAnimator?.cancel()
    }

    companion object {
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
    }
}
