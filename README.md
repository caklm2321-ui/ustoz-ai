# Ustoz-Tuzatuvchi — Native Android (Kotlin + Jetpack Compose)

**"Tashlama — Tuzat! Hamyoning va tabiatni asra."**

Ustoz-Tuzatuvchi is a native Android eco-tech repair assistant built with **Kotlin** and **Jetpack Compose (Material 3)**.

## Features
- **Live Eco-Impact Header**: Real-time counters for repaired items, prevented waste (kg/tons), money saved (UZS), and user Eco-Points.
- **Step 1 — Broken Item Input**: Capture a photo with the camera (`FileProvider`), pick an image via the zero-permission Android Photo Picker, select one of 3 live demo samples, or describe the fault using quick chips and category selection.
- **Step 2 — Eco-Economic Diagnosis**: Animated scanning view followed by fault diagnosis, severity badge, new vs. repair price comparison, net savings percentage, waste & CO₂ savings (with tree-equivalence), and Eco-Points level progression.
- **Step 3 — Repair Solutions**:
  - **Ustaga yuborish**: Region selector (`Qo‘qon`, `Farg‘ona`, `Marg‘ilon`, `Toshkent`, `Namangan`, `Andijon`, `Samarqand`), 3 verified local specialists with ratings, distance, warranty, estimated price, and interactive order confirmation modal.
  - **O‘zim tuzataman**: Safety warnings, 3-step repair guide, and required tools checklist.

## Build
- Kotlin + Jetpack Compose, Gradle Kotlin DSL
- Run `./gradlew assembleDebug` to build the debug APK.
