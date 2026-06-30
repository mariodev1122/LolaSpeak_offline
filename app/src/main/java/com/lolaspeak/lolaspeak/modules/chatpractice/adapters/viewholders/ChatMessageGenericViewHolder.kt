package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import android.animation.Animator
import android.animation.ValueAnimator
import android.content.Context
import android.graphics.drawable.Drawable
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.doOnLayout
import com.airbnb.lottie.LottieDrawable
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ChatMessageGenericItemBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.layoutDirectionSign
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.setLinkingResult
import com.lolaspeak.lolaspeak.extensions.setText
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.components.RoundMediaPlayer
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType
import com.lolaspeak.lolaspeak.modules.chatpractice.model.MessageViewState
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem
import java.io.IOException
import java.util.Locale
import kotlin.math.roundToInt
import kotlin.text.Regex

class ChatMessageGenericViewHolder(
    private val binding: ChatMessageGenericItemBinding,
    private val adapter: ChatMessageAdapter,
) : ChatMessageAdapter.ChatItemViewHolder(binding.root),
    ChatMessageAdapter.TranslatableChatItemViewHolder,
    ChatMessageAdapter.EnabledStateChatItemViewHolder,
    ChatMessageAdapter.StopPlayingChatItemViewHolder,
    ChatMessageAdapter.ShowAudioOnlyChatItemViewHolder {

    private val partnerBackground: Drawable =
        BackgroundFactory.INSTANCE.chatPartnerMessage(itemView.context)
    private val userBackground: Drawable =
        BackgroundFactory.INSTANCE.chatUserMessage(itemView.context)
    private val subtitlesViews: List<TextView> =
        listOf(binding.subtitlesView1, binding.subtitlesView2)
    private val mainHandler = Handler(Looper.getMainLooper())

    private var item: ChatMessageItem? = null
    private var currentAlignedTextItem: AlignedTextItem? = null
    private var currentSubtitlesLine = 0
    private var isAudioPlaying = false
    private var audioPlayer: MediaPlayer? = null
    private var translationButtonHold = false

    val isPlayingVideo: Boolean
        get() {
            if (binding.mediaPlayer.isPlaying()) return true
            return item?.currentState == MessageViewState.LARGE_VIDEO_PLAYER
        }

    init {
        binding.mediaPlayer.setOnCompleteListener {
            binding.mediaPlayer.performHapticFeedback()
            onVideoCompleted()
        }
        binding.playMediaButton.setOnClickListener {
            binding.playMediaButton.performHapticFeedback()
            if (item?.videoSource.isNullOrEmpty()) {
                toggleUserAudio()
            } else {
                onPlayVideoClick()
            }
        }
        binding.favoritesButton.setOnClickListener {
            binding.favoritesButton.performHapticFeedback()
            if (adapter.interactionsEnabled) {
                adapter.onFavoritesClicked(bindingAdapterPosition)
            }
        }
        binding.grammarButton.setOnClickListener {
            binding.grammarButton.performHapticFeedback()
            if (adapter.interactionsEnabled) {
                adapter.onGrammarClicked(bindingAdapterPosition)
            }
        }
        binding.translateButton.setOnTouchListener { view, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    if (adapter.interactionsEnabled) {
                        binding.translateButton.performHapticFeedback()
                        translationButtonHold = true
                        val translation = item?.translation
                        if (translation.isNullOrEmpty()) {
                            adapter.onTranslationRequested(bindingAdapterPosition)
                            binding.translateAnimation.apply {
                                setAnimation("translation_downloading.json")
                                repeatMode = LottieDrawable.RESTART
                                repeatCount = LottieDrawable.INFINITE
                                playAnimation()
                            }
                        } else {
                            binding.messageTextView.visibility = View.GONE
                            binding.messageWaveContainer.visibility = View.GONE
                            binding.translationTextView.visibility = View.VISIBLE
                        }
                    }
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    binding.translateButton.performHapticFeedback()
                    translationButtonHold = false
                    updateShowAudioOnlyState()
                    binding.translationTextView.visibility = View.GONE
                }
            }
            view.onTouchEvent(event)
        }
        binding.speedButton.setOnClickListener {
            binding.speedButton.performHapticFeedback()
            onSpeedButtonClick()
        }
        binding.closeButton.setOnClickListener {
            binding.closeButton.performHapticFeedback()
            onCloseButtonClick()
        }
        binding.messageWaveContainer.setOnClickListener {
            binding.messageWaveContainer.performHapticFeedback()
            if (item?.videoSource.isNullOrEmpty()) {
                toggleUserAudio()
            } else {
                onPlayVideoClick()
            }
        }
        binding.playMediaAnimation.apply {
            setAnimation("PlayBack_wave.json")
            repeatMode = LottieDrawable.RESTART
            repeatCount = LottieDrawable.INFINITE
        }
        binding.messageWaveImage.setImageResource(
            listOf(
                R.drawable.audio_wave_long_1,
                R.drawable.audio_wave_long_2,
                R.drawable.audio_wave_long_3,
                R.drawable.audio_wave_long_4,
                R.drawable.audio_wave_long_5,
            ).random(),
        )
        binding.messageWaveAnimation.apply {
            setAnimation("audio_wave_long.json")
            repeatMode = LottieDrawable.RESTART
            repeatCount = LottieDrawable.INFINITE
            clipToCompositionBounds = false
        }
    }

    override fun onTranslationReady() {
        binding.translateAnimation.cancelAnimation()
        binding.translateAnimation.setAnimation("translation_downloaded_animation.json")
        binding.translateAnimation.repeatCount = 0
        binding.translateAnimation.playAnimation()
        val translation = item?.translation
        if (translation.isNullOrEmpty()) return
        binding.translationTextView.text = translation
        if (translationButtonHold) {
            binding.messageTextView.visibility = View.GONE
            binding.messageWaveContainer.visibility = View.GONE
            binding.translationTextView.visibility = View.VISIBLE
        }
    }

    private fun onVideoCompleted() {
        resetSubtitles()
        animateViewState(MessageViewState.MINIMIZED_VIDEO_PLAYER) {
            binding.mediaPlayer.showCoverImage()
            mainHandler.post {
                adapter.onMessagePlaybackCompleted(bindingAdapterPosition)
            }
        }
    }

    private fun onPlayVideoClick() {
        val currentItem = item ?: return
        if (currentItem.currentState == MessageViewState.MINIMIZED_VIDEO_PLAYER &&
            adapter.interactionsEnabled
        ) {
            adapter.onVideoClicked(bindingAdapterPosition)
            mainHandler.postDelayed({
                animateViewState(MessageViewState.LARGE_VIDEO_PLAYER) {
                    playItemVideo()
                }
            }, 300L)
        }
    }

    override fun bind(item: ChatMessageItem) {
        val context = itemView.context ?: return
        this.item = item
        binding.messageTextView.text = item.text
        binding.translationTextView.text = item.translation
        binding.transcriptionView.clearFormatting()
        binding.transcriptionView.visibility = View.GONE

        val isFreeSpeaking = item.contentType == ChatPhraseContentType.FREE_SPEAKING
        val isGuidedSpeaking = item.chatDifficulty == ChatDifficulty.GUIDED_SPEAKING
        binding.translateButton.visibility =
            if ((isFreeSpeaking && item.translationsEnabled && !item.isUserPhrase) ||
                (item.translation.isNotEmpty() && !(item.isUserPhrase && isGuidedSpeaking))
            ) {
                View.VISIBLE
            } else {
                View.GONE
            }
        binding.translateAnimation.cancelAnimation()
        if (isFreeSpeaking) {
            binding.translateImage.visibility = View.GONE
            binding.translateAnimation.visibility = View.VISIBLE
            binding.translateAnimation.repeatCount = 0
            binding.translateAnimation.setAnimation(
                if (item.translation.isNotEmpty()) {
                    "translation_downloaded_static.json"
                } else {
                    "translation_initial_static.json"
                },
            )
        } else {
            binding.translateImage.visibility = View.VISIBLE
            binding.translateAnimation.visibility = View.GONE
        }
        binding.favoritesButton.visibility =
            if (item.showFavorites) View.VISIBLE else View.GONE
        binding.grammarButton.visibility =
            if (item.isUserPhrase &&
                (isFreeSpeaking || isGuidedSpeaking) &&
                item.grammarResult?.isCorrectGrammar == false
            ) {
                View.VISIBLE
            } else {
                View.GONE
            }
        setViewState(item.currentState)

        if (item.isUserPhrase) {
            bindUserPhrase(item)
            return
        }
        bindPartnerPhrase(item, context)
    }

    private fun bindUserPhrase(item: ChatMessageItem) {
        val isFreeSpeaking = item.contentType == ChatPhraseContentType.FREE_SPEAKING
        val isGuidedSpeaking = item.chatDifficulty == ChatDifficulty.GUIDED_SPEAKING
        when {
            isFreeSpeaking || isGuidedSpeaking -> {
                val mistakeIndices = item.grammarResult?.getMistakeIndices(item.text).orEmpty()
                binding.messageTextView.setText(item.text, mistakeIndices, R.color.new_chats_error)
            }
            item.contentType == ChatPhraseContentType.SPEECH_RECOGNITION -> {
                binding.messageTextView.setText(
                    item.text,
                    item.recognizedIndices,
                    R.color.warnings_green,
                )
            }
        }
        if (item.contentType == ChatPhraseContentType.PRONUNCIATION && item.pronunciationResult != null) {
            binding.transcriptionView.setPronunciationResult(item.pronunciationResult!!)
            binding.transcriptionView.visibility = View.VISIBLE
        }
        if (item.contentType == ChatPhraseContentType.LINKING) {
            binding.messageTextView.setLinkingResult(item.quality == 100f)
        }
        binding.textMessageContainer.background = userBackground
        (binding.textMessageContainer.layoutParams as ConstraintLayout.LayoutParams).apply {
            marginStart = adapter.dp40
            marginEnd = adapter.dp24
        }
        if (item.coverImage.isNotEmpty()) {
            DownloadImageTask(binding.maskedCoverImage).execute(item.coverImage, false, null)
            binding.mediaPlayer.setCoverImage(item.coverImage)
        }
        binding.mediaPlayer.showCoverImage()
        binding.mediaPlayer.setOnPositionListener(null)
        applyMessagePlaybackSpeed(ChatMessagePlaybackSpeed.NORMAL)
    }

    private fun bindPartnerPhrase(item: ChatMessageItem, context: Context) {
        binding.textMessageContainer.background = partnerBackground
        (binding.textMessageContainer.layoutParams as ConstraintLayout.LayoutParams).apply {
            marginStart = adapter.dp24
            marginEnd = adapter.dp40
        }
        DownloadImageTask(binding.maskedCoverImage).execute(item.coverImage, false, null)
        binding.mediaPlayer.setCoverImage(item.coverImage) {
            binding.mediaPlayer.showCoverImage()
            if (item.autoplay) {
                binding.textMessageContainer.visibility = View.GONE
                binding.maskedCoverImageContainer.visibility = View.INVISIBLE
                binding.mediaPlayer.visibility = View.VISIBLE
                val playerSize = UIHelper.dip2px(context, MINIMIZED_PLAYER_SIZE)
                val translationX =
                    (context.getFullScreenSize().width - playerSize) / 2f *
                        itemView.resources.layoutDirectionSign
                binding.mediaPlayer.translationX = translationX
                binding.mediaPlayer.doOnLayout {
                    animateViewState(MessageViewState.LARGE_VIDEO_PLAYER) {
                        playItemVideo()
                        adapter.onAutoplayItemStarted()
                    }
                }
            }
        }
        binding.mediaPlayer.setOnPositionListener { position ->
            onPositionChanged(position)
        }
        applyMessagePlaybackSpeed(adapter.currentPlaybackSpeed)
    }

    private fun onPositionChanged(position: Float) {
        val currentItem = item ?: return
        if (currentItem.alignedTextItems.isEmpty()) return
        val alignedTextItem = currentItem.alignedTextItems.firstOrNull {
            it.start < position && it.end > position
        } ?: return
        if (alignedTextItem == currentAlignedTextItem) return
        currentAlignedTextItem = alignedTextItem
        val matchedWord = currentItem.messageWords.firstOrNull { word ->
            Regex("[.,:;?!]").replace(word.lowercase(Locale.ROOT), "") == alignedTextItem.word
        } ?: return
        val textView = subtitlesViews[currentSubtitlesLine]
        val newText = "${textView.text} $matchedWord"
        if (textView.paint.measureText(newText) < binding.subtitlesContainer.width) {
            textView.text = newText
            return
        }
        if (currentSubtitlesLine == 0) {
            currentSubtitlesLine = 1
            subtitlesViews[1].text = matchedWord
        } else {
            currentSubtitlesLine = 0
            subtitlesViews.forEach { it.text = "" }
            subtitlesViews[currentSubtitlesLine].text = matchedWord
        }
    }

    private fun onSpeedButtonClick() {
        val newSpeed = if (adapter.currentPlaybackSpeed == ChatMessagePlaybackSpeed.NORMAL) {
            ChatMessagePlaybackSpeed.SLOW
        } else {
            ChatMessagePlaybackSpeed.NORMAL
        }
        adapter.currentPlaybackSpeed = newSpeed
        applyMessagePlaybackSpeed(newSpeed)
        adapter.onPlaybackSpeedChanged(newSpeed)
    }

    private fun onCloseButtonClick() {
        binding.mediaPlayer.stop()
        onVideoCompleted()
    }

    private fun applyMessagePlaybackSpeed(speed: ChatMessagePlaybackSpeed) {
        binding.speedButton.setImageResource(speed.icon)
        binding.mediaPlayer.setPlaybackSpeed(speed.value)
    }

    private fun playItemVideo() {
        resetSubtitles()
        val currentItem = item ?: return
        if (currentItem.videoSource.isNotEmpty()) {
            binding.mediaPlayer.setMediaItem(
                currentItem.videoSource,
                RoundMediaPlayer.MediaType.VIDEO,
            )
        } else {
            binding.mediaPlayer.setMediaItem(
                currentItem.audioSource,
                RoundMediaPlayer.MediaType.AUDIO,
            )
        }
        binding.mediaPlayer.play()
    }

    private fun resetSubtitles() {
        subtitlesViews.forEach { it.text = "" }
        currentAlignedTextItem = null
        currentSubtitlesLine = 0
    }

    private fun setViewState(state: MessageViewState) {
        val context = itemView.context ?: return
        item?.currentState = state
        val (targetX, targetSize) = when (state) {
            MessageViewState.LARGE_VIDEO_PLAYER -> {
                binding.speedButton.visibility = View.VISIBLE
                binding.closeButton.visibility = View.VISIBLE
                binding.textMessageContainer.visibility = View.GONE
                binding.maskedCoverImageContainer.visibility = View.INVISIBLE
                binding.mediaPlayer.visibility = View.VISIBLE
                val margin = UIHelper.dip2px(context, LARGE_PLAYER_X)
                val size = context.getFullScreenSize().width - margin * 2
                margin to size
            }
            MessageViewState.MINIMIZED_VIDEO_PLAYER -> {
                binding.speedButton.visibility = View.GONE
                binding.closeButton.visibility = View.GONE
                val currentItem = item
                if (currentItem?.autoplay == true &&
                    currentItem.contentType != ChatPhraseContentType.FREE_SPEAKING
                ) {
                    binding.textMessageContainer.visibility = View.GONE
                    binding.maskedCoverImageContainer.visibility = View.INVISIBLE
                    binding.mediaPlayer.visibility = View.VISIBLE
                } else {
                    binding.textMessageContainer.visibility = View.VISIBLE
                    binding.maskedCoverImageContainer.visibility = View.VISIBLE
                    binding.mediaPlayer.visibility = View.GONE
                }
                getMediaPlayerMinimizedPositionX() to UIHelper.dip2px(context, MINIMIZED_PLAYER_SIZE)
            }
        }
        binding.mediaPlayer.layoutParams =
            binding.mediaPlayer.layoutParams.apply {
                width = targetSize
                height = targetSize
            }
        binding.mediaPlayer.translationX =
            targetX.toFloat() * itemView.resources.layoutDirectionSign
        binding.subtitlesContainer.layoutParams =
            binding.subtitlesContainer.layoutParams.apply {
                height = ViewGroup.LayoutParams.WRAP_CONTENT
            }
        configureMediaButtons(item?.videoSource.isNullOrEmpty())
        resetSubtitles()
        setEnabledState(adapter.isEnabled)
    }

    private fun configureMediaButtons(audioOnly: Boolean) {
        if (audioOnly) {
            binding.maskedCoverImageContainer.visibility = View.GONE
            binding.playMediaImage.setImageResource(R.drawable.ic_sound_glassy)
            setConstraintWidth(binding.playMediaButton, 0)
            setConstraintWidth(binding.favoritesButton, 0)
            setConstraintWidth(binding.grammarButton, 0)
            setConstraintWidth(binding.translateButton, 0)
            (binding.textMessageButtonsContainer.layoutParams as ConstraintLayout.LayoutParams).apply {
                marginStart = adapter.dp8
                marginEnd = adapter.dp8
            }
        } else {
            binding.maskedCoverImageContainer.visibility = View.VISIBLE
            binding.playMediaImage.setImageResource(R.drawable.ic_play_round_glassy)
            setConstraintWidth(binding.playMediaButton, adapter.dp96)
            setConstraintWidth(binding.favoritesButton, adapter.dp64)
            setConstraintWidth(binding.grammarButton, adapter.dp64)
            setConstraintWidth(binding.translateButton, adapter.dp64)
            (binding.textMessageButtonsContainer.layoutParams as ConstraintLayout.LayoutParams).apply {
                marginStart = 0
                marginEnd = 0
            }
        }
    }

    private fun setConstraintWidth(view: View, width: Int) {
        (view.layoutParams as ConstraintLayout.LayoutParams).width = width
        view.layoutParams = view.layoutParams
    }

    private fun getMediaPlayerMinimizedPositionX(): Int {
        val context = itemView.context ?: return 0
        val currentItem = item
        val startMargin = if (currentItem?.isUserPhrase == true) adapter.dp40 else adapter.dp24
        val endMargin = if (currentItem?.isUserPhrase == true) adapter.dp24 else adapter.dp40
        val availableWidth = context.getFullScreenSize().width - startMargin - endMargin
        val visibleButtonCount = 1 +
            (if (binding.favoritesButton.visibility == View.VISIBLE) 1 else 0) +
            (if (binding.grammarButton.visibility == View.VISIBLE) 1 else 0) +
            (if (binding.translateButton.visibility == View.VISIBLE) 1 else 0)
        return startMargin +
            (availableWidth - (adapter.dp96 + (visibleButtonCount - 1) * adapter.dp64)) /
            (visibleButtonCount + 1) +
            (adapter.dp96 - adapter.dp64 * 2) / 2 +
            UIHelper.dip2px(context, 18f)
    }

    private fun animateViewState(state: MessageViewState, complete: (() -> Unit)? = null) {
        val context = itemView.context ?: return
        item?.currentState = state
        val targetSize: Int
        val targetX: Int
        when (state) {
            MessageViewState.LARGE_VIDEO_PLAYER -> {
                hideTextMessageContainer()
                binding.maskedCoverImageContainer.visibility = View.INVISIBLE
                binding.mediaPlayer.visibility = View.VISIBLE
                val margin = UIHelper.dip2px(context, LARGE_PLAYER_X)
                targetX = margin
                targetSize = context.getFullScreenSize().width - margin * 2
                val currentItem = item
                if (currentItem?.isUserPhrase != true &&
                    currentItem?.showAudioOnly != true &&
                    currentItem?.alignedTextItems?.isNotEmpty() == true
                ) {
                    animateSubtitlesSizeTo(UIHelper.dip2px(context, SUBTITLES_CONTAINER_SIZE))
                }
                applyMessagePlaybackSpeed(adapter.currentPlaybackSpeed)
            }
            MessageViewState.MINIMIZED_VIDEO_PLAYER -> {
                showTextMessageContainer()
                binding.speedButton.visibility = View.GONE
                binding.closeButton.visibility = View.GONE
                targetX = getMediaPlayerMinimizedPositionX()
                targetSize = UIHelper.dip2px(context, MINIMIZED_PLAYER_SIZE)
                val currentItem = item
                if (currentItem?.isUserPhrase != true &&
                    currentItem?.alignedTextItems?.isNotEmpty() == true
                ) {
                    animateSubtitlesSizeTo(0)
                }
            }
        }
        animatePlayerSizeTo(targetSize, targetX) {
            when (state) {
                MessageViewState.LARGE_VIDEO_PLAYER -> {
                    if (item?.isUserPhrase != true) {
                        binding.speedButton.visibility = View.VISIBLE
                    }
                    binding.closeButton.visibility = View.VISIBLE
                }
                MessageViewState.MINIMIZED_VIDEO_PLAYER -> {
                    binding.maskedCoverImageContainer.visibility = View.VISIBLE
                    binding.mediaPlayer.visibility = View.GONE
                }
            }
            complete?.invoke()
            adapter.onAnimationCompleted(bindingAdapterPosition, state)
        }
    }

    private fun showTextMessageContainer() {
        binding.textMessageContainer.apply {
            alpha = 0f
            scaleX = 0.7f
            scaleY = 0.7f
            pivotX = 0f
            pivotY = height.toFloat()
            visibility = View.VISIBLE
            animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(300L)
                .withLayer()
                .start()
        }
    }

    private fun hideTextMessageContainer() {
        binding.textMessageContainer.apply {
            pivotX = 0f
            pivotY = height.toFloat()
            animate()
                .alpha(0f)
                .scaleX(0.7f)
                .scaleY(0.7f)
                .setDuration(300L)
                .withEndAction { binding.textMessageContainer.visibility = View.GONE }
                .withLayer()
                .start()
        }
    }

    private fun animateSubtitlesSizeTo(targetSize: Int) {
        ValueAnimator.ofInt(binding.subtitlesContainer.height, targetSize).apply {
            interpolator = LinearInterpolator()
            duration = 300L
            addUpdateListener { animator ->
                binding.subtitlesContainer.layoutParams =
                    binding.subtitlesContainer.layoutParams.apply {
                        height = animator.animatedValue as Int
                    }
            }
            start()
        }
    }

    private fun animatePlayerSizeTo(targetSize: Int, targetX: Int, doOnEnd: () -> Unit) {
        ValueAnimator.ofInt(binding.mediaPlayer.width, targetSize).apply {
            interpolator = LinearInterpolator()
            duration = 300L
            addUpdateListener { animator ->
                val size = animator.animatedValue as Int
                binding.mediaPlayer.layoutParams =
                    binding.mediaPlayer.layoutParams.apply {
                        width = size
                        height = size
                    }
            }
            addListener(object : Animator.AnimatorListener {
                override fun onAnimationStart(animation: Animator) = Unit
                override fun onAnimationCancel(animation: Animator) = Unit
                override fun onAnimationRepeat(animation: Animator) = Unit
                override fun onAnimationEnd(animation: Animator) {
                    doOnEnd()
                }
            })
            start()
        }
        binding.mediaPlayer.animate()
            .setDuration(300L)
            .setInterpolator(LinearInterpolator())
            .translationX(targetX.toFloat() * itemView.resources.layoutDirectionSign)
            .withLayer()
            .start()
    }

    override fun stopPlaying(excludingIndex: Int) {
        if (excludingIndex == bindingAdapterPosition) return
        stopAudio()
        binding.mediaPlayer.stop()
        if (item?.currentState == MessageViewState.LARGE_VIDEO_PLAYER) {
            animateViewState(MessageViewState.MINIMIZED_VIDEO_PLAYER) {
                binding.mediaPlayer.stop()
            }
        }
    }

    override fun setEnabledState(enabled: Boolean) {
        val currentItem = item ?: return
        if (currentItem.autoplay) return
        val fullAlpha = currentItem.currentState != MessageViewState.MINIMIZED_VIDEO_PLAYER || enabled
        binding.maskedCoverImage.alpha = if (fullAlpha) 1f else 0.5f
        binding.playMediaButton.alpha = if (enabled) 1f else 0.5f
        binding.favoritesButton.alpha = if (fullAlpha) 1f else 0.5f
        binding.grammarButton.alpha = if (fullAlpha) 1f else 0.5f
        binding.translateButton.alpha = if (fullAlpha) 1f else 0.5f
    }

    private fun toggleUserAudio() {
        if (isAudioPlaying) {
            stopAudio()
        } else {
            playAudio()
        }
    }

    private fun playAudio() {
        val audioSource = item?.audioSource
        if (!adapter.interactionsEnabled || audioSource.isNullOrEmpty()) return
        adapter.onAudioPlay(bindingAdapterPosition)
        isAudioPlaying = true
        updateMediaButtonState()
        audioPlayer = MediaPlayer().apply {
            setOnCompletionListener {
                isAudioPlaying = false
                updateMediaButtonState()
            }
            setOnErrorListener { _, _, _ ->
                isAudioPlaying = false
                updateMediaButtonState()
                false
            }
            setAudioAttributes(
                AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .build(),
            )
            try {
                setDataSource(audioSource)
                setOnPreparedListener { it.start() }
                prepareAsync()
            } catch (_: IOException) {
            }
        }
    }

    private fun stopAudio() {
        isAudioPlaying = false
        updateMediaButtonState()
        try {
            audioPlayer?.let { player ->
                if (player.isPlaying) {
                    player.stop()
                }
                player.reset()
                player.release()
            }
            audioPlayer = null
        } catch (_: Exception) {
            audioPlayer?.release()
            audioPlayer = null
        }
    }

    private fun updateMediaButtonState() {
        mainHandler.post {
            if (isAudioPlaying) {
                binding.playMediaImage.setImageResource(R.drawable.ic_sound_no_wave_glassy)
                binding.playMediaAnimation.visibility = View.VISIBLE
                binding.playMediaAnimation.playAnimation()
                binding.messageWaveImage.visibility = View.GONE
                binding.messageWaveAnimation.visibility = View.VISIBLE
                binding.messageWaveAnimation.playAnimation()
            } else {
                if (item?.videoSource.isNullOrEmpty()) {
                    binding.playMediaImage.setImageResource(R.drawable.ic_sound_glassy)
                }
                binding.playMediaAnimation.visibility = View.GONE
                binding.playMediaAnimation.pauseAnimation()
                binding.playMediaAnimation.progress = 0f
                binding.messageWaveImage.visibility = View.VISIBLE
                binding.messageWaveAnimation.visibility = View.INVISIBLE
                binding.messageWaveAnimation.pauseAnimation()
                binding.messageWaveAnimation.progress = 0f
            }
        }
    }

    override fun updateShowAudioOnlyState() {
        val currentItem = item
        if (currentItem != null && currentItem.showAudioOnly) {
            binding.messageTextView.visibility = View.GONE
            binding.messageWaveContainer.visibility = View.VISIBLE
        } else {
            binding.messageTextView.visibility = View.VISIBLE
            binding.messageWaveContainer.visibility = View.GONE
        }
    }

    companion object {
        private const val INITIAL_PLAYER_SIZE = 64f
        private const val LARGE_PLAYER_X = 12f
        private const val MINIMIZED_PLAYER_SIZE = 64f
        private const val SUBTITLES_CONTAINER_SIZE = 86f
    }
}
