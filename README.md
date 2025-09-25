# NexoftStudyCase

A modern Android application built with Jetpack Compose and Kotlin for a technical assessment, demonstrating clean architecture patterns and API integration.

## 📱 About

This is a technical test case project for Nexoft, showcasing modern Android development skills and best practices. The application demonstrates proficiency in Jetpack Compose, API integration, and clean architecture implementation using the latest Android development tools and patterns.

## ✨ Features Implemented

- **Modern UI**: Built entirely with Jetpack Compose
- **Network Integration**: RESTful API communication using Retrofit
- **Reactive Programming**: Kotlin Coroutines for asynchronous operations
- **Navigation**: Compose Navigation for seamless screen transitions
- **State Management**: ViewModel with Compose integration
- **Material Design 3**: Latest Material Design components and theming

## 🛠 Tech Stack

### Core Technologies

- **Kotlin** - Primary programming language
- **Jetpack Compose** - Modern UI toolkit
- **Android SDK** - Target SDK 36, Min SDK 24

### Architecture & Libraries

- **MVVM Architecture** - Model-View-ViewModel pattern
- **Retrofit 3.0.0** - HTTP client for API calls
- **Gson Converter** - JSON serialization/deserialization
- **Kotlin Coroutines 1.10.2** - Asynchronous programming
- **Compose Navigation 2.9.5** - Navigation component
- **Lifecycle ViewModel Compose 2.9.4** - ViewModel integration

### Development Tools

- **Gradle Kotlin DSL** - Build configuration
- **Version Catalogs** - Dependency management
- **ProGuard** - Code obfuscation (Release builds)

## 🏗 Project Structure

```
NexoftStudyCase/
├── .gradle/                          # Gradle build cache
├── .idea/                            # Android Studio IDE files
├── app/
│   ├── build/                        # Build outputs
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/nexoftstudycase/
│   │   │   │   ├── data/
│   │   │   │   │   ├── model/        # Data models
│   │   │   │   │   └── remote/       # API service classes
│   │   │   │   ├── ui/
│   │   │   │   │   ├── components/   # Reusable UI components
│   │   │   │   │   ├── modals/       # Modal dialogs
│   │   │   │   │   ├── screens/      # Screen composables
│   │   │   │   │   ├── theme/        # App theming
│   │   │   │   │   └── viewmodel/    # ViewModels
│   │   │   │   └── MainActivity.kt
│   │   │   ├── res/
│   │   │   │   ├── drawable/         # Images and vector drawables
│   │   │   │   │   ├── done.png
│   │   │   │   │   ├── noresult.png
│   │   │   │   │   └── profile.png
│   │   │   │   ├── font/             # Custom Mulish font family
│   │   │   │   ├── mipmap-*/         # App icons (all densities)
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   └── themes.xml
│   │   │   │   └── xml/
│   │   │   │       ├── backup_rules.xml
│   │   │   │       ├── data_extraction_rules.xml
│   │   │   │       └── network_security_config.xml
│   │   │   └── AndroidManifest.xml
│   │   ├── androidTest/
│   │   │   └── java/com/example/nexoftstudycase/
│   │   │       └── ExampleInstrumentedTest.kt
│   │   └── test/
│   │       └── java/com/example/nexoftstudycase/
│   │           └── ExampleUnitTest.kt
│   ├── build.gradle.kts              # App module build configuration
│   ├── proguard-rules.pro           # ProGuard configuration
│   └── .gitignore
├── gradle/
│   ├── wrapper/                      # Gradle wrapper files
│   └── libs.versions.toml           # Version catalog
├── build.gradle.kts                 # Project-level build configuration
├── settings.gradle.kts              # Project settings
├── gradle.properties               # Gradle properties
├── gradlew                         # Gradle wrapper script (Unix)
├── gradlew.bat                     # Gradle wrapper script (Windows)
├── local.properties                # Local configuration (API keys, etc.)
├── .gitignore                      # Git ignore rules
└── README.md                       # Project documentation
```

## 🚀 Setup Instructions

### Prerequisites

- Android Studio Hedgehog or newer
- JDK 11 or higher
- Android SDK with API level 36

### Installation

1. **Clone/Download the project**

   ```bash
   git clone <repository-url>
   cd NexoftStudyCase
   ```

2. **Configure API settings**
   Create a `local.properties` file in the root directory:

   ```properties
   API_BASE_URL=your_api_base_url_here
   API_KEY=your_api_key_here
   ```

3. **Open in Android Studio**

   - Launch Android Studio
   - Select "Open an existing project"
   - Navigate to the project directory

4. **Build and Run**
   - Sync the project with Gradle files
   - Run the app on an emulator or physical device

## 🔧 Configuration

### Build Variants

- **Debug**: Development build with debugging enabled
- **Release**: Production build with ProGuard optimization

### API Configuration

The app uses BuildConfig fields for API configuration:

- `API_BASE_URL`: Base URL for API endpoints
- `API_KEY`: Authentication key for API access

Configure these values in your `local.properties` file.

## 📦 Build Commands

### Debug Build

```bash
./gradlew assembleDebug
```

### Release Build

```bash
./gradlew assembleRelease
```

## 📋 TODO

- [ ] Slideable contacts for editing and deleting
- [ ] Search history
- [ ] Save to my phone contacts
- [ ] Add photo
- [ ] Dominant color shadow based on profile picture
- [ ] Cached images
- [ ] Add caching logic by saving captured contacts to the local database
- [ ] API error handling

## 🎯 Assessment Criteria Addressed

This project demonstrates:

- **Modern Android Development**: Latest Compose, Kotlin, and Android SDK
- **Clean Architecture**: MVVM pattern with proper separation of concerns
- **API Integration**: Retrofit implementation with proper error handling
- **UI/UX Skills**: Material Design 3 and Compose best practices
- **Code Quality**: Kotlin best practices and proper project structure
- **Testing**: Unit and instrumented test setup

---

**Developed as a technical assessment for Nexoft**
