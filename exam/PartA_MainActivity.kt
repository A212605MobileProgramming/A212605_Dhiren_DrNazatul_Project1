package com.example.a212605_dhiren_parta
// ──────────────────────────────────────────────────────────────────────────────
// PART A  –  Single-Screen Reflection Calculator
// Create a NEW Android Studio project with:
//   Package name : com.example.a212605_dhiren_parta
//   Min SDK      : 24
//   Template     : Empty Activity (Jetpack Compose)
//
// Then REPLACE the contents of MainActivity.kt with this file.
// No extra dependencies needed – the default Compose BOM already ships everything.
// ──────────────────────────────────────────────────────────────────────────────

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

// --- STUDENT DETAILS ---
const val MY_NAME   = "DHIREN"   // TODO: replace with your full name
const val MY_MATRIC = "A212605"

// --- VIEWMODEL ---
class SimpleViewModel : ViewModel() {
    var intention  by mutableStateOf("")
    var effort     by mutableStateOf("")
    var reaction   by mutableStateOf("")
    var finalScore by mutableStateOf(0.0)

    fun calculateScore() {
        val i = intention.toDoubleOrNull() ?: 0.0
        val e = effort.toDoubleOrNull()    ?: 0.0
        val r = reaction.toDoubleOrNull()  ?: 0.0
        // TODO 2 (1 Mark): weighted formula
        finalScore = (i * 0.4) + (e * 0.4) + (r * 0.2)
    }
}

// --- UI SCREEN ---
@Composable
fun MainScreen(vm: SimpleViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Reflection Calculator", fontSize = 24.sp, modifier = Modifier.padding(bottom = 16.dp))

        // TODO 1 (1 Mark): display student name and matric
        Text(text = "STUDENT: $MY_NAME",   fontWeight = FontWeight.Bold)
        Text(text = "ID: $MY_MATRIC")

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value         = vm.intention,
            onValueChange = { vm.intention = it },
            label         = { Text("Intention (1-5)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier      = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value         = vm.effort,
            onValueChange = { vm.effort = it },
            label         = { Text("Effort (1-5)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier      = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        )

        // TODO 3 (1 Mark): bind Reaction field to vm.reaction
        OutlinedTextField(
            value         = vm.reaction,
            onValueChange = { vm.reaction = it },
            label         = { Text("Reaction (1-5)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier      = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick  = {
                // TODO 4 (1 Mark): trigger calculation
                vm.calculateScore()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("CALCULATE")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Final Score:", fontSize = 18.sp)
        Text(
            text       = String.format("%.2f", vm.finalScore),
            fontSize   = 40.sp,
            fontWeight = FontWeight.Bold,
            color      = MaterialTheme.colorScheme.primary
        )
    }
}

// --- ACTIVITY ---
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val vm = ViewModelProvider(this)[SimpleViewModel::class.java]
        setContent {
            MaterialTheme {
                MainScreen(vm)
            }
        }
    }
}
