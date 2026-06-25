package com.example.a212605_dhiren_partb
// ──────────────────────────────────────────────────────────────────────────────
// PART B  –  HistoryScreen + Room database setup
// Save this as a NEW file called  HistoryScreen.kt  in the SAME package folder
// as MainActivity.kt  (app/src/main/java/com/example/a212605_dhiren_partb/)
// ──────────────────────────────────────────────────────────────────────────────

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.room.*
import kotlinx.coroutines.flow.Flow

// ── Room: Entity ──────────────────────────────────────────────────────────────
@Entity(tableName = "records")
data class RecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val score: Double
)

// ── Room: DAO ─────────────────────────────────────────────────────────────────
@Dao
interface RecordDao {
    @Insert
    suspend fun insert(record: RecordEntity)

    @Query("SELECT * FROM records ORDER BY id DESC")
    fun getAllRecords(): Flow<List<RecordEntity>>
}

// ── Room: Database ────────────────────────────────────────────────────────────
@Database(entities = [RecordEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dao(): RecordDao

    companion object {
        @Volatile private var Instance: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, AppDatabase::class.java, "my_db")
                    .build()
                    .also { Instance = it }
            }
        }
    }
}

// ── Screen 2: History UI ──────────────────────────────────────────────────────
@Composable
fun HistoryScreen(dataFlow: Flow<List<RecordEntity>>) {
    val records by dataFlow.collectAsState(initial = emptyList())

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Submission History", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        // TODO 4 (1.5 Marks): scrollable list of saved records
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(records) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Text(
                        text     = "Final Score: ${String.format("%.2f", item.score)}",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}
