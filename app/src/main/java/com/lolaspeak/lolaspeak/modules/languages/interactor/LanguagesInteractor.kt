package com.lolaspeak.lolaspeak.modules.languages.interactor

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput
import com.lolaspeak.lolaspeak.modules.languages.presenter.LanguagesPresenterInput
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LanguagesInteractor(
    private val presenter: LanguagesPresenterInput,
    private val languagesNetworking: LanguagesNetworkingInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val screenType: LanguagesScreenType,
    private val showSkip: Boolean,
) : LanguagesInteractorInput, CoroutineScope by MainScope() {

    private var languageList: MutableList<FirstLaunchListItem> = mutableListOf()
    private var currentLanguageItem: FirstLaunchListItem? = null
    private val savingInProgress = AtomicBoolean(false)

    override fun initialize(userLanguages: List<String>) {
        prepareInitialData(userLanguages)
    }

    private fun prepareInitialData(userLanguages: List<String>) {
        presenter.presentSkipButtonState(showSkip)
        presenter.presentHeadersAndList(screenType)
        launch(Dispatchers.IO) {
            val supportedLanguagesResponse =
                languagesNetworking.getSupportedLanguages() as? SupportedLanguagesResponse ?: return@launch
            val selectedLanguagesResponse =
                languagesNetworking.getSelectedLanguages() as? SelectedLanguagesResponse

            val currentLanguageIso = when (screenType) {
                LanguagesScreenType.NATIVE_LANGUAGE ->
                    selectedLanguagesResponse?.secondLanguage?.iso ?: localStorage.secondLanguage
                else ->
                    selectedLanguagesResponse?.language?.iso ?: localStorage.currentLanguage
            }

            val userLanguagesMutable = supportedLanguagesResponse.data
                .map { UserLanguageHelper.INSTANCE.createListItem(it, currentLanguageIso) }
                .sortedBy { item ->
                    val index = userLanguages.indexOf(item.value)
                    if (index >= 0) index else Int.MAX_VALUE
                }
                .toMutableList()

            if (screenType == LanguagesScreenType.NATIVE_LANGUAGE) {
                userLanguagesMutable.removeAll { it.value == UserLanguageHelper.ENG_LANG_CODE }
                val otherSelected = currentLanguageItem?.id == UserLanguageHelper.OTHER_LANG_ID
                userLanguagesMutable.add(UserLanguageHelper.INSTANCE.createOtherLanguageItem(otherSelected))
            }

            currentLanguageItem = userLanguagesMutable.find { it.selected }
            languageList = userLanguagesMutable

            withContext(Dispatchers.Main) {
                presenter.presentContinueButtonEnabledState(currentLanguageItem != null)
                presenter.presentLanguages(languageList)
            }
        }
    }

    override fun chooseLanguage(item: FirstLaunchListItem) {
        currentLanguageItem = item
        languageList = languageList
            .map { it.copy(selected = it.value == item.value) }
            .toMutableList()
        presenter.presentContinueButtonEnabledState(currentLanguageItem != null)
        presenter.presentLanguages(languageList)
    }

    override fun requestApply() {
        val item = currentLanguageItem ?: return
        if (!savingInProgress.compareAndSet(false, true)) return
        val isFirstStart = screenType == LanguagesScreenType.FIRST_LAUNCH

        launch(Dispatchers.IO) {
            if (isFirstStart) {
                mixpanelAnalytics.FIRST_LAUNCH_LANGUAGE_SELECTED(item.value)
            } else {
                internalAnalyticsV2.languageChange(item.value)
            }
            internalAnalytics.eventLanguage(item.value)
        }

        launch(Dispatchers.IO) {
            try {
                when (screenType) {
                    LanguagesScreenType.NATIVE_LANGUAGE -> {
                        if (item.id == UserLanguageHelper.OTHER_LANG_ID) {
                            val response = languagesNetworking.deleteSecondLanguage() as? OkResponse
                            if (response?.ok == true) {
                                localStorage.secondLanguage = ""
                                localStorage.secondLanguageName = ""
                            }
                        } else {
                            languagesNetworking.saveSecondLanguage(item.id)
                            localStorage.secondLanguage = item.value
                            localStorage.secondLanguageName = item.label
                        }
                    }
                    else -> {
                        languagesNetworking.saveLanguage(item.id, isFirstStart)
                        localStorage.currentLanguage = item.value
                        localStorage.currentLanguageName = item.label
                    }
                }

                withContext(Dispatchers.Main) {
                    if (isFirstStart) {
                        presenter.presentMainActivity(true)
                    } else {
                        presenter.presentActivityResult()
                        presenter.close()
                    }
                }
            } finally {
                savingInProgress.set(false)
            }
        }
    }

    override fun requestClose() {
        presenter.close()
    }
}
