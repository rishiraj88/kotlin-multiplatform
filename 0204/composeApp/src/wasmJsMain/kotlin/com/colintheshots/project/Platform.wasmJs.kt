package com.colintheshots.project

class WasmPlatform: Platform {
    override val name: String = "Web with Kotlin/Wasm"
}

actual fun getAnything(): Platform = WasmPlatform()