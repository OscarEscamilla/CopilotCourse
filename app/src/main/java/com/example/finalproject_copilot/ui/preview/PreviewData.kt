package com.example.finalproject_copilot.ui.preview

import com.example.finalproject_copilot.model.Article
import com.example.finalproject_copilot.model.Source

/**
 * Utilidades para generar datos de ejemplo para las previews de Compose
 */
object PreviewData {

    val sampleSources = listOf(
        Source(id = "techcrunch", name = "TechCrunch"),
        Source(id = "wired", name = "Wired"),
        Source(id = "engadget", name = "Engadget"),
        Source(id = "ars-technica", name = "Ars Technica"),
        Source(id = "the-verge", name = "The Verge")
    )

    val sampleArticle = Article(
        source = sampleSources[0],
        author = "John Doe",
        title = "Nueva tecnología revoluciona el desarrollo de apps móviles",
        description = "Esta innovadora tecnología promete cambiar la forma en que desarrollamos aplicaciones móviles, ofreciendo mayor velocidad y eficiencia en el proceso de desarrollo.",
        imageUrl = "https://via.placeholder.com/400x200",
        publishedAt = "2024-01-15T10:30:00Z",
        content = "Contenido completo del artículo..."
    )

    val sampleArticleWithoutImage = Article(
        source = sampleSources[1],
        author = "Jane Smith",
        title = "Inteligencia Artificial: El futuro de la programación",
        description = "La IA está transformando la manera en que escribimos código, automatizando tareas repetitivas y ayudando a los desarrolladores a ser más productivos.",
        imageUrl = null,
        publishedAt = "2024-01-14T15:45:00Z",
        content = "Contenido completo del artículo sobre IA..."
    )

    val sampleArticleWithLongText = Article(
        source = sampleSources[2],
        author = "Tech Reporter",
        title = "Este es un título extremadamente largo que debería truncarse después de dos líneas para mostrar cómo se comporta el componente con contenido extenso",
        description = "Esta es una descripción muy larga que también debería truncarse después de tres líneas para demostrar el comportamiento del texto cuando excede los límites establecidos. El componente debe manejar correctamente el overflow y mostrar los puntos suspensivos al final del texto truncado.",
        imageUrl = "https://via.placeholder.com/400x200",
        publishedAt = "2024-01-13T09:15:00Z",
        content = "Contenido muy extenso del artículo..."
    )

    val sampleArticleList = listOf(
        Article(
            source = sampleSources[0],
            author = "John Doe",
            title = "Nueva tecnología revoluciona el desarrollo de apps móviles",
            description = "Esta innovadora tecnología promete cambiar la forma en que desarrollamos aplicaciones móviles.",
            imageUrl = "https://via.placeholder.com/400x200",
            publishedAt = "2024-01-15T10:30:00Z",
            content = "Contenido completo del artículo..."
        ),
        Article(
            source = sampleSources[1],
            author = "Jane Smith",
            title = "Inteligencia Artificial: El futuro de la programación",
            description = "La IA está transformando la manera en que escribimos código.",
            imageUrl = null,
            publishedAt = "2024-01-14T15:45:00Z",
            content = "Contenido completo del artículo sobre IA..."
        ),
        Article(
            source = sampleSources[2],
            author = "Tech Reporter",
            title = "Nuevos avances en computación cuántica",
            description = "Los últimos desarrollos en computación cuántica prometen revolucionar la industria tecnológica.",
            imageUrl = "https://via.placeholder.com/400x200",
            publishedAt = "2024-01-13T09:15:00Z",
            content = "Contenido del artículo sobre computación cuántica..."
        ),
        Article(
            source = sampleSources[3],
            author = "Tech Writer",
            title = "Nuevas tendencias en desarrollo móvil para 2024",
            description = "Exploramos las principales tendencias y tecnologías que dominarán el desarrollo móvil este año.",
            imageUrl = "https://via.placeholder.com/400x200",
            publishedAt = "2024-01-12T14:20:00Z",
            content = "Contenido del artículo sobre tendencias..."
        ),
        Article(
            source = sampleSources[4],
            author = "Mobile Developer",
            title = "Flutter vs React Native: Comparativa 2024",
            description = "Analizamos las ventajas y desventajas de los frameworks más populares para desarrollo móvil multiplataforma.",
            imageUrl = "https://via.placeholder.com/400x200",
            publishedAt = "2024-01-11T08:30:00Z",
            content = "Contenido del artículo comparativo..."
        )
    )
}