package br.com.furlaneto.murilo.newsapp.domain.entity

sealed class NewsUiState {
    object Initial : NewsUiState()
    object Loading : NewsUiState()
    object Empty : NewsUiState()
    data class Success(val articles: List<Article>) : NewsUiState()
    data class Error(val exception: Throwable) : NewsUiState()
}