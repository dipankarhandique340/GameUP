# Civ Clicker

An idle/clicker game for Android where you build and grow a civilization from the Stone Age to the future. Tap to gather resources, construct buildings, research upgrades, advance through eras, and prestige for permanent bonuses.

## Features

- **Tap to Gather** - Collect gold, food, and production resources by tapping
- **Buildings** - Construct buildings that generate resources automatically over time
- **Upgrades** - Research upgrades to boost click power and production rates
- **Eras** - Advance through historical eras (Ancient, Classical, Medieval, Renaissance, Industrial, Modern, Future) unlocking new buildings and upgrades
- **Prestige System** - Reset progress to earn permanent multiplier bonuses
- **Offline Progress** - Earn resources while away using WorkManager background processing
- **Notifications** - Get notified about resources earned while offline

## Tech Stack

- **Language:** Kotlin 2.0.20
- **UI:** Jetpack Compose with Material3
- **Architecture:** MVVM + Clean Architecture
- **Dependency Injection:** Hilt 2.52
- **Database:** Room 2.6.1
- **Background Work:** WorkManager 2.9.1
- **Serialization:** Gson 2.10.1
- **Navigation:** Jetpack Navigation Compose
- **Build System:** Gradle 8.14 with Kotlin DSL and Version Catalogs

## Requirements

- Android Studio Hedgehog (2023.1.1) or later
- JDK 17
- Android SDK with compileSdk 35
- Min SDK: 26 (Android 8.0 Oreo)
- Target SDK: 35

## Building

1. Clone this repository
2. Open the project in Android Studio
3. Let Gradle sync complete
4. Run the app on an emulator or connected device

```bash
# Build debug APK from command line
./gradlew assembleDebug

# Run unit tests
./gradlew test

# Build release APK
./gradlew assembleRelease
```

## Project Structure

```
app/src/main/java/com/civclicker/game/
├── CivClickerApp.kt          # Application class with Hilt
├── MainActivity.kt            # Single activity entry point
├── data/
│   ├── local/                 # Room database, DAO, entities, converters
│   ├── model/                 # Domain models (Era, Building, Upgrade, GameState)
│   └── repository/            # Repository interface and implementation
├── di/                        # Hilt dependency injection modules
├── domain/
│   ├── GameEngine.kt          # Core game loop and tick logic
│   └── usecase/               # Use cases (Click, BuyBuilding, BuyUpgrade, Prestige, AdvanceEra)
├── service/
│   ├── OfflineProgressWorker.kt  # WorkManager worker for offline earnings
│   └── NotificationHelper.kt    # Notification channel and display
└── ui/
    ├── theme/                 # Compose theme (colors, typography)
    ├── game/                  # Main game screen and ViewModel
    ├── upgrades/              # Upgrades panel
    ├── prestige/              # Prestige screen
    └── components/            # Reusable UI components
```

## License

All rights reserved.
