package com.example.finalproject_copilot.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.finalproject_copilot.model.Article
import com.example.finalproject_copilot.model.Source
import com.example.finalproject_copilot.ui.components.ArticleRowView
import com.example.finalproject_copilot.ui.preview.PreviewData
import com.example.finalproject_copilot.ui.theme.FinalProject_CopilotTheme
import com.example.finalproject_copilot.viewmodel.NewsUiState
import com.example.finalproject_copilot.viewmodel.NewsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsView(viewModel: NewsViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadNews()
    }

    NewsViewContent(
        uiState = uiState,
        onRetry = { viewModel.loadNews() }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun NewsViewContent(
    uiState: NewsUiState,
    onRetry: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Noticias de Tecnología") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { paddingValues ->
        when (uiState) {
            is NewsUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is NewsUiState.Success -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.articles) { article ->
                        ArticleRowView(article = article)
                    }
                }
            }
            is NewsUiState.Error -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Error: ${uiState.message}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = onRetry) {
                        Text("Reintentar")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NewsViewLoadingPreview() {
    FinalProject_CopilotTheme {
        NewsViewContent(uiState = NewsUiState.Loading)
    }
}

@Preview(showBackground = true)
@Composable
fun NewsViewSuccessPreview() {
    FinalProject_CopilotTheme {
        NewsViewContent(uiState = NewsUiState.Success(PreviewData.sampleArticleList))
    }
}

@Preview(showBackground = true)
@Composable
fun NewsViewErrorPreview() {
    FinalProject_CopilotTheme {
        NewsViewContent(uiState = NewsUiState.Error("No se pudo conectar con el servidor"))
    }
}

@Preview(showBackground = true, name = "Modo oscuro - Éxito")
@Composable
fun NewsViewSuccessDarkPreview() {
    val sampleArticles = listOf(
        Article(
            source = Source(id = "ars-technica", name = "Ars Technica"),
            author = "Tech Writer",
            title = "Nuevas tendencias en desarrollo móvil para 2024",
            description = "Exploramos las principales tendencias y tecnologías que dominarán el desarrollo móvil este año.",
            imageUrl = "https://via.placeholder.com/400x200",
            publishedAt = "2024-01-12T14:20:00Z",
            content = "Contenido del artículo sobre tendencias..."
        )
    )

    FinalProject_CopilotTheme(darkTheme = true) {
        NewsViewContent(uiState = NewsUiState.Success(sampleArticles))
    }
}