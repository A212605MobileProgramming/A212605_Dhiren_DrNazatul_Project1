# Exam Files – A212605 Dhiren

## PART A  (4 Marks) – Single-Screen Calculator

**Files needed:**
| File | Action |
|------|--------|
| `PartA_MainActivity.kt` | Rename → `MainActivity.kt`, drop into your Part A project |

**Steps:**
1. Create a new Android Studio project → **Empty Activity** → package `com.example.a212605_dhiren_parta`
2. Replace `MainActivity.kt` with `PartA_MainActivity.kt` (update the `MY_NAME` constant to your full name)
3. No extra Gradle changes needed.

---

## PART B  (6 Marks) – DB + Navigation

**Files needed:**
| File | Action |
|------|--------|
| `PartB_MainActivity.kt` | Rename → `MainActivity.kt` |
| `PartB_HistoryScreen.kt` | Rename → `HistoryScreen.kt` (create new file, same package folder) |
| `PartB_build_module.gradle.kts` | Replace `app/build.gradle.kts` |
| `PartB_build_project.gradle.kts` | Replace top-level `build.gradle.kts` |

**Steps:**
1. Create a new Android Studio project → **Empty Activity** → package `com.example.a212605_dhiren_partb`
2. Replace both `build.gradle.kts` files and sync Gradle.
3. In `app/src/main/java/com/example/a212605_dhiren_partb/`:
   - Replace `MainActivity.kt` with `PartB_MainActivity.kt`
   - Create `HistoryScreen.kt` and paste `PartB_HistoryScreen.kt` contents
4. Update `MY_NAME` constant to your full name.
5. Build & run.

---

## Score mapping (what each TODO covers)

| TODO | Marks | What it does |
|------|-------|--------------|
| Part A TODO 1 | 1 | Display MY_NAME and MY_MATRIC |
| Part A TODO 2 | 1 | Weighted formula in calculateScore() |
| Part A TODO 3 | 1 | Bind Reaction field to vm.reaction |
| Part A TODO 4 | 1 | Call vm.calculateScore() on button click |
| Part B TODO 1 | 1.5 | saveData() – insert into Room via coroutine |
| Part B TODO 2 | 1.5 | "SAVE & HISTORY" button |
| Part B TODO 3 | 1.5 | NavHost with home/history routes |
| Part B TODO 4 | 1.5 | LazyColumn history list with Card rows |
