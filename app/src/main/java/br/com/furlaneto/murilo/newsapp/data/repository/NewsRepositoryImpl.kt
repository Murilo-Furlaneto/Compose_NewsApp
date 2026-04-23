package br.com.furlaneto.murilo.newsapp.data.repository

import br.com.furlaneto.murilo.newsapp.BuildConfig
import br.com.furlaneto.murilo.newsapp.data.database.dao.ArticleDao
import br.com.furlaneto.murilo.newsapp.data.mapper.toDomain
import br.com.furlaneto.murilo.newsapp.data.mapper.toModel
import br.com.furlaneto.murilo.newsapp.data.service.ApiService
import br.com.furlaneto.murilo.newsapp.domain.entity.Article
import br.com.furlaneto.murilo.newsapp.domain.entity.NewsResponse
import br.com.furlaneto.murilo.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NewsRepositoryImpl(
    private val apiService: ApiService,
    private val articleDao: ArticleDao
) : NewsRepository {

    private val apiKey = BuildConfig.NEWS_API_KEY

    override suspend fun getNews(query: String): NewsResponse {
        return apiService.getNews(query = query, apiKey = apiKey)
    }

    override suspend fun getTopHeadlines(): NewsResponse {
        return apiService.getNews(query = "notícias", language = "pt", apiKey = apiKey)
    }

    override suspend fun getNewsByCategory(category: String): NewsResponse {
        return apiService.getNews(query = category, language = "pt", apiKey = apiKey)
    }

    override suspend fun savefavorite(article: Article) {
        articleDao.insertFavorite(article.toModel())
    }

    override suspend fun deleteFavorite(article: Article) {
        articleDao.deleteFavorite(article.toModel())
    }

    override fun getFavorites(): Flow<List<Article>> {
        return articleDao.getAllFavorites().map { list ->
            list.map { it.toDomain() }
        }
    }
}