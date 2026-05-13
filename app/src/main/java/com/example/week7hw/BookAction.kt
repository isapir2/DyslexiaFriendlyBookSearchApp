package com.example.week7hw

import com.example.week7hw.data.model.Book

sealed class BookAction{
    object FetchBooks : BookAction()

    data class FetchBooksSuccess(val books: List<Book>) : BookAction()

    data class FetchBooksError(val error: String) : BookAction()

    data object ToggleDyslexiaFont : BookAction()

    data class SelectBook(val book: Book) : BookAction()
}