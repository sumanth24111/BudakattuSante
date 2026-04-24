# 🌿 Budakattu Sante — Forest-to-Home Tribal Marketplace

<p align="center">
  <b>ಬುಡಕಟ್ಟು-ಸಂತೆ | Connecting Tribal Forests to Urban Homes</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-green?style=flat-square&logo=android"/>
  <img src="https://img.shields.io/badge/Language-Kotlin-blue?style=flat-square&logo=kotlin"/>
  <img src="https://img.shields.io/badge/UI-Jetpack%20Compose-orange?style=flat-square"/>
  <img src="https://img.shields.io/badge/Database-Room%20DB-purple?style=flat-square"/>
  <img src="https://img.shields.io/badge/Cloud-Firebase-yellow?style=flat-square&logo=firebase"/>
  <img src="https://img.shields.io/badge/Architecture-MVVM-red?style=flat-square"/>
  <img src="https://img.shields.io/badge/Min%20SDK-API%2026-lightgrey?style=flat-square"/>
</p>

---

## 📖 About

**Budakattu Sante** (ಬುಡಕಟ್ಟು-ಸಂತೆ, meaning *Tribal Market* in Kannada) is an offline-first
Android marketplace that eliminates middlemen exploitation of tribal artisans in Karnataka's
Western Ghats by enabling direct digital commerce between **Cooperative Leaders** and
**Urban Buyers**.

Tribal families producing wild honey, bamboo crafts, herbal oils, and medicinal herbs are
routinely underpaid by middlemen — often below Government-mandated Minimum Support Prices
(MSP). Budakattu Sante solves this by giving cooperatives a direct digital channel to urban
buyers with full supply chain transparency.

---

## 🎯 Key Features

### 👥 Role-Based Access
| Feature | Buyer | Leader |
|---|---|---|
| Browse Forest Catalog | ✅ | ✅ |
| Place Pre-Orders | ✅ | ❌ |
| View My Orders | ✅ | ❌ |
| View All Orders | ❌ | ✅ |
| Accept / Reject Orders | ❌ | ✅ |
| Add Supply Logs | ❌ | ✅ |
| View MSP Prices | ✅ | ✅ |

### 🌾 Forest Product Catalog
- Products derived from supply log entries
- Category filter chips — Wild Honey, Bamboo Crafts, Herbal Oils, Forest Fruits
- Bilingual Kannada and English text search
- Stock availability chips with colour coding
- MSP price badge on each product card

### 📦 Pre-Order System
- Real-time stock limit enforcement
- 10-digit phone validation with country code
- Address validation requiring house number
- Order navigates to My Orders on confirmation

### 🏘️ Supply Log Module
- Record tribal family supply batches offline
- Auto-generated batch numbers (BATCH-timestamp)
- Real-time total payment calculation
- Payment status tracking — Pending → Paid
- Edit and delete with confirmation dialogs

### 🔄 Offline-First Architecture
- All data saved to Room DB immediately
- Offline badge shown on unsynced records
- WorkManager syncs to Firestore every 15 min
- NetworkMonitor drives offline banner across all screens

### 💰 MSP Information
- 12 Karnataka TRIFED forest products
- Government price disclaimer banner
- Searchable product list

---

## 🛠️ Tech Stack

| Component | Technology |
|---|---|
| Language | Kotlin 1.9.24 |
| UI Framework | Jetpack Compose BOM 2024.05.00 |
| Architecture | MVVM + Repository Pattern |
| Local DB | Room Database 2.6.1 |
| Cloud DB | Firebase Firestore (asia-south1) |
| Auth | Firebase Authentication |
| DI | Hilt (Dagger) 2.51.1 |
| Background Sync | WorkManager 2.9.0 |
| Async | Kotlin Coroutines + StateFlow |
| Image Loading | Coil 2.6.0 |
| Min SDK | API 26 (Android 8.0) |
| Target SDK | API 34 (Android 14) |

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────┐
│           VIEW LAYER                    │
│  Jetpack Compose Screens + Navigation   │
└────────────────┬────────────────────────┘
                 │ StateFlow / Events
┌────────────────▼────────────────────────┐
│         VIEWMODEL LAYER                 │
│  CatalogVM · PreOrderVM · SupplyLogVM   │
│  AuthVM · MspVM · ProfileVM             │
└────────────────┬────────────────────────┘
                 │ suspend functions
┌────────────────▼────────────────────────┐
│         REPOSITORY LAYER                │
│  ProductRepo · PreOrderRepo             │
│  SupplyLogRepo                          │
└──────┬─────────────────────┬────────────┘
       │                     │
┌──────▼──────┐    ┌─────────▼──────────┐
│  ROOM DB    │    │  FIREBASE CLOUD     │
│  5 Entities │◄──►│  Firestore + Auth   │
│  5 DAOs     │    │  WorkManager Sync   │
└─────────────┘    └────────────────────┘
```

---

## 📁 Project Structure

```
app/src/main/java/com/budakattusante/
├── data/
│   ├── local/
│   │   ├── dao/          # Room DAO interfaces
│   │   ├── entity/       # Room Entity classes
│   │   └── mapper/       # Entity ↔ Domain mappers
│   └── repository/       # Repository implementations
├── domain/
│   └── model/            # Domain model classes
├── presentation/
│   ├── ui/
│   │   ├── auth/         # Login & Signup screens
│   │   ├── catalog/      # Product catalog screens
│   │   ├── preorder/     # Pre-order & Orders screens
│   │   ├── supplylog/    # Supply log screens
│   │   ├── msp/          # MSP info screen
│   │   ├── profile/      # Profile screen
│   │   ├── home/         # Home screen
│   │   └── theme/        # Colors, typography, theme
│   └── viewmodel/        # All ViewModels
└── di/                   # Hilt modules
```

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog 2023.1 or above
- JDK 17
- Android device or emulator API 26+
- Firebase project with Firestore and Authentication enabled

### Setup

**1. Clone the repository**
```bash
git clone https://github.com/yourusername/BudakattuSante.git
cd BudakattuSante
```

**2. Add Firebase config**
```
Place your google-services.json in app/ directory
```

**3. Firebase Setup**
- Enable **Email/Password** Authentication
- Create Firestore database in `asia-south1`
- Set rules to `allow read, write: if true` for development

**4. Build and Run**
```bash
# Open in Android Studio and click ▶ Run
# Or via command line:
./gradlew assembleDebug
```

**5. Clear app data if schema errors occur**
```bash
adb shell pm clear com.budakattusante
```

---

## 🎨 Theme

| Color | Hex | Usage |
|---|---|---|
| Forest Green | `#2D6A4F` | Primary, buttons, selected nav |
| Earth Brown | `#6B3A2A` | Secondary accents |
| Bamboo Gold | `#D4A017` | Highlights, MSP prices |
| Terracotta Red | `#C1440E` | Errors, cancel, reject |
| Honey Amber | `#E07B39` | Pending status, low stock |
| Parchment | `#FDF6EC` | Background |

---

## 📱 Screens

| Screen | Description |
|---|---|
| Auth Screen | Login / Signup with role selector cards |
| Home Screen | Forest green hero banner with navigation cards |
| Catalog Screen | Product grid with filters and Kannada search |
| Product Detail | Price, MSP, stock, family supply info |
| Pre-Order Screen | Quantity stepper, phone, address validation |
| My Orders | Buyer orders with cancel option |
| All Orders | Leader view with accept/reject buttons |
| Supply Log | Family batch entries with payment tracking |
| MSP Info | Government price list with disclaimer |
| Profile | Role badge, edit name, logout |

---

## 🔥 Firebase Collections

| Collection | Description |
|---|---|
| `users` | User profiles with name, email, role, cooperative |
| `forest_products` | Product listings synced from supply logs |
| `pre_orders` | Buyer pre-orders with status and rejection reason |
| `supply_logs` | Tribal family supply batches with payment status |

---

## 👨‍💻 Developer

**Narisetty Sumanth**
USN: 1AM22CS121
Department of Computer Science and Engineering
AMC Engineering College, Bengaluru

Internship: MindMatrix Industry Readiness Programme
Project: Budakattu Sante — Forest-to-Home Tribal Marketplace

---

## 📄 License

This project was developed as part of the MindMatrix Industry Readiness Programme internship
for academic submission to Visvesvaraya Technological University (VTU).

---

<p align="center">
  Made with ❤️ for Karnataka's tribal communities 🌿
</p>
