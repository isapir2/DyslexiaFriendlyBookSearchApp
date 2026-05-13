package com.example.week7hw

import android.os.Message
import com.example.week7hw.data.model.Book

data class BookState(
    val uiState: UiState = UiState.Empty,

    val books: List<Book> = emptyList(),

    val selectedBook: Book? = null,

    val errorMessage: String? = null,

    val isDyslexiaFontEnabled: Boolean = false


)