package com.lolaspeak.lolaspeak.modules.readingchats.activity

import android.content.res.Resources
import android.os.Bundle
import android.view.View
import android.view.animation.DecelerateInterpolator
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.doOnLayout
import androidx.lifecycle.Lifecycle
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.databinding.ActivityReadingChatsBinding
import com.lolaspeak.lolaspeak.databinding.ChatPreviewItemBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.layoutDirectionSign
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.listeners.TouchClickListener
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.readingchats.ReadingChatsConfigurator
import com.lolaspeak.lolaspeak.modules.readingchats.adapters.ChatPartnersAdapter
import com.lolaspeak.lolaspeak.modules.readingchats.adapters.ChatPreviewAdapter
import com.lolaspeak.lolaspeak.modules.readingchats.components.ChatDifficultySelector
import com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractorInput
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem
import com.lolaspeak.lolaspeak.modules.readingchats.router.ReadingChatsRouterInput
import com.r0adkll.slidr.Slidr
import com.skydoves.balloon.BalloonAlign
import kotlin.math.min
import kotlin.math.roundToInt

class ReadingChatsActivity : LocalizedActivity(), ReadingChatsActivityInput {

    private lateinit var interactor: ReadingChatsInteractorInput
    private lateinit var router: ReadingChatsRouterInput
    private lateinit var binding: ActivityReadingChatsBinding
    private lateinit var chatPartnersAdapter: ChatPartnersAdapter

    private var chatPreviewAdapter: ChatPreviewAdapter? = null
    private var player: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReadingChatsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        ReadingChatsConfigurator.configure(this)
        configureView()
    }

    fun configure(interactor: ReadingChatsInteractorInput, router: ReadingChatsRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        player = ExoPlayer.Builder(this).build().apply {
            repeatMode = Player.REPEAT_MODE_ONE
            volume = 0f
        }
        binding.closeButton.setOnClickListener { interactor.close() }
        binding.partnersRecyclerView.layoutManager = LinearLayoutManager(this, RecyclerView.HORIZONTAL, false)
        chatPartnersAdapter = ChatPartnersAdapter { partner ->
            interactor.selectChatPartner(partner)
        }
        binding.partnersRecyclerView.adapter = chatPartnersAdapter
        binding.startChatButton.background = BackgroundFactory.primaryButton(this)
        binding.startChatButton.setOnClickListener {
            binding.startChatButton.performHapticFeedback()
            interactor.startSelectedChat()
        }
        binding.chatDifficultyButtonContainer.setOnClickListener {
            binding.chatDifficultyButtonContainer.performHapticFeedback()
            interactor.requestChatDifficultySelector()
        }
        supportFragmentManager.setFragmentResultListener(
            ChatDifficultySelector.DIFFICULTY_REQUEST_KEY,
            this,
        ) { _, bundle ->
            val difficulty = bundle.getSerializable(ChatDifficultySelector.DIFFICULTY_PARAM) as? ChatDifficulty
                ?: ChatDifficulty.BEGINNER
            binding.chatDifficultyButtonContainer.performHapticFeedback()
            interactor.setSelectedChatDifficulty(difficulty, userInvoked = true)
        }
        (binding.chatPreviewPager.getChildAt(0) as? RecyclerView)?.overScrollMode = View.OVER_SCROLL_NEVER
        binding.viewPagerSwipeViewLeft.setOnTouchListener(
            TouchClickListener(
                this,
                { motionEvent -> binding.chatPreviewPager.dispatchTouchEvent(motionEvent) },
                { binding.chatPreviewPager.currentItem = binding.chatPreviewPager.currentItem - 1 },
            ),
        )
        binding.viewPagerSwipeViewRight.setOnTouchListener(
            TouchClickListener(
                this,
                { motionEvent -> binding.chatPreviewPager.dispatchTouchEvent(motionEvent) },
                { binding.chatPreviewPager.currentItem = binding.chatPreviewPager.currentItem + 1 },
            ),
        )
        binding.chatPreviewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                interactor.setSelectedChatId(position)
                binding.chatPreviewPager.performHapticFeedback()
                binding.viewPagerSwipeViewLeft.visibility =
                    if (position == 0) View.INVISIBLE else View.VISIBLE
                val itemCount = binding.chatPreviewPager.adapter?.itemCount ?: 0
                binding.viewPagerSwipeViewRight.visibility =
                    if (position == itemCount - 1) View.INVISIBLE else View.VISIBLE
                stopVideo()
                playVideo(position)
            }
        })
        setupChatPreviewPagerLayout()
    }

    private fun setupChatPreviewPagerLayout() {
        binding.chatPreviewPagerContainer.doOnLayout {
            val pagerWidth = min(
                UIHelper.dip2px(this, 210f),
                binding.chatPreviewPagerContainer.height / 2,
            )
            val layoutParams = binding.chatPreviewPager.layoutParams as ConstraintLayout.LayoutParams
            layoutParams.width = pagerWidth
            binding.chatPreviewPager.layoutParams = layoutParams
            binding.chatPreviewPager.doOnLayout {
                setupPageTransformer()
            }
        }
    }

    private fun setupPageTransformer() {
        val screenWidth = getFullScreenSize().width
        binding.chatPreviewPager.setPageTransformer { page, position ->
            page.pivotX = page.width / 2f
            page.pivotY = page.width / 2f
            val clampedPosition = position.coerceIn(-1f, 1f)
            val absPosition = 1 - kotlin.math.abs(clampedPosition)
            val scale = 0.7f * absPosition + 0.3f
            page.scaleX = scale
            page.scaleY = scale
            val translation = (-clampedPosition) * ((page.width - page.width * page.scaleX) / 2f) +
                clampedPosition * (((screenWidth - binding.chatPreviewPager.width) / 2) -
                    binding.chatPreviewPager.width * 0.25f)
            page.translationX = translation * resources.layoutDirectionSign
            val itemBinding = ChatPreviewItemBinding.bind(page)
            itemBinding.chatPreviewProgressContainer.alpha = absPosition
        }
    }

    private fun positionChatDifficultyButton() {
        val density = Resources.getSystem().displayMetrics.density
        val topMargin = (
            (
                (binding.chatPreviewPagerContainer.height - binding.chatPreviewPager.width) -
                    (90 * density).roundToInt()
                ) / 2
            ) + binding.chatPreviewPager.width + (32 * density).roundToInt()
        val maxTop = binding.chatPreviewPagerContainer.height - (88 * density).roundToInt()
        val layoutParams = binding.chatDifficultyButtonContainer.layoutParams as ConstraintLayout.LayoutParams
        layoutParams.topMargin = min(topMargin, maxTop)
        binding.chatDifficultyButtonContainer.layoutParams = layoutParams
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayChatPartners(chatPartners: List<ChatPartnerItem>) {
        chatPartnersAdapter.submitList(chatPartners)
    }

    override fun displaySelectedPartnerPreviews(
        chatPreviews: List<ChatPreviewItem>,
        animateChatPreviews: Boolean,
        difficulty: ChatDifficulty,
    ) {
        if (animateChatPreviews) {
            hideChatPreviews()
            setupChatPreviewAdapter(chatPreviews, difficulty)
            positionChatDifficultyButton()
            binding.chatPreviewPagerContainer.visibility = View.VISIBLE
            binding.chatPreviewPagerContainer.animate()
                .translationX(0f)
                .setInterpolator(DecelerateInterpolator())
                .setDuration(300)
                .withLayer()
                .withEndAction {
                    binding.chatDifficultyButtonContainer.isEnabled = true
                    binding.chatDifficultyButtonContainer.animate()
                        .alpha(1f)
                        .setInterpolator(DecelerateInterpolator())
                        .setDuration(300)
                        .withLayer()
                        .start()
                }
                .start()
            return
        }
        val adapter = chatPreviewAdapter
        if (adapter != null && binding.chatPreviewPager.adapter != null) {
            adapter.update(chatPreviews)
            return
        }
        setupChatPreviewAdapter(chatPreviews, difficulty)
        positionChatDifficultyButton()
    }

    private fun setupChatPreviewAdapter(chatPreviews: List<ChatPreviewItem>, difficulty: ChatDifficulty) {
        chatPreviewAdapter = ChatPreviewAdapter(chatPreviews, difficulty) { position ->
            if (binding.chatPreviewPager.currentItem == position) {
                binding.chatPreviewPager.performHapticFeedback()
                interactor.startSelectedChat()
            }
        }
        binding.chatPreviewPager.offscreenPageLimit = maxOf(3, chatPreviews.size - 1)
        binding.chatPreviewPager.adapter = chatPreviewAdapter
    }

    private fun hideChatPreviews() {
        binding.chatPreviewPagerContainer.translationX =
            binding.chatPreviewPagerContainer.width * resources.layoutDirectionSign.toFloat()
        binding.chatPreviewPagerContainer.visibility = View.INVISIBLE
        binding.chatDifficultyButtonContainer.alpha = 0f
        binding.chatDifficultyButtonContainer.isEnabled = false
        stopVideo()
    }

    private fun stopVideo() {
        player?.clearVideoSurface()
        player?.stop()
        val recyclerView = binding.chatPreviewPager.getChildAt(0) as? RecyclerView ?: return
        val itemCount = chatPreviewAdapter?.itemCount ?: 0
        for (i in 0 until itemCount) {
            val holder = recyclerView.findViewHolderForAdapterPosition(i)
            if (holder is ChatPreviewAdapter.ViewHolder) {
                holder.hideTextureView(player)
            }
        }
    }

    private fun playVideo(position: Int) {
        val recyclerView = binding.chatPreviewPager.getChildAt(0) as? RecyclerView ?: return
        val holder = recyclerView.findViewHolderForAdapterPosition(position)
        if (holder is ChatPreviewAdapter.ViewHolder) {
            holder.playVideo(player)
        }
    }

    override fun displayChatPractice(chatId: Int, chatDifficulty: String) {
        router.openChatPractice(chatId, chatDifficulty)
    }

    override fun displaySelectedChatDifficulty(chatDifficulty: ChatDifficulty) {
        val drawableRes = when (chatDifficulty) {
            ChatDifficulty.BEGINNER -> R.drawable.chat_level_button_beginner
            ChatDifficulty.INTERMEDIATE -> R.drawable.chat_level_button_intermediate
            ChatDifficulty.ADVANCED -> R.drawable.chat_level_button_advanced
            ChatDifficulty.GUIDED_SPEAKING -> R.drawable.chat_level_button_guided
        }
        binding.chatDifficultyButtonOverlay.setImageResource(drawableRes)
        binding.chatDifficultyButtonOverlay.animate()
            .alpha(1f)
            .setDuration(400)
            .withLayer()
            .withEndAction {
                binding.chatDifficultyButtonOverlay.alpha = 0f
                binding.chatDifficultyButtonBase.alpha = 1f
                binding.chatDifficultyButtonBase.setImageResource(drawableRes)
            }
            .start()
        chatPreviewAdapter?.setCurrentDifficulty(chatDifficulty)
    }

    override fun displayChatDifficultySelector(difficulty: ChatDifficulty) {
        router.openChatDifficultySelector(difficulty)
    }

    override fun displayFeedbackModal(
        feedbackKind: FeedbackDialogKind,
        chatId: Int,
        chatDifficulty: String,
    ) {
        if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            router.openFeedbackModal(feedbackKind, chatId, chatDifficulty)
        }
    }

    override fun displayPaywall() {
        router.openPaywall()
    }

    override fun displayWinbackOffer() {
        router.openWinbackOffer()
    }

    override fun displayStartChatButton(buttonTextKey: Int, available: Boolean) {
        binding.startChatButtonText.post {
            binding.startChatButtonText.setText(buttonTextKey)
            binding.startChatButtonLockIcon.visibility = if (available) View.GONE else View.VISIBLE
        }
    }

    override fun displayChatDifficultyTooltip() {
        if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            ModalTextTooltip(
                this,
                this,
                binding.chatDifficultyButtonContainer,
                BalloonAlign.TOP,
                -2,
                ModalTextTooltip.HighlightShape.OVAL,
                ModalTextTooltip.AnchorActionType.CLICK,
                R.string.chats_list_difficulty_hint,
            ).show()
        }
    }

    override fun onResume() {
        super.onResume()
        val layoutParams = binding.partnersRecyclerView.layoutParams
        layoutParams.width = getFullScreenSize().width
        binding.partnersRecyclerView.layoutParams = layoutParams
        playVideo(binding.chatPreviewPager.currentItem)
        interactor.onResume()
    }

    override fun onPause() {
        super.onPause()
        stopVideo()
    }

    override fun onDestroy() {
        super.onDestroy()
        player?.stop()
        player?.release()
        player = null
    }
}
