package br.com.furlaneto.murilo.newsapp.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import br.com.furlaneto.murilo.newsapp.domain.entity.Article
import br.com.furlaneto.murilo.newsapp.domain.entity.NewsUiState
import br.com.furlaneto.murilo.newsapp.presentation.components.NewsCard
import br.com.furlaneto.murilo.newsapp.presentation.components.NewsCardSkeleton
import br.com.furlaneto.murilo.newsapp.presentation.viewmodel.ExploreViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreScreen(
    onArticleClick: (Article) -> Unit,
    viewModel: ExploreViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Explore") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.onSearchQueryChange(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Ex: Bitcoin, Science, Sports...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                    onSearch = { viewModel.searchNews() }
                ),
                shape = MaterialTheme.shapes.medium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Box(modifier = Modifier.fillMaxSize()) {
                when (val state = uiState) {
                    is NewsUiState.Initial -> {
                        InfoMessage(
                            icon = Icons.Default.Search,
                            title = "Discover News",
                            subtitle = "Type a topic above to explore the latest stories."
                        )
                    }

                    is NewsUiState.Loading -> {
                        LazyColumn {
                            items(5) { NewsCardSkeleton() }
                        }
                    }

                    is NewsUiState.Empty -> {
                        InfoMessage(
                            icon = Icons.Default.SearchOff,
                            title = "No results found",
                            subtitle = "Try searching for something else or check your spelling."
                        )
                    }

                    is NewsUiState.Error -> {
                        Text("Something went wrong. Please check your connection.")
                    }

                    is NewsUiState.Success -> {
                        LazyColumn {
                            items(state.articles) { article ->
                                NewsCard(
                                    article = article,
                                    onClick = { onArticleClick(article) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InfoMessage(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(64.dp),
            tint = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = title, style = MaterialTheme.typography.titleMedium)
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.outline
        )
    }
}