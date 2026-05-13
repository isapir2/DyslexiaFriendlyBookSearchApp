package com.example.week7hw.ui.screens

import android.graphics.Paint
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Button
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.week7hw.BookAction
import com.example.week7hw.BookViewModel
import com.example.week7hw.UiState


@OptIn(ExperimentalMaterialApi::class)
@Composable
fun HomeScreen(bookViewModel: BookViewModel, navController: NavController) {
    LaunchedEffect(bookViewModel) {
        bookViewModel.searchBooks(bookViewModel.queryString)
    }

    val state by bookViewModel.state.collectAsState()

    val currentFont = if (state.isDyslexiaFontEnabled) OpenDyslexicFont else FontFamily.Default

    val pullRefreshState = rememberPullRefreshState(
        refreshing = state.uiState == UiState.Loading,
        onRefresh = { bookViewModel.searchBooks(bookViewModel.queryString) }
    )

    Box(
        modifier = Modifier.pullRefresh(pullRefreshState)
    ) {

        when (state.uiState) {
            UiState.Loading -> {
                CircularProgressIndicator()
            }

            UiState.Success -> {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(items = state.books) { book ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp, horizontal = 16.dp)
                                .clickable {
                                    bookViewModel.fireAction(action = BookAction.SelectBook(book))
                                    navController.navigate(route = "Details")
                                },
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // 1. The Cover Image
                                if (book.coverId != null) {
                                    val coverUrl = "https://covers.openlibrary.org/b/id/${book.coverId}-M.jpg"

                                    AsyncImage(
                                        model = coverUrl,
                                        contentDescription = "Cover of ${book.title}",
                                        modifier = Modifier
                                            .height(100.dp)
                                            .width(70.dp),
                                        contentScale = ContentScale.Crop
                                    )
                                } else {
                                    Spacer(modifier = Modifier.height(100.dp).width(70.dp))
                                }

                                Spacer(modifier = Modifier.width(16.dp))

                                // 2. The Text
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        text = book.title,
                                        fontFamily = currentFont,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = book.author?.joinToString(", ") ?: "Unknown",
                                        fontFamily = currentFont
                                    )
                                }
                            }
                        }
                    }
                }
            } // <--- THIS WAS THE MISSING BRACKET!

            UiState.Error -> {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Oops! There's a snag: ${state.errorMessage}")

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(onClick = {
                        bookViewModel.searchBooks(bookViewModel.queryString)
                    }) {
                        Text("Retry Search")
                    }
                }
            }

            UiState.Empty -> {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Oops! There's a snag: no such books found")

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(onClick = {
                        bookViewModel.searchBooks(bookViewModel.queryString)
                    }) {
                        Text("Retry Search")
                    }
                }
            }
        }

        PullRefreshIndicator(
            refreshing = state.uiState == UiState.Loading,
            state = pullRefreshState,
            modifier = Modifier.align(Alignment.TopCenter)
        )
    }
}