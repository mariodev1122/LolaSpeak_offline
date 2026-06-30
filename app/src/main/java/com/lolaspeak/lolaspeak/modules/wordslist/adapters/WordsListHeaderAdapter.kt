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
        itemsCountTextView?.text = itemsCountTextView?.resources?.getQuantityString(
            R.plurals.common_plural_words,
            count,
            count,
        )
        sortButton?.visibility = if (count > 0) View.VISIBLE else View.INVISIBLE
        menuButton?.visibility =
            if (wordsCollectionKind == WordsCollectionKind.USER_PACKS) View.VISIBLE else View.INVISIBLE

        if (wordsCollectionKind == WordsCollectionKind.USER_PACKS) {
            packEmoji?.visibility = View.VISIBLE
            packEmoji?.text = packEmojiText
        } else {
            packEmoji?.visibility = View.GONE
            packEmoji?.text = ""
        }

        when (wordsCollectionKind) {
            WordsCollectionKind.PACKS -> {
                packIcon?.let { icon ->
                    if (packIconUrl.isNotEmpty()) {
                        icon.visibility = View.VISIBLE
                        DownloadImageTask(icon).execute(packIconUrl, null)
                    } else {
                        icon.visibility = View.GONE
                    }
                }
            }
            WordsCollectionKind.FAVORITES -> {
                packIcon?.visibility = View.VISIBLE
                packIcon?.setImageResource(R.drawable.ic_favorites_glassy)
            }
            else -> {
                packIcon?.visibility = View.GONE
            }
        }

        when (wordsCollectionKind) {
            WordsCollectionKind.FAVORITES ->
                titleTextView?.setText(R.string.screen_favorites_title)
            WordsCollectionKind.COMPLETED ->
                titleTextView?.setText(R.string.screen_unspeakable_list_learned_header_title)
            WordsCollectionKind.IN_PROGRESS ->
                titleTextView?.setText(R.string.screen_unspeakable_list_inProgress_header_title)
            else ->
                titleTextView?.text = packTitle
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
