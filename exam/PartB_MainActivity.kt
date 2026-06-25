package com.example.a212605_dhiren_partb
// ──────────────────────────────────────────────────────────────────────────────
// PART B  –  Reflection Calculator with Room DB + Navigation
// Create a NEW Android Studio project with:
//   Package name : com.example.a212605_dhiren_partb
//   Min SDK      : 24
//   Template     : Empty Activity (Jetpack Compose)
//
// 1. REPLACE build.gradle.kts (Module :app) with PartB_build.gradle.kts
// 2. REPLACE the top-level build.gradle.kts with PartB_build_project.gradle.kts
// 3. REPLACE MainActivity.kt with THIS file.
// 4. CREATE a new file  HistoryScreen.kt  and paste PartB_HistoryScreen.kt into it.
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
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch

// --- STUDENT DETAILS ---
const val MY_NAME   = "DHIREN"   // TODO: replace with your full name
const val MY_MATRIC = "A212605"

// --- VIEWMODEL ---
class SimpleViewModel(private val dao: RecordDao) : ViewModel() {
    var intention  by mutableStateOf("")
    var effort     by mutableStateOf("")
    var reaction   by mutableStateOf("")
    var finalScore by mutableStateOf(0.0)

    val allRecords = dao.getAllRecords()

    fun calculateScore() {
        val i = intention.toDoubleOrNull() ?: 0.0
        val e = effort.toDoubleOrNull()    ?: 0.0
        val r = reaction.toDoubleOrNull()  ?: 0.0
        finalScore = (i * 0.4) + (e * 0.4) + (r * 0.2)
    }

    fun saveData() {
        // TODO 1 (1.5 Marks): save finalScore to Room DB inside a coroutine
        viewModelScope.launch {
            dao.insert(RecordEntity(score = finalScore))
        }
    }
}

class VMFactory(private val dao: RecordDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T = SimpleViewModel(dao) as T
}

// --- UI SCREEN ---
@Composable
fun MainScreen(vm: SimpleViewModel, onNavigateHistory: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Reflection Calculator", fontSize = 24.sp, modifier = Modifier.padding(bottom = 16.dp))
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
        OutlinedTextField(
            value         = vm.reaction,
            onValueChange = { vm.reaction = it },
            label         = { Text("Reaction (1-5)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier      = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { vm.calculateScore() }, modifier = Modifier.fillMaxWidth()) {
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

        Spacer(modifier = Modifier.height(24.dp))

        // TODO 2 (1.5 Marks): "SAVE & HISTORY" button – save record AND navigate
        Button(
            onClick  = {
                vm.saveData()
                onNavigateHistory()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("SAVE & HISTORY")
        }
    }
}

// --- ACTIVITY ---
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db      = AppDatabase.getDatabase(applicationContext)
        val factory = VMFactory(db.dao())
        setContent {
            val navController = rememberNavController()
            val vm: SimpleViewModel = viewModel(factory = factory)
            MaterialTheme {
                // TODO 3 (1.5 Marks): NavHost with "home" and "history" routes
                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        MainScreen(
                            vm                = vm,
                            onNavigateHistory = { navController.navigate("history") }
                        )
                    }
                    composable("history") {
                        HistoryScreen(dataFlow = vm.allRecords)
                    }
                }
            }
        }
    }
}
