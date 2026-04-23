package br.com.furlaneto.murilo.newsapp.domain.usecase

import br.com.furlaneto.murilo.newsapp.domain.entity.NewsResponse
import br.com.furlaneto.murilo.newsapp.domain.repository.NewsRepository

class GetTopHeadlinesUseCase(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(): NewsResponse {
        return repository.getTopHeadlines()
    }
}