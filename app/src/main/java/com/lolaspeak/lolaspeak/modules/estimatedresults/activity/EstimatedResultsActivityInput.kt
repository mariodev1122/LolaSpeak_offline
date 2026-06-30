package com.lolaspeak.lolaspeak.modules.estimatedresults.activity

import com.lolaspeak.lolaspeak.modules.estimatedresults.model.EstimatedResultItem

interface EstimatedResultsActivityInput {

    fun closeActivity(): Unit
    fun displayEstimatedResults(items: List<EstimatedResultItem>): Unit
    fun displayNext(): Unit
    fun displayPaywall(): Unit
    fun displayPrevious(): Unit
}
