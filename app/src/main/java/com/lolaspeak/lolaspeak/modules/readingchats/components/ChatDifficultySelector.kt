package com.lolaspeak.lolaspeak.modules.readingchats.components

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.os.bundleOf
import androidx.fragment.app.setFragmentResult
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.ChatDifficultySelectorBinding
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty

class ChatDifficultySelector : EdgeToEdgeBottomSheetDialogFragment() {

    private var _binding: ChatDifficultySelectorBinding? = null
    private val binding get() = _binding!!

    private var selectedDifficulty: ChatDifficulty = ChatDifficulty.INTERMEDIATE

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
        _binding = ChatDifficultySelectorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }

    private fun configureView() {
        selectedDifficulty = arguments?.getSerializable(DIFFICULTY_PARAM) as? ChatDifficulty
            ?: ChatDifficulty.INTERMEDIATE
        binding.difficultyBeginnerButton.setOnClickListener {
            selectDifficulty(ChatDifficulty.BEGINNER)
        }
        binding.difficultyIntermediateButton.setOnClickListener {
            selectDifficulty(ChatDifficulty.INTERMEDIATE)
        }
        binding.difficultyAdvancedButton.setOnClickListener {
            selectDifficulty(ChatDifficulty.ADVANCED)
        }
        binding.difficultyGuidedButton.setOnClickListener {
            selectDifficulty(ChatDifficulty.GUIDED_SPEAKING)
        }
        showCurrentDifficulty()
    }

    private fun selectDifficulty(difficulty: ChatDifficulty) {
        selectedDifficulty = difficulty
        setFragmentResult(
            DIFFICULTY_REQUEST_KEY,
            bundleOf(DIFFICULTY_PARAM to difficulty),
        )
        showCurrentDifficulty()
        dismiss()
    }

    private fun showCurrentDifficulty() {
        binding.difficultyBeginnerTick.setImageResource(R.color.transparent)
        binding.difficultyIntermediateTick.setImageResource(R.color.transparent)
        binding.difficultyAdvancedTick.setImageResource(R.color.transparent)
        binding.difficultyGuidedTick.setImageResource(R.color.transparent)
        val tick: ImageView = when (selectedDifficulty) {
            ChatDifficulty.BEGINNER -> binding.difficultyBeginnerTick
            ChatDifficulty.INTERMEDIATE -> binding.difficultyIntermediateTick
            ChatDifficulty.ADVANCED -> binding.difficultyAdvancedTick
            ChatDifficulty.GUIDED_SPEAKING -> binding.difficultyGuidedTick
        }
        tick.setImageResource(R.drawable.list_icon_selected_24)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "ChatDifficultySelector"
        const val DIFFICULTY_PARAM = "DIFFICULTY_PARAM"
        const val DIFFICULTY_REQUEST_KEY = "DIFFICULTY_REQUEST_KEY"

        @JvmField
        val INSTANCE = Companion

        fun newInstance(difficulty: ChatDifficulty): ChatDifficultySelector {
            return ChatDifficultySelector().apply {
                arguments = bundleOf(DIFFICULTY_PARAM to difficulty)
            }
        }
    }
}
