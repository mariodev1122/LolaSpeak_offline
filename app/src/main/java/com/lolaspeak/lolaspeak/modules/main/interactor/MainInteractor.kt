package com.lolaspeak.lolaspeak.modules.main.interactor

import android.net.Uri
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput
import com.lolaspeak.lolaspeak.modules.main.model.OnboardingStartScreen
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState
import com.lolaspeak.lolaspeak.modules.main.networking.MainNetworkingInput
import com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPromo
import com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WidgetAppOpenedSource
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionSource
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.UpdateStatus
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainInteractor(
    private val presenter: MainPresenterInput,
    private val networking: MainNetworkingInput,
    private val languagesNetworking: LanguagesNetworkingInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val paywallService: PaywallServiceInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val localStorage: LocalStorageInput,
    private val emailAuthLink: Uri?,
    private var openedFromOnboardingLanguages: Boolean,
    private val openedFromLogout: Boolean,
    private var openJourneyTab: Boolean,
    private var openWordsToLearn: Boolean,
) : MainInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var loaderMessageJob: Job? = null
    private var initializationComplete: Boolean = false
    private var lastShownPaywall: MutableSet<PaywallType> = linkedSetOf()
    private var navigationState: TabItemState = TabItemState.JOURNEY
    private var healthCheckResponse: HealthCheckResponse? = null

    override fun initialize() {
        launch(Dispatchers.IO) {
            if (!user.userHasAuthorized()) {
                withContext(Dispatchers.Main) {
                    presenter.presentLoaderTitle("Welcome!", false)
                    playLoaderMessageAnimation()
                }
                user.authorize()
                changeUserIdForAnalytics()
                healthCheckResponse = networking.healthCheck() as? HealthCheckResponse
            } else {
                if (openedFromLogout) {
                    withContext(Dispatchers.Main) {
                        presenter.presentLoaderTitle("", true)
                    }
                }
                changeUserIdForAnalytics()
                healthCheckResponse = networking.healthCheck() as? HealthCheckResponse
                withContext(Dispatchers.Main) {
                    if (healthCheckResponse?.onboardingFinished == true) {
                        presenter.presentLoaderTitle("Welcome back!", false)
                        playLoaderMessageAnimation()
                    } else {
                        presenter.presentLoaderTitle("", true)
                    }
                }
            }
            user.revenueCatLogIn()
            checkSoftAndForceUpdate()
        }
    }

    override fun checkOnboardingOnNewIntent() {
        launch(Dispatchers.IO) {
            healthCheckResponse = networking.healthCheck() as? HealthCheckResponse
            if (healthCheckResponse?.onboardingFinished == true) {
                return@launch
            }
            withContext(Dispatchers.Main) {
                presenter.showLoader()
                presenter.presentMainActivityRestart()
            }
        }
    }

    private suspend fun checkSoftAndForceUpdate() {
        remoteConfigService.fetch()
        val remoteConfig = remoteConfigService as RemoteConfigService
        mixpanelAnalytics.setInactiveEvents(remoteConfigService.getInactiveEvents())
        mixpanelAnalytics.setMixpanelEnabled(remoteConfigService.isMixpanelEnabled())
        withContext(Dispatchers.Main) {
            val updateStatus = remoteConfig.getUpdateStatus()
            val currentVersion = UpdateStatus.INSTANCE.getAppVersionFromString(BuildConfig.VERSION_NAME)
            when {
                updateStatus.minimalVersion > currentVersion -> {
                    presenter.presentMinimalVersionAlert()
                }
                updateStatus.newestVersion > currentVersion -> {
                    presenter.presentNewestVersionAlert()
                }
                else -> updateStatusChecked()
            }
        }
    }

    override fun requestContinueWithoutUpdate() {
        launch(Dispatchers.IO) { updateStatusChecked() }
    }

    private suspend fun updateStatusChecked() {
        val link = emailAuthLink
        if (link != null) {
            authorizeByEmailLink(link)
            return
        }
        val onboardingStartScreen = if (localStorage.reviewAccountEmail.isNotEmpty()) {
            OnboardingStartScreen.LANGUAGES
        } else {
            OnboardingStartScreen.GET_STARTED
        }
        checkOnboardingFlow(onboardingStartScreen)
    }

    private suspend fun checkOnboardingFlow(onboardingStartScreen: OnboardingStartScreen) {
        if (openedFromOnboardingLanguages) {
            openedFromOnboardingLanguages = false
            coroutineScope {
                async { networking.prepareUnspeakable() }
                async { paywallService.fetchCurrentPaywallInfo() }
            }
            paywallService.getCurrentPaywallInfo()?.paywallType?.let { lastShownPaywall.add(it) }
            val paywallInfo = paywallService.getCurrentPaywallInfo()
            val isSubscribed = paywallInfo?.isSubscribed == true
            val isFamilyMember = isSubscribed &&
                paywallInfo?.subscriptionSource == SubscriptionSource.FAMILY_ATTACHMENT
            withContext(Dispatchers.Main) {
                initializeTabsUI()
                if (isFamilyMember) {
                    presenter.presentOnboardingActivity()
                } else {
                    presenter.presentFirstLaunchActivity()
                }
            }
            return
        }
        if (healthCheckResponse?.onboardingFinished == true) {
            coroutineScope {
                async { networking.prepareUnspeakable() }
                async { paywallService.fetchCurrentPaywallInfo() }
                async { updateSelectedLanguages() }
            }
            withContext(Dispatchers.Main) {
                initializeTabsUI()
            }
            return
        }
        withContext(Dispatchers.Main) {
            stopLoaderAnimation()
            when (onboardingStartScreen) {
                OnboardingStartScreen.GET_STARTED -> presenter.presentGetStartedActivity()
                OnboardingStartScreen.LANGUAGES -> presenter.presentLanguageActivity()
            }
        }
    }

    private suspend fun updateSelectedLanguages() {
        val response = languagesNetworking.getSelectedLanguages() as? SelectedLanguagesResponse ?: return
        response.language?.let { language ->
            localStorage.currentLanguage = language.iso
            localStorage.currentLanguageName = language.name.orEmpty()
        }
        localStorage.secondLanguage = response.secondLanguage?.iso.orEmpty()
        localStorage.secondLanguageName = response.secondLanguage?.name.orEmpty()
    }

    private fun playLoaderMessageAnimation() {
        loaderMessageJob?.cancel(CancellationException())
        loaderMessageJob = launch(Dispatchers.Main) {
            delay(500)
            for (message in loaderMessages) {
                presenter.presentLoaderMessage(message)
                delay(3000)
            }
            presenter.presentLoaderMessage("")
        }
    }

    override fun requestAuthorizeByEmailLink(emailLink: Uri) {
        launch(Dispatchers.IO) { authorizeByEmailLink(emailLink) }
    }

    private suspend fun authorizeByEmailLink(emailLink: Uri) {
        val email = localStorage.emailLinkAuthorization
        val tokenForUserIdChanging = localStorage.tokenForUserIdChanging
        val authResult = user.authorize(emailLink, email)
        if (authResult.success) {
            if (tokenForUserIdChanging.isNotEmpty()) {
                internalAnalytics.changeUserId(tokenForUserIdChanging)
                localStorage.tokenForUserIdChanging = ""
            }
            user.revenueCatLogIn()
            healthCheckResponse = networking.healthCheck() as? HealthCheckResponse
            emailLinkAuthorizationComplete(true)
        } else {
            emailLinkAuthorizationComplete(false)
        }
    }

    private suspend fun changeUserIdForAnalytics() {
        val token = localStorage.tokenForUserIdChanging
        if (token.isNotEmpty()) {
            internalAnalytics.changeUserId(token)
            localStorage.tokenForUserIdChanging = ""
        }
    }

    override fun hideLoader() {
        presenter.hideLoader()
    }

    private fun initializeTabsUI() {
        presenter.presentTabs()
    }

    private suspend fun emailLinkAuthorizationComplete(success: Boolean) {
        if (!success) {
            withContext(Dispatchers.Main) {
                stopLoaderAnimation()
                presenter.presentGetStartedActivity()
            }
            return
        }
        withContext(Dispatchers.Main) {
            presenter.presentAuthorizedWithLink(localStorage.emailLinkAuthorization)
        }
        val subscriptionData = paywallService.getSubscriptionData() as? SubscriptionData
        val isWebOrFamily = subscriptionData?.subscriptionSource == SubscriptionSource.STRIPE ||
            subscriptionData?.subscriptionSource == SubscriptionSource.FAMILY_ATTACHMENT
        val webOrFamilyCongratulationShown = localStorage.getWebOrFamilyCongratulationShown(user.id)
        if (isWebOrFamily && subscriptionData?.isSubscribed == true && !webOrFamilyCongratulationShown) {
            localStorage.setWebOrFamilyCongratulationShown(user.id, true)
            val successVideoUrl = remoteConfigService.paywallCongratulationUrl
            withContext(Dispatchers.Main) {
                stopLoaderAnimation()
                presenter.presentSuccessScreen(successVideoUrl)
            }
        } else {
            checkOnboardingFlow(OnboardingStartScreen.LANGUAGES)
        }
    }

    override fun successScreenVideoFinished() {
        presenter.presentLoaderTitle("", true)
        launch(Dispatchers.IO) {
            checkOnboardingFlow(OnboardingStartScreen.LANGUAGES)
        }
    }

    private suspend fun checkAndShowPaywall(source: Source) {
        val showWinbackOffer = networking.getShowWinbackOffer() as? Boolean ?: false
        val currentPaywallInfo = paywallService.getCurrentPaywallInfo() ?: return
        val paywallType = currentPaywallInfo.paywallType
        if (paywallType == PaywallType.WINBACK_OFFER && showWinbackOffer && paywallType !in lastShownPaywall) {
            lastShownPaywall.add(paywallType)
            withContext(Dispatchers.Main) {
                presenter.presentWinbackOffer(source, true)
            }
            return
        }
        if (currentPaywallInfo.isSubscribed && currentPaywallInfo.giftPromoList.isNotEmpty()) {
            val giftPromo = currentPaywallInfo.giftPromoList.first()
            if (!localStorage.getGiftPromoViewed(user.id, giftPromo.id)) {
                withContext(Dispatchers.Main) {
                    presenter.presentGiftForYouModal(source)
                }
                return
            }
        }
        if (paywallType != PaywallType.NONE && paywallType !in lastShownPaywall) {
            lastShownPaywall.add(paywallType)
            withContext(Dispatchers.Main) {
                requestPaywall(source)
            }
        }
    }

    override fun requestUpdate() {
        presenter.presentUpdate()
    }

    override fun trackApplicationOpenedFromNotificationEvent(notificationText: String) {
        mixpanelAnalytics.APPLICATION_OPENED_NOTIFICATION(notificationText)
    }

    override fun stopLoaderAnimation() {
        loaderMessageJob?.cancel(CancellationException())
        presenter.presentLoaderTitle("", false)
        presenter.presentLoaderMessage("")
    }

    override fun requestPaywallUpdate() {
        if (!initializationComplete) return
        launch(Dispatchers.IO) {
            paywallService.fetchCurrentPaywallInfo()
            withContext(Dispatchers.Main) {
                updatePaywallAndGiftBadges()
            }
            val source = when (navigationState) {
                TabItemState.JOURNEY -> Source.JOURNEY
                TabItemState.SPEAK -> Source.SPEAK
                TabItemState.WORDS -> Source.WORDS
                TabItemState.GRAMMAR -> Source.GRAMMAR
                TabItemState.WATCH -> Source.WATCH
            }
            checkAndShowPaywall(source)
        }
    }

    private fun updatePaywallAndGiftBadges() {
        val currentPaywallInfo = paywallService.getCurrentPaywallInfo() ?: return
        if (currentPaywallInfo.paywallType == PaywallType.NONE) {
            presenter.hidePaywallBadge()
        } else {
            presenter.showPaywallBadge(
                currentPaywallInfo.paywallType,
                currentPaywallInfo.annualFreeTrial.isAvailable,
                currentPaywallInfo.offerExpiresMillis,
                currentPaywallInfo.currentDiscount,
            )
        }
        if (currentPaywallInfo.isSubscribed && currentPaywallInfo.giftPromoList.isNotEmpty()) {
            val giftPromo: GiftPromo = currentPaywallInfo.giftPromoList.first()
            if (!localStorage.getGiftPromoViewed(user.id, giftPromo.id)) {
                presenter.showGiftBadge(giftPromo.image.orEmpty(), giftPromo.title)
                return
            }
            presenter.hideGiftBadge()
            return
        }
        presenter.hideGiftBadge()
    }

    override fun paywallBadgeTimeExpired() {
        launch(Dispatchers.IO) {
            paywallService.fetchCurrentPaywallInfo()
            withContext(Dispatchers.Main) {
                updatePaywallAndGiftBadges()
            }
        }
    }

    override fun requestPaywall(source: Source) {
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType ?: return
        if (paywallType == PaywallType.NONE) return
        if (paywallType == PaywallType.WINBACK_OFFER) {
            presenter.presentWinbackOffer(source, false)
        } else {
            presenter.presentPaywall(source)
        }
    }

    override fun firstLoadStarted() {
        updatePaywallAndGiftBadges()
    }

    override fun firstLoadCompleted() {
        launch(Dispatchers.IO) {
            if (openWordsToLearn) {
                openWordsToLearn = false
                paywallService.getCurrentPaywallInfo()?.paywallType?.let { lastShownPaywall.add(it) }
                withContext(Dispatchers.Main) { requestWordsToLearn() }
                trackWidgetAppOpenedEvent(WidgetAppOpenedSource.PRACTICE)
            } else if (openJourneyTab) {
                openJourneyTab = false
                paywallService.getCurrentPaywallInfo()?.paywallType?.let { lastShownPaywall.add(it) }
                trackWidgetAppOpenedEvent(WidgetAppOpenedSource.STREAK)
            } else {
                checkAndShowPaywall(Source.START_APP)
            }
            withContext(Dispatchers.Main) {
                hideLoader()
                initializationComplete = true
            }
            internalAnalyticsV2.paywallLocale(paywallService.getCountryCode())
        }
    }

    override fun requestProfileStreak() {
        presenter.presentProfileStreak()
    }

    override fun requestWordsToLearn() {
        presenter.presentWordsToLearn()
    }

    override fun requestDailyWidgetUpdate() {
        launch(Dispatchers.IO) {
            DailyWordsWidget.updateWidgetsData(localStorage)
            withContext(Dispatchers.Main) {
                presenter.presentDailyWidgetUpdate()
            }
        }
    }

    override fun trackWidgetAppOpenedEvent(source: WidgetAppOpenedSource) {
        mixpanelAnalytics.WIDGET_APP_OPENED(source)
    }

    override fun requestNavigationState(state: TabItemState) {
        navigationState = state
        presenter.presentNavigationState(state)
    }

    companion object {
        private val loaderMessages = listOf(
            "Personalizing content...",
            "Downloading interactive videos...",
            "Preparing your pronunciation pack...",
            "Translating subtitles...",
            "Adding music...",
            "Preparing awards...",
            "Getting video tips for you...",
            "Finishing touches (hopefully)!",
            "You are a few seconds early!",
            "Still faster than a Windows update...",
            "Want a joke while you wait?",
            "Here is a joke for you:",
            "Why are spiders so smart?",
            "They can find everything on the web!",
            "Still waiting? Oh oh!",
            "Did anyone tell you,",
            "you are extremely patient...",
            "Ok, here is another joke:",
            "Knock, knock",
            "Who's there?",
            "Interrupting cow",
            "Interrupting what?!",
            "MOO!",
            "Still waiting?",
            "Our bad, we'll fix it",
            "Here is another joke:",
            "Why was the cat sitting",
            "on the computer?",
            "It wanted to keep an eye on the mouse!",
            "Another one? Here you go:",
            "A man walks into a bar",
            "with a piece of asphalt",
            "under his arm and says:",
            "One beer, please, and one for the road!",
            "Still waiting?",
            "I would close the app by now...",
            "Patience truly is a virtue!",
            "Perhaps download the",
            "latest update instead?",
        )
    }
}
