package com.lolaspeak.lolaspeak.modules.journey.adapters

import android.net.Uri
import android.view.LayoutInflater
import android.view.TextureView
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.cardview.widget.CardView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.JourneyLargeItemViewBinding
import com.lolaspeak.lolaspeak.databinding.JourneyNormalItemViewBinding
import com.lolaspeak.lolaspeak.databinding.JourneyUnitNewViewBinding
import com.lolaspeak.lolaspeak.databinding.JourneyUnitViewBinding
import com.lolaspeak.lolaspeak.extensions.startOfDay
import com.lolaspeak.lolaspeak.extensions.tomorrow
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemState
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemTrailType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import java.util.Date

class JourneyItemsAdapter(
    private val player: ExoPlayer?,
    private val onItemClick: (JourneyItem) -> Unit,
    private val onFilterClick: () -> Unit,
) : ListAdapter<JourneyItem, RecyclerView.ViewHolder>(JourneyItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_UNIT -> JourneyUnitViewHolder(JourneyUnitViewBinding.inflate(inflater, parent, false))
            TYPE_UNIT_NEW -> JourneyNewUnitViewHolder(JourneyUnitNewViewBinding.inflate(inflater, parent, false))
            TYPE_LARGE_ITEM -> JourneyLargeItemViewHolder(JourneyLargeItemViewBinding.inflate(inflater, parent, false))
            else -> JourneyNormalItemViewHolder(JourneyNormalItemViewBinding.inflate(inflater, parent, false))
        }
    }

    override fun getItemViewType(position: Int): Int {
        val journeyItem = currentList[position]
        return when {
            journeyItem.type == JourneyItemType.UNIT -> TYPE_UNIT
            journeyItem.type == JourneyItemType.UNIT_NEW -> TYPE_UNIT_NEW
            journeyItem.state == JourneyItemState.CURRENT || journeyItem.state == JourneyItemState.LOCKED -> {
                if ((journeyItem.largePreviewVideo.isNotEmpty() && journeyItem.largePreviewImage.isNotEmpty()) ||
                    journeyItem.type == JourneyItemType.PHRASES ||
                    journeyItem.type == JourneyItemType.FREE_SPEAKING ||
                    journeyItem.type == JourneyItemType.WORDS ||
                    journeyItem.type == JourneyItemType.WORDS_IN_PROGRESS
                ) {
                    TYPE_LARGE_ITEM
                } else {
                    TYPE_NORMAL_ITEM
                }
            }
            else -> TYPE_NORMAL_ITEM
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        when (holder) {
            is JourneyUnitViewHolder -> holder.bind(item)
            is JourneyNewUnitViewHolder -> holder.bind(item)
            is JourneyNormalItemViewHolder -> holder.bind(item)
            is JourneyLargeItemViewHolder -> holder.bind(item)
        }
    }

    override fun onViewRecycled(holder: RecyclerView.ViewHolder) {
        super.onViewRecycled(holder)
        if (holder is JourneyLargeItemViewHolder) {
            holder.stopLockedContentTimer()
        }
    }

    private fun playCoverVideo(textureView: TextureView, uri: Uri) {
        stopCoverVideo()
        player?.setVideoTextureView(textureView)
        player?.setMediaItem(MediaItem.fromUri(uri))
        player?.prepare()
        player?.play()
    }

    private fun stopCoverVideo() {
        player?.clearVideoSurface()
        player?.stop()
    }

    private inner class JourneyUnitViewHolder(
        private val binding: JourneyUnitViewBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: JourneyItem) {
            val context = itemView.context ?: return
            if (item.unitNumber == 1 && item.sectionNumber == 1) {
                binding.lineView.visibility = View.GONE
                binding.trailImageView.visibility = View.GONE
            } else {
                binding.lineView.visibility = View.VISIBLE
                binding.lineView.layoutParams = binding.lineView.layoutParams.apply {
                    height = UIHelper.dip2px(
                        context,
                        if (item.trailType == JourneyItemTrailType.TO_RIGHT) 65f else 88f,
                    )
                }
                binding.trailImageView.visibility =
                    if (item.trailType == JourneyItemTrailType.TO_RIGHT) View.VISIBLE else View.GONE
            }
            binding.unitTextView.text = "Unit ${item.unitNumber}"
            binding.unitTextView.setTextColor(
                context.getColor(JourneySectionResourcesHelper.INSTANCE.getColorResource(item.sectionNumber)),
            )
            binding.lineView.setImageResource(
                if (item.state == JourneyItemState.FUTURE) {
                    R.drawable.journey_unit_line_locked
                } else {
                    R.drawable.journey_unit_line_available
                },
            )
        }
    }

    private inner class JourneyNewUnitViewHolder(
        private val binding: JourneyUnitNewViewBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: JourneyItem) {
            val context = itemView.context ?: return
            binding.topLineView.visibility = if (item.unitNumber == 1) View.GONE else View.VISIBLE
            binding.unitNumberTextView.text = item.unitNumber.toString()
            binding.unitNameTextView.text = item.unitName
            if (item.state == JourneyItemState.FUTURE) {
                binding.trailImageView.setImageResource(R.drawable.journey_item_line_locked)
                binding.topLineView.setImageResource(R.drawable.journey_item_line_locked)
                binding.bottomLineView.setImageResource(R.drawable.journey_item_line_locked)
                binding.unitNumberTextView.setTextColor(context.getColor(R.color.text_label04))
                binding.unitNumberTextView.setBackgroundResource(R.drawable.journey_unit_ring_locked)
                binding.unitNameTextView.setTextColor(context.getColor(R.color.text_label04))
            } else {
                binding.trailImageView.setImageResource(
                    if (item.trailType == JourneyItemTrailType.TO_RIGHT) {
                        R.drawable.journey_item_curve_right_available
                    } else {
                        R.drawable.journey_item_line_available
                    },
                )
                binding.topLineView.setImageResource(
                    JourneySectionResourcesHelper.INSTANCE.getTopLineResource(item.sectionNumber),
                )
                binding.bottomLineView.setImageResource(
                    JourneySectionResourcesHelper.INSTANCE.getBottomLineResource(item.sectionNumber),
                )
                binding.unitNumberTextView.setTextColor(context.getColor(R.color.text_label01))
                binding.unitNumberTextView.setBackgroundResource(
                    JourneySectionResourcesHelper.INSTANCE.getUnitRingResource(item.sectionNumber),
                )
                binding.unitNameTextView.setTextColor(
                    context.getColor(JourneySectionResourcesHelper.INSTANCE.getColorResource(item.sectionNumber)),
                )
            }
            binding.changeFilterButton.setOnClickListener { onFilterClick() }
            if (item.showChangeFilter) {
                binding.noLessonsTextView.visibility = View.VISIBLE
                binding.changeFilterButton.visibility = View.VISIBLE
                binding.trailImageView.layoutParams = binding.trailImageView.layoutParams.apply {
                    width = UIHelper.dip2px(context, 2f)
                    height = UIHelper.dip2px(context, 48f)
                }
            } else {
                binding.noLessonsTextView.visibility = View.GONE
                binding.changeFilterButton.visibility = View.GONE
                binding.trailImageView.layoutParams = binding.trailImageView.layoutParams.apply {
                    width = ViewGroup.LayoutParams.WRAP_CONTENT
                    height = ViewGroup.LayoutParams.WRAP_CONTENT
                }
            }
            binding.trailImageView.visibility =
                if (item.trailType == JourneyItemTrailType.TO_RIGHT) View.GONE else View.VISIBLE
        }
    }

    private inner class JourneyNormalItemViewHolder(
        private val binding: JourneyNormalItemViewBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: JourneyItem) {
            itemView.setOnClickListener { onItemClick(item) }
            val context = itemView.context ?: return
            binding.trailImageView.visibility =
                if (item.trailType == JourneyItemTrailType.NONE) View.GONE else View.VISIBLE
            when (item.trailType) {
                JourneyItemTrailType.STRAIGHT -> {
                    binding.trailImageView.setImageResource(
                        if (item.state == JourneyItemState.FUTURE) {
                            R.drawable.journey_item_line_locked
                        } else {
                            R.drawable.journey_item_line_available
                        },
                    )
                }
                JourneyItemTrailType.TO_LEFT -> {
                    binding.trailImageView.setImageResource(R.drawable.journey_item_curve_left)
                }
                JourneyItemTrailType.TO_RIGHT -> {
                    binding.trailImageView.setImageResource(
                        if (item.state == JourneyItemState.FUTURE) {
                            R.drawable.journey_item_curve_right_locked
                        } else {
                            R.drawable.journey_item_curve_right_available
                        },
                    )
                }
                JourneyItemTrailType.NONE -> Unit
            }
            binding.typeTextView.setText(item.type.titleTextRes)
            if (item.state == JourneyItemState.CURRENT || item.state == JourneyItemState.LOCKED) {
                binding.itemBorder.visibility = View.VISIBLE
                (binding.typeContainer.layoutParams as ConstraintLayout.LayoutParams).apply {
                    marginStart = UIHelper.dip2px(context, 16f)
                }
                (binding.itemImageContainer.layoutParams as ConstraintLayout.LayoutParams).apply {
                    width = UIHelper.dip2px(context, 100f)
                    height = UIHelper.dip2px(context, 100f)
                    marginStart = UIHelper.dip2px(context, 48f)
                }
                binding.itemImageContainer.radius = UIHelper.dip2px(context, 50f).toFloat()
                if (item.state == JourneyItemState.LOCKED) {
                    binding.startButtonLockIcon.visibility = View.VISIBLE
                    binding.startButtonText.setText(R.string.screen_journey_unlock)
                } else {
                    binding.startButtonLockIcon.visibility = View.GONE
                    binding.startButtonText.setText(R.string.personalizing_button_start)
                }
                binding.startButton.background = BackgroundFactory.INSTANCE.primaryButton(context, 0f, 0f)
                binding.startButton.visibility = View.VISIBLE
            } else {
                binding.itemBorder.visibility = View.GONE
                (binding.typeContainer.layoutParams as ConstraintLayout.LayoutParams).apply {
                    marginStart = UIHelper.dip2px(context, 26f)
                }
                (binding.itemImageContainer.layoutParams as ConstraintLayout.LayoutParams).apply {
                    width = UIHelper.dip2px(context, 64f)
                    height = UIHelper.dip2px(context, 64f)
                    marginStart = UIHelper.dip2px(context, 40f)
                }
                binding.itemImageContainer.radius = UIHelper.dip2px(context, 32f).toFloat()
                binding.startButton.visibility = View.GONE
            }
            if (item.state == JourneyItemState.COMPLETED || item.state == JourneyItemState.COMPLETED_LOCKED) {
                binding.completedTick.visibility = View.VISIBLE
                binding.logoBorder.visibility = View.VISIBLE
            } else {
                binding.completedTick.visibility = View.GONE
                binding.logoBorder.visibility = View.GONE
            }
            binding.itemImageView.setImageResource(item.type.icon32Res)
            binding.itemImageBackground.setBackgroundResource(item.type.backgroundRes)
            if (item.state == JourneyItemState.FUTURE || item.state == JourneyItemState.COMPLETED_LOCKED) {
                binding.itemImageBackground.visibility = View.GONE
                binding.itemImageView.alpha = 0.5f
                binding.typeTextView.setTextColor(context.getColor(R.color.text_label04))
            } else {
                binding.itemImageBackground.visibility = View.VISIBLE
                binding.itemImageView.alpha = 1f
                binding.typeTextView.setTextColor(context.getColor(R.color.text_label01))
            }
        }
    }

    private inner class JourneyLargeItemViewHolder(
        private val binding: JourneyLargeItemViewBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        private val timer = CountDownTimerHelper()

        init {
            itemView.context?.let { context ->
                binding.startButton.background = BackgroundFactory.INSTANCE.primaryButton(context, 0f, 0f)
            }
        }

        fun bind(item: JourneyItem) {
            itemView.setOnClickListener { onItemClick(item) }
            val context = itemView.context ?: return
            val margin = UIHelper.dip2px(context, 14f)
            val topMargin = UIHelper.dip2px(context, 75f)
            binding.trailImageView.visibility =
                if (item.trailType == JourneyItemTrailType.NONE) View.GONE else View.VISIBLE
            binding.itemImageView.scaleType = ImageView.ScaleType.CENTER_CROP
            (binding.itemImageView.layoutParams as ViewGroup.MarginLayoutParams).topMargin = 0
            when (item.type) {
                JourneyItemType.PHRASES -> {
                    applyVideoTextureMargins(binding.videoTexture, margin)
                    binding.itemImageView.setImageResource(R.color.transparent)
                    val uri = Uri.Builder()
                        .scheme("android.resource")
                        .path(R.raw.pronunciation_cover_video.toString())
                        .build()
                    playCoverVideo(binding.videoTexture, uri)
                }
                JourneyItemType.WORDS, JourneyItemType.WORDS_IN_PROGRESS -> {
                    applyVideoTextureMargins(binding.videoTexture, margin)
                    binding.itemImageView.setImageResource(R.color.transparent)
                    val uri = Uri.Builder()
                        .scheme("android.resource")
                        .path(R.raw.words_cover_video.toString())
                        .build()
                    playCoverVideo(binding.videoTexture, uri)
                }
                JourneyItemType.FREE_SPEAKING -> {
                    binding.itemImageView.scaleType = ImageView.ScaleType.FIT_CENTER
                    (binding.itemImageView.layoutParams as ViewGroup.MarginLayoutParams).topMargin = topMargin
                    clearVideoTextureMargins(binding.videoTexture)
                    stopCoverVideo()
                    DownloadImageTask(binding.itemImageView).execute(item.largePreviewImage, null)
                }
                else -> {
                    clearVideoTextureMargins(binding.videoTexture)
                    DownloadImageTask(binding.itemImageView).execute(item.largePreviewImage, false, null)
                    playCoverVideo(binding.videoTexture, Uri.parse(item.largePreviewVideo))
                }
            }
            binding.typeTextView.setText(item.type.titleTextRes)
            binding.typeTextView.setTextColor(context.getColor(item.type.titleColorRes))
            binding.typeTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(item.type.icon24Res, 0, 0, 0)
            timer.setOnTickListener { hours, minutes, seconds, _ ->
                binding.timerTextView.text = "$hours : $minutes : $seconds"
            }
            if (item.state == JourneyItemState.LOCKED) {
                binding.startButtonLockIcon.visibility = View.VISIBLE
                binding.startButtonText.setText(R.string.screen_journey_unlock)
                binding.timerTextView.visibility = View.VISIBLE
                val expiresIn = Date().tomorrow.startOfDay.time - System.currentTimeMillis()
                timer.start(expiresIn, 1_800_000L)
            } else {
                binding.startButtonLockIcon.visibility = View.GONE
                binding.startButtonText.setText(R.string.personalizing_button_start)
                binding.timerTextView.visibility = View.GONE
                stopLockedContentTimer()
            }
            if (bindingAdapterPosition == 1 && item.sectionNumber == 1) {
                binding.starsImage.visibility = View.VISIBLE
                binding.completionsText.visibility = View.VISIBLE
            } else {
                binding.starsImage.visibility = View.GONE
                binding.completionsText.visibility = View.GONE
            }
        }

        fun stopLockedContentTimer() {
            timer.stop()
        }

        private fun applyVideoTextureMargins(textureView: TextureView, margin: Int) {
            (textureView.layoutParams as ViewGroup.MarginLayoutParams).apply {
                marginStart = margin
                marginEnd = margin
                topMargin = margin
                bottomMargin = margin
            }
        }

        private fun clearVideoTextureMargins(textureView: TextureView) {
            (textureView.layoutParams as ViewGroup.MarginLayoutParams).apply {
                marginStart = 0
                marginEnd = 0
                topMargin = 0
                bottomMargin = 0
            }
        }
    }

    private class JourneyItemDiffCallBack : DiffUtil.ItemCallback<JourneyItem>() {
        override fun areItemsTheSame(oldItem: JourneyItem, newItem: JourneyItem): Boolean =
            oldItem.position == newItem.position

        override fun areContentsTheSame(oldItem: JourneyItem, newItem: JourneyItem): Boolean =
            oldItem == newItem
    }

    companion object {
        private const val TYPE_UNIT = 0
        private const val TYPE_UNIT_NEW = 1
        private const val TYPE_NORMAL_ITEM = 2
        private const val TYPE_LARGE_ITEM = 3
    }
}
