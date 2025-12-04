package com.shashank.financially.free

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform