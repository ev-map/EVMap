package net.vonforst.evmap

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
