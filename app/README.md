# ClearSight: Dyslexia Friendly Book Search 📚

A robust, data-driven Android application that allows users to search for books, view detailed information, and experience a highly accessible, offline-capable reading interface.

## Features
* **Live Search Integration:** Fetches real-time book data and cover images from the Open Library API.
* **Offline Caching:** Utilizes a local database to seamlessly save and load previously searched books and details, ensuring a smooth experience even without an internet connection.
* **Accessibility First:** Includes a global toggle for the OpenDyslexic font, instantly adapting the entire UI to be more readable for users with dyslexia.
* **State Management:** Built using a predictable state container (Redux-style Reducer and Actions) to ensure flawless UI updates and error handling.
* **Modern UI:** Completely designed with Jetpack Compose for a smooth, responsive, and intuitive user experience.

## Tech Stack
* **Language:** Kotlin
* **UI Toolkit:** Jetpack Compose
* **Architecture:** MVVM (Model-View-ViewModel) with Redux State Management
* **Network Interactivity:** Retrofit2 & Gson
* **Local Database:** Room (SQLite)
* **Image Loading:** Coil
* **API:** [Open Library Search API](https://openlibrary.org/dev/docs/api/search)

## Project Highlights
This project demonstrates proficiency in building production-ready Android applications. Key technical achievements include creating a custom `NetworkBookRepository` to act as a single source of truth, gracefully handling API null values, implementing destructive database migrations, and separating concerns using sealed classes for UI state and user actions.