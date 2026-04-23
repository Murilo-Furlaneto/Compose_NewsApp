package br.com.furlaneto.murilo.newsapp.domain.usecase

import br.com.furlaneto.murilo.newsapp.domain.entity.Article
import br.com.furlaneto.murilo.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class GetFavoriteArticles(
    private val repository: NewsRepository
) {
    operator fun invoke(): Flow<List<Article>> {
        return repository.getFavorites()
    }
}