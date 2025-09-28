package com.dg.dragonball_kmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform