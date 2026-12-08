# 🎓 Campus Lost & Found App

[![Android](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/)
[![Language](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
[![UI Toolkit](https://img.shields.io/badge/UI-Material%203-757575?style=for-the-badge&logo=materialdesign&logoColor=white)](https://m3.material.io/)
[![Theme](https://img.shields.io/badge/Theme-Adaptive%20Slate%20Dark%2F%20Light-0F172A?style=for-the-badge)](https://developer.android.com/guide/topics/ui/look-and-feel/darktheme)

A modern, clean, and intuitive native Android application designed to help university students and faculty report, locate, and claim lost items across campus.

---

## 🌟 Key Features

* **⚡ Splash Screen**: Smooth timed transition with custom logo animation.
* **🔐 Authentication System**:
  * **Login Screen**: Secure user sign-in with input validation.
  * **Registration Screen**: Simple onboarding with Full Name, Email, Password, and Confirm Password verification.
  * **Password Recovery**: Password recovery workflow with email pattern validation (`Patterns.EMAIL_ADDRESS`), simulated 1.5s server dispatch delay (`ProgressBar`), and confirmation dialog.
* **📊 Interactive Campus Dashboard**:
  * **Top Toolbar & Menu**: Material Toolbar featuring white 3-Dots Options Menu (*Settings*, *About*, *Logout*).
  * **Quick Action Cards**: Fast access to *Report Lost Item* and *Submit Found Item*.
  * **Search Bar**: Instant item searching across campus locations.
  * **RecyclerView Item Feed**: Dynamic feed rendering of campus items using `ItemAdapter` and `Item` model with status badges (`FOUND` in emerald, `LOST` in rose).
  * **Interactive Floating Actions**: Clicking or long-pressing individual feed items opens an interactive menu (*Edit Item*, *Delete Item*, *View Details*).
* **🎨 Modern Slate UI & Adaptive Dark Mode**:
  * Native Material 3 styling with custom shape drawables.
  * Adaptive **Light Mode** (Crisp Off-White `#F8FAFC`) and **Night Mode** (Deep Slate `#0F172A`).
  * Full Edge-to-Edge window insets handling preserving horizontal density padding.

---

## 🛠 Tech Stack & Dependencies

* **Language**: Java 17+
* **Min SDK**: 24 (Android 7.0 Nougat)
* **Target SDK**: 34 / 35 (Android 14 / 15)
* **Architecture**: Android Activity & Adapter Architecture (`RecyclerView`)
* **UI Components**: `ConstraintLayout`, `ScrollView`, `RecyclerView`, `MaterialToolbar`
* **Theme System**: Material 3 `DayNight` with semantic color tokens (`values` & `values-night`)

---

## 📁 Project Structure

```
CampusApp/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/campus_app/
│   │       │   ├── adapters/
│   │       │   │   └── ItemAdapter.java       # RecyclerView Adapter with Floating Item Menu
│   │       │   ├── models/
│   │       │   │   └── Item.java              # Lost/Found Item Data Model
│   │       │   ├── SplashActivity.java        # Initial Splash Screen
│   │       │   ├── LoginActivity.java         # User Authentication
│   │       │   ├── RegisterActivity.java      # New Account Registration
│   │       │   ├── ForgotPassword.java        # Password Recovery & Simulation
│   │       │   └── DashboardActivity.java     # Campus Hub, Toolbar & Options Menu
│   │       └── res/
│   │           ├── drawable/                  # Custom Card & Input Drawables
│   │           ├── layout/                    # Screen Layouts & item_lost_found.xml
│   │           ├── menu/                      # dashboard_options.xml Menu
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

## 🎨 Theme Matrix

| Component | Light Mode ☀️ | Dark Slate Mode 🌙 |
| :--- | :--- | :--- |
| **Window Background** | `#F8FAFC` (Slate 50) | `#0F172A` (Deep Slate 900) |
| **Card Surface** | `#FFFFFF` (Pure White) | `#1E293B` (Elevated Slate 800) |
| **Primary Accent** | `#1976D2` (Campus Blue) | `#38BDF8` (Sky Blue 400) |
| **Status Badges** | Emerald (`FOUND`) / Rose (`LOST`) | Dark Emerald / Dark Crimson |

---

## 📄 License

Distributed under the MIT License. See `LICENSE` for more information.