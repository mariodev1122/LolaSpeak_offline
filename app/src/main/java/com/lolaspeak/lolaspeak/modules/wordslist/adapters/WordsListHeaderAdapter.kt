package com.lolaspeak.lolaspeak.modules.wordslist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsListRecyclerHeaderBinding
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class WordsListHeaderAdapter(
    private val onCloseClicked: () -> Unit,
    private val onMenuClicked: () -> Unit,
    private val onSortClicked: () -> Unit,
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var itemsCountTextView: TextView? = null
    private var menuButton: ImageButton? = null
    private var packEmoji: TextView? = null
    private var packIcon: ImageView? = null
    private var sortButton: TextView? = null
    private var titleTextView: TextView? = null

    override fun getItemCount(): Int = 1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WordsListRecyclerHeaderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return HeaderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) = Unit

    fun updateData(
        wordsCollectionKind: WordsCollectionKind,
        packTitle: String,
        packIconUrl: String,
        packEmojiText: String,
        count: Int,
    ) {
        val itemsCountView = itemsCountTextView
        if (itemsCountView != null) {
            val resources = itemsCountTextView!!.resources
            itemsCountView.text = resources.getQuantityString(
                R.plurals.common_plural_words,
                count,
                count,
            )
        }
        val sortView = sortButton
        if (sortView != null) {
            sortView.visibility = if (count > 0) View.VISIBLE else View.INVISIBLE
        }
        val menuView = menuButton
        if (menuView != null) {
            menuView.visibility =
                if (wordsCollectionKind == WordsCollectionKind.USER_PACKS) View.VISIBLE else View.INVISIBLE
        }
        if (wordsCollectionKind == WordsCollectionKind.USER_PACKS) {
            val emojiView = packEmoji
            if (emojiView != null) {
                emojiView.visibility = View.VISIBLE
            }
            val emojiTextView = packEmoji
            if (emojiTextView != null) {
                emojiTextView.text = packEmojiText
            }
        } else {
            val emojiView = packEmoji
            if (emojiView != null) {
                emojiView.visibility = View.GONE
            }
            val emojiTextView = packEmoji
            if (emojiTextView != null) {
                emojiTextView.text = ""
            }
        }
        when (wordsCollectionKind) {
            WordsCollectionKind.PACKS -> {
                val iconView = packIcon
                if (iconView != null) {
                    if (packIconUrl.length > 0) {
                        iconView.visibility = View.VISIBLE
                        DownloadImageTask(iconView).execute(packIconUrl, null)
                    } else {
                        iconView.visibility = View.GONE
                    }
                }
            }
            WordsCollectionKind.FAVORITES -> {
                val iconView = packIcon
                if (iconView != null) {
                    iconView.visibility = View.VISIBLE
                }
                val favoritesIcon = packIcon
                if (favoritesIcon != null) {
                    favoritesIcon.setImageResource(R.drawable.ic_favorites_glassy)
                }
            }
            else -> {
                val iconView = packIcon
                if (iconView != null) {
                    iconView.visibility = View.GONE
                }
            }
        }
        when (wordsCollectionKind) {
            WordsCollectionKind.FAVORITES -> {
                val titleView = titleTextView
                if (titleView != null) {
                    titleView.setText(R.string.screen_favorites_title)
                }
            }
            WordsCollectionKind.COMPLETED -> {
                val titleView = titleTextView
                if (titleView != null) {
                    titleView.setText(R.string.screen_unspeakable_list_learned_header_title)
                }
            }
            WordsCollectionKind.IN_PROGRESS -> {
                val titleView = titleTextView
                if (titleView != null) {
                    titleView.setText(R.string.screen_unspeakable_list_inProgress_header_title)
                }
            }
            else -> {
                val titleView = titleTextView
                if (titleView != null) {
                    titleView.text = packTitle
                }
            }
        }
    }

    inner class HeaderViewHolder(
        binding: WordsListRecyclerHeaderBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            itemsCountTextView = binding.itemsCountTextView
            titleTextView = binding.titleTextView
            packIcon = binding.packIcon
            packEmoji = binding.packEmoji
            sortButton = binding.sortButton
            menuButton = binding.menuButton
            binding.closeButton.setOnClickListener { onCloseClicked() }
            binding.menuButton.setOnClickListener { onMenuClicked() }
            binding.sortButton.setOnClickListener { onSortClicked() }
        }
    }
}
