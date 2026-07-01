package com.lolaspeak.lolaspeak.modules.main.components

import android.animation.ObjectAnimator
import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
import androidx.core.os.bundleOf
import androidx.fragment.app.setFragmentResult
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.GiftForYouModalBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

class GiftForYouModal : EdgeToEdgeBottomSheetDialogFragment() {

    private var _binding: GiftForYouModalBinding? = null
    private val binding get() = _binding!!

    private var starImageAnimator: ObjectAnimator? = null

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return super.onCreateDialog(savedInstanceState).apply {
            context.setTheme(R.style.BottomSheetDialogTheme)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = GiftForYouModalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }

    private fun configureView() {
        val source = arguments?.getSerializable(ACTIVITY_SOURCE_PARAM) as? Source ?: Source.UNKNOWN
        starImageAnimator = ObjectAnimator.ofFloat(binding.starImage, View.ROTATION, 0f, 360f).apply {
            duration = 30000L
            repeatCount = ObjectAnimator.INFINITE
            interpolator = LinearInterpolator()
            start()
        }
        context?.let {
            binding.continueButton.background = BackgroundFactory.primaryButton(it, 16f, 1f)
        }
        binding.continueButton.setOnClickListener {
            setFragmentResult(
                CONTINUE_RESULT_KEY,
                bundleOf(ACTIVITY_SOURCE_PARAM to source),
            )
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        starImageAnimator?.cancel()
        _binding = null
    }

    companion object {
        const val TAG = "GiftForYouModal"
        const val CONTINUE_RESULT_KEY = "CONTINUE_RESULT_KEY"
        const val ACTIVITY_SOURCE_PARAM = "ACTIVITY_SOURCE_PARAM"

        @JvmField
        val INSTANCE = Companion

        fun newInstance(source: Source): GiftForYouModal {
            return GiftForYouModal().apply {
                arguments = bundleOf(ACTIVITY_SOURCE_PARAM to source)
            }
        }
    }
}
