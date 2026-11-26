package ru.grant.tracker

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform