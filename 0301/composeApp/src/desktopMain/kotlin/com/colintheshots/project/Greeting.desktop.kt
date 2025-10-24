package com.colintheshots.project

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.window.DialogWindow
import kotlinx.coroutines.delay

actual val world: String
    get() = "Let's click around, desktop!"

@Composable
actual fun PlatformFunction() {
    val title = remember { mutableStateOf("This is a marquee") }
    val dialogVisible = remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        while(true) {
            title.value = "This is a marquee"
            delay(2000)
            title.value = "For democracy"
            delay(2000)
        }
    }
    if (dialogVisible.value) {
        DialogWindow(onCloseRequest = { dialogVisible.value = false }, title = title.value) {
            // window contents in Compose code
        }
    }
}

actual fun platformFunc() {
}