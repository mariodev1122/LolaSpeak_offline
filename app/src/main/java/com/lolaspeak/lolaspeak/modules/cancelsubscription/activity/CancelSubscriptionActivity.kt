package com.lolaspeak.lolaspeak.modules.cancelsubscription.activity

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.widget.doOnTextChanged
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityCancelSubscriptionBinding
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.openGooglePlayStartScreen
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.cancelsubscription.CancelSubscriptionConfigurator
import com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractorInput
import com.lolaspeak.lolaspeak.modules.cancelsubscription.router.CancelSubscriptionRouterInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.adapters.UserComplaintReasonAdapter
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import com.r0adkll.slidr.Slidr

class CancelSubscriptionActivity : LocalizedActivity(), CancelSubscriptionActivityInput {

    private lateinit var interactor: CancelSubscriptionInteractorInput
    private lateinit var router: CancelSubscriptionRouterInput
    private lateinit var binding: ActivityCancelSubscriptionBinding
    private lateinit var reasonAdapter: UserComplaintReasonAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCancelSubscriptionBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        CancelSubscriptionConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: CancelSubscriptionInteractorInput, router: CancelSubscriptionRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(window.decorView) { _, insets ->
            val imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
            val imeBottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            val systemInsets = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout(),
            )
            binding.reasonsContainer.setPadding(
                binding.reasonsContainer.paddingLeft,
                systemInsets.top,
                binding.reasonsContainer.paddingRight,
                binding.reasonsContainer.paddingBottom,
            )
            if (imeVisible) {
                binding.root.setPadding(
                    binding.root.paddingLeft,
                    binding.root.paddingTop,
                    binding.root.paddingRight,
                    imeBottom,
                )
                binding.reasonsContainer.post {
                    binding.reasonsContainer.fullScroll(View.FOCUS_DOWN)
                }
            } else {
                binding.root.setPadding(
                    binding.root.paddingLeft,
                    binding.root.paddingTop,
                    binding.root.paddingRight,
                    systemInsets.bottom,
                )
            }
            insets
        }
        binding.closeButton.setOnClickListener { interactor.close() }
        binding.backButton.setOnClickListener { interactor.close() }
        binding.reasonsRecyclerView.layoutManager = LinearLayoutManager(this)
        reasonAdapter = UserComplaintReasonAdapter { item ->
            binding.reasonsRecyclerView.performHapticFeedback()
            interactor.reasonSelected(item)
        }
        binding.reasonsRecyclerView.adapter = reasonAdapter
        binding.reasonTextInput.background = BackgroundFactory.INSTANCE.textInput(this, 0f, 0f)
        binding.reasonTextInput.doOnTextChanged { text, _, _, _ ->
            interactor.reasonTextChanged(text?.toString().orEmpty())
        }
        binding.continueButton.background = BackgroundFactory.INSTANCE.primaryButton(this, 0f, 0f)
        binding.continueButton.setOnClickListener {
            binding.reasonTextInput.hideKeyboard()
            binding.continueButton.performHapticFeedback()
            interactor.requestContinue()
        }
    }

    override fun close() = router.close()

    override fun displayCancellationReasons(reasons: List<UserComplaintReasonItem>) {
        reasonAdapter.submitList(reasons)
    }

    override fun displayContinueButtonState(enabled: Boolean) {
        binding.continueButton.isEnabled = enabled
    }

    override fun displayConfirmationAlert() {
        AlertDialog.Builder(this, R.style.Dialog)
            .setTitle(R.string.screen_settings_cancel_subscription_alert_title)
            .setMessage(R.string.screen_settings_cancel_subscription_alert_message)
            .setCancelable(false)
            .setPositiveButton(R.string.common_ok) { _, _ -> interactor.continueCancellation() }
            .setNegativeButton(R.string.common_cancel, null)
            .create()
            .show()
    }

    override fun displayStoreInstructions() {
        binding.continueButton.setText(R.string.screen_settings_cancel_subscription_open_google_play)
        binding.continueButton.setOnClickListener {
            binding.continueButton.performHapticFeedback()
            interactor.requestGooglePlayStartScreen()
        }
        displayInstructions(binding.storeInstructionsContainer)
    }

    override fun displayWebInstructions() {
        binding.continueButton.isVisible = false
        displayInstructions(binding.webInstructionsContainer)
    }

    private fun displayInstructions(instructionsContainer: View) {
        binding.continueButton.performHapticFeedback()
        binding.reasonsContainer.isVisible = false
        instructionsContainer.isVisible = true
        binding.backButton.isVisible = false
        binding.closeButton.isVisible = true
    }

    override fun displayGooglePlayStartScreen() = openGooglePlayStartScreen()
}
