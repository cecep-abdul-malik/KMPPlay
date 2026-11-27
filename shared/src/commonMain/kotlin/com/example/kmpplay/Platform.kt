package com.example.kmpplay

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform