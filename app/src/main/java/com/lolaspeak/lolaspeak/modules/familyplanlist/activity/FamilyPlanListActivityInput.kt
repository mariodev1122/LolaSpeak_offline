package com.lolaspeak.lolaspeak.modules.familyplanlist.activity

import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount

interface FamilyPlanListActivityInput {

    fun close(): Unit
    fun displayAccountIcons(accountIcons: List<FamilyPlanAccountIcon>): Unit
    fun displayAccountItems(accounts: List<FamilyPlanAccount>): Unit
    fun displayAddAccount(): Unit
    fun displayAddButtonState(enabled: Boolean): Unit
    fun displayLoaderState(visible: Boolean): Unit
    fun displayUsageText(usedAmount: Int, totalAmount: Int): Unit
}
