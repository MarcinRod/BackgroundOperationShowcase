# Background Work Examples - Android Showcase

This Android app demonstrates all the key concepts from the "Background Work - Coroutines" documentation with practical, working examples.

## 📚 Examples Included

### 1. **viewModelScope.launch + Dispatchers.IO**
- **File**: `BackgroundWorkViewModel.kt` - `fetchDataFromNetwork()`
- **Demonstrates**: Basic coroutine launch in ViewModel, suspend functions, and IO dispatcher for network operations
- **Key Concepts**: 
  - Using `viewModelScope.launch` for automatic coroutine lifecycle management
  - `withContext(Dispatchers.IO)` for network/IO operations
  - Suspend functions that can be called sequentially

### 2. **Dispatchers.Default (CPU Work)**
- **File**: `BackgroundWorkViewModel.kt` - `performHeavyComputation()`
- **Demonstrates**: Heavy CPU-intensive computations on the Default dispatcher
- **Key Concepts**:
  - Using `Dispatchers.Default` for CPU-bound work
  - Keeping the UI thread responsive during heavy calculations
  - Factorial calculation as an example of computational work

### 3. **Parallel Execution with async/await**
- **File**: `BackgroundWorkViewModel.kt` - `fetchMultipleDataSources()`
- **Demonstrates**: Running multiple operations in parallel and waiting for all results
- **Key Concepts**:
  - `async` for launching parallel coroutines
  - `await()` to get results
  - Performance improvement by running tasks concurrently

### 4. **Sequential I/O Operations**
- **File**: `BackgroundWorkViewModel.kt` - `performSequentialOperations()`
- **Demonstrates**: Running operations one after another in sequence
- **Key Concepts**:
  - Sequential suspend function calls
  - Each operation waits for the previous one to complete
  - Database → File → Cloud operation chain

### 5. **Dispatcher Switching**
- **File**: `BackgroundWorkViewModel.kt` - `demonstrateDispatcherSwitching()`
- **Demonstrates**: Switching between different dispatchers within a single coroutine
- **Key Concepts**:
  - Starting on Main thread
  - Switching to IO for network work
  - Switching to Default for computation
  - Returning to Main for UI updates

### 6. **LaunchedEffect**
- **File**: `MainActivity.kt` - `LaunchedEffectExample()`
- **Demonstrates**: Running a coroutine when a composable enters composition
- **Key Concepts**:
  - `LaunchedEffect(Unit)` runs once when composable appears
  - Tied to composable lifecycle
  - Automatically cancelled when composable leaves composition

### 7. **rememberCoroutineScope**
- **File**: `MainActivity.kt` - `RememberCoroutineScopeExample()`
- **Demonstrates**: Launching coroutines in response to user actions (button clicks)
- **Key Concepts**:
  - `rememberCoroutineScope()` for event-driven coroutines
  - Manual coroutine launching
  - Perfect for user interactions like button clicks

### 8. **LaunchedEffect with Key Parameter**
- **File**: `MainActivity.kt` - `LaunchedEffectWithKeyExample()`
- **Demonstrates**: Re-running effects when specific values change
- **Key Concepts**:
  - `LaunchedEffect(userId)` re-runs when userId changes
  - Useful for loading data based on parameters
  - Automatic cancellation of previous coroutine when key changes

## 🏗️ Architecture

### ViewModel Layer (`BackgroundWorkViewModel`)
- Manages UI state using `StateFlow`
- Contains all suspend functions demonstrating different coroutine patterns
- Handles error states and loading states
- All coroutines tied to `viewModelScope` for automatic cleanup

### UI Layer (`MainActivity`)
- Jetpack Compose UI with Material 3 design
- Interactive examples with buttons to trigger operations
- Real-time result display
- Examples of both ViewModel-based and composable-based coroutines

## 🔑 Key Concepts Demonstrated

### Suspend Functions
```kotlin
suspend fun fetchNetworkData(): String = withContext(Dispatchers.IO) {
    delay(2000) // Simulates network delay
    "Data fetched"
}
```

### Scope Management
- **viewModelScope**: Tied to ViewModel lifecycle
- **rememberCoroutineScope**: Tied to composable lifecycle
- Automatic cancellation prevents memory leaks

### Dispatchers
- **Main**: UI operations (default in Compose)
- **IO**: Network, database, file operations
- **Default**: CPU-intensive computations

### Launch vs Async
- **launch**: Fire and forget, no return value
- **async**: Returns Deferred, use `await()` to get result

### LaunchedEffect Variations
- `LaunchedEffect(Unit)`: Run once on appearance
- `LaunchedEffect(key)`: Re-run when key changes
- Perfect for data loading and parameter-based effects

## 🚀 Running the App

1. Open the project in Android Studio
2. Sync Gradle files
3. Run on an emulator or physical device
4. Tap the "Execute" buttons to see each example in action
5. Observe loading states, results, and timing

## 📱 UI Features

- **Real-time progress indicators** during operations
- **Result display** showing operation outcomes
- **Error handling** with error messages
- **Clear button** to reset all results
- **Scrollable interface** to view all examples
- **Color-coded cards** for different example types

## 🎯 Learning Outcomes

After exploring this app, you'll understand:
1. How to use coroutines in ViewModels and Composables
2. When to use different dispatchers
3. How to run parallel vs sequential operations
4. How LaunchedEffect works with and without keys
5. How rememberCoroutineScope enables event-driven coroutines
6. Proper error handling in coroutines
7. State management with StateFlow
8. Automatic coroutine cancellation and lifecycle management

## 📖 Related Documentation

See `10 Background Work - Coroutines.md` for detailed theoretical explanation of all concepts.

## 🛠️ Technologies Used

- Kotlin 1.9.22
- Jetpack Compose with Material 3
- Kotlin Coroutines 1.7.3
- ViewModel with StateFlow
- Android SDK 34

## 💡 Best Practices Demonstrated

✅ Always use appropriate scope (viewModelScope, rememberCoroutineScope)  
✅ Choose the right dispatcher for the task  
✅ Handle errors with try-catch in coroutines  
✅ Use StateFlow for UI state management  
✅ Leverage suspend functions for clean async code  
✅ Use LaunchedEffect for initialization and key-based effects  
✅ Use rememberCoroutineScope for user-triggered actions  

