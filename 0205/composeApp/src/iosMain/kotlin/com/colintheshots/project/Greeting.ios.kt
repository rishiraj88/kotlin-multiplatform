package com.colintheshots.project

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import platform.UIKit.UIApplication
import platform.UIKit.UIColor

actual val world: String
    get() = "Let's take a bite of the apple, iOS!"

@Composable
actual fun PlatformFunction() {
    val window = UIApplication.sharedApplication().keyWindow?.rootViewController?.view
    LaunchedEffect(Unit) {
        while(true) {
            window?.backgroundColor = UIColor.cyanColor
            delay(2000)
            window?.backgroundColor = UIColor.yellowColor
            delay(2000)
        }
    }
}