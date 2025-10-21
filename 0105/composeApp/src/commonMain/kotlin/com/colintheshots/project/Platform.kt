package com.colintheshots.project

interface Platform {
    val name: String
}

expect fun getAnything(): Platform