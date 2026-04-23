package br.com.furlaneto.murilo.newsapp.domain.usecase

import br.com.furlaneto.murilo.newsapp.domain.entity.Article
import br.com.furlaneto.murilo.newsapp.domain.repository.NewsRepository

class DeleteFavoriteUseCase(
    private val repository: NewsRepository

) {
    suspend fun call(article: Article) {
        return repository.deleteFavorite(article)
    }
}