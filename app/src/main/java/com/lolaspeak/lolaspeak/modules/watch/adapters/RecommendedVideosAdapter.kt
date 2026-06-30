package com.lolaspeak.lolaspeak.modules.watch.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.asksira.loopingviewpager.LoopingPagerAdapter
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.RecommendedWatchVideoItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo

class RecommendedVideosAdapter(
    itemList: List<RecommendedWatchVideo>,
    private val onStartClicked: (RecommendedWatchVideo) -> Unit,
) : LoopingPagerAdapter<RecommendedWatchVideo>(itemList, true) {

    fun getVideos(): List<RecommendedWatchVideo>? = itemList

    fun replaceVideos(videos: List<RecommendedWatchVideo>) {
        itemList = videos
    }

    override fun inflateView(viewType: Int, container: ViewGroup, listPosition: Int): View {
        val binding = RecommendedWatchVideoItemBinding.inflate(
            LayoutInflater.from(container.context),
            container,
            false,
        )
        binding.startButton.background =
            BackgroundFactory.INSTANCE.primaryButton(container.context, 0f, 0f)
        return binding.root
    }

    override fun bindView(convertView: View, listPosition: Int, viewType: Int) {
        val video = itemList?.get(listPosition) ?: return
        val binding = RecommendedWatchVideoItemBinding.bind(convertView)

        DownloadImageTask(binding.coverImage).execute(video.coverImage, null)
        binding.startButton.setOnClickListener { onStartClicked(video) }
        binding.startButtonText.setText(
            when {
                !video.available -> R.string.screen_journey_unlock
                video.viewed -> R.string.screen_watch_header_play_again
                else -> R.string.screen_watch_header_play
            },
        )
        binding.startButtonLockIcon.setImageResource(
            if (video.available) R.drawable.ic_play_black_24 else R.drawable.ic_journey_star,
        )
        binding.watchVideoTitle.text = video.name
        binding.watchPackTitle.text = video.pack?.title.orEmpty()
    }
}
