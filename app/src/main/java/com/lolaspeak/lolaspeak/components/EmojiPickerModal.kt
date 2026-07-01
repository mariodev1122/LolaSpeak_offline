package com.lolaspeak.lolaspeak.components

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.emoji2.emojipicker.EmojiViewItem
import androidx.emoji2.emojipicker.RecentEmojiProvider
import androidx.fragment.app.setFragmentResult
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.EmojiPickerModalBinding

class EmojiPickerModal : EdgeToEdgeBottomSheetDialogFragment() {

    private var _binding: EmojiPickerModalBinding? = null
    private val binding get() = _binding!!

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
        _binding = EmojiPickerModalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }

    private fun configureView() {
        context?.let {
        binding.emojiPickerView.setRecentEmojiProvider(NeverEmptyRecentEmojiProvider(it))
        }
        binding.emojiPickerView.setOnEmojiPickedListener { emojiViewItem: EmojiViewItem ->
            setFragmentResult(
                EMOJI_PICKER_MODAL_RESULT_KEY,
                bundleOf(EMOJI_PICKER_MODAL_RESULT_PARAM to emojiViewItem.emoji),
            )
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private class NeverEmptyRecentEmojiProvider(context: android.content.Context) : RecentEmojiProvider {
        private val sharedPreferences = context.getSharedPreferences(
            context.packageName + RECENT_EMOJI_LIST_FILE_NAME,
            android.content.Context.MODE_PRIVATE,
        )
        private val recentEmojiList: MutableList<String>

        init {
            val stored = sharedPreferences.getString(PREF_KEY_RECENT_EMOJI, null)
            recentEmojiList = stored
                ?.split(SPLIT_CHAR)
                ?.toMutableList()
                ?: mutableListOf()
            if (recentEmojiList.isEmpty()) {
                recordSelection(DEFAULT_RECENT_EMOJI)
            }
        }

        override suspend fun getRecentEmojiList(): List<String> = recentEmojiList

        override fun recordSelection(emoji: String) {
            recentEmojiList.remove(emoji)
            recentEmojiList.add(0, emoji)
            saveToPreferences()
        }

        private fun saveToPreferences() {
            sharedPreferences.edit()
                .putString(PREF_KEY_RECENT_EMOJI, recentEmojiList.joinToString(SPLIT_CHAR))
                .commit()
        }

        companion object {
            private const val DEFAULT_RECENT_EMOJI = "😊"
            private const val PREF_KEY_RECENT_EMOJI = "pref_key_recent_emoji"
            private const val RECENT_EMOJI_LIST_FILE_NAME = ".NeverEmptyRecentEmojiProvider"
            private const val SPLIT_CHAR = ","
        }
    }

    companion object {
        const val TAG = "EmojiPickerModal"
        const val EMOJI_PICKER_MODAL_RESULT_KEY = "EMOJI_PICKER_MODAL_RESULT_KEY"
        const val EMOJI_PICKER_MODAL_RESULT_PARAM = "EMOJI_PICKER_MODAL_RESULT_PARAM"

        @JvmField
        val INSTANCE = Companion

        fun newInstance(): EmojiPickerModal = EmojiPickerModal()
    }
}
