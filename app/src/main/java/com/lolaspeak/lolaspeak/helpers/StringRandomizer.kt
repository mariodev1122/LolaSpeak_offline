package com.lolaspeak.lolaspeak.helpers

import java.util.concurrent.ThreadLocalRandom

object StringRandomizer {
    @JvmStatic
    fun getRandom(options: Array<String>): String =
        options[ThreadLocalRandom.current().nextInt(options.size)]
}
