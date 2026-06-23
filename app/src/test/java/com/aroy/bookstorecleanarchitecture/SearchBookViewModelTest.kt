package com.aroy.bookstorecleanarchitecture

import com.aroy.bookstorecleanarchitecture.common.UiEvent
import com.aroy.bookstorecleanarchitecture.domain.model.Book
import com.aroy.bookstorecleanarchitecture.domain.use_cases.GetBooksUseCase
import com.aroy.bookstorecleanarchitecture.presentation.viewmodel.search_book.SearchBookViewModel
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

/** 
 * Created by Amit Roy on Date : 21/02/26
 */
class SearchBookViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val getBooksUseCase: GetBooksUseCase = mockk(relaxed = true)
    private lateinit var viewModel: SearchBookViewModel
    private val bookList: List<Book> = listOf(
        Book(
            title = "Harry Potter",
            author = "J.K. Rowling",
            imageUrl = "https://example.com/harry-potter.jpg",
            description = "A magical world for young readers"
        ),
        Book(
            title = "To Kill a Mockingbird",
            author = "Harper Lee",
            imageUrl = "https://example.com/mockingbird.jpg",
            description = "A story of racial injustice"
        )
    )

    @Before
    fun setup() {
        viewModel = SearchBookViewModel(getBooksUseCase)
    }

    @Test
    fun `test searchBooks Loading State`() = runTest {
        coEvery { getBooksUseCase("Harry") } returns flowOf(
            UiEvent.Loading()
        )
        viewModel.setQuery("Harry")
        viewModel.searchQuery.value
        advanceTimeBy(1000)
        advanceUntilIdle()
        val state = viewModel.bookState.value
        assertEquals(emptyList<Book>(),state.books)
        assertEquals(true,state.isLoading)
        assertEquals("",state.error)
    }

    @Test
    fun `test searchBooks Success State`() = runTest {
        coEvery { getBooksUseCase("Harry") } returns flowOf(
            UiEvent.Success(bookList)
        )
        viewModel.setQuery("Harry")
        viewModel.searchQuery.value
        advanceTimeBy(1000)
        advanceUntilIdle()
        val state = viewModel.bookState.value
        assertEquals(bookList,state.books)
        assertEquals(false,state.isLoading)
        assertEquals("",state.error)
    }

    @Test
    fun `test searchBooks Error State`() = runTest {
        coEvery { getBooksUseCase("Harry") } returns flowOf(
            UiEvent.Error("Something Went Wrong")
        )
        viewModel.setQuery("Harry")
        viewModel.searchQuery.value
        advanceTimeBy(1000)
        advanceUntilIdle()
        val state = viewModel.bookState.value
        assertEquals(emptyList<Book>(),state.books)
        assertEquals(false,state.isLoading)
        assertEquals("Something Went Wrong",state.error)
    }
}