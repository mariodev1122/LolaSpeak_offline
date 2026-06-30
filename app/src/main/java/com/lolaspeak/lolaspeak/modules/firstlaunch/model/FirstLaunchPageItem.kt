package com.lolaspeak.lolaspeak.modules.firstlaunch.model

import com.facebook.appevents.iap.InAppPurchaseConstants

data class FirstLaunchPageItem(
    val itemsMatchParentWidth: Boolean,
    val multiselect: Boolean,
    val type: FirstLaunchPageType
)
