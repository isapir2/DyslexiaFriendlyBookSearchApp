package com.example.week7hw

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.week7hw.data.model.Book
import com.example.week7hw.data.network.service
import com.example.week7hw.data.repository.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BookViewModel(private val repository: BookRepository) : ViewModel() {

   private val _state = MutableStateFlow(BookState())

    val state: StateFlow<BookState> = _state.asStateFlow()

     fun fireAction(action: BookAction) {
        _state.value = bookReducer(state = _state.value, action = action)
    }
    var queryString by mutableStateOf("bestseller")
        private set

    fun updateQueryString(newQueryString: String) {
        queryString = newQueryString
    }

    fun searchBooks(query: String) {
        viewModelScope.launch {
            fireAction(BookAction.FetchBooks)
            try {
                val foundBooks = repository.refreshHomeScreen(query)
                println("SUCCESS: Found ${foundBooks.size} books!")

                fireAction(BookAction.FetchBooksSuccess(foundBooks))
            }
            catch (e: Exception){
                println("ERROR FETCHING BOOKS: $e")
                fireAction(BookAction.FetchBooksError(e.message ?: "Unknown Error"))
            }
        }
    }

    fun selectBook(book: Book) {
        viewModelScope.launch {
            try {
                fireAction(BookAction.SelectBook(book))
                //fireAction(BookAction.UpdateSelectedBook(book))
            } catch (e: Exception) {
                println("ERROR FETCHING BOOK DETAILS: $e")
            }
        }
    }
}

class BookViewModelFactory(private val repository: BookRepository) : androidx.lifecycle.ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BookViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BookViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}