package com.cooleymd.folios

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform