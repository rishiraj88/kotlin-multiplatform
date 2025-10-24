package com.colintheshots.project

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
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

actual fun platformFunc() {
    MainScope().launch(Dispatchers.IO) {
        val window = UIApplication.sharedApplication().keyWindow?.rootViewController?.view
        while(true) {
            launch(Dispatchers.Main) {
                window?.backgroundColor = UIColor.cyanColor
            }
            delay(2000)
            launch(Dispatchers.Main) {
                window?.backgroundColor = UIColor.yellowColor
            }
            delay(2000)
        }
    }
}