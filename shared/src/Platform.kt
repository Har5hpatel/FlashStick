package com.example.flashstick

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
