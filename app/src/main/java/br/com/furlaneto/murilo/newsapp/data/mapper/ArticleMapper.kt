package br.com.furlaneto.murilo.newsapp.data.mapper

import br.com.furlaneto.murilo.newsapp.data.database.model.ArticleModel
import br.com.furlaneto.murilo.newsapp.domain.entity.Article
import br.com.furlaneto.murilo.newsapp.domain.entity.Source

fun Article.toModel(): ArticleModel {
    return ArticleModel(
        title = this.title,
        content = this.content,
        sourceName = this.source?.name,
        author = this.author,
        description = this.description,
        url = this.url ?: "",
        urlToImage = this.urlToImage,
        publishedAt = this.publishedAt
    )
}

fun ArticleModel.toDomain(): Article {
    return Article(
        title = this.title,
        content = this.content,
        source = Source(name = this.sourceName ?: "Unknown"),
        author = this.author,
        description = this.description,
        url = this.url,
        urlToImage = this.urlToImage,
        publishedAt = this.publishedAt
    )
}