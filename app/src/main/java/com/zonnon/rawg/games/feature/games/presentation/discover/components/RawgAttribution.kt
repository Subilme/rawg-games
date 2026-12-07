package com.zonnon.rawg.games.feature.games.presentation.discover.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun RawgAttribution() {
    Text(
        "Game information and artwork provided by RAWG · rawg.io",
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}
