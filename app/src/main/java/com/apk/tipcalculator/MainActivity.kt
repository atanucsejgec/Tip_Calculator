package com.apk.tipcalculator



import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { TipCalculatorScreen() } }
    }
}

// =====================================================
// LESSON: Functions with default parameters
// =====================================================
fun calculateTip(
    billAmount: Double,
    tipPercent: Double = 15.0,   // default parameter
    roundUp: Boolean = false     // default parameter
): Double {
    var tip = billAmount * (tipPercent / 100.0)
    if (roundUp) {
        tip = kotlin.math.ceil(tip)
    }
    return tip
}

// =====================================================
// LESSON: Single-expression function (one-liner)
// =====================================================
fun calculateTotal(bill: Double, tip: Double): Double = bill + tip

// =====================================================
// LESSON: Extension function — adds method to existing class
// =====================================================
fun Double.toCurrencyString(): String = "₹${String.format("%.2f", this)}"

// =====================================================
// LESSON: Higher-order function (takes a function as parameter)
// =====================================================
fun splitBill(
    total: Double,
    numberOfPeople: Int,
    formatter: (Double) -> String    // Lambda parameter
): String {
    val perPerson = total / numberOfPeople
    return formatter(perPerson)        // Call the passed function
}

@Composable
fun TipCalculatorScreen() {
    var billInput by remember { mutableStateOf("") }
    var tipPercent by remember { mutableStateOf(15f) }
    var roundUp by remember { mutableStateOf(false) }
    var splitCount by remember { mutableStateOf(1) }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(64.dp))

        Text("💰 Tip Calculator", fontSize = 28.sp)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = billInput,
            onValueChange = { billInput = it },
            label = { Text("Bill Amount") }
        )

        Spacer(modifier = Modifier.height(8.dp))
        Text("Tip: ${tipPercent.toInt()}%")
        Slider(
            value = tipPercent,
            onValueChange = { tipPercent = it },
            valueRange = 0f..30f,
            steps = 5
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Round up tip?")
            Spacer(Modifier.width(8.dp))
            Switch(checked = roundUp, onCheckedChange = { roundUp = it })
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Split between: $splitCount")
            Spacer(Modifier.width(8.dp))
            Button(onClick = { if (splitCount > 1) splitCount-- }) { Text("-") }
            Spacer(Modifier.width(4.dp))
            Button(onClick = { splitCount++ }) { Text("+") }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val bill = billInput.toDoubleOrNull() ?: 0.0

            // LESSON: Using named arguments (clearer code)
            val tip = calculateTip(
                billAmount = bill,
                tipPercent = tipPercent.toDouble(),
                roundUp = roundUp
            )
            val total = calculateTotal(bill, tip)

            // LESSON: Extension function usage
            val tipString = tip.toCurrencyString()
            val totalString = total.toCurrencyString()

            // LESSON: Passing a lambda to a higher-order function
            val perPerson = splitBill(total, splitCount) { amount ->
                amount.toCurrencyString()   // using extension function inside lambda
            }

            result = """
                Tip: $tipString
                Total: $totalString
                Per person ($splitCount): $perPerson
            """.trimIndent()
        }) {
            Text("Calculate")
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = result, fontSize = 18.sp)
    }
}