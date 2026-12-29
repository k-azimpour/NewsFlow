# NewsFlow 📰

A modern Android news application built with Jetpack Compose, MVVM, Hilt, Retrofit, and Room.  
The app fetches spaceflight news articles from the Spaceflight News API, displays them in a clean list, shows full article details, and allows users to bookmark articles for offline reading.

---

## ✨ Features

- Fetch latest articles from Spaceflight News API
- Clean list UI with article image, title, and source
- Detail screen showing full article summary and image
- Bookmark / unbookmark articles with one click
- View saved bookmarks offline (stored locally with Room)
- Loading and error states handled with StateFlow
- Modern single-activity architecture with Navigation Compose

---

## 🛠️ Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose + Material 3
- **Architecture:** MVVM (Model-View-ViewModel) + Repository Pattern
- **Dependency Injection:** Hilt
- **Networking:** Retrofit + Gson
- **Local Database:** Room
- **Image Loading:** Coil
- **Navigation:** Navigation Compose
- **Async:** Coroutines & Flow / StateFlow

---

## 🏗️ Architecture

```text
Spaceflight News API (JSON)
            ↓
     Retrofit + Gson
            ↓
      NewsRepository
       ↙          ↘
  Room DAO      ViewModel
 (Bookmarks)   (StateFlow)
       ↘          ↙
     Compose UI Screens
  (Home / Detail / Bookmarks)
