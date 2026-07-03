package com.lolaspeak.lolaspeak.networking.model.familyplan


data class FamilyPlanDataResponse(
    val accounts: List<FamilyPlanAccount>,
    val available: Boolean,
    val totalAmount: Int,
    val usedAmount: Int
)
