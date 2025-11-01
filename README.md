<div align="center">

# 🍔 Foodi

**Real-Time Food Delivery App**

[![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com)
[![Firebase](https://img.shields.io/badge/Firebase-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)](https://firebase.google.com)
[![Supabase](https://img.shields.io/badge/Supabase-3ECF8E?style=for-the-badge&logo=supabase&logoColor=white)](https://supabase.com)

*Food delivery platform with multi-backend architecture, real-time updates, and offline-first design*

</div>

---

## 🎯 What is Foodi?

Production-ready food delivery app demonstrating modern Android development. Built with MVVM architecture, Firebase for real-time restaurant data, Supabase for order management, and Room Database for offline support.

**Key Features:**
- 🔥 Real-time restaurant & menu updates (Firebase Firestore)
- 🔐 Secure authentication (Firebase Auth + Supabase)
- 💾 Offline-first with Room Database + smart caching
- 📱 Modern UI (RecyclerView, Material Design, Glide)
- ⚡ Optimized performance (Kotlin Coroutines)

---

## ✨ Core Features

| Feature | Details |
|---------|---------|
| **Restaurant Discovery** | Browse with live Firestore updates. Works offline via Room cache. |
| **Menu Browsing** | Real-time items & prices. Instant availability updates across devices. |
| **Order Management** | Create locally, sync with Supabase. Track in real-time. |
| **Authentication** | Firebase Auth (email/password) + Supabase profile management. |
| **Offline Support** | All data cached locally. Works seamlessly without internet. |
| **UI/UX** | RecyclerView optimization, Material Design 3, Glide image loading. |

---

## 🏗️ Architecture

**MVVM + Repository Pattern**

```
UI (RecyclerView + Material Design)
    ↓
ViewModel (State + Business Logic)
    ↓
Repository (Data Abstraction)
    ↓
Firebase  |  Supabase  |  Room DB
```

**Three-Backend Strategy:**
- **Firebase Firestore** — Real-time restaurant/menu sync
- **Supabase** — Order queries and user history
- **Room Database** — Local cache, offline-first support

---

## 💻 Tech Stack

**Frontend:** Kotlin · RecyclerView · Material Design 3 · Glide  
**Backend:** Firebase Auth · Firestore · Supabase  
**Local:** Room Database · SharedPreferences  
**Networking:** Retrofit · OkHttp · Coroutines

---

## 🚀 Quick Start

```bash
git clone https://github.com/MahammadMobin/Foodi-Food_Delivery_Application.git
cd Foodi

# Add google-services.json to app/
# Add Supabase credentials to local.properties

./gradlew build
```

---

## 🔄 How It Works

**Discovery:** App launches → Displays cached restaurants → Fetches latest from Firestore → Updates UI in background

**Ordering:** Create order → Save to Room instantly → Upload to Supabase when online → Auto-sync on connection

**Updates:** Firestore detects changes → Listeners trigger → ViewModel updates → UI refreshes automatically

---

## 🌱 Roadmap

- Real-time order tracking with maps
- Payment gateway integration
- Push notifications
- Review & rating system
- Dark mode support

---

## 👨‍💻 Developer

**MD MOBIN** | Android Developer

📧 [osmanfarukmobin@gmail.com](mailto:osmanfarukmobin@gmail.com)  
🔗 [LinkedIn](https://www.linkedin.com/in/mahammad-osman-faruk-mobin-9a677a267/) · [GitHub](https://github.com/MahammadMobin)

---

<div align="center">

**⭐ Star if helpful!**  
*Built with Kotlin, Firebase & Supabase*

</div>
