package com.example.finalproject_copilot.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.finalproject_copilot.model.Article
import com.example.finalproject_copilot.model.Source
import com.example.finalproject_copilot.ui.preview.PreviewData
import com.example.finalproject_copilot.ui.theme.FinalProject_CopilotTheme

@Composable
fun ArticleRowView(article: Article) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            if (article.imageUrl != null) {
                AsyncImage(
                    model = article.imageUrl,
                    contentDescription = article.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            Text(
                text = article.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = article.source.name,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )

            if (article.description != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = article.description,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArticleRowViewPreview() {
    FinalProject_CopilotTheme {
        ArticleRowView(article = PreviewData.sampleArticle)
    }
}

@Preview(showBackground = true, name = "Artículo sin imagen")
@Composable
fun ArticleRowViewWithoutImagePreview() {
    FinalProject_CopilotTheme {
        ArticleRowView(article = PreviewData.sampleArticleWithoutImage)
    }
}

@Preview(showBackground = true, name = "Artículo con texto largo")
@Composable
fun ArticleRowViewLongTextPreview() {
    FinalProject_CopilotTheme {
        ArticleRowView(article = PreviewData.sampleArticleWithLongText)
    }
}

@Preview(showBackground = true, name = "Modo oscuro")
@Composable
fun ArticleRowViewDarkPreview() {
    FinalProject_CopilotTheme(darkTheme = true) {
        ArticleRowView(article = PreviewData.sampleArticle)
    }
}