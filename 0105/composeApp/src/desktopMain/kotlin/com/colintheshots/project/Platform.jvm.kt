package com.colintheshots.project

class JVMPlatform: Platform {
    override val name: String = "Java ${System.getProperty("java.version")}"
}

actual fun getAnything(): Platform = JVMPlatform()