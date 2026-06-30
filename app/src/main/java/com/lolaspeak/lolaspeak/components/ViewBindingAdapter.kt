package com.lolaspeak.lolaspeak.components

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding

class ViewBindingAdapter<T : ViewBinding>(
    private val bindingInflater: (LayoutInflater, ViewGroup, Boolean) -> T,
    private val onViewCreated: (T) -> Unit,
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    var binding: T? = null
        private set

    override fun getItemCount(): Int = 1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return ViewBindingViewHolder(bindingInflater(inflater, parent, false))
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) = Unit

    private inner class ViewBindingViewHolder(binding: T) : RecyclerView.ViewHolder(binding.root) {
        init {
            this@ViewBindingAdapter.binding = binding
            onViewCreated(binding)
        }
    }
}
