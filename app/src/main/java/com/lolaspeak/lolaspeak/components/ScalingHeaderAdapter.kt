package com.lolaspeak.lolaspeak.components

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.ScalingRecyclerHeaderBigBinding
import com.lolaspeak.lolaspeak.databinding.ScalingRecyclerHeaderSmallBinding

class ScalingHeaderAdapter(
    private val textStyle: ScalingHeaderView.TextStyle,
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var headerView: ScalingHeaderView? = null
    private var titleText: String = ""

    override fun getItemCount(): Int = 1

    fun setTitleText(value: String) {
        titleText = value
        notifyItemChanged(0)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val scalingHeaderView = when (textStyle) {
            ScalingHeaderView.TextStyle.BIG ->
                ScalingRecyclerHeaderBigBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false,
                ).headerView
            ScalingHeaderView.TextStyle.SMALL ->
                ScalingRecyclerHeaderSmallBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false,
                ).headerView
        }
        return ListHeaderViewHolder(scalingHeaderView)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as ListHeaderViewHolder).bind()
    }

    fun onScrolled(currentOffset: Int) {
        headerView?.onScrolled(currentOffset)
    }

    private inner class ListHeaderViewHolder(
        private val scalingHeaderView: ScalingHeaderView,
    ) : RecyclerView.ViewHolder(scalingHeaderView) {

        init {
            headerView = scalingHeaderView
        }

        fun bind() {
            scalingHeaderView.setTitleText(titleText)
        }
    }
}
