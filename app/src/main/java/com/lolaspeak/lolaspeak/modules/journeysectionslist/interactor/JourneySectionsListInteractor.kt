package com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor

import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworkingInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem
import com.lolaspeak.lolaspeak.modules.journeysectionslist.networking.JourneySectionsListNetworkingInput
import com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenterInput
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsItem
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsResponse
import com.lolaspeak.lolaspeak.networking.model.users.UsersLevelResponse
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class JourneySectionsListInteractor(
    private val presenter: JourneySectionsListPresenterInput,
    private val journeySectionsListNetworking: JourneySectionsListNetworkingInput,
    private val englishLevelNetworking: EnglishLevelNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
) : JourneySectionsListInteractorInput, CoroutineScope by MainScope() {

    private var fetchItemsJob: Job? = null

    override fun initialize() {
        mixpanelAnalytics.JOURNEY_VIEW_SECTION_LIST()
        fetchItemsJob?.cancel()
        fetchItemsJob = launch(Dispatchers.IO) {
            val journeySectionsDeferred = async { journeySectionsListNetworking.getJourneySections() }
            val usersLevelDeferred = async { englishLevelNetworking.getUsersLevel() }
            val journeySectionsResponse = journeySectionsDeferred.await() as? JourneySectionsResponse ?: return@launch
            val usersLevelResponse = usersLevelDeferred.await() as? UsersLevelResponse
            val currentEnglishLevel = EnglishLevel.parse(usersLevelResponse?.level)
            val (journeySections, currentSectionIndex) = mapJourneySections(journeySectionsResponse.journeySections)
            withContext(Dispatchers.Main) {
                presenter.presentEnglishLevel(currentEnglishLevel)
                presenter.presentJourneySections(journeySections)
                presenter.presentCurrentSection(currentSectionIndex)
                presenter.presentLoaderState(false)
            }
        }
    }

    private fun mapJourneySections(
        items: List<JourneySectionsItem>,
    ): Pair<List<JourneySectionsListItem>, Int> {
        val sorted = items.sortedBy { it.position }
        var currentSectionIndex = 0
        var foundCurrent = false
        val mapped = sorted.mapIndexed { index, item ->
            val state = when {
                item.progress.isCompleted -> JourneySectionsListItem.State.COMPLETED
                !foundCurrent -> {
                    foundCurrent = true
                    currentSectionIndex = index
                    JourneySectionsListItem.State.CURRENT
                }
                else -> JourneySectionsListItem.State.LOCKED
            }
            JourneySectionsListItem(
                completedLessons = item.progress.completed,
                description = item.description.orEmpty(),
                id = item.id,
                image = item.image.orEmpty(),
                name = item.name.orEmpty(),
                position = item.position,
                state = state,
                totalLessons = item.progress.total,
            )
        }
        return mapped to currentSectionIndex
    }

    override fun close() {
        presenter.close()
    }

    override fun requestJourneySection(section: JourneySectionsListItem) {
        when (section.state) {
            JourneySectionsListItem.State.COMPLETED,
            JourneySectionsListItem.State.CURRENT -> {
                presenter.presentSelectedSectionResult(section.id)
                close()
            }
            JourneySectionsListItem.State.LOCKED -> presenter.presentFutureContentHint()
        }
    }
}
