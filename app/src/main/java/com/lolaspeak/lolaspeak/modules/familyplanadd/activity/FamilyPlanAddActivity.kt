package com.lolaspeak.lolaspeak.modules.familyplanadd.activity

import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.media3.common.C
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityFamilyPlanAddBinding
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.familyplanadd.FamilyPlanAddConfigurator
import com.lolaspeak.lolaspeak.modules.familyplanadd.interactor.FamilyPlanAddInteractorInput
import com.lolaspeak.lolaspeak.modules.familyplanadd.router.FamilyPlanAddRouterInput
import com.r0adkll.slidr.Slidr

class FamilyPlanAddActivity : LocalizedActivity(), FamilyPlanAddActivityInput {

    private lateinit var interactor: FamilyPlanAddInteractorInput
    private lateinit var router: FamilyPlanAddRouterInput
    private lateinit var binding: ActivityFamilyPlanAddBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFamilyPlanAddBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        FamilyPlanAddConfigurator.configure(this)
        configureView()
    }

    fun configure(interactor: FamilyPlanAddInteractorInput, router: FamilyPlanAddRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(window.decorView) { _, insets ->
            val imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
            val imeBottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout(),
            )
            val root = binding.root as ConstraintLayout
            root.setPadding(
                root.paddingLeft,
                systemBars.top,
                root.paddingRight,
                if (imeVisible) imeBottom else systemBars.bottom,
            )
            insets
        }
        binding.backButton.setOnClickListener {
            interactor.close()
        }
        binding.textEdit.background = BackgroundFactory.INSTANCE.textInput(this, 24f, 1f)
        binding.textEdit.setOnEditorActionListener { textView, actionId, _ ->
            if (actionId != EditorInfo.IME_ACTION_SEND) {
                return@setOnEditorActionListener false
            }
            binding.sendButton.performHapticFeedback()
            interactor.requestAddAccount(textView.text.toString())
            true
        }
        binding.sendButton.background = BackgroundFactory.INSTANCE.primaryButton(this, 24f, 1f)
        binding.sendButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestAddAccount(binding.textEdit.text?.toString().orEmpty())
        }
    }

    override fun close() {
        router.close()
    }

    override fun displaySendButtonState(enabled: Boolean) {
        binding.sendButton.isEnabled = enabled
    }

    override fun displayButtonLoader(visible: Boolean) {
        if (visible) {
            binding.progressButton.visibility = View.VISIBLE
            binding.sendButton.text = ""
        } else {
            binding.progressButton.visibility = View.GONE
            binding.sendButton.setText(R.string.settings_family_members_sending_action_button)
        }
    }

    override fun displayIncorrectEmailBanner() {
        InnerNotificationBanner.Builder(this)
            .type(InnerNotificationBanner.NotificationType.ERROR)
            .duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)
            .title(getString(R.string.screen_setting_auth_error_incorrect_email))
            .show()
    }

    override fun displayHideKeyboard() {
        binding.textEdit.hideKeyboard()
    }
}
