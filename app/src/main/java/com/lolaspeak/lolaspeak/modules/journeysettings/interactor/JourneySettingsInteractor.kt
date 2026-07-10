package com.lolaspeak.lolaspeak.modules.journeysettings.interactor

import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem
import com.lolaspeak.lolaspeak.modules.journeysettings.networking.JourneySettingsNetworkingInput
import com.lolaspeak.lolaspeak.modules.journeysettings.presenter.JourneySettingsPresenterInput
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySaveItemTypesRequest
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class JourneySettingsInteractor(
    private val presenter: JourneySettingsPresenterInput,
    private val networking: JourneySettingsNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val source: Source,
) : JourneySettingsInteractorInput, CoroutineScope by MainScope() {

    private var minAvailableItemTypes: Int = 0
    private var allItemTypes: List<JourneyItemType> = emptyList()
    private var disabledItemTypes: MutableList<JourneyItemType> = mutableListOf()

    private fun getJourneySettingsItems(): List<JourneySettingsItem> {
        return allItemTypes.map { itemType ->
            JourneySettingsItem(itemType = itemType, disabled = disabledItemTypes.contains(itemType))
        }
    }

    override fun initialize() {
        launch(Dispatchers.IO) {
            val response = networking.getJourneyItemTypes()
            if (response == null) {
                close(withAnalyticsEvent = false)
                return@launch
            }
            mixpanelAnalytics.JOURNEY_SETTINGS_OPEN_FULL_SCREEN(source)
            minAvailableItemTypes = response.minAvailableItemTypes
            allItemTypes = response.data.mapNotNull { JourneyItemType.parseFromSettings(it.itemType) }
            disabledItemTypes = response.data
                .filter { it.disabled }
                .mapNotNull { JourneyItemType.parseFromSettings(it.itemType) }
                .toMutableList()
            withContext(Dispatchers.Main) {
                presenter.presentMinTypeCountHint(minAvailableItemTypes)
                presenter.presentJourneySettingsItemList(getJourneySettingsItems())
                presenter.presentLoaderState(false)
            }
        }
    }

    override fun close(withAnalyticsEvent: Boolean) {
        if (withAnalyticsEvent) {
            mixpanelAnalytics.JOURNEY_SETTINGS_CLOSE_FULL_SCREEN()
        }
        presenter.close()
    }

    override fun saveJourneyItemTypes() {
        launch(Dispatchers.IO) {
            val itemTypes = disabledItemTypes.map { it.settingsValue }
            val result = networking.saveJourneyItemTypes(JourneySaveItemTypesRequest(itemTypes))
            if (result != null && result.ok) {
                launch(Dispatchers.IO) {
                    mixpanelAnalytics.JOURNEY_SETTINGS_SAVE_DISABLED_KINDS(itemTypes)
                    internalAnalyticsV2.journeySettingsSaveDisabledKinds(itemTypes)
                }
                withContext(Dispatchers.Main) {
                    presenter.presentActivityResult()
                    close(withAnalyticsEvent = false)
                }
            }
        }
    }

    override fun onItemChanged(item: JourneySettingsItem, disabled: Boolean) {
        if (disabled) {
            if (!disabledItemTypes.contains(item.itemType)) {
                disabledItemTypes.add(item.itemType)
            }
        } else {
            disabledItemTypes.remove(item.itemType)
        }
        presenter.presentJourneySettingsItemList(getJourneySettingsItems())
        val availableCount = allItemTypes.size - disabledItemTypes.size
        if (availableCount < minAvailableItemTypes) {
            presenter.presentMinAvailableItemTypesAlert(minAvailableItemTypes)
        }
    }

    override fun onMinAvailableItemTypesAlertClosed() {
        disabledItemTypes.removeLastOrNull()
        presenter.presentJourneySettingsItemList(getJourneySettingsItems())
    }
}
