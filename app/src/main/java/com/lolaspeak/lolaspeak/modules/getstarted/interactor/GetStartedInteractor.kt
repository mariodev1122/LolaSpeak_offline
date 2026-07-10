package com.lolaspeak.lolaspeak.modules.getstarted.interactor

import com.google.firebase.Firebase
import com.google.firebase.analytics.analytics
import com.lolaspeak.lolaspeak.modules.getstarted.presenter.GetStartedPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class GetStartedInteractor(
    private val presenter: GetStartedPresenterInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val paywallService: PaywallServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
) : GetStartedInteractorInput, CoroutineScope by MainScope() {

    private val paywallFetched = AtomicBoolean(false)
    private val videoIsReady = AtomicBoolean(false)

    override fun initialize() {
        launch(Dispatchers.IO) {
            mixpanelAnalytics.GET_STARTED_VIEW()
            val paywallDeferred = async { paywallService.fetchCurrentPaywallInfo() }
            val firstLaunchDeferred = async { internalAnalytics.eventFirstLaunch() }
            paywallDeferred.await()
            val firstLaunchEventResult = firstLaunchDeferred.await()
            paywallFetched.set(true)
            if (videoIsReady.get()) {
                withContext(Dispatchers.Main) {
                    presenter.presentLoaderState(false)
                }
            }
            firstLaunchEventResult?.let { result ->
                internalAnalyticsV2.firstLaunchEventProblem(
                    result.error,
                    result.errorMessage.orEmpty(),
                    result.eventVersion ?: 0,
                    result.totalCores ?: 0,
                    result.screenDiagInch ?: 0f,
                )
            }
            var instanceId: String? = null
            try {
                instanceId = Firebase.analytics.appInstanceId.await()
            } catch (_: Exception) {
            }
            internalAnalytics.setInstanceId(instanceId)
            internalAnalyticsV2.firstLaunch(instanceId.orEmpty())
        }
    }

    override fun onVideoIsPlaying() {
        videoIsReady.set(true)
        if (paywallFetched.get()) {
            presenter.presentLoaderState(false)
        }
    }

    override fun requestOnboardingStart() {
        val paywallInfo = paywallService.getCurrentPaywallInfo()
        val isSubscribed = paywallInfo?.isSubscribed == true
        val freeTrial = paywallInfo?.annualFreeTrial
        val isAvailable = freeTrial?.isAvailable == true
        val days = freeTrial?.days ?: 0
        presenter.presentShortOnboardingActivity(isSubscribed, isAvailable, days)
    }

    override fun requestUserLoginModal() {
        mixpanelAnalytics.GET_STARTED_TAPPED_SIGN_IN()
        presenter.presentUserLoginModal()
    }

    override fun trackCloseClicked() {
        mixpanelAnalytics.GET_STARTED_TAPPED_CLOSE()
    }

    override fun trackGetStartedClicked() {
        mixpanelAnalytics.GET_STARTED_TAPPED_GET_STARTED()
    }
}
