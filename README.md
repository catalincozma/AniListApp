# AniList App

## Screenshots

<img src="screenshots/Screenshot_20260423_162253.png" width="270"/> <img src="screenshots/Screenshot_20260423_162340.png" width="270"/>

## Tech Stack

- **Kotlin**
- **Jetpack Compose** — UI
- **Apollo GraphQL** — networking
- **Hilt** — dependency injection
- **Coroutines + Flow** — async
- **Paging 3** — paginated lists
- **Coil** — image loading
- **Navigation Compose** — navigation
- **JUnit + MockK** — unit tests

## Architecture

Clean Architecture with 4 modules:

- `domain` — models, repository interfaces, use cases
- `data` — repository implementations, Apollo client, mappers
- `presentation` — ViewModels, Compose UI
- `app` — Hilt setup, navigation

## Features

- Now Showing and Popular anime lists with pagination
- Anime details: banner, trailer preview, genres, description, cast
- Loading / Error state with retry
