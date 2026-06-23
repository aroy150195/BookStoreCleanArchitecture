package com.aroy.bookstorecleanarchitecture

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.navigation.compose.rememberNavController
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.aroy.bookstorecleanarchitecture.domain.model.Book
import com.aroy.bookstorecleanarchitecture.presentation.ui.search_book.SearchBookScreen
import com.aroy.bookstorecleanarchitecture.presentation.viewmodel.search_book.SearchBookState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** 
 * Created by Amit Roy on Date : 21/02/26
 */
@RunWith(AndroidJUnit4::class)
class SearchBookScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun searchField_isDisplayed() {
        composeRule.setContent {
            SearchBookScreen(
                bookState = SearchBookState(
                    isLoading = false
                ),
                searchQuery = "",
                onQueryChange = {},
                navController = rememberNavController()
            )
        }
        composeRule
            .onNodeWithTag("search_field")
            .assertIsDisplayed()
    }

    @Test
    fun searchPlaceholder_isDisplayed_WhenQueryIsEmpty() {
        composeRule.setContent {
            SearchBookScreen(
                bookState = SearchBookState(
                    isLoading = false
                ),
                searchQuery = "",
                onQueryChange = {},
                navController = rememberNavController()
            )
        }
        composeRule
            .onNodeWithText("Search Books...")
            .assertIsDisplayed()
    }

    @Test
    fun searchPlaceholder_isDisplayed_WhenQueryIsNotEmpty() {
        composeRule.setContent {
            SearchBookScreen(
                bookState = SearchBookState(
                    isLoading = false
                ),
                searchQuery = "Harry",
                onQueryChange = {},
                navController = rememberNavController()
            )
        }
        composeRule
            .onNodeWithText("Search Books...")
            .assertDoesNotExist()
    }

    @Test
    fun searchTrailingIcon_isDisplayed() {
        composeRule.setContent {
            SearchBookScreen(
                bookState = SearchBookState(
                    isLoading = false
                ),
                searchQuery = "",
                onQueryChange = {},
                navController = rememberNavController()
            )
        }
        composeRule
            .onNodeWithContentDescription("Search Icon")
            .assertIsDisplayed()
    }

    @Test
    fun circularIndicator_isDisplayed() {
        composeRule.setContent {
            SearchBookScreen(
                bookState = SearchBookState(
                    isLoading = true
                ),
                searchQuery = "Harry",
                onQueryChange = {},
                navController = rememberNavController()
            )
        }
        composeRule
            .onNodeWithTag("circular_indicator")
            .assertIsDisplayed()
    }

    @Test
    fun errorText_isDisplayed_IfErrorIsNotBlank() {
        composeRule.setContent {
            SearchBookScreen(
                bookState = SearchBookState(
                    isLoading = false,
                    error = "Something went wrong"
                ),
                searchQuery = "",
                onQueryChange = {},
                navController = rememberNavController()
            )
        }
        composeRule
            .onNodeWithText("Something went wrong")
            .assertIsDisplayed()
    }

    @Test
    fun errorText_isNotDisplayed_IfErrorIsBlank() {
        composeRule.setContent {
            SearchBookScreen(
                bookState = SearchBookState(
                    isLoading = false,
                    error = ""
                ),
                searchQuery = "",
                onQueryChange = {},
                navController = rememberNavController()
            )
        }
        composeRule
            .onNodeWithText("Something went wrong")
            .assertDoesNotExist()
    }

    @Test
    fun grid_isDisplayed_IfBooksIsNotEmpty() {
        composeRule.setContent {
            SearchBookScreen(
                bookState = SearchBookState(
                    isLoading = false,
                    books = bookList
                ),
                searchQuery = "",
                onQueryChange = {},
                navController = rememberNavController()
            )
        }
        composeRule
            .onNodeWithTag("book_grid")
            .assertIsDisplayed()
    }

    @Test
    fun grid_isDisplayed_IfBooksIsEmpty() {
        composeRule.setContent {
            SearchBookScreen(
                bookState = SearchBookState(
                    isLoading = false,
                    books = emptyList()
                ),
                searchQuery = "",
                onQueryChange = {},
                navController = rememberNavController()
            )
        }
        composeRule
            .onNodeWithTag("book_grid")
            .assertDoesNotExist()
        composeRule
            .onNodeWithText("Nothing found")
            .assertIsDisplayed()
    }

    @Test
    fun gridItems_areDisplayed_IfBooksIsNotEmpty() {
        composeRule.setContent {
            SearchBookScreen(
                bookState = SearchBookState(
                    isLoading = false,
                    books = bookList
                ),
                searchQuery = "",
                onQueryChange = {},
                navController = rememberNavController()
            )
        }
        composeRule
            .onNodeWithContentDescription("Title1")
            .assertIsDisplayed()
        composeRule
            .onNodeWithContentDescription("Title2")
            .assertIsDisplayed()
        composeRule
            .onNodeWithContentDescription("Title3")
            .assertIsDisplayed()
    }

    @Test
    fun grid_hasCorrectNumberOfItems_IfBooksIsNotEmpty() {
        composeRule.setContent {
            SearchBookScreen(
                bookState = SearchBookState(
                    isLoading = false,
                    books = bookList
                ),
                searchQuery = "",
                onQueryChange = {},
                navController = rememberNavController()
            )
        }
        composeRule
            .onAllNodesWithTag("book_item")
            .assertCountEquals(3)
    }

    private val bookList = List(3) {
        Book(
            title = "Title${it.plus(1)}",
            description = "Description$it",
            author = "Author$it",
            imageUrl = "https://example.com/book$it.jpg"
        )
    }
}