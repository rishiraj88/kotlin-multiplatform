package com.colintheshots.project

import android.os.Build

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}

actual fun getAnything(): Platform = AndroidPlatform()