package me.rerere.nexus.ui.context

import androidx.compose.runtime.staticCompositionLocalOf
import me.rerere.nexus.data.datastore.Settings

val LocalSettings = staticCompositionLocalOf<Settings> {
    error("No SettingsStore provided")
}
