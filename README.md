# Android MVVM + Clean Architecture Sample

A robust Android application demonstrating modern development practices, including **MVVM**, **Clean Architecture**, **Jetpack Compose**, and **Hilt**. This project serves as a template for building scalable, maintainable, and testable Android applications.

## 🚀 Tech Stack

- **UI**: [Jetpack Compose](https://developer.android.com/jetpack/compose) - Modern declarative UI toolkit.
- **Architecture**: MVVM + Clean Architecture (Domain, Data, Presentation).
- **Dependency Injection**: [Hilt](https://developer.android.com/training/dependency-injection/hilt-android) - Built on top of Dagger for simplified DI.
- **Networking**: [Retrofit](https://square.github.io/retrofit/) + [Gson](https://github.com/google/gson) - Type-safe HTTP client.
- **Asynchronous Work**: [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) & [Flow](https://kotlinlang.org/docs/flow.html).
- **Navigation**: [Compose Navigation](https://developer.android.com/jetpack/compose/navigation).
- **Tooling**: [KSP (Kotlin Symbol Processing)](https://kotlinlang.org/docs/ksp-overview.html) for faster annotation processing.
- **JVM Target**: 21 (using JVM Toolchain).
- **Testing**:
    - **Unit Tests**: JUnit 4, Mockito, Turbine (for Flow testing).
    - **UI Tests**: Compose Test Rule.
- **Version Catalog**: `libs.versions.toml` for centralized dependency management.

## 🏗️ Architecture

The project is divided into three main layers following Clean Architecture principles:

### 1. Domain Layer (Pure Kotlin)
Contains the core business logic. It is independent of frameworks and other layers.
- **Entities**: Clean business models (`Post`, `User`).
- **Repositories**: Interfaces defining data contracts.
- **Use Cases**: Single-responsibility classes for specific business actions (`GetPostsUseCase`, `CreatePostUseCase`).

### 2. Data Layer
Handles data coordination from remote or local sources.
- **Remote**: Retrofit API definitions and DTOs (Data Transfer Objects).
- **Repository Implementation**: Implements domain repository interfaces and handles mapping between DTOs and Domain Models.
- **Mapper**: Extension functions to convert data models to domain models.

### 3. Presentation Layer (MVVM)
Handles UI and user interaction.
- **ViewModel**: Manages UI state using `StateFlow` and interacts with Use Cases.
- **UI (Compose)**: Declarative UI components and screens.
- **State**: Sealed classes (`Resource`) to handle Loading, Success, and Error states.

## 📁 Project Structure

```text
app/src/main/java/com/kirankumarbathinoju/mvvm_clean_architecture/
├── data
│   ├── remote
│   │   ├── api                  # Retrofit interfaces
│   │   └── dto                  # API Request/Response models
│   ├── mapper                   # DTO -> Domain mapping
│   └── repository               # Repository implementations
├── domain
│   ├── model                    # Clean business models
│   ├── repository               # Repository interfaces (contracts)
│   └── usecase                  # Business logic units
├── presentation
│   ├── viewmodel                # ViewModel implementations
│   ├── ui
│   │   ├── screen               # Compose screens
│   │   └── theme                # UI styling and theme
│   └── state                    # UI State management
├── di                           # Dependency Injection (Hilt modules)
└── utils                        # Common utilities (Resource.kt)
```

## 🧪 Testing

The project includes a comprehensive test suite:
- **Unit Tests**: Located in `app/src/test`. Covers Use Cases, Repositories, and ViewModels.
- **Instrumented Tests**: Located in `app/src/androidTest`. Covers UI components using Compose Test.

## 🛠️ Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/kirankumar946/MVVM_Clean_Architecture.git
   ```
2. Open the project in **Android Studio (Ladybug or newer)**.
3. Ensure you have **JDK 21** installed and configured in Android Studio.
4. Sync Project with Gradle Files.
5. Run the app on an emulator or physical device.

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
