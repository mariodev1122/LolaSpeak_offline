package com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters

import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.PronunciationSymbolItemBinding
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem

class PronunciationSymbolsAdapter(
    private val onItemClicked: (Int) -> Unit,
) : RecyclerView.Adapter<PronunciationSymbolsAdapter.SymbolViewHolder>() {

    private val data = ArrayList<TranscriptionElementItem>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SymbolViewHolder {
        val binding = PronunciationSymbolItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return SymbolViewHolder(binding)
    }

    override fun getItemCount(): Int = data.size

    override fun onBindViewHolder(holder: SymbolViewHolder, position: Int) {
        holder.bind(data[position])
    }

    fun setData(data: ArrayList<TranscriptionElementItem>) {
        this.data.clear()
        this.data.addAll(data)
        notifyDataSetChanged()
    }

    inner class SymbolViewHolder(
        private val binding: PronunciationSymbolItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(transcriptionElementItem: TranscriptionElementItem) {
            itemView.setOnClickListener {
                onItemClicked(bindingAdapterPosition)
            }
            binding.symbolTextView.text = transcriptionElementItem.symb
            val colorRes = when (transcriptionElementItem.recognitionState) {
                TranscriptionElementItem.RecognitionState.CORRECT -> R.color.warnings_green
                TranscriptionElementItem.RecognitionState.ERROR -> R.color.warnings_yellow
                TranscriptionElementItem.RecognitionState.INCORRECT -> R.color.warnings_red
                TranscriptionElementItem.RecognitionState.NONE -> R.color.text_label04
            }
            binding.symbolTextView.setTextColor(
                ContextCompat.getColor(itemView.context, colorRes),
            )
        }
    }
}
