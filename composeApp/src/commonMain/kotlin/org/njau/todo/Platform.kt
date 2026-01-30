package org.njau.todo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform