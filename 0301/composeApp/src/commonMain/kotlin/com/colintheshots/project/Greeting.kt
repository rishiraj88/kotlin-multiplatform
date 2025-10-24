package com.colintheshots.project

import androidx.compose.runtime.Composable

expect val world: String

@Composable
expect fun PlatformFunction()

expect fun platformFunc()