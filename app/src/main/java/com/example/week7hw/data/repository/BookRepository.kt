package com.example.week7hw.data.repository

import com.example.week7hw.data.local.BookDao
import com.example.week7hw.data.local.DetailedBookEntity
import com.example.week7hw.data.local.HomeBookEntity
import com.example.week7hw.data.model.Book
import com.example.week7hw.data.network.ApiService
import com.example.week7hw.data.network.service

interface BookRepository {
    suspend fun refreshHomeScreen(query: String): List<Book>
    suspend fun refreshDetailsScreen(selectedItem: Book?): Book?
}
class NetworkBookRepository(
    private val service: ApiService,
    private val dao: BookDao
) : BookRepository {

    // 3. Make sure you use the 'override' keyword here
    override suspend fun refreshHomeScreen(query: String): List<Book> {
        val localBooks = dao.getAllHomeBooks()

        if (localBooks.isEmpty()) {
            println("Database is empty!")
            val searchBooksOnline = service.getBooks(query).docs ?: emptyList()
            val entitiesToSave = searchBooksOnline.map { apiBook ->
                HomeBookEntity(
                    bookId = apiBook.id,
                    title = apiBook.title,
                    author = apiBook.author?.joinToString(", ") ?: "Unknown",
                    coverId = apiBook.coverId
                )
            }
            dao.insertToHomeBooks(entitiesToSave)

            return searchBooksOnline
        }

        println("Book info loaded from database.")
        return localBooks.map { entity ->
            Book(
                id = entity.bookId,
                title = entity.title,
                author = listOf(entity.author),
                coverId = entity.coverId
            )

        }

    }


    override suspend fun refreshDetailsScreen(selectedItem: Book?): Book? {
        if (selectedItem == null) return null

        val detailEntity = DetailedBookEntity(
            bookId = selectedItem.id,
            title = selectedItem.title,
            author = selectedItem.author?.joinToString(", ") ?: "Unknown",
            coverId = selectedItem.coverId
        )
        dao.insertToDetailedBooks(listOf(detailEntity))

        val savedDetailsList = dao.getAllDetailedBooks()
        val savedDetails = savedDetailsList.find { it.bookId == selectedItem.id }

        return savedDetails?.let { entity ->
            Book(
                id = entity.bookId,
                title = entity.title,
                author = listOf(entity.author),
                coverId = entity.coverId
            )
        } ?: selectedItem

    }

}