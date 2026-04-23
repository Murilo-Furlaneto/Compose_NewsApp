package br.com.furlaneto.murilo.newsapp.data.service

import br.com.furlaneto.murilo.newsapp.domain.entity.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("everything")
    suspend fun getNews(
        @Query("q") query: String,
        @Query("language") language: String = "pt",
        @Query("apiKey") apiKey: String
    ): NewsResponse

    @GET("top-headlines")
    suspend fun getTopHeadlines(
        @Query("country") country: String = "br",
        @Query("apiKey") apiKey: String
    ): NewsResponse
}