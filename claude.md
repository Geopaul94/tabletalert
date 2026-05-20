# MediCare App — Project Brief

## Tech Stack
- Kotlin + Jetpack Compose
- MVVM + Clean Architecture
- Room DB, Hilt, WorkManager, Navigation Compose
- Compose BOM 2024.12.01, minSdk 26

## Features to Build
1. Add medicine (name, dosage, type, count, times)
2. Daily reminder notifications via WorkManager
3. Stock tracking — auto deduct on taken
4. Low stock alert (≤ 5 tablets)
5. Missed dose alert (30 min window)
6. History logs + streak counter
7. Today's schedule on Home screen

## Project Structure
```
medicare/
├── gradle/libs.versions.toml
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── app/
    ├── build.gradle.kts
    ├── proguard-rules.pro
    └── src/main/
        ├── AndroidManifest.xml
        ├── java/com/medicare/app/
        │   ├── MediCareApp.kt          ← Hilt Application + WorkManager config
        │   ├── MainActivity.kt
        │   ├── ui/theme/
        │   │   ├── Color.kt            ← Medical soft-blue palette
        │   │   ├── Theme.kt            ← Material 3 light/dark scheme
        │   │   └── Type.kt
        │   ├── data/                   ← Phase 2: Room entities, DAOs, database
        │   ├── domain/                 ← Phase 3: Repository interfaces + models
        │   └── presentation/           ← Phase 4+: ViewModels + Screens
        └── res/values/strings.xml
```

## Build Order
- [x] Phase 1 → Setup + Theme
- [x] Phase 2 → Room DB (entities: Medicine, DoseLog; DAOs; AppDatabase)
- [x] Phase 3 → Repository + ViewModel (StateFlow, use cases)
- [x] Phase 4 → Home Screen (today's schedule, mark as taken)
- [x] Phase 5 → Add Medicine Screen (form validation)
- [x] Phase 6 → Notifications (WorkManager, exact alarms)
- [x] Phase 7 → History + Alerts (logs, streak, low stock)
- [x] Phase 8 → Polish
