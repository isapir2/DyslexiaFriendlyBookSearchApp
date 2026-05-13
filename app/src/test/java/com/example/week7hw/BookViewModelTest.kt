package com.example.week7hw

import com.example.week7hw.data.model.Book
import com.example.week7hw.data.repository.BookRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class BookViewModelTest {

    private lateinit var viewModel: BookViewModel

    // 1. We use MockK to magically create a puppet version of your repository!
    private val mockRepository: BookRepository = mockk()

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        // Hand the puppet to the ViewModel
        viewModel = BookViewModel(mockRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    // TEST 1: The Happy Path (Successful Fetch)
    @Test
    fun `searchBooks updates state with fetched books on success`() = runTest {
        // Arrange: Tell the puppet exactly what to hand back when asked for books
        val fakeBook = Book(id = "1", title = "Goodnight Moon", author = listOf("Margaret Wise Brown"))
        coEvery { mockRepository.refreshHomeScreen(any()) } returns listOf(fakeBook)

        // Act: Tell the ViewModel to search
        viewModel.searchBooks("kids")
        advanceUntilIdle() // Wait for the coroutine to finish

        // Assert: Check that the ViewModel successfully saved that 1 book into its state
        assertEquals(1, viewModel.state.value.books.size)
        assertEquals("Goodnight Moon", viewModel.state.value.books[0].title)
        assertEquals(UiState.Success, viewModel.state.value.uiState)
    }

    // TEST 2: The Sad Path (Network Error)
    @Test
    fun `searchBooks updates state with error message on failure`() = runTest {
        // Arrange: Tell the puppet to simulate a network crash!
        coEvery { mockRepository.refreshHomeScreen(any()) } throws Exception("Fake Network Error")

        // Act: Tell the ViewModel to search
        viewModel.searchBooks("kids")
        advanceUntilIdle() // Wait for the coroutine to finish

        // Assert: Check that the ViewModel caught the error and updated the UI
        assertEquals(UiState.Error, viewModel.state.value.uiState)
        assertEquals("Fake Network Error", viewModel.state.value.errorMessage)
    }
}