package com.lolaspeak.lolaspeak.modules.firstlaunch.interactor

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchHelper
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageType
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworkingInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.FirstLaunchResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StruggleResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysResponse
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionSource
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlin.random.Random
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FirstLaunchInteractor(
    private val presenter: FirstLaunchPresenterInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val networking: FirstLaunchNetworkingInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val paywallService: PaywallServiceInput,
    private val firstLaunchHelper: FirstLaunchHelper,
) : FirstLaunchInteractorInput, CoroutineScope by MainScope() {

    private fun List<Int>.toJavaIntegers(): List<java.lang.Integer> =
        map { v -> java.lang.Integer(v) }

    private val user: UserInput = User()
    private var currentScreenIndex: Int = 0
    private var howDidYouFindId: Int = -1
    private var username: String = ""
    private var ageId: Int = -1
    private var englishLevel: EnglishLevel = EnglishLevel.INTERMEDIATE
    private var practiceGoal: PracticeGoal = PracticeGoal.MINUTES_15
    private var notificationTime: DailyNotificationTime? = null
    private var selectedHows: List<Int> = emptyList()
    private var selectedWhys: List<Int> = emptyList()
    private var selectedTopics: List<Int> = emptyList()
    private var selectedStruggles: List<Int> = emptyList()
    private var howDidYouFindItems: List<HowDidYouFindAndAgeResponse.Item> = emptyList()
    private var ageItems: List<HowDidYouFindAndAgeResponse.Item> = emptyList()
    private var hows: List<com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsItem> = emptyList()
    private var whys: List<com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysItem> = emptyList()
    private var struggles: List<com.lolaspeak.lolaspeak.networking.model.firstlaunch.Struggle> = emptyList()
    private var topics: List<com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic> = emptyList()
    private var reviews: List<com.lolaspeak.lolaspeak.networking.model.firstlaunch.OnboardingReview> = emptyList()
    private val startTimeMillis: Long = System.currentTimeMillis()
    private var completedStrugglesCount: Int = 0
    private val skippableSteps: MutableSet<FirstLaunchPageType> = linkedSetOf()
    private val skippableStepsAnswered: MutableSet<FirstLaunchPageType> = linkedSetOf()
    private val isNewFlow: Boolean = true

    override fun initialize() {
        launch(Dispatchers.IO) {
            coroutineScope {
                val dataDeferred = async { networking.getData() as? FirstLaunchResponse }
                val strugglesDeferred = async { networking.getStruggles() as? StruggleResponse }
                val howsDeferred = async { networking.getFirstLaunchHows() as? HowsResponse }
                val whysDeferred = async { networking.getFirstLaunchWhys() as? WhysResponse }
                val howDidYouFindDeferred = async { networking.getHowDidYouFindAndAge() as? HowDidYouFindAndAgeResponse }
                val subscriptionDeferred = async { paywallService.getSubscriptionData() as? SubscriptionData }
                val data = dataDeferred.await()
                val strugglesResponse = strugglesDeferred.await()
                val howsResponse = howsDeferred.await()
                val whysResponse = whysDeferred.await()
                val howDidYouFindAndAgeResponse = howDidYouFindDeferred.await()
                val subscriptionData = subscriptionDeferred.await()
                    ?: SubscriptionData(false, SubscriptionSource.UNDEFINED)
                if (data != null) {
                    topics = data.topics
                    reviews = data.reviews
                }
                if (strugglesResponse != null) {
                    struggles = strugglesResponse.data
                }
                if (howsResponse != null) {
                    hows = howsResponse.data
                }
                if (whysResponse != null) {
                    whys = whysResponse.data
                }
                if (howDidYouFindAndAgeResponse != null) {
                    howDidYouFindItems = howDidYouFindAndAgeResponse.data.howYouFind
                    ageItems = howDidYouFindAndAgeResponse.data.age
                }
                firstLaunchHelper.setScreenScenario(isNewFlow)
                val pages = getFirstLaunchPages()
                withContext(Dispatchers.Main) {
                    presenter.presentPager(pages)
                }
            }
        }
    }

    private fun getFirstLaunchPages(): List<FirstLaunchPageItem> {
        return firstLaunchHelper.screensScenario.map { pageType ->
            when (pageType) {
                FirstLaunchPageType.HOW_DID_YOU_FIND ->
                    FirstLaunchPageItem(pageType, firstLaunchHelper.getHowDidYouFindItems(howDidYouFindItems, howDidYouFindId), true, false)
                FirstLaunchPageType.NAME ->
                    FirstLaunchPageItem(pageType, emptyList(), false, false)
                FirstLaunchPageType.AGE ->
                    FirstLaunchPageItem(pageType, firstLaunchHelper.getAgeItems(ageItems, ageId), true, false)
                FirstLaunchPageType.WELCOME_ABOARD ->
                    FirstLaunchPageItem(pageType, emptyList(), false, false)
                FirstLaunchPageType.ENGLISH_LEVEL ->
                    FirstLaunchPageItem(pageType, firstLaunchHelper.getLevelsItems(englishLevel), true, false)
                FirstLaunchPageType.HOWS ->
                    FirstLaunchPageItem(pageType, firstLaunchHelper.getHowsItems(hows, selectedHows), true, true)
                FirstLaunchPageType.WHYS ->
                    FirstLaunchPageItem(pageType, firstLaunchHelper.getWhysItems(whys, selectedWhys), true, true)
                FirstLaunchPageType.GOOD_HANDS ->
                    FirstLaunchPageItem(pageType, emptyList(), false, true)
                FirstLaunchPageType.STRUGGLES ->
                    FirstLaunchPageItem(pageType, firstLaunchHelper.getStruggleItems(struggles, selectedStruggles), true, true)
                FirstLaunchPageType.LANGUAGE_TEST ->
                    FirstLaunchPageItem(pageType, emptyList(), false, false)
                FirstLaunchPageType.FAVORITE_TOPIC ->
                    FirstLaunchPageItem(pageType, firstLaunchHelper.getTopicItems(topics, selectedTopics), false, true)
                FirstLaunchPageType.GOOD_COMPANY ->
                    FirstLaunchPageItem(pageType, emptyList(), false, true)
                FirstLaunchPageType.PRACTICE_GOAL ->
                    FirstLaunchPageItem(pageType, firstLaunchHelper.getPracticeGoalsItems(practiceGoal), true, false)
                FirstLaunchPageType.NOTIFICATION_TIME ->
                    FirstLaunchPageItem(pageType, emptyList(), false, false)
                FirstLaunchPageType.SUMMARY ->
                    FirstLaunchPageItem(pageType, emptyList(), false, false)
                FirstLaunchPageType.PERSONALIZATION ->
                    FirstLaunchPageItem(pageType, firstLaunchHelper.getReviewItems(reviews), false, true)
            }
        }
    }

    override fun requestSkipToNextStep() {
        if (firstLaunchHelper.screensScenario.getOrNull(currentScreenIndex) == FirstLaunchPageType.NAME) {
            username = ""
        }
        requestNextStep()
    }

    override fun requestNextStep() {
        val currentScreen = firstLaunchHelper.screensScenario.getOrNull(currentScreenIndex)
        if (currentScreen == null || currentScreen == firstLaunchHelper.screensScenario.lastOrNull()) {
            launch(Dispatchers.IO) {
                internalAnalytics.eventOnboardingFlowFinished(
                    System.currentTimeMillis() - startTimeMillis,
                    selectedTopics.size,
                    selectedStruggles.size,
                    completedStrugglesCount,
                    username,
                    selectedHows,
                    selectedWhys,
                )
            }
            val size = skippableSteps.size + 1
            var answered = skippableStepsAnswered.size
            if (localStorage.onboardingVideoCompleted) {
                answered++
            }
            val progress = answered.toFloat() / size
            val ageTitle = ageItems.firstOrNull { it.id == ageId }?.title
            val howDidYouFind = howDidYouFindId.takeIf { it != -1 }
            presenter.presentEstimatedResults(
                practiceGoal,
                progress,
                ageTitle.orEmpty(),
                java.lang.Integer(howDidYouFindId.takeIf { it != -1 } ?: -1),
                englishLevel.name,
            )
            return
        }
        when (currentScreen) {
            FirstLaunchPageType.HOW_DID_YOU_FIND -> launch(Dispatchers.IO) {
                skippableSteps.add(currentScreen)
                skippableStepsAnswered.remove(currentScreen)
                if (howDidYouFindId != -1) {
                    skippableStepsAnswered.add(currentScreen)
                    networking.saveHowYouFind(howDidYouFindId)
                    howDidYouFindItems.firstOrNull { it.id == howDidYouFindId }?.let { item ->
                        mixpanelAnalytics.FIRST_LAUNCH_HOW_YOU_FIND_US_SELECTED(item.id, item.title)
                    }
                }
            }
            FirstLaunchPageType.NAME -> {
                skippableSteps.add(currentScreen)
                skippableStepsAnswered.remove(currentScreen)
                launch(Dispatchers.IO) { networking.saveUsername(username) }
                if (username.isEmpty()) {
                    mixpanelAnalytics.FIRST_LAUNCH_SKIP()
                } else {
                    skippableStepsAnswered.add(currentScreen)
                    mixpanelAnalytics.FIRST_LAUNCH_NAME_SENT()
                }
            }
            FirstLaunchPageType.AGE -> launch(Dispatchers.IO) {
                skippableSteps.add(currentScreen)
                skippableStepsAnswered.remove(currentScreen)
                if (ageId != -1) {
                    skippableStepsAnswered.add(currentScreen)
                    networking.saveAge(ageId)
                    ageItems.firstOrNull { it.id == ageId }?.let { item ->
                        mixpanelAnalytics.FIRST_LAUNCH_AGE_SELECTED(item.id, item.title)
                    }
                }
            }
            FirstLaunchPageType.ENGLISH_LEVEL -> {
                launch(Dispatchers.IO) {
                    networking.saveUsersLevel(englishLevel.name)
                    internalAnalytics.eventUsersLevel(englishLevel)
                    withContext(Dispatchers.Main) {
                        presenter.presentEnglishLevelChangedBroadcast(englishLevel)
                    }
                }
                mixpanelAnalytics.FIRST_LAUNCH_LEVEL_SELECTED(englishLevel.toString())
            }
            FirstLaunchPageType.HOWS -> {
                skippableSteps.add(currentScreen)
                skippableStepsAnswered.remove(currentScreen)
                if (selectedHows.isNotEmpty()) {
                    skippableStepsAnswered.add(currentScreen)
                }
                launch(Dispatchers.IO) { networking.saveFirstLaunchHows(selectedHows.toJavaIntegers()) }
                mixpanelAnalytics.FIRST_LAUNCH_SOURCE_OPTIONS_SELECTED(selectedHows.toJavaIntegers())
            }
            FirstLaunchPageType.WHYS -> {
                skippableSteps.add(currentScreen)
                skippableStepsAnswered.remove(currentScreen)
                if (selectedWhys.isNotEmpty()) {
                    skippableStepsAnswered.add(currentScreen)
                }
                launch(Dispatchers.IO) { networking.saveFirstLaunchWhys(selectedWhys.toJavaIntegers()) }
                mixpanelAnalytics.FIRST_LAUNCH_REASON_OPTIONS_SELECTED(selectedWhys.toJavaIntegers())
            }
            FirstLaunchPageType.STRUGGLES -> {
                launch(Dispatchers.IO) { networking.saveUserStruggles(selectedStruggles.toJavaIntegers()) }
                mixpanelAnalytics.FIRST_LAUNCH_STRUGGLE_OPTIONS_SELECTED(selectedStruggles.toJavaIntegers())
                val tips = struggles.filter { selectedStruggles.contains(it.id) }.map { it.watchVideo }
                presenter.presentTips(tips)
                return
            }
            FirstLaunchPageType.LANGUAGE_TEST -> {
                skippableSteps.add(currentScreen)
                skippableStepsAnswered.remove(currentScreen)
                presenter.presentLanguageTest(!isNewFlow)
                return
            }
            FirstLaunchPageType.FAVORITE_TOPIC -> {
                skippableSteps.add(currentScreen)
                skippableStepsAnswered.remove(currentScreen)
                if (selectedTopics.isNotEmpty()) {
                    skippableStepsAnswered.add(currentScreen)
                }
                launch(Dispatchers.IO) { networking.saveFavoriteTopics(selectedTopics.toJavaIntegers()) }
                mixpanelAnalytics.FIRST_LAUNCH_TOPICS_SELECTED(selectedTopics.toJavaIntegers())
            }
            FirstLaunchPageType.PRACTICE_GOAL -> {
                launch(Dispatchers.IO) { networking.savePracticeGoal(practiceGoal.toString()) }
                mixpanelAnalytics.FIRST_LAUNCH_GOAL_SELECTED(practiceGoal.toString())
            }
            FirstLaunchPageType.NOTIFICATION_TIME -> {
                val time = notificationTime ?: return
                localStorage.dailyNotificationTime = time
                presenter.requestNotificationPermission()
                mixpanelAnalytics.FIRST_LAUNCH_NOTIFICATIONS_TIME_SELECTED(time.toString())
                return
            }
            else -> Unit
        }
        moveToNextStep()
    }

    private fun moveToNextStep() {
        currentScreenIndex++
        notifyScreenChanged()
    }

    override fun prevStep() {
        val currentScreen = firstLaunchHelper.screensScenario.getOrNull(currentScreenIndex)
        if (currentScreen == firstLaunchHelper.screensScenario.firstOrNull() ||
            currentScreen == firstLaunchHelper.screensScenario.lastOrNull()
        ) {
            return
        }
        currentScreenIndex--
        notifyScreenChanged()
    }

    override fun onPageSelected(position: Int) {
        val currentScreen = firstLaunchHelper.screensScenario.getOrNull(position)
        presenter.presentContinueButtonAsStart(false)
        presenter.presentContinueButtonEnabled(true)
        presenter.presentSkipButtonVisible(false)
        val showBack = currentScreen != firstLaunchHelper.screensScenario.firstOrNull() &&
            currentScreen != firstLaunchHelper.screensScenario.lastOrNull()
        presenter.presentBackButtonVisible(showBack)
        val welcomeIndex = firstLaunchHelper.screensScenario.indexOf(FirstLaunchPageType.WELCOME_ABOARD)
        presenter.presentWelcomeVideoPause(welcomeIndex)
        val goodHandsIndex = firstLaunchHelper.screensScenario.indexOf(FirstLaunchPageType.GOOD_HANDS)
        presenter.presentGoodHandsVideoPause(goodHandsIndex)
        if (currentScreen == null) return
        when (currentScreen) {
            FirstLaunchPageType.HOW_DID_YOU_FIND -> presenter.presentHowDidYouFindStep()
            FirstLaunchPageType.NAME -> {
                presenter.presentSkipButtonVisible(true)
                presenter.presentNameStep(position)
            }
            FirstLaunchPageType.WELCOME_ABOARD -> {
                presenter.presentWelcomeVideoPlay(position)
                presenter.presentWelcomeAboardHeader(position, username)
            }
            FirstLaunchPageType.GOOD_COMPANY -> presenter.presentGoodCompanyStep(position)
            FirstLaunchPageType.PERSONALIZATION -> {
                launch(Dispatchers.IO) { networking.saveOnboardingFinished(user.id) }
                val selectedTopicItems = topics.filter { selectedTopics.contains(it.id) }.toMutableList()
                while (selectedTopicItems.size < 3 && topics.isNotEmpty()) {
                    val topic = topics.random(Random)
                    if (!selectedTopicItems.contains(topic)) {
                        selectedTopicItems.add(topic)
                    }
                }
                presenter.presentPersonalizingStep(
                    currentScreenIndex,
                    selectedTopicItems.shuffled().take(3),
                )
                mixpanelAnalytics.FIRST_LAUNCH_START_PERSONALIZATION()
            }
            FirstLaunchPageType.GOOD_HANDS -> presenter.presentGoodHandsStep(position)
            FirstLaunchPageType.STRUGGLES -> presenter.presentContinueButtonEnabled(selectedStruggles.isNotEmpty())
            FirstLaunchPageType.LANGUAGE_TEST -> presenter.presentContinueButtonAsStart(true)
            FirstLaunchPageType.SUMMARY -> presentSummaryStep(position)
            else -> Unit
        }
    }

    private fun presentSummaryStep(position: Int) {
        val struggleItems = struggles.filter { selectedStruggles.contains(it.id) }.map {
            FirstLaunchSummaryListItem(it.title, it.image.orEmpty())
        }
        val whyItems = whys.filter { selectedWhys.contains(it.id) }.map {
            FirstLaunchSummaryListItem(it.title, it.image.orEmpty())
        }
        val topicItems = topics.filter { selectedTopics.contains(it.id) }.map {
            FirstLaunchSummaryListItem(it.title, it.icon.orEmpty())
        }
        val howItems = hows.filter { selectedHows.contains(it.id) }.map {
            FirstLaunchSummaryListItem(it.title, it.image.orEmpty())
        }
        presenter.presentSummaryStep(
            position,
            username,
            englishLevel,
            practiceGoal,
            localStorage.currentLanguage,
            localStorage.currentLanguageName,
            struggleItems,
            whyItems,
            topicItems,
            howItems,
        )
    }

    override fun struggleTipsCompleted(completedStrugglesCount: Int) {
        this.completedStrugglesCount = completedStrugglesCount
        moveToNextStep()
    }

    override fun vocabularyTestCompleted(testCompleted: Boolean) {
        if (testCompleted) {
            skippableStepsAnswered.add(FirstLaunchPageType.LANGUAGE_TEST)
        }
        moveToNextStep()
    }

    override fun notificationPermissionCompleted(granted: Boolean) {
        localStorage.notificationIsEnabled = granted
        launch(Dispatchers.IO) {
            networking.saveNotifications(granted, localStorage.dailyNotificationTime.toString())
            internalAnalytics.eventNotificationEnabled(granted)
        }
        moveToNextStep()
    }

    override fun onListItemsSelected(pageType: FirstLaunchPageType, selectedItems: List<FirstLaunchListItem>) {
        when (pageType) {
            FirstLaunchPageType.HOW_DID_YOU_FIND ->
                selectedItems.firstOrNull()?.let { howDidYouFindId = it.id }
            FirstLaunchPageType.AGE ->
                selectedItems.firstOrNull()?.let { ageId = it.id }
            FirstLaunchPageType.STRUGGLES -> {
                selectedStruggles = selectedItems.map { it.id }
                presenter.presentContinueButtonEnabled(selectedStruggles.isNotEmpty())
            }
            FirstLaunchPageType.FAVORITE_TOPIC ->
                selectedTopics = selectedItems.map { it.id }
            FirstLaunchPageType.PRACTICE_GOAL ->
                selectedItems.firstOrNull()?.value?.let { value ->
                    practiceGoal = PracticeGoal.entries.firstOrNull { it.name == value } ?: practiceGoal
                }
            FirstLaunchPageType.ENGLISH_LEVEL ->
                selectedItems.firstOrNull()?.value?.let { value ->
                    englishLevel = EnglishLevel.entries.firstOrNull { it.name == value } ?: englishLevel
                }
            FirstLaunchPageType.HOWS ->
                selectedHows = selectedItems.map { it.id }
            FirstLaunchPageType.WHYS ->
                selectedWhys = selectedItems.map { it.id }
            else -> Unit
        }
    }

    override fun onChangeTime(h: Int, m: Int) {
        notificationTime = DailyNotificationTime(h, m)
    }

    override fun onNameChanged(name: String) {
        if (firstLaunchHelper.screensScenario.getOrNull(currentScreenIndex) == FirstLaunchPageType.NAME) {
            username = name
            presenter.presentContinueButtonEnabled(name.length > 1)
        }
    }

    override fun onKeyboardStateChanged(visible: Boolean) {
        presenter.presentKeyboardStateChanged(currentScreenIndex, visible)
    }

    private fun notifyScreenChanged() {
        presenter.presentScreen(currentScreenIndex)
    }
}
