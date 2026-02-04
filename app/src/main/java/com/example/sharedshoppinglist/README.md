# Shared Shopping List — Firebase Realtime Database App

## Course Information
**Course:** Native Mobile Development (NMR 2215)  
**Assignment:** Assignment 8 — Firebase & App Integration  
**Academic Year:** 2025–2026

---

## Project Description
This Android application demonstrates integration with **Firebase Authentication** and **Firebase Realtime Database**.

The app allows users to manage a shopping list with full **CRUD functionality** (Create, Read, Update, Delete).  
All data changes are synchronized in **real time** using Firebase listeners, without manual refresh.

Anonymous authentication is used. Each authenticated user interacts with Firebase through the Firebase SDK.

---

## Technologies Used
- Kotlin
- Android Studio
- Jetpack Compose
- Firebase Authentication (Anonymous)
- Firebase Realtime Database

---

## Firebase Setup
1. Firebase project created in Firebase Console
2. Android application registered in Firebase
3. `google-services.json` added to the project
4. Firebase SDK connected using Firebase BOM
5. Firebase Realtime Database enabled
6. Anonymous Authentication enabled

---

## Data Model (Realtime Database)

```json
{
  "items": {
    "uid": {
      "itemId": {
        "id": "itemId",
        "title": "Milk",
        "createdAt": 1706970000,
        "createdBy": "uid"
      }
    }
  }
}


## Firebase security rules:

{
  "rules": {
    "items": {
      "$uid": {
        ".read": "auth != null && auth.uid === $uid",
        ".write": "auth != null && auth.uid === $uid"
      }
    }
  }
}
