<p align="center">
  <img src="docs/hero.svg" alt="Tip Calculator: on the phone the bill 1234 is typed, the tip slider moves from 15 to 20 percent, Round up tip is switched on and Split between goes from 1 to 3; Calculate runs the Kotlin functions beside it — calculateTip gives 246.80, rounded up to 247.00; calculateTotal gives 1481.00; toCurrencyString formats it; splitBill with a lambda gives 493.67 each" width="100%">
</p>

<div align="center">

[![Platform](https://img.shields.io/badge/Platform-Android_7.0+-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.2-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-Material_3-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Roadmap](https://img.shields.io/badge/Kotlin_Roadmap-Step_2-F4B400?style=for-the-badge)](https://github.com/atanucsejgec/Kotlin_Road_Map)
[![License: MIT](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)](LICENSE)

**💰 Tip Calculator: enter a bill, pick a tip, round it up and split it — a small Jetpack Compose app that teaches Kotlin functions**

<a href="https://drive.google.com/file/d/161SHymjT60EdHjnSRI4me-9v-Ks0bQgk/view?usp=sharing"><img src="docs/download.svg" alt="Download the Android APK" width="222"></a>

[📲 Download APK](https://drive.google.com/file/d/161SHymjT60EdHjnSRI4me-9v-Ks0bQgk/view?usp=sharing) • [🗺️ Kotlin Roadmap](https://github.com/atanucsejgec/Kotlin_Road_Map) • [🐛 Report Bug](https://github.com/atanucsejgec/Tip_Calculator/issues/new) • [💡 Request Feature](https://github.com/atanucsejgec/Tip_Calculator/issues/new)

</div>

---

## 📱 Screenshots

<div align="center">

<table>
  <tr>
    <td align="center"><b>Calculator</b></td>
    <td align="center"><b>Result</b></td>
  </tr>
  <tr>
    <td><img width="300" alt="Tip Calculator screen" src="https://github.com/user-attachments/assets/36f3acd0-5d6c-42d8-a40e-b43f62a8fbf6"/></td>
    <td><img width="300" alt="Tip Calculator result" src="https://github.com/user-attachments/assets/59fc4dd6-198f-46e7-9710-0a8b35bbcb76"/></td>
  </tr>
</table>

</div>

---

## ✨ Features

### 🧾 From the bill to each person's share

<p align="center"><img src="docs/receipt.svg" alt="The tip on a ₹1234 bill at each slider stop from 0 to 30 percent with its rounded-up value, and a receipt for 20 percent rounded up and split three ways: ₹1481.00 total, ₹493.67 each" width="100%"></p>

### 📚 Kotlin functions, five ways

<p align="center"><img src="docs/concepts.svg" alt="Six Kotlin concepts with their line from MainActivity.kt: default parameters, named arguments, single-expression function, extension function, higher-order function with a lambda, and the Elvis operator" width="100%"></p>

### 🧰 In detail

| Feature | What it does |
|---|---|
| 💵 **Bill** | Type any amount; an empty or invalid bill counts as ₹0 |
| 🎚️ **Tip slider** | 0 % to 30 % in steps of 5 (starts at 15 %) |
| ⬆️ **Round up** | A switch that rounds the tip up to the next whole rupee (`ceil`) |
| 👥 **Split** | − and + buttons; never below 1 person |
| 🧾 **Result** | Tip, total and the amount per person, in ₹ with two decimals |
| 🎨 **Compose UI** | One screen in Jetpack Compose with Material 3 — no XML layouts |

---

## 📲 Download & Install

1. Tap **[Download APK](https://drive.google.com/file/d/161SHymjT60EdHjnSRI4me-9v-Ks0bQgk/view?usp=sharing)** on your Android phone (Android 7.0 or newer)
2. Open the downloaded `Tip Calculator.apk`
3. The first time, Android asks to allow installing from this source — tap **Settings → Allow**, then **Install**

---

## 🛠️ Build from Source

**Prerequisites:** Android Studio (recent), JDK 11+, Android SDK 36.

```bash
git clone https://github.com/atanucsejgec/Tip_Calculator.git
cd Tip_Calculator
./gradlew assembleDebug     # APK in app/build/outputs/apk/debug/
./gradlew installDebug      # or install on a connected phone / emulator
```

Or open the folder in Android Studio and press **Run ▶**.

---

## 🚀 How to Use

1. Type the **Bill Amount**
2. Drag the **Tip** slider
3. Switch **Round up tip?** on if you want a whole-rupee tip
4. Set **Split between** with − and +
5. Tap **Calculate**

---

## 🏗️ Tech Stack

<div align="center">

[![My Skills](https://skillicons.dev/icons?i=kotlin,androidstudio,gradle&theme=dark)](https://skillicons.dev)

</div>

| | |
|---|---|
| **Language** | Kotlin 2.2 |
| **UI** | Jetpack Compose (BOM 2026.02.01), Material 3 — Slider, Switch, Button |
| **Build** | Gradle (Kotlin DSL), AGP 9.1 |
| **SDK** | min 24 (Android 7.0) · target 36 |

---

## 🏛️ Architecture

```mermaid
flowchart LR
    I[Bill · tip % · round up · split] --> C[Calculate]
    C --> T[calculateTip<br/>default + named args]
    T --> S[calculateTotal<br/>single expression]
    S --> F[toCurrencyString<br/>extension]
    S --> P[splitBill + lambda<br/>higher-order]
    F --> R[result state] --> UI[Text recomposes]
    P --> R
```

---

## 📁 Project Structure

```text
Tip_Calculator/
├── app/src/main/java/com/apk/tipcalculator/
│   ├── MainActivity.kt          # calculateTip · calculateTotal · toCurrencyString · splitBill · TipCalculatorScreen()
│   └── ui/theme/                # Color.kt · Theme.kt · Type.kt
├── app/src/test/…               # unit test template
├── app/src/androidTest/…        # instrumented test template
├── gradle/libs.versions.toml    # versions
├── LICENSE
└── docs/                        # README pictures (animated SVG)
```

---

## 📚 Key Concepts Learned

> 💡 This project was built as a **hands-on Kotlin learning showcase**.
> Every function in the code teaches a specific Kotlin concept.

---

### 🔧 1. Functions with Default Parameters

```kotlin
fun calculateTip(
    billAmount: Double,
    tipPercent: Double = 15.0,  // default parameter
    roundUp: Boolean = false    // default parameter
): Double {
    var tip = billAmount * (tipPercent / 100.0)
    if (roundUp) {
        tip = kotlin.math.ceil(tip)
    }
    return tip
}
```

| Parameter | Default | Meaning |
|---|---|---|
| `tipPercent` | `15.0` | Standard tip if user doesn't specify |
| `roundUp` | `false` | No rounding unless explicitly requested |

> ✅ Default parameters remove the need for multiple overloaded functions.

---

### ⚡ 2. Single-Expression Function (One-Liner)

```kotlin
fun calculateTotal(bill: Double, tip: Double): Double = bill + tip
```

- No `{}` body needed — the result is the expression itself
- Cleaner, more readable for simple calculations
- Equivalent to writing `return bill + tip` in a full function body

---

### 🔗 3. Extension Function — Adds Method to Existing Class

```kotlin
fun Double.toCurrencyString(): String = "₹${String.format("%.2f", this)}"
```

| Usage | Result |
|---|---|
| `25.5.toCurrencyString()` | `$25.50` |
| `100.0.toCurrencyString()` | `$100.00` |
| `0.333.toCurrencyString()` | `$0.33` |

> ✅ Extension functions let you add methods to existing types without modifying them.

---

### 🏗️ 4. Higher-Order Function — Function as Parameter

```kotlin
fun splitBill(
    total: Double,
    numberOfPeople: Int,
    formatter: (Double) -> String  // Lambda parameter
): String {
    val perPerson = total / numberOfPeople
    return formatter(perPerson)    // Call the passed function
}
```

**Usage with Lambda:**
```kotlin
val perPerson = splitBill(total, splitCount) { amount ->
    amount.toCurrencyString()  // extension function inside lambda
}
```

| Concept | What It Means |
|---|---|
| `(Double) -> String` | A function that takes a Double and returns a String |
| `{ amount -> ... }` | Lambda expression passed as the formatter argument |
| Flexibility | Caller decides how to format — function stays generic |

---

### 📝 5. Named Arguments — Clearer Function Calls

```kotlin
val tip = calculateTip(
    billAmount = bill,
    tipPercent = tipPercent.toDouble(),
    roundUp = roundUp
)
```

- Makes the call **self-documenting** — no need to check function signature
- **Order doesn't matter** when using named arguments
- Reduces bugs from accidentally swapping argument positions

---

### 🔄 6. Compose State — `remember` + `mutableStateOf`

```kotlin
var billInput   by remember { mutableStateOf("") }
var tipPercent  by remember { mutableStateOf(15f) }
var roundUp     by remember { mutableStateOf(false) }
var splitCount  by remember { mutableStateOf(1) }
var result      by remember { mutableStateOf("") }
```

| API | Role |
|---|---|
| `mutableStateOf()` | Creates a reactive state holder — UI auto-updates on change |
| `remember {}` | Keeps state alive across recompositions |
| `by` (delegation) | Write `tipPercent = 20f` instead of `tipPercent.value = 20f` |

```
User moves Slider
    → onValueChange fires
        → mutableStateOf updates tipPercent
            → Compose detects state change
                → UI recomposes automatically
                    → New percentage displayed ✅
```

---

### 🔁 7. Recomposition Flow — How It All Works Together

```mermaid
graph TD
    A[👤 User Enters Bill Amount] --> B[onValueChange fires]
    B --> C[mutableStateOf updates billInput]
    C --> D[Compose detects State change]
    D --> E[TipCalculatorScreen Recomposes]
    E --> F[TextField re-renders with new value ✅]

    G[🎚️ User Moves Tip Slider] --> H[tipPercent State updates]
    H --> I[Tip percentage text recomposes]

    J[🔘 User Clicks Calculate] --> K[Button onClick lambda executes]
    K --> L[calculateTip called with named args]
    L --> M[calculateTotal called]
    M --> N[toCurrencyString extension used]
    N --> O[splitBill called with lambda formatter]
    O --> P[result State updated]
    P --> Q[Text composable recomposes]
    Q --> R[🧮 Result displayed on screen ✅]
```

---

### 📊 8. Summary — All Concepts at a Glance

| # | Concept | Where Used in Code |
|---|---|---|
| 1 | Default Parameters | `calculateTip(tipPercent = 15.0, roundUp = false)` |
| 2 | Single-Expression Function | `fun calculateTotal(...): Double = bill + tip` |
| 3 | Extension Function | `fun Double.toCurrencyString()` |
| 4 | Higher-Order Function | `fun splitBill(..., formatter: (Double) -> String)` |
| 5 | Named Arguments | `calculateTip(billAmount = bill, tipPercent = ...)` |
| 6 | `remember` + `mutableStateOf` | All 5 state variables in `TipCalculatorScreen` |
| 7 | Lambda Expression | `splitBill(total, splitCount) { amount -> ... }` |
| 8 | Recomposition Flow | Auto UI refresh triggered by any state change |

---

## ❓ FAQ

**Which currency does it use?**
Rupees (₹) — the format is set in `toCurrencyString()`.

**Is it on the Play Store?**
Not yet — install the APK above.

**What came before and after this app?**
It's step 2 of the [Kotlin Roadmap](https://github.com/atanucsejgec/Kotlin_Road_Map): after [Age Calculator](https://github.com/atanucsejgec/AgeCalculator), before [Student Grade Tracker](https://github.com/atanucsejgec/Student_Grade_Tracker).

---

## 👨‍💻 Developer

<div align="center">

**Atanu Biswas**

[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/atanucsejgec)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/atanu-biswas-58aa0b28b/)
[![Instagram](https://img.shields.io/badge/Instagram-E4405F?style=for-the-badge&logo=instagram&logoColor=white)](https://www.instagram.com/atanubiswas7450/)

</div>

---

## 👥 Contributors

<div align="center">

[![Contributors](https://contrib.rocks/image?repo=atanucsejgec/Tip_Calculator)](https://github.com/atanucsejgec/Tip_Calculator/graphs/contributors)

</div>

---

## 📄 License

Released under the [MIT License](LICENSE).

---

## 🙏 Acknowledgements

* [Jetpack Compose](https://developer.android.com/jetpack/compose) and [Material 3](https://m3.material.io/) (Apache 2.0)
* The Android robot in the download button is created and shared by Google (CC BY 3.0)

---

<div align="center">

⭐ If this split the bill nicely, please star the repository! ⭐

[📲 Download APK](https://drive.google.com/file/d/161SHymjT60EdHjnSRI4me-9v-Ks0bQgk/view?usp=sharing) • [🐛 Report Bug](https://github.com/atanucsejgec/Tip_Calculator/issues/new)

</div>

<p align="center">
  <img src="https://capsule-render.vercel.app/api?type=waving&color=0:6650A4,50:7F52FF,100:3FB950&height=120&section=footer&animation=fadeIn" width="100%"/>
</p>

