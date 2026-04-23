package br.com.furlaneto.murilo.newsapp.domain.usecase

import br.com.furlaneto.murilo.newsapp.domain.entity.Article
import br.com.furlaneto.murilo.newsapp.domain.repository.NewsRepository

class SaveFavoriteUseCase(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(article: Article) {
        repository.savefavorite(article)
    }
}