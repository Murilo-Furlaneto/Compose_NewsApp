package br.com.furlaneto.murilo.newsapp.domain.entity

import kotlinx.serialization.Serializable

@Serializable
data class Article(
    val source: Source? = null,
    val author: String? = null,
    val title: String? = "No Title",
    val description: String? = null,
    val url: String? = null,
    val urlToImage: String? = null,
    val publishedAt: String? = null,
    val content: String? = null
)

@Serializable
data class Source(
    val id: String? = null,
    val name: String? = "Unknown Source"
)