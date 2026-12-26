<p align="center">
  <img src="screenshots/app_icon_preview.png" width="96" alt="Diet Plan App Icon" />
</p>

<h1 align="center">Diet Plan App</h1>

A modern Material 3 Android app for structured 7-day Indian **Weight Gain** and **Weight Loss** meal plans, live BMI calculation, hydration tracking, and daily meal progress.

![Diet Plan App Showcase](screenshots/00_all_activities_showcase.png)

## Features

- **Material 3 Botanical Wellness UI** with full **Light & Dark Mode** support.
- **2-Step Onboarding & Profile Persistence** (`SharedPreferences`) for name, gender, age, height, weight, and phone number.
- **Live BMI Calculator** with automatic category status (`Underweight`, `Healthy`, `Overweight`, `Obese`).
- **Dual 7-Day Indian Diet Tracks**:
  - **Weight Gain Plan** (`DAY1`–`DAY7`): ~2,600 kcal/day calorie-surplus schedule.
  - **Weight Loss Plan** (`DAYY1`–`DAYY7`): ~1,415 kcal/day balanced calorie-deficit schedule.
- **Daily Meal Breakdown & Macros**: Breakfast, Lunch, Evening Snack, and Dinner with estimated calories, protein, carbs, fats, and daily nutrition tips.
- **Interactive Progress Tracking**: Check off completed meals per day and monitor 7-day plan completion directly from the dashboard.
- **Hydration Tracker**: Interactive 8-glass daily water tracker saved per plan and day.
- **Quick Day Navigation**: Switch directly between Previous and Next days from any meal detail screen.

## Screenshots

| Onboarding | Personal Details | Body Metrics & BMI | Dashboard |
| :---: | :---: | :---: | :---: |
| ![MainActivity](screenshots/01_main_activity.png) | ![Login1](screenshots/02_login1.png) | ![Log2](screenshots/03_log2.png) | ![Dashboard](screenshots/04_main_activity3.png) |

| Weight Gain Hub | Weight Loss Hub | Gain Day Detail | Loss Day Detail |
| :---: | :---: | :---: | :---: |
| ![Weight Gain](screenshots/05_main_activity4.png) | ![Weight Loss](screenshots/06_main_activity5.png) | ![Day 1 Gain](screenshots/07_day1_gain.png) | ![Day 1 Loss](screenshots/08_dayy1_loss.png) |

## Tech Stack

- **Language:** Java (Android SDK)
- **UI:** XML Layouts, Material 3 Components (`material:1.14.0`), `ConstraintLayout`, Vector Drawables
- **Storage:** `SharedPreferences` (local persistence)
- **Build:** Gradle `9.6.0` · AGP `9.2.1` · `compileSdk 36` · `minSdk 24`

## Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/tejasdhakate62-dev/Diet_Plan_App.git
   ```
2. Open the project in **Android Studio** and sync Gradle.
3. Run on an Android device or emulator (API 24+).
