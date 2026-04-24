# Personal Finance Manager — Ani Iromashvili

## Project Overview
An Android application built with Kotlin featuring two Fragments for financial data input and result display.

## Structure
```
app/src/main/
├── java/com/ai/personalfinancemanager/
│   ├── MainActivity.kt          — hosts the fragment container
│   ├── InputFragment.kt         — Fragment A: salary/rent/meals input
│   ├── ResultFragment.kt        — Fragment B: calculations display
│   ├── FinanceModel.kt          — data class
│   └── FinanceManager.kt        — all calculation logic
└── res/
    ├── layout/
    │   ├── ai_activity_main.xml
    │   ├── ai_fragment_input.xml
    │   └── ai_fragment_result.xml
    ├── values/
    │   ├── colors.xml
    │   ├── strings.xml
    │   └── themes.xml
    └── drawable/
        ├── ai_edit_text_bg.xml
        └── ai_button_bg.xml
```

## Individual Formula
- Last name: **Iromashvili** → 11 letters
- Birth month: **October** → 10
- **savingsPercent = 11 + 10 = 21%**

## ID Naming Convention
All XML component IDs use the `ai_` prefix (initials: Ani Iromashvili).
Examples: `ai_input_fragment_container`, `ai_edit_salary`, `ai_btn_calculate`

## Data Transfer
Fragment A → Fragment B via **Bundle + Arguments** (passed at fragment creation via `resultFragment.arguments = bundle`).

## Visual Validation
- Salary ≥ total expenses → all result text shown in **green**
- Salary < total expenses → all result text shown in **red**

## Setup
1. Open in Android Studio (Hedgehog or newer)
2. Sync Gradle
3. Run on emulator or device (minSdk 24)
