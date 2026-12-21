# 📱 My First Android Project

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android Studio](https://img.shields.io/badge/Android%20Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=white)
![Android](https://img.shields.io/badge/Android%208.0%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Material 3](https://img.shields.io/badge/Material%203-6750A4?style=for-the-badge&logo=materialdesign&logoColor=white)

> **Module 1 · Project 1** — my first Android app, built with **Kotlin** in **Android Studio**.

A clean, simple welcome app that demonstrates the foundations of Android
development: an Activity, an XML layout, string/color resources, a Material 3
theme with light & dark mode, and handling a button click in Kotlin.

---

## ✨ What the app does

- Shows a friendly **"Hello, Android!"** welcome screen
- Displays the module and project name (**Module 1 · Project 1**)
- Has a **Tap Me** button — every tap updates the on-screen counter
  (*"You tapped the button 1 time"*, *"2 times"*, …)
- Supports **light and dark mode** automatically (Material 3 DayNight theme)
- Uses **edge-to-edge** display with correct system-bar padding

## 🧠 Concepts demonstrated

| Concept | Where to see it |
| --- | --- |
| Activity & lifecycle (`onCreate`) | `MainActivity.kt` |
| Setting a layout (`setContentView`) | `MainActivity.kt` |
| XML layouts (`LinearLayout`, `TextView`, `Button`) | `res/layout/activity_main.xml` |
| Click handling (`setOnClickListener`) | `MainActivity.kt` |
| String resources (no hard-coded UI text) | `res/values/strings.xml` |
| Color resources & themes | `res/values/colors.xml`, `res/values/themes.xml` |
| Dark mode | `res/values-night/` |
| Adaptive launcher icon | `res/mipmap-anydpi-v26/` |
| Edge-to-edge + window insets | `MainActivity.kt` |
| Unit & instrumented test templates | `app/src/test/`, `app/src/androidTest/` |

## 🛠️ Tech stack

| Item | Detail |
| --- | --- |
| Language | Kotlin |
| IDE | Android Studio |
| UI | XML layouts + Material 3 |
| Build system | Gradle (Kotlin DSL) with version catalog |
| Android Gradle Plugin | 9.5.3 |
| Gradle | 9.6.0 |
| Min SDK | 26 (Android 8.0 Oreo) |
| Target / Compile SDK | 37 |
| Package | `module1.project1.my1stproject` |

## 📂 Project structure

```text
my-first-android-project/
├── app/
│   ├── build.gradle.kts              # App-level build config
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml   # App declaration & launcher activity
│       │   ├── java/module1/project1/my1stproject/
│       │   │   └── MainActivity.kt   # Main (and only) activity
│       │   └── res/
│       │       ├── layout/           # activity_main.xml — the UI
│       │       ├── values/           # strings, colors, themes
│       │       ├── values-night/      # dark-mode theme & colors
│       │       ├── drawable/         # launcher icon vectors
│       │       └── mipmap-anydpi-v26/# adaptive launcher icon
│       ├── test/                     # Local unit tests
│       └── androidTest/              # Instrumented tests
├── gradle/
│   ├── libs.versions.toml            # Dependency version catalog
│   └── wrapper/                      # Gradle wrapper
├── build.gradle.kts                  # Project-level build config
├── settings.gradle.kts               # Project & module settings
└── gradle.properties                 # Gradle settings
```

## ▶️ How to run

1. **Clone** this repository:
   ```bash
   git clone https://github.com/Vishalyanamala27/my-first-android-project.git
   ```
2. Open the cloned folder in **Android Studio**.
3. Wait for **Gradle sync** to finish.
4. Select an emulator or a connected Android device (Android 8.0 or higher).
5. Press **Run ▶** (or `Shift + F10`).

> On macOS/Linux, if `./gradlew` is not executable after cloning, run
> `chmod +x gradlew` once.

## 🎓 What I learned

- How an Android project is structured in Android Studio
- How `MainActivity` connects Kotlin code to an XML layout
- Why UI text and colors belong in resource files, not hard-coded
- How themes give an app light/dark mode support
- How Gradle and the version catalog manage dependencies

---

**Author:** [Vishal](https://github.com/Vishalyanamala27) ·
College Android project — Module 1, Project 1
