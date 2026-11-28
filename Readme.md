# 🎓 Campus Lost & Found App

[![Android](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/)
[![Language](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
[![UI Toolkit](https://img.shields.io/badge/UI-Material%203-757575?style=for-the-badge&logo=materialdesign&logoColor=white)](https://m3.material.io/)
[![Theme](https://img.shields.io/badge/Theme-Adaptive%20Dark%2F%20Light-1E293B?style=for-the-badge)](https://developer.android.com/guide/topics/ui/look-and-feel/darktheme)

A modern, clean, and intuitive native Android application designed to help university students and faculty report, locate, and claim lost items across campus.

---

## 🌟 Key Features

* **⚡ Splash Screen**: Smooth splash screen transition with timed auto-navigation.
* **🔐 Authentication System**:
  * **Login Screen**: Secure user sign-in with input validation.
  * **Registration Screen**: Simple onboarding with Full Name, Email, Password, and Confirm Password verification.
  * **Password Recovery**: Dedicated "Forgot Password" workflow with email reset functionality.
* **📊 Campus Dashboard**:
  * **Quick Action Cards**: One-tap access to *Report Lost Item* and *Submit Found Item*.
  * **Search Bar**: Instant item searching across campus locations.
  * **Recent Items Feed**: Real-time status cards categorized with high-visibility badges (`FOUND` in emerald, `LOST` in rose).
* **🎨 Modern Slate UI & Adaptive Dark Mode**:
  * Native Material 3 styling with custom shape drawables.
  * Adaptive **Light Mode** (Crisp Off-White/Blue) and **Night Mode** (Deep Midnight Slate `#0F172A`).
  * Full Edge-to-Edge window insets handling to prevent UI clipping on all screen aspect ratios.

---

## 🛠 Tech Stack & Dependencies

* **Language**: Java 17+
* **Min SDK**: 24 (Android 7.0 Nougat)
* **Target SDK**: 34 / 35 (Android 14 / 15)
* **Architecture**: Android Activity Architecture
* **UI Components**: `ConstraintLayout`, `ScrollView`, `MaterialComponents`
* **Theme System**: Material 3 `DayNight` with semantic color tokens

---

## 📁 Project Structure

```
CampusApp/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/campus_app/
│   │       │   ├── SplashActivity.java        # Initial Splash Screen
│   │       │   ├── LoginActivity.java         # User Authentication
│   │       │   ├── RegisterActivity.java      # New Account Registration
│   │       │   ├── ForgotPassword.java        # Password Recovery
│   │       │   └── DashboardActivity.java     # Campus Hub & Recent Items
│   │       └── res/
│   │           ├── drawable/                  # Custom Card & Input Drawables
│   │           ├── layout/                    # XML Screen Layouts
│   │           ├── values/                    # Light Mode Theme & Colors
│   │           └── values-night/              # Dark Mode Slate Theme & Colors
```

---

## 🚀 Getting Started

### Prerequisites

* [Android Studio Hedgehog / Iguana / Ladybug](https://developer.android.com/studio) or newer.
* JDK 17 or higher.
* Android Emulator or physical Android device running API 24+.

### Installation & Running

1. **Clone the Repository**:
   ```bash
   git clone https://github.com/your-username/Campus-App.git
   cd Campus-App
   ```

2. **Open in Android Studio**:
   * Open Android Studio and select **Open**.
   * Navigate to the cloned `CampusApp` directory and open it.

3. **Build & Run**:
   * Let Gradle sync dependencies.
   * Select your target device/emulator and click the green **Run (▶)** button.

---

## 🎨 Theme Preview

| Light Mode ☀️ | Dark Slate Mode 🌙 |
| :---: | :---: |
| Crisp White & Campus Blue (`#1976D2`) | Deep Midnight Slate (`#0F172A`) |
| Emerald & Rose Badges | Dark Emerald & Dark Crimson Badges |

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome! Feel free to check the [issues page](https://github.com/your-username/Campus-App/issues).

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📄 License

Distributed under the MIT License. See `LICENSE` for more information.