package com.lolaspeak.lolaspeak.networking.model.familyplan


data class FamilyPlanAccount(
    val id: Int,
    val email: String,
    val state: FamilyPlanAccountState
)
