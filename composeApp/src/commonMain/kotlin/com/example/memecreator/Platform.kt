package com.example.memecreator

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform