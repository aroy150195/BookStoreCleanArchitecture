package com.aroy.bookstorecleanarchitecture.presentation.viewmodel.book_detail

import androidx.lifecycle.ViewModel
import com.aroy.bookstorecleanarchitecture.domain.model.Book
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** 
 * Created by Amit Roy on Date : 22/02/26
 */
class BookDetailViewModel : ViewModel() {
    private val _bookDetailState = MutableStateFlow(BookDetailState())
    val bookDetailState: StateFlow<BookDetailState> get() = _bookDetailState.asStateFlow()

    fun setBookDetailState(book: Book?) {
        _bookDetailState.value = BookDetailState(
            title = book?.title.orEmpty(),
            description = book?.description.orEmpty(),
            author = book?.author.orEmpty(),
            imageUrl = book?.imageUrl.orEmpty()
        )
    }
}