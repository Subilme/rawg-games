package com.zonnon.rawg.games.feature.games.presentation.discover.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.zonnon.rawg.games.feature.games.presentation.discover.components.GameRow
import com.zonnon.rawg.games.feature.games.presentation.discover.components.RawgAttribution
import com.zonnon.rawg.games.feature.games.presentation.discover.viewmodels.DiscoverViewModel

@Composable
fun DiscoverScreen(
    viewModel: DiscoverViewModel = hiltViewModel(),
    onGameClick: (Int) -> Unit
) {
    val games = viewModel.games.collectAsLazyPagingItems()

    PullToRefreshBox(
        isRefreshing = games.loadState.refresh is LoadState.Loading && games.itemCount == 0,
        onRefresh = { games.retry() },
    ) {
        LazyColumn(
            contentPadding = PaddingValues(
                start = 20.dp,
                end = 20.dp,
                top = 26.dp,
                bottom = 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                Text(
                    "RAWGGAMES",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    "Find your\nnext obsession.",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    "A living library for the games you play, love and want to discover.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "Fresh discoveries",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.weight(1f))
                    Text(
                        "RAWG data",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            if (games.loadState.refresh is LoadState.Loading && games.itemCount == 0) {
                item {
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .padding(40.dp), contentAlignment = Alignment.Center
                    ) { CircularProgressIndicator() }
                }
            }
            if (games.loadState.refresh is LoadState.Error) {
                item {
                    val message =
                        (games.loadState.refresh as LoadState.Error).error.localizedMessage
                            ?: "Unable to load games"
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .background(MaterialTheme.colorScheme.surface)
                            .padding(18.dp)
                    ) {
                        Text("Couldn't load discoveries", fontWeight = FontWeight.Bold)
                        Text(message, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(
                            "Try again",
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .clickable { games.retry() }
                                .padding(top = 12.dp))
                    }
                }
            }
            items(games.itemCount) { index ->
                games[index]?.let { game ->
                    GameRow(
                        game = game,
                        onClick = { onGameClick(game.id) })
                }
            }
            if (games.loadState.append is LoadState.Loading) {
                item {
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .padding(20.dp), contentAlignment = Alignment.Center
                    ) { CircularProgressIndicator() }
                }
            }
            if (games.loadState.append is LoadState.Error) {
                item {
                    Text(
                        "Couldn't load more games · Retry",
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .clickable { games.retry() }
                            .padding(16.dp))
                }
            }
            item { RawgAttribution() }
        }
    }
}
