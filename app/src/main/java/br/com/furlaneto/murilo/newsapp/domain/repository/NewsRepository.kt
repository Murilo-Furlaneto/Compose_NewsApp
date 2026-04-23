package br.com.furlaneto.murilo.newsapp.domain.repository

import br.com.furlaneto.murilo.newsapp.domain.entity.Article
import br.com.furlaneto.murilo.newsapp.domain.entity.NewsResponse
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    suspend fun getNews(query: String): NewsResponse
    suspend fun getTopHeadlines(): NewsResponse
    suspend fun getNewsByCategory(category: String): NewsResponse
    suspend fun savefavorite(article: Article)
    suspend fun deleteFavorite(article: Article)
    fun getFavorites(): Flow<List<Article>>
}