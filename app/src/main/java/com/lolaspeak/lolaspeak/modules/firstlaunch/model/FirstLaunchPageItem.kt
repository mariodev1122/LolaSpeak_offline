package com.lolaspeak.lolaspeak.modules.firstlaunch.model

data class FirstLaunchPageItem(
    val type: FirstLaunchPageType,
    val items: List<FirstLaunchListItem>,
    val itemsMatchParentWidth: Boolean,
    val multiselect: Boolean,
)
