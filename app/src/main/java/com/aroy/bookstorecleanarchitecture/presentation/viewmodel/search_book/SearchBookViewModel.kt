package com.aroy.bookstorecleanarchitecture.presentation.viewmodel.search_book

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aroy.bookstorecleanarchitecture.common.UiEvent
import com.aroy.bookstorecleanarchitecture.domain.use_cases.GetBooksUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Created by Amit Roy on Date : 20/02/26
 */
@HiltViewModel
class SearchBookViewModel @Inject constructor(private val getBooksUseCase: GetBooksUseCase) :
    ViewModel() {
    private val _bookState = MutableStateFlow(SearchBookState())
    val bookState: StateFlow<SearchBookState> get() = _bookState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> get() = _searchQuery.asStateFlow()


    init {
        viewModelScope.launch {
            _searchQuery.debounce(1000).collectLatest {
                getBooks(it)
            }
        }
    }

    fun setQuery(query: String) {
        _searchQuery.value = query
    }

    fun getBooks(query: String, author: String? = null) = viewModelScope.launch {
        getBooksUseCase(query, author).collect { result ->
            when (result) {
                is UiEvent.Loading -> {
                    _bookState.value = SearchBookState(isLoading = true)
                }

                is UiEvent.Success -> {
                    _bookState.value = SearchBookState(books = result.data ?: emptyList())
                }

                is UiEvent.Error -> {
                    _bookState.value =
                        SearchBookState(error = result.message ?: "Something went wrong")
                }
            }
        }
    }
}