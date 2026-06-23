package com.aroy.bookstorecleanarchitecture.domain.use_cases

import com.aroy.bookstorecleanarchitecture.common.UiEvent
import com.aroy.bookstorecleanarchitecture.domain.repo.BookRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

/**
 * Created by Amit Roy on Date : 20/02/26
 */
class GetBooksUseCase @Inject constructor(private val bookRepository: BookRepository) {
    operator fun invoke(query: String, author: String? = null) = flow {
        emit(UiEvent.Loading())
        emit(UiEvent.Success(bookRepository.getBooks(query, author)))
    }.catch {
        emit(UiEvent.Error(it.message.toString()))
    }.flowOn(Dispatchers.IO)
}