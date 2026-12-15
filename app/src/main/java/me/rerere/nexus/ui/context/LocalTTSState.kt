package me.rerere.nexus.ui.context

import androidx.compose.runtime.compositionLocalOf
import me.rerere.nexus.ui.hooks.CustomTtsState

val LocalTTSState = compositionLocalOf<CustomTtsState> { error("Not provided yet") }
