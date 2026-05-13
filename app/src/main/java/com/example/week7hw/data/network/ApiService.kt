package com.example.week7hw.data.network

import com.example.week7hw.data.model.BookResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query


interface ApiService{

    @GET("search.json")

    suspend fun getBooks(
        @Query("q") searchQuery: String
    ): BookResponse
}

val service: ApiService = Retrofit.Builder()
    .baseUrl("https://openlibrary.org/")
    .addConverterFactory(GsonConverterFactory.create())
    .build()
    .create(ApiService::class.java)
