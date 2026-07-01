package com.lolaspeak.lolaspeak.components

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.setFragmentResult
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.LockedContentHintBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory

class LockedContentHint : EdgeToEdgeBottomSheetDialogFragment() {

    private var _binding: LockedContentHintBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = LockedContentHintBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }

    private fun configureView() {
        val iconResId = arguments?.getInt(ICON_RES_ID_PARAM) ?: R.drawable.ic_locked_content_glassy
        val textResId = arguments?.getInt(TEXT_RES_ID_PARAM) ?: R.string.screen_journey_locked_content_hint_text
        val buttonTextResId = arguments?.getInt(BUTTON_TEXT_RES_ID_PARAM) ?: R.string.common_continue

        if (iconResId == 0) {
            binding.icon.visibility = View.GONE
        } else {
            binding.icon.visibility = View.VISIBLE
            binding.icon.setImageResource(iconResId)
        }
        binding.message.setText(textResId)
        if (buttonTextResId == 0) {
            binding.actionButton.visibility = View.GONE
            return
        }
        context?.let {
            binding.actionButton.background =
                BackgroundFactory.primaryButton(it, 16f, 1f)
        }
        binding.actionButton.visibility = View.VISIBLE
        binding.actionButton.setText(buttonTextResId)
        binding.actionButton.setOnClickListener {
            setFragmentResult(LOCKED_CONTENT_HINT_REQUEST_KEY, bundleOf())
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object INSTANCE {
        const val TAG = "LockedContentHint"
        const val LOCKED_CONTENT_HINT_REQUEST_KEY = "LOCKED_CONTENT_HINT_REQUEST_KEY"

        private const val ICON_RES_ID_PARAM = "ICON_RES_ID_PARAM"
        private const val TEXT_RES_ID_PARAM = "TEXT_RES_ID_PARAM"
        private const val BUTTON_TEXT_RES_ID_PARAM = "BUTTON_TEXT_RES_ID_PARAM"

        @JvmOverloads
        fun newInstance(
            iconResId: Int,
            textResId: Int,
            buttonTextResId: Int = 0,
        ): LockedContentHint {
            return LockedContentHint().apply {
                arguments = bundleOf(
                    ICON_RES_ID_PARAM to iconResId,
                    TEXT_RES_ID_PARAM to textResId,
                    BUTTON_TEXT_RES_ID_PARAM to buttonTextResId,
                )
            }
        }
    }
}
