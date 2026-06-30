package com.lolaspeak.lolaspeak.extensions


object CollectionExtKt {
    fun <T> Collection<T>.getNextElement(current: T): T? =
        indexOf(current).takeIf { it in indices }?.let { elementAt(it + 1) }
}
