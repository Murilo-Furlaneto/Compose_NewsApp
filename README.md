# Compose NewsApp — Android News App (Kotlin / Jetpack Compose)

A modern native Android news reader built with Kotlin and Jetpack Compose: headline feed, category exploration, keyword search, article details and locally saved favorites — structured with Clean Architecture and MVVM.

## Why this exists

I work mainly with Flutter, and NewsFlash (its sibling project) solves this same problem cross-platform. Compose NewsApp is the native Android counterpart: the same product thinking — clean layers, offline favorites, reactive state — expressed with the modern Android stack (Compose, Material 3, Room, Koin, coroutines/Flow). Building both sides is how I keep my mobile judgment honest: I know what each platform gives you for free and what it makes you earn.

## Features

- **News feed** — the day's top headlines
- **Explore by category** — Technology, Business, Entertainment and more
- **Search** — find articles by keyword
- **Article detail** — author, source and full content (WebView / external link)
- **Favorites** — save articles locally (Room) to read later or offline
- **Dark / light theme** — Material 3 theming following user/system preference
- **Shimmer loading** — skeleton placeholders while content loads

## Tech stack

| Area | Choice |
| --- | --- |
| Language | Kotlin (JVM target 11) |
| UI | Jetpack Compose + Material 3 (Compose BOM) |
| Architecture | Clean Architecture + MVVM, ViewModel + Flow state |
| Dependency injection | Koin (Android + Compose) |
| Networking | Retrofit + OkHttp (logging interceptor), kotlinx.serialization JSON |
| Persistence | Room (favorites) |
| Images | Coil (Compose) |
| Navigation | Navigation Compose |
| SDK levels | compileSdk / targetSdk 36, minSdk 24 |
| Tests | JUnit, AndroidX Test, Espresso, Compose UI test |

## Architecture

```
app/src/main/java/br/com/furlaneto/murilo/newsapp/
├── MainActivity.kt     # Single-activity entry point, Compose host
├── data/               # Repository implementations, network service, Room database
├── domain/             # Entities, repository contracts, use cases
├── presentation/       # Compose screens, components and ViewModels
└── ui/theme/           # Material 3 theme (color, typography)
```

### Key technical decisions

1. **Single activity, Compose navigation.** All screens are composables in one `NavHost`, which keeps navigation state explicit and avoids fragment lifecycle complexity.
2. **Clean layers with a framework-free domain.** Use cases and repository contracts in `domain/` know nothing about Retrofit or Room; the data layer implements them. The UI depends on abstractions, not on the API shape.
3. **Koin over annotation processing.** Dependency injection is declared in plain Kotlin DSL — no code generation, fast builds, and modules that read like the object graph they build.
4. **kotlinx.serialization over reflection-based JSON.** Compile-time serializers are faster, null-safe, and fail at build time instead of at runtime when the API payload changes.
5. **Room for favorites, not preferences.** Saved articles are structured data that will be queried and listed; a real database keeps that honest and offline-capable.
6. **Reactive state with Flow.** ViewModels expose state as flows collected by Compose, so loading / content / error are explicit UI states (including the shimmer skeleton) rather than side effects.

## How to run

Prerequisites: Android Studio (recent version, SDK 36) and a free [NewsAPI](https://newsapi.org/) key configured as the project expects (see the data layer / `local.properties`).

```bash
git clone https://github.com/Murilo-Furlaneto/Compose_NewsApp.git
```

Open the project in Android Studio, let Gradle sync, then run the `app` configuration on an emulator or device (API 24+).

## Related project

[**NewsFlash**](https://github.com/Murilo-Furlaneto/NewsFlash) — the same news product built with Flutter, Clean Architecture and Cubit, for comparison.

## Author

**Murilo Furlaneto** — Flutter Developer · Mobile Engineer
[LinkedIn](https://linkedin.com/in/murilo-furlaneto-aaab66246) · [GitHub](https://github.com/Murilo-Furlaneto)
