package com.lolaspeak.lolaspeak.modules.watch.adapters

import android.content.res.Resources
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WatchRecyclerItemBinding
import com.lolaspeak.lolaspeak.databinding.WatchYoutubeItemBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemCoverShape
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo

class WatchPackItemAdapter(
    private val onWatchPackClicked: (Int, String) -> Unit,
    private val onWatchVideoClicked: (WatchPackItemVideo) -> Unit,
    private val onYoutubePackClicked: () -> Unit,
    private val onYoutubeVideoClicked: (YoutubeVideo) -> Unit,
) : ListAdapter<WatchPackItem, RecyclerView.ViewHolder>(WatchPackItemDiffCallBack()) {

    private val viewPool = RecyclerView.RecycledViewPool()

    override fun getItemViewType(position: Int): Int {
        return if (currentList[position].type == WatchPackItemType.YOUTUBE) {
            ITEM_TYPE_YOUTUBE_VIDEO
        } else {
            ITEM_TYPE_WATCH_PACK
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == ITEM_TYPE_YOUTUBE_VIDEO) {
            YoutubeViewHolder(WatchYoutubeItemBinding.inflate(inflater, parent, false))
        } else {
            WatchPackItemViewHolder(WatchRecyclerItemBinding.inflate(inflater, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        when (holder) {
            is WatchPackItemViewHolder -> holder.bind(item)
            is YoutubeViewHolder -> holder.bind(item)
        }
    }

    private abstract class ItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        abstract fun bind(item: WatchPackItem)
    }

    private inner class WatchPackItemViewHolder(
        private val binding: WatchRecyclerItemBinding,
    ) : ItemViewHolder(binding.root) {

        private val videoAdapter = WatchPackItemVideoAdapter(
            onSeeMoreClicked = { packId, name -> onWatchPackClicked(packId, name) },
            onItemClicked = onWatchVideoClicked,
        )

        init {
            binding.videoRecyclerView.setRecycledViewPool(viewPool)
            binding.videoRecyclerView.itemAnimator = null
            binding.videoRecyclerView.adapter = videoAdapter
        }

        override fun bind(item: WatchPackItem) {
            binding.titleContainer.setOnClickListener {
                onWatchPackClicked(item.id, item.name)
            }

            if (item.type == WatchPackItemType.GIFTS) {
                binding.titleLabel.setText(R.string.screen_watch_pack_prizes)
            } else {
                binding.titleLabel.text = item.name
            }

            val statsText = if (itemView.resources.isRtl) {
                "${item.totalCount}/${item.completedCount}"
            } else {
                "${item.completedCount}/${item.totalCount}"
            }
            binding.statsLabel.text = statsText

            val videos = prepareVideoList(item)
            if (item.coverShape == WatchPackItemCoverShape.SQUARE) {
                binding.videoRecyclerView.layoutManager = GridLayoutManager(
                    itemView.context,
                    if (item.videos.size > 1) 2 else 1,
                    RecyclerView.VERTICAL,
                    false,
                )
            } else {
                binding.videoRecyclerView.layoutManager = LinearLayoutManager(
                    itemView.context,
                    RecyclerView.HORIZONTAL,
                    false,
                )
            }
            videoAdapter.submitList(videos)
        }

        private fun prepareVideoList(item: WatchPackItem): List<WatchPackItemVideo> {
            val list = item.videos.toMutableList()
            if (!item.isWholeCollection) {
                list.add(
                    WatchPackItemVideo(
                        tipId = 0,
                        packId = item.id,
                        name = item.name,
                        coverImage = "",
                        coverShape = item.coverShape,
                        duration = "",
                        isViewed = false,
                        isCompleted = false,
                        isAvailable = true,
                        isSeeMoreItem = true,
                        type = WatchPackItemType.NORMAL,
                    ),
                )
            }
            return list
        }
    }

    private inner class YoutubeViewHolder(
        private val binding: WatchYoutubeItemBinding,
    ) : ItemViewHolder(binding.root) {

        override fun bind(item: WatchPackItem) {
            binding.titleContainer.setOnClickListener { onYoutubePackClicked() }
            binding.statsLabel.text = item.totalCount.toString()

            if (item.type == WatchPackItemType.YOUTUBE) {
                binding.videoCoverImage.setOnClickListener {
                    onYoutubeVideoClicked(item.youtubeVideo)
                }
                DownloadImageTask(binding.videoCoverImage).execute(item.youtubeVideo.image, null)
            }
        }
    }

    private class WatchPackItemDiffCallBack : DiffUtil.ItemCallback<WatchPackItem>() {
        override fun areItemsTheSame(oldItem: WatchPackItem, newItem: WatchPackItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: WatchPackItem, newItem: WatchPackItem): Boolean {
            return oldItem == newItem
        }
    }

    companion object {
        private const val ITEM_TYPE_WATCH_PACK = 0
        private const val ITEM_TYPE_YOUTUBE_VIDEO = 1
    }
}
