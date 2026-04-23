package br.com.furlaneto.murilo.newsapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.furlaneto.murilo.newsapp.domain.entity.Article
import br.com.furlaneto.murilo.newsapp.domain.entity.NewsUiState
import br.com.furlaneto.murilo.newsapp.domain.repository.NewsRepository
import br.com.furlaneto.murilo.newsapp.domain.usecase.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NewsViewModel(
    private val repository: NewsRepository,
    private val getTopHeadlinesUseCase: GetTopHeadlinesUseCase,
    private val getNewsByCategoryUseCase: GetNewsByCategoryUseCase,
    private val saveFavoriteUseCase: SaveFavoriteUseCase,
    private val getFavoriteArticles: GetFavoriteArticles
) : ViewModel() {

    private val _uiState = MutableStateFlow<NewsUiState>(NewsUiState.Initial)
    val uiState: StateFlow<NewsUiState> = _uiState.asStateFlow()

    val favorites = getFavoriteArticles()

    init {
        fetchNews()
    }

    fun fetchNews() {
        viewModelScope.launch {
            _uiState.value = NewsUiState.Loading
            try {
                val response = getTopHeadlinesUseCase()
                val filteredArticles = response.articles.filter { it.title != "[Removed]" }
                _uiState.value = if (filteredArticles.isEmpty()) NewsUiState.Empty else NewsUiState.Success(filteredArticles)
            } catch (e: Exception) {
                _uiState.value = NewsUiState.Error(e)
            }
        }
    }

    fun fetchByCategory(category: String) {
        viewModelScope.launch {
            _uiState.value = NewsUiState.Loading
            try {
                val response = getNewsByCategoryUseCase(category)
                val filteredArticles = response.articles.filter { it.title != "[Removed]" }
                _uiState.value = if (filteredArticles.isEmpty()) NewsUiState.Empty else NewsUiState.Success(filteredArticles)
            } catch (e: Exception) {
                _uiState.value = NewsUiState.Error(e)
            }
        }
    }

    fun saveFavoriteNews(article: Article) {
        viewModelScope.launch {
            try {
                saveFavoriteUseCase(article)
            } catch (e: Exception) {
                _uiState.value = NewsUiState.Error(e)
            }
        }
    }
}