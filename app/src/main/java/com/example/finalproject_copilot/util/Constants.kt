package com.example.finalproject_copilot.util

import com.example.finalproject_copilot.BuildConfig

object Constants {
    /**
     * News API Key - Retrieved from BuildConfig which reads from local.properties
     * This ensures the API key is not hardcoded in the source code
     */
    val NEWS_API_KEY: String
        get() = BuildConfig.NEWS_API_KEY.takeIf { it.isNotEmpty() }
            ?: throw IllegalStateException(
                "NEWS_API_KEY not found. Please add NEWS_API_KEY=your_api_key to local.properties"
            )

    const val BASE_URL = "https://newsapi.org/v2/"
    const val DEFAULT_CATEGORY = "technology"
}