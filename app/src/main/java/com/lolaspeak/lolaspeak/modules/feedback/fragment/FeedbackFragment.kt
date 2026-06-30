package com.lolaspeak.lolaspeak.modules.feedback.fragment

import android.app.Dialog
import android.content.DialogInterface
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.media3.common.C
import com.facebook.login.widget.ToolTipPopup
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.KeyboardAwareBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.FragmentFeedbackBinding
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.InAppReviewHelper
import com.lolaspeak.lolaspeak.modules.feedback.FeedbackConfigurator
import com.lolaspeak.lolaspeak.modules.feedback.interactor.FeedbackInteractorInput
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackEmoji
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.feedback.router.FeedbackRouterInput
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback

class FeedbackFragment : KeyboardAwareBottomSheetDialogFragment(), FeedbackFragmentInput {

    private lateinit var interactor: FeedbackInteractorInput
    private lateinit var router: FeedbackRouterInput
    private var _binding: FragmentFeedbackBinding? = null
    private val binding get() = _binding!!
    private var selectedReaction: FeedbackEmoji? = null
    private var skipOnDismiss = false
    private var dismissListener: DismissListener? = null
    private var reactionNormalBackground: Drawable? = null
    private var reactionSelectedBackground: Drawable? = null
    private var savedMessageHint: CharSequence = ""

    fun setOnDismissListener(listener: DismissListener) {
        dismissListener = listener
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return super.onCreateDialog(savedInstanceState).apply {
            context?.setTheme(R.style.BottomSheetDialogTheme)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentFeedbackBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        FeedbackConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    fun configure(interactor: FeedbackInteractorInput, router: FeedbackRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        val context = context ?: return
        reactionNormalBackground = BackgroundFactory.INSTANCE.secondaryButton(context, 0f, 0f)
        reactionSelectedBackground = BackgroundFactory.INSTANCE.highlightedButton(context, 0f, 0f)
        binding.apply {
            reactionMehBackground.background = BackgroundFactory.INSTANCE.secondaryButton(context, 0f, 0f)
            reactionOkayBackground.background = BackgroundFactory.INSTANCE.secondaryButton(context, 0f, 0f)
            reactionSuperBackground.background = BackgroundFactory.INSTANCE.secondaryButton(context, 0f, 0f)
            reactionMeh.setOnClickListener { selectReaction(FeedbackEmoji.MEH) }
            reactionOkay.setOnClickListener { selectReaction(FeedbackEmoji.OKAY) }
            reactionSuper.setOnClickListener { selectReaction(FeedbackEmoji.SUPER) }
            messageInput.background = BackgroundFactory.INSTANCE.textInput(context, 16f, 1f)
            messageInput.setOnTouchListener { v, event ->
                v.parent.requestDisallowInterceptTouchEvent(true)
                if (event.action and MotionEvent.ACTION_MASK == MotionEvent.ACTION_UP) {
                    v.parent.requestDisallowInterceptTouchEvent(false)
                }
                false
            }
            ViewCompat.setOnApplyWindowInsetsListener(requireActivity().window.decorView) { _, insets ->
                val imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
                val imeBottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
                val navBottom = insets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom
                if (imeVisible) {
                    savedMessageHint = messageInput.hint?.toString().orEmpty()
                    messageInput.hint = ""
                    emailInput.hint = ""
                } else {
                    messageInput.hint = savedMessageHint
                    messageInput.clearFocus()
                    emailInput.setHint(R.string.screen_setting_auth_error_empty_email)
                    emailInput.clearFocus()
                }
                val imeOverlayBottom = root.height - skipTextView.top
                handleKeyboardHeightChange(root, imeOverlayBottom, imeBottom, navBottom)
                WindowInsetsCompat.CONSUMED
            }
            root.setOnTouchListener { _, event ->
                if (event.action == MotionEvent.ACTION_DOWN &&
                    (messageInput.isFocused || emailInput.isFocused)
                ) {
                    textInputsClearFocus()
                }
                false
            }
            emailInput.background = BackgroundFactory.INSTANCE.textInput(context, 16f, 1f)
            emailInput.setOnTouchListener { v, event ->
                v.parent.requestDisallowInterceptTouchEvent(true)
                if (event.action and MotionEvent.ACTION_MASK == MotionEvent.ACTION_UP) {
                    v.parent.requestDisallowInterceptTouchEvent(false)
                }
                false
            }
            skipTextView.setOnClickListener {
                textInputsClearFocus()
                interactor.skipFeedback(selectedReaction ?: FeedbackEmoji.MEH, messageInput.text.toString())
            }
            sendButton.background = BackgroundFactory.INSTANCE.primaryButton(context, 16f, 1f)
        }
    }

    private fun selectReaction(reaction: FeedbackEmoji) {
        selectedReaction = reaction
        val context = context ?: return
        val selectedBackground = binding.run {
            when (reaction) {
                FeedbackEmoji.MEH -> reactionMehBackground
                FeedbackEmoji.OKAY -> reactionOkayBackground
                FeedbackEmoji.SUPER -> reactionSuperBackground
            }
        }
        listOf(
            binding.reactionMehBackground,
            binding.reactionOkayBackground,
            binding.reactionSuperBackground,
        ).forEach { frame ->
            frame.background = if (frame == selectedBackground) {
                BackgroundFactory.INSTANCE.highlightedButton(context, 0f, 0f)
            } else {
                BackgroundFactory.INSTANCE.secondaryButton(context, 0f, 0f)
            }
        }
        val selectedText = binding.run {
            when (reaction) {
                FeedbackEmoji.MEH -> reactionMehText
                FeedbackEmoji.OKAY -> reactionOkayText
                FeedbackEmoji.SUPER -> reactionSuperText
            }
        }
        listOf(
            binding.reactionMehText,
            binding.reactionOkayText,
            binding.reactionSuperText,
        ).forEach { textView ->
            textView.alpha = if (textView == selectedText) 1f else 0.4f
        }
    }

    private fun textInputsClearFocus() {
        binding.messageInput.hideKeyboard()
        binding.messageInput.clearFocus()
        binding.emailInput.hideKeyboard()
        binding.emailInput.clearFocus()
    }

    override fun close() {
        router.close()
    }

    override fun setSkipOnDismiss(skipOnDismiss: Boolean) {
        this.skipOnDismiss = skipOnDismiss
    }

    private fun displayFeedbackUI(titleRes: Int, placeholderRes: Int) {
        binding.apply {
            emailUIContainer.visibility = View.GONE
            faceIcon.setImageResource(R.drawable.ic_face_feedback)
            titleTextView.setText(titleRes)
            reactionContainer.visibility = View.VISIBLE
            messageInput.setHint(placeholderRes)
            sendButton.setOnClickListener {
                textInputsClearFocus()
                interactor.sendFeedback(selectedReaction ?: FeedbackEmoji.MEH, messageInput.text.toString(), true)
            }
        }
    }

    override fun displayFeedbackEpisodeUI() {
        displayFeedbackUI(
            R.string.screen_episodes_modal_episode_feedback_title,
            R.string.screen_episodes_modal_episode_feedback_placeholder,
        )
    }

    override fun displayFeedbackWordsUI() {
        displayFeedbackUI(
            R.string.screen_episodes_modal_episode_feedback_title,
            R.string.screen_episodes_modal_episode_feedback_placeholder,
        )
    }

    override fun displayFeedbackCourseUI() {
        displayFeedbackUI(
            R.string.screen_episodes_modal_course_feedback_title,
            R.string.screen_episodes_modal_episode_feedback_placeholder,
        )
    }

    override fun displayFeedbackChatUI() {
        displayFeedbackUI(
            R.string.feedback_first_chat_completed_title,
            R.string.feedback_first_chat_completed_placeholder,
        )
    }

    override fun displayFeedbackStudyBuddyUI() {
        displayFeedbackUI(
            R.string.screen_episodes_modal_episode_feedback_title,
            R.string.screen_episodes_modal_episode_feedback_placeholder,
        )
    }

    override fun displayFeedbackGrammarUI() {
        displayFeedbackUI(
            R.string.screen_episodes_modal_episode_feedback_title,
            R.string.screen_episodes_modal_episode_feedback_placeholder,
        )
    }

    private fun displayIssueUI(titleRes: Int, placeholderRes: Int) {
        binding.apply {
            emailUIContainer.visibility = View.GONE
            faceIcon.setImageResource(R.drawable.ic_face_issue)
            titleTextView.setText(titleRes)
            reactionContainer.visibility = View.GONE
            messageInput.setHint(placeholderRes)
            sendButton.setOnClickListener {
                textInputsClearFocus()
                interactor.sendFeedback(selectedReaction ?: FeedbackEmoji.MEH, messageInput.text.toString(), true)
            }
        }
    }

    override fun displayFeedbackNewJourneyUI() {
        displayIssueUI(
            R.string.bottom_modal_did_not_enjoy_it,
            R.string.bottom_modal_new_journey_placeholder,
        )
    }

    override fun displayReportIssueUI() {
        displayIssueUI(
            R.string.bottom_modal_see_an_issue,
            R.string.bottom_modal_issue_placeholder,
        )
    }

    override fun displayEmailUI() {
        binding.apply {
            emailUIContainer.visibility = View.VISIBLE
            faceIcon.visibility = View.GONE
            titleTextView.visibility = View.GONE
            reactionContainer.visibility = View.GONE
            messageInput.visibility = View.GONE
            sendButton.setOnClickListener {
                textInputsClearFocus()
                interactor.sendFeedback(selectedReaction ?: FeedbackEmoji.MEH, emailInput.text.toString(), true)
            }
        }
    }

    override fun displayInAppReview() {
        try {
            InAppReviewHelper.INSTANCE.launchReviewFlow(requireActivity()) {}
        } catch (_: Exception) {
        }
    }

    override fun displayGratitudeBanner() {
        val activity = activity ?: return
        binding.sendButton.performHapticFeedback()
        InnerNotificationBanner.Builder(activity)
            .type(InnerNotificationBanner.NotificationType.SUCCESS)
            .duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME)
            .title(getString(R.string.banner_issue_gratitude_title))
            .message(getString(R.string.banner_issue_gratitude_subtitle))
            .show()
    }

    override fun displayIncorrectEmailBanner() {
        val activity = activity ?: return
        binding.sendButton.performHapticFeedback()
        InnerNotificationBanner.Builder(activity, view)
            .type(InnerNotificationBanner.NotificationType.ERROR)
            .duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)
            .title(getString(R.string.screen_setting_auth_error_incorrect_email))
            .show()
    }

    override fun displayEmailDialog() {
        router.openEmailDialog()
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        if (!skipOnDismiss) {
            interactor.sendFeedback(
                selectedReaction ?: FeedbackEmoji.MEH,
                binding.messageInput.text.toString(),
                false,
            )
        }
        dismissListener?.onFeedbackDialogDismissed()
    }

    interface DismissListener {
        fun onFeedbackDialogDismissed()
    }

    companion object {
        const val TAG = "FeedbackFragment"
        const val DIALOG_KIND_PARAM = "DIALOG_KIND_PARAM"
        const val EPISODE_ID_PARAM = "EPISODE_ID_PARAM"
        const val COURSE_ID_PARAM = "COURSE_ID_PARAM"
        const val CHAT_ID_PARAM = "CHAT_ID_PARAM"
        const val CONTENT_TYPE_PARAM = "CONTENT_TYPE_PARAM"
        const val CONTENT_ID_PARAM = "CONTENT_ID_PARAM"
        const val ENGLISH_LEVEL_PARAM = "ENGLISH_LEVEL_PARAM"
        const val EXTENDED_TYPE_PARAM = "EXTENDED_TYPE_PARAM"
        const val EXTENDED_CONTENT_PARAM = "EXTENDED_CONTENT_PARAM"
        const val NEW_JOURNEY_ITEM_FEEDBACK_PARAM = "NEW_JOURNEY_ITEM_FEEDBACK_PARAM"
        const val WORD_ID_PARAM = "WORD_ID_PARAM"
        const val PHRASE_ID_PARAM = "PHRASE_ID_PARAM"

        @JvmStatic
        fun newInstance(
            dialogKind: FeedbackDialogKind,
            episodeId: Int? = null,
            courseId: Int? = null,
            chatId: Int? = null,
            contentType: IssueReportSource? = null,
            contentId: Int? = null,
            englishLevel: String? = null,
            extendedType: String? = null,
            extendedContent: String? = null,
            newJourneyItemFeedback: NewJourneyItemFeedback? = null,
            wordId: Int? = null,
            phraseId: Int? = null,
        ): FeedbackFragment {
            return FeedbackFragment().apply {
                arguments = bundleOf(
                    DIALOG_KIND_PARAM to dialogKind,
                ).apply {
                    episodeId?.let { putInt(EPISODE_ID_PARAM, it) }
                    courseId?.let { putInt(COURSE_ID_PARAM, it) }
                    chatId?.let { putInt(CHAT_ID_PARAM, it) }
                    putSerializable(CONTENT_TYPE_PARAM, contentType)
                    contentId?.let { putInt(CONTENT_ID_PARAM, it) }
                    englishLevel?.let { putString(ENGLISH_LEVEL_PARAM, it) }
                    extendedType?.let { putString(EXTENDED_TYPE_PARAM, it) }
                    extendedContent?.let { putString(EXTENDED_CONTENT_PARAM, it) }
                    newJourneyItemFeedback?.let { putParcelable(NEW_JOURNEY_ITEM_FEEDBACK_PARAM, it) }
                    wordId?.let { putInt(WORD_ID_PARAM, it) }
                    phraseId?.let { putInt(PHRASE_ID_PARAM, it) }
                }
            }
        }
    }
}
