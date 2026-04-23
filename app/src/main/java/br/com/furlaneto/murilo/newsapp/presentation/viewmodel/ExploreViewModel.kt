package br.com.furlaneto.murilo.newsapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.furlaneto.murilo.newsapp.domain.entity.NewsUiState
import br.com.furlaneto.murilo.newsapp.domain.usecase.GetNewsByCategoryUseCase
import br.com.furlaneto.murilo.newsapp.domain.usecase.GetNewsUseCase
import br.com.furlaneto.murilo.newsapp.domain.usecase.GetTopHeadlinesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ExploreViewModel(
    private val getNewsUseCase: GetNewsUseCase,
    private val getTopHeadlinesUseCase: GetTopHeadlinesUseCase,
    private val getNewsByCategoryUseCase: GetNewsByCategoryUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<NewsUiState>(NewsUiState.Initial)
    val uiState: StateFlow<NewsUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun searchNews() {
        val query = _searchQuery.value
        if (query.isBlank()) return

        viewModelScope.launch {
            _uiState.value = NewsUiState.Loading
            try {
                val response = getNewsUseCase(query)

                val filteredArticles = response.articles.filter { it.title != "[Removed]" }

                _uiState.value = if (filteredArticles.isEmpty()) {
                    NewsUiState.Empty
                } else {
                    NewsUiState.Success(filteredArticles)
                }
            } catch (e: Exception) {
                _uiState.value = NewsUiState.Error(e)
            }
        }
    }
}
