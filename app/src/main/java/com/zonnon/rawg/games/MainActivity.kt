package com.zonnon.rawg.games

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.zonnon.rawg.games.feature.home.presentation.HomeScreen
import com.zonnon.rawg.games.core.designsystem.RawgGamesTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RawgGamesTheme {
                HomeScreen()
            }
        }
    }
}
