package br.com.furlaneto.murilo.newsapp.domain.usecase

import br.com.furlaneto.murilo.newsapp.domain.entity.NewsResponse
import br.com.furlaneto.murilo.newsapp.domain.repository.NewsRepository

class GetNewsUseCase(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(query: String): NewsResponse {
        return repository.getNews(query)
    }
}