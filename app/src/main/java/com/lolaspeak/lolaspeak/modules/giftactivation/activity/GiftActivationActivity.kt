package com.lolaspeak.lolaspeak.modules.giftactivation.activity

import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import androidx.appcompat.app.AlertDialog
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityGiftActivationBinding
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.giftactivation.GiftActivationConfigurator
import com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractorInput
import com.lolaspeak.lolaspeak.modules.giftactivation.router.GiftActivationRouterInput

class GiftActivationActivity : LocalizedActivity(), GiftActivationActivityInput {

    private lateinit var interactor: GiftActivationInteractorInput
    private lateinit var router: GiftActivationRouterInput
    private lateinit var binding: ActivityGiftActivationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGiftActivationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        GiftActivationConfigurator.configure(this)
        configureView()
    }

    fun configure(interactor: GiftActivationInteractorInput, router: GiftActivationRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.close()
        }
        binding.codeInput.background = BackgroundFactory.INSTANCE.textInput(this, 24f, 1f)
        binding.codeInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                processActivationCode()
                false
            } else {
                true
            }
        }
        binding.applyButton.background = BackgroundFactory.INSTANCE.primaryButton(this, 24f, 1f)
        binding.applyButton.setOnClickListener {
            processActivationCode()
        }
        binding.successScreen.setOnStartButtonClickListener {
            interactor.requestJourneyScreen()
        }
        binding.successScreen.setOnVideoCompletionListener {
            interactor.requestJourneyScreen()
        }
    }

    private fun processActivationCode() {
        binding.codeInput.performHapticFeedback()
        binding.codeInput.hideKeyboard()
        val code = binding.codeInput.text?.toString()?.trim().orEmpty()
        if (code.isNotEmpty()) {
            interactor.requestCodeActivation(code)
        }
    }

    override fun close() {
        router.close()
    }

    override fun displayApplyButtonState(loading: Boolean) {
        if (loading) {
            binding.applyButtonProgress.visibility = View.VISIBLE
            binding.applyButton.text = ""
        } else {
            binding.applyButtonProgress.visibility = View.GONE
            binding.applyButton.setText(R.string.common_apply)
        }
    }

    override fun displaySuccessDialog(totalMonths: Int) {
        AlertDialog.Builder(this, R.style.Dialog)
            .setTitle(R.string.screen_gift_activation_successful_title)
            .setMessage(getString(R.string.screen_gift_activation_successful_message, totalMonths))
            .setCancelable(false)
            .setPositiveButton(R.string.common_ok) { _, _ ->
                interactor.requestSuccessScreen()
            }
            .create()
            .show()
    }

    override fun displayFailedDialog() {
        AlertDialog.Builder(this, R.style.Dialog)
            .setTitle(R.string.screen_gift_activation_failed_title)
            .setMessage(R.string.screen_gift_activation_failed_message)
            .setCancelable(false)
            .setPositiveButton(R.string.common_ok, null)
            .create()
            .show()
    }

    override fun displaySuccessScreen(successVideoUrl: String) {
        binding.successScreen.showSuccessScreen(successVideoUrl)
    }

    override fun displayJourneyScreen() {
        router.openMainActivity()
    }
}
