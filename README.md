# Kashta-Kala (ಕಾಷ್ಟ ಕಲಾ) 🪚🪑

**Kashta-Kala** (meaning "Wood Art") is a premium Android application designed specifically for Indian carpenters and furniture artisans. It combines traditional craftsmanship with modern AI technology to help artisans manage their business, showcase their work, and get expert advice.

![App Icon](app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml) <!-- Placeholder for icon reference -->

## ✨ Key Features

- **🤖 Kala AI Assistant**: A dedicated AI expert that speaks English and Kannada. Ask Kala about wood selection, cost estimations, design tips, or technical advice.
- **🖼️ Furniture Catalog**: Browse through a curated collection of modern and traditional furniture designs (Beds, Sofas, Kitchens, etc.) with AI-powered style tagging.
- **📊 Wood Estimator**: Quickly calculate the amount of wood (in cubic feet) needed for projects based on length, width, and thickness.
- **📜 Professional Quotes**: Build detailed cost estimates for customers, including materials, labor, and profit margins. Export them as professional summaries.
- **💼 Digital Portfolio**: Showcase your best work with "Before & After" photos, material details, and completion times.
- **🛠️ Artisan Tools**: Access handy utilities like the "Kala Converter" for site measurements and volume calculations.

## 🚀 Tech Stack

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose) (100% Modern UI)
- **Architecture**: MVVM with Clean Architecture principles
- **Dependency Injection**: [Hilt](https://developer.android.com/training/dependency-injection/hilt-android)
- **Database**: [Room](https://developer.android.com/training/data-storage/room) (Local persistence for offline use)
- **AI Engine**: [Google Gemini AI](https://ai.google.dev/) (via Google Generative AI SDK)
- **Image Loading**: [Coil 3](https://coil-kt.github.io/coil/)
- **Navigation**: [Jetpack Navigation Compose](https://developer.android.com/jetpack/compose/navigation)

## 🛠️ Installation & Setup

1. **Clone the repository**:
   ```bash
   git clone https://github.com/your-repo/kashta-kala.git
   ```
2. **Open in Android Studio**:
   Use **Android Studio Jellyfish** or newer.
3. **API Key Setup**:
   The app uses Gemini AI. Ensure the API key in `AppModule.kt` is valid or replace it with your own from [Google AI Studio](https://aistudio.google.com/).
4. **Build & Run**:
   Sync Gradle and run the app on an emulator or physical device (API 26+).

## 📂 Project Structure

```text
app/src/main/java/com/example/kashtakala/
├── data/               # Data layer (Room DB, Entities, Daos, Repositories)
├── di/                 # Dependency Injection (Hilt Modules)
├── ui/                 # UI layer (Screens, ViewModels, Theme)
│   ├── catalog/        # Furniture Catalog screens
│   ├── chat/           # Kala AI Assistant screens
│   ├── estimator/      # Wood calculation tools
│   ├── home/           # Main navigation and home structure
│   ├── portfolio/      # Project showcase screens
│   ├── profile/        # User profile and settings
│   └── quotes/         # Quote builder and preview
└── util/               # Helper classes and extensions
```

## 🎨 Design Philosophy

Kashta-Kala uses a **premium wood-themed design system**. We use warm browns (`#3E2723`), amber accents (`#FFB300`), and clean typography to reflect the professional and artisanal nature of the carpentry trade.

---
*Crafted with ❤️ for the Artisan Community.*
