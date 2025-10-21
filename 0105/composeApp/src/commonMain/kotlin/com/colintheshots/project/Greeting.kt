package com.colintheshots.project

class Greeting {
    private val platform = getAnything()

    fun greet(): String {
        return "Hello, ${platform.name}!"
    }
}