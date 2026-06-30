package com.lolaspeak.lolaspeak.modules.firstlaunch.activity

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.get
import androidx.core.view.isVisible
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar
import com.lolaspeak.lolaspeak.databinding.ActivityFirstLaunchBinding
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.visible
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.InAppReviewHelper
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity
import com.lolaspeak.lolaspeak.modules.firstlaunch.FirstLaunchConfigurator
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodCompanyViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodHandsViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchSummaryViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchWelcomeAboardViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.modules.firstlaunch.router.FirstLaunchRouterInput
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
import com.lolaspeak.lolaspeak.notifications.NotificationHelper
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationHelper

class FirstLaunchActivity : LocalizedActivity(), FirstLaunchActivityInput {

    private lateinit var interactor: FirstLaunchInteractorInput
    private lateinit var router: FirstLaunchRouterInput
    private lateinit var binding: ActivityFirstLaunchBinding

    private val tipsResultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val finishedTipsCount = if (result.resultCode == RESULT_OK && result.data != null) {
            result.data!!.getIntExtra(TipsActivity.FINISHED_TIPS_COUNT_EXTRA, 0)
        } else {
            0
        }
        interactor.struggleTipsCompleted(finishedTipsCount)
    }

    private val languageTestResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val completed = result.resultCode == RESULT_OK &&
                result.data?.getBooleanExtra(LanguageTestActivity.VOCABULARY_TEST_COMPLETED_EXTRA, false) == true
            interactor.vocabularyTestCompleted(completed)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFirstLaunchBinding.inflate(layoutInflater)
        setContentView(binding.root)
        configureView()
        FirstLaunchConfigurator.configure(this)
        interactor.initialize()
    }

    fun configure(interactor: FirstLaunchInteractorInput, router: FirstLaunchRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.framesContainer.offscreenPageLimit = 1
        binding.framesContainer.isUserInputEnabled = false
        binding.framesContainer.registerOnPageChangeCallback(
            object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    super.onPageSelected(position)
                    interactor.onPageSelected(position)
                }
            },
        )
        binding.continueButton.background = BackgroundFactory.INSTANCE.primaryButton(this, 0f, 0f)
        binding.continueButton.setOnClickListener {
            binding.continueButton.hideKeyboard()
            binding.continueButton.performHapticFeedback()
            interactor.requestNextStep()
        }
        binding.skipTextView.setOnClickListener {
            binding.skipTextView.hideKeyboard()
            binding.skipTextView.performHapticFeedback()
            interactor.requestSkipToNextStep()
        }
        binding.prevButton.setOnClickListener {
            binding.prevButton.performHapticFeedback()
            interactor.prevStep()
        }
        binding.progressBar.setNormalBackground(BackgroundFactory.INSTANCE.segmentedProgressNormal(this, 0f, 0f))
        binding.progressBar.setCurrentBackground(BackgroundFactory.INSTANCE.segmentedProgressCurrent(this, 0f, 0f))
        binding.progressBar.setPassedBackground(BackgroundFactory.INSTANCE.segmentedProgressCurrent(this, 0f, 0f))
        ViewCompat.setOnApplyWindowInsetsListener(window.decorView) { _, insets ->
            val imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
            val imeBottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            val systemInsets = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout(),
            )
            if (imeVisible) {
                val extraPadding = UIHelper.dip2px(this, 10f)
                binding.buttonsContainer.setPadding(
                    binding.buttonsContainer.paddingLeft,
                    systemInsets.top,
                    binding.buttonsContainer.paddingRight,
                    imeBottom + extraPadding,
                )
            } else {
                binding.buttonsContainer.setPadding(
                    binding.buttonsContainer.paddingLeft,
                    systemInsets.top,
                    binding.buttonsContainer.paddingRight,
                    systemInsets.bottom,
                )
            }
            interactor.onKeyboardStateChanged(imeVisible)
            insets
        }
        setupBackPressedHandler()
    }

    private fun setupBackPressedHandler() {
        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    interactor.prevStep()
                }
            },
        )
    }

    override fun displayPager(pages: List<FirstLaunchPageItem>) {
        val adapter = FirstLaunchPageAdapter(
            pages,
            { pageType, selectedItems -> interactor.onListItemsSelected(pageType, selectedItems) },
            { hour, minute -> interactor.onChangeTime(hour, minute) },
            { name -> interactor.onNameChanged(name) },
            { interactor.requestNextStep() },
            { binding.continueButton.visible(animate = false) },
        )
        binding.framesContainer.adapter = adapter
        binding.progressBar.initialize(pages.size - 1, 0)
        updateTopProgress(0)
        binding.loader.isVisible = false
    }

    override fun displayScreen(step: Int) {
        binding.framesContainer.setCurrentItem(step)
        updateTopProgress(step)
    }

    private fun updateTopProgress(step: Int) {
        binding.progressBar.setProgress(step + 1)
    }

    override fun requestNotification() {
        NotificationHelper.INSTANCE.requestPermission(this, false) { granted ->
            if (granted) {
                NotificationHelper.INSTANCE.createNotificationChannel(
                    this,
                    BuildConfig.NOTIFICATION_CHANNEL_ID,
                    "Lola Speak",
                )
                ScheduledNotificationHelper.INSTANCE.scheduleDailyNotifications(this)
                ScheduledNotificationHelper.INSTANCE.enableBootReceiver(this)
            }
            interactor.notificationPermissionCompleted(granted)
        }
    }

    override fun displayHowDidYouFindStep() {
        binding.continueButton.hideKeyboard()
    }

    override fun displayPersonalizingStep(position: Int, topics: List<Topic>) {
        binding.continueButton.isVisible = false
        binding.progressBar.isVisible = false
        topics.forEach { topic ->
            DownloadImageTask.INSTANCE.preload(this, topic.coverImage)
        }
        (getViewHolder(position) as? FirstLaunchPersonalizationViewHolder)?.startPersonalizing(topics)
        Handler(Looper.getMainLooper()).postDelayed({
            try {
                InAppReviewHelper.INSTANCE.launchReviewFlow(this) {}
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }, 1000L)
    }

    override fun displayNameStep(position: Int) {
        (getViewHolder(position) as? FirstLaunchNameViewHolder)?.initialize()
    }

    override fun displayWelcomeAboardHeader(position: Int, name: String) {
        (getViewHolder(position) as? FirstLaunchWelcomeAboardViewHolder)?.updateWelcomeText(name)
    }

    override fun displayWelcomeVideoPlay(position: Int) {
        (getViewHolder(position) as? FirstLaunchWelcomeAboardViewHolder)?.playVideo()
    }

    override fun displayWelcomeVideoPause(position: Int) {
        (getViewHolder(position) as? FirstLaunchWelcomeAboardViewHolder)?.pauseVideo()
    }

    override fun displayGoodHandsStep(position: Int) {
        (getViewHolder(position) as? FirstLaunchGoodHandsViewHolder)?.startPlayback()
    }

    override fun displayGoodHandsVideoPause(position: Int) {
        (getViewHolder(position) as? FirstLaunchGoodHandsViewHolder)?.pausePlayback()
    }

    override fun displayGoodCompanyStep(position: Int) {
        (getViewHolder(position) as? FirstLaunchGoodCompanyViewHolder)?.playAnimation()
    }

    override fun displaySummaryStep(
        position: Int,
        username: String,
        englishLevel: EnglishLevel,
        practiceGoal: PracticeGoal,
        currentLanguage: String,
        currentLanguageName: String,
        struggleItems: List<FirstLaunchSummaryListItem>,
        whysItems: List<FirstLaunchSummaryListItem>,
        topicItems: List<FirstLaunchSummaryListItem>,
        howsItems: List<FirstLaunchSummaryListItem>,
    ) {
        (getViewHolder(position) as? FirstLaunchSummaryViewHolder)?.setSummaryData(
            username,
            englishLevel,
            practiceGoal,
            currentLanguage,
            currentLanguageName,
            struggleItems,
            whysItems,
            topicItems,
            howsItems,
        )
    }

    private fun getViewHolder(position: Int): FirstLaunchPageAdapter.FirstLaunchPageViewHolder? {
        val recyclerView = binding.framesContainer[0] as? RecyclerView ?: return null
        val holder = recyclerView.findViewHolderForAdapterPosition(position)
        return holder as? FirstLaunchPageAdapter.FirstLaunchPageViewHolder
    }

    override fun displayContinueButtonAsStart(showStartText: Boolean) {
        binding.continueButton.setText(
            if (showStartText) R.string.personalizing_button_start else R.string.screen_practice_guide_control_next,
        )
    }

    override fun displayContinueButtonEnabled(enabled: Boolean) {
        binding.continueButton.isEnabled = enabled
    }

    override fun displaySkipButtonVisible(visible: Boolean) {
        binding.skipTextView.isVisible = visible
    }

    override fun displayBackButtonVisible(visible: Boolean) {
        binding.prevButton.isVisible = visible
    }

    override fun displayTips(tips: List<TipData>) {
        router.openTips(tipsResultLauncher, tips)
    }

    override fun displayLanguageTest(showExtendedTest: Boolean) {
        router.openLanguageTest(languageTestResultLauncher, showExtendedTest)
    }

    override fun displayEstimatedResults(
        practiceGoal: PracticeGoal,
        engagementRate: Float,
        ageTitle: String,
        howId: Integer,
        userLevel: String,
    ) {
        router.openEstimatedResults(practiceGoal, engagementRate, ageTitle, howId, userLevel)
    }

    override fun displayKeyboardStateChanged(position: Int, visible: Boolean) {
        (getViewHolder(position) as? FirstLaunchNameViewHolder)?.onKeyboardStateChanged(visible)
    }

    override fun displayEnglishLevelChangedBroadcast(englishLevel: EnglishLevel) {
        val intent = Intent(EnglishLevelActivity.ACTION_SELECTED_ENGLISH_LEVEL_CHANGED).apply {
            putExtra(EnglishLevelActivity.SELECTED_ENGLISH_LEVEL_EXTRA, englishLevel)
        }
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent)
    }
}
