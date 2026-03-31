package br.com.furlaneto.murilo.newsapp.domain

sealed class NewsUiState {
    data class Success(val news: List<Article>) : NewsUiState()
    data class Error(val exception: Throwable) : NewsUiState()
    object Loading : NewsUiState()
    object Empty : NewsUiState()
}
