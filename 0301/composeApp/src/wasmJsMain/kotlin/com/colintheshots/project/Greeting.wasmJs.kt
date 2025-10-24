package com.colintheshots.project

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.browser.document
import kotlinx.coroutines.delay

actual val world: String
    get() = "Let's rock the web, WASM!"

@Composable
actual fun PlatformFunction() {
    LaunchedEffect(Unit) {
        while (true) {
            document.title = "This is a marquee"
            delay(2000)
            document.title = "For democracy"
            delay(2000)
        }
    }
}

actual fun platformFunc() {
}