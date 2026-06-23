package com.aroy.bookstorecleanarchitecture.presentation.ui.search_book

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BrokenImage
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import coil.request.CachePolicy
import coil.request.ImageRequest
import com.aroy.bookstorecleanarchitecture.common.Screen
import com.aroy.bookstorecleanarchitecture.presentation.viewmodel.search_book.SearchBookState

/**
 * Created by Amit Roy on Date : 20/02/26
 */
@Composable
fun SearchBookScreen(
    bookState: SearchBookState,
    searchQuery: String,
    onQueryChange: (String) -> Unit,
    navController: NavHostController
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("search_field"),
                value = searchQuery,
                onValueChange = {
                    onQueryChange.invoke(it)
                },
                colors = TextFieldDefaults.colors(
                    disabledIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent
                ),
                placeholder = {
                    Text(
                        text = "Search Books..."
                    )
                },
                singleLine = true,
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Icon"
                    )
                }
            )
        }
    ) {
        Log.d("TAG", "SearchBookScreen: $it")

        if (bookState.isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator(modifier = Modifier.testTag("circular_indicator"))
            }
        }
        if (bookState.error.isNotBlank()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                Text(text = bookState.error)
            }
        }
        if (bookState.books.isNotEmpty()) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                contentPadding = PaddingValues(16.dp),
                content = {
                    items(bookState.books) { book ->
                        Card(
                            shape = RoundedCornerShape(8.dp),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {
                            val imageRequest = ImageRequest.Builder(LocalContext.current)
                                .data(book.imageUrl?.replace("http", "https"))
                                .memoryCacheKey(book.imageUrl?.replace("http", "https"))
                                .diskCachePolicy(CachePolicy.ENABLED)
                                .memoryCachePolicy(CachePolicy.ENABLED)
                                .size(80, 110)
                                .build()

                            AsyncImage(
                                model = imageRequest,
                                contentDescription = book.title,
                                modifier = Modifier
                                    .height(110.dp)
                                    .width(80.dp)
                                    .testTag("book_item")
                                    .clickable {
                                        navController.currentBackStackEntry?.savedStateHandle?.set(
                                            key = "book",
                                            value = book
                                        )
                                        navController.navigate(Screen.BookDetailScreen.route)
                                    },
                                contentScale = ContentScale.Crop,
                                placeholder = rememberVectorPainter(Icons.Default.Image),
                                error = rememberVectorPainter(Icons.Default.BrokenImage),
                                fallback = rememberVectorPainter(Icons.Default.BrokenImage),
                            )
                        }
                    }
                },
                modifier = Modifier
                    .padding(horizontal = 20.dp, vertical = 60.dp)
                    .fillMaxSize()
                    .testTag("book_grid"),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            )
        } else {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                Text(text = "Nothing found")
            }
        }
    }
}