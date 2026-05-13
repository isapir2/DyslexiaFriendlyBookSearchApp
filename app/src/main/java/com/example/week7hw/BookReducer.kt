package com.example.week7hw

fun bookReducer(state: BookState, action: BookAction): BookState {
    return when (action) {
        is BookAction.FetchBooks -> {
            state.copy(
                uiState = UiState.Loading,
                errorMessage = null
            )
        }

        is BookAction.FetchBooksSuccess -> {
            state.copy(
                uiState = UiState.Success,
                books = action.books,
                errorMessage = null
            )
        }

        is BookAction.FetchBooksError -> {
            state.copy(
                uiState = UiState.Error,
                errorMessage = action.error
            )
        }

        is BookAction.SelectBook -> {
            state.copy(
                selectedBook = action.book
            )
        }

        is BookAction.ToggleDyslexiaFont -> {
            state.copy(
                isDyslexiaFontEnabled = !state.isDyslexiaFontEnabled
            )
        }
    }
}