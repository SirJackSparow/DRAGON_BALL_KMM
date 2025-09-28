package com.dg.dragonball_kmp.presentation

import com.dg.dragonball_kmp.Platform
import com.dg.dragonball_kmp.getPlatform

class Greeting {
    private val platform: Platform = getPlatform()

    fun greet(): String {
        return "Hello, ${platform.name}!"
    }
}