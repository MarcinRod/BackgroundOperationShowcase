package pl.marrod.backgroundoperationshowcase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.*
import pl.marrod.backgroundoperationshowcase.ui.theme.BackgroundOperationShowcaseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BackgroundOperationShowcaseTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BackgroundWorkExamplesScreen()
                }
            }
        }
    }
}

@Composable
fun BackgroundWorkExamplesScreen() {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Background Work Examples",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "All examples use rememberCoroutineScope() and Composable state",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Example 1: Basic coroutine launch with Dispatchers.IO
        BasicCoroutineLaunchExample()

        // Example 2: Heavy computation with Default dispatcher
        HeavyComputationExample()

        // Example 3: Parallel execution with async/await
        ParallelExecutionExample()

        // Example 4: Sequential I/O operations
        SequentialOperationsExample()

        // Example 5: Dispatcher switching
        DispatcherSwitchingExample()

        // Example 6: LaunchedEffect
        LaunchedEffectExample()

        // Example 7: rememberCoroutineScope with user actions
        RememberCoroutineScopeExample()

        // Example 8: LaunchedEffect with key parameter
        LaunchedEffectWithKeyExample()

        // Example 9: DisposableEffect
        DisposableEffectExample()

        Spacer(modifier = Modifier.height(32.dp))
    }
}

// Example 1: Basic launch with Dispatchers.IO
@Composable
fun BasicCoroutineLaunchExample() {
    val scope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf("") }

    ExampleCard(
        title = "1. rememberCoroutineScope + Dispatchers.IO",
        description = "Fetch data from network using IO dispatcher",
        isLoading = isLoading,
        result = result,
        onExecute = {
            scope.launch {
                isLoading = true
                result = ""
                try {
                    // Switch to IO dispatcher for network operation
                    val data = withContext(Dispatchers.IO) {
                        delay(2000) // Simulate network delay
                        "Data fetched at ${System.currentTimeMillis()}"
                    }
                    result = data
                } catch (e: Exception) {
                    result = "Error: ${e.message}"
                } finally {
                    isLoading = false
                }
            }
        }
    )
}

// Example 2: Heavy computation with Default dispatcher
@Composable
fun HeavyComputationExample() {
    val scope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf("") }

    ExampleCard(
        title = "2. Dispatchers.Default (CPU work)",
        description = "Heavy computation on background thread",
        isLoading = isLoading,
        result = result,
        onExecute = {
            scope.launch {
                isLoading = true
                result = ""
                try {
                    // Switch to Default dispatcher for CPU-intensive work
                    val factorial = withContext(Dispatchers.Default) {
                        delay(1500) // Simulate heavy computation
                        var res = 1L
                        for (i in 1..20) {
                            res *= i
                        }
                        res
                    }
                    result = "Factorial(20) = $factorial"
                } catch (e: Exception) {
                    result = "Error: ${e.message}"
                } finally {
                    isLoading = false
                }
            }
        }
    )
}

// Example 3: Parallel execution with async/await
@Composable
fun ParallelExecutionExample() {
    val scope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf("") }

    ExampleCard(
        title = "3. Parallel async/await",
        description = "Fetch multiple data sources in parallel",
        isLoading = isLoading,
        result = result,
        onExecute = {
            scope.launch {
                isLoading = true
                result = ""
                try {
                    // Launch multiple async operations in parallel
                    val timestamp = System.currentTimeMillis()
                    val deferred1 = async(Dispatchers.IO) {
                        delay(1000)
                        "User data"
                    }
                    val deferred2 = async(Dispatchers.IO) {
                        delay(1500)
                        "Posts data"
                    }
                    val deferred3 = async(Dispatchers.IO) {
                        delay(800)
                        "Comments data"
                    }

                    // Wait for all results
                    val result1 = deferred1.await()
                    val result2 = deferred2.await()
                    val result3 = deferred3.await()
                    val timestamp2 = System.currentTimeMillis()
                    result = "Source 1: $result1\nSource 2: $result2\nSource 3: $result3\n (Total time: ${timestamp2 - timestamp} ms)"
                } catch (e: Exception) {
                    result = "Error: ${e.message}"
                } finally {
                    isLoading = false
                }
            }
        }
    )
}

// Example 4: Sequential I/O operations
@Composable
fun SequentialOperationsExample() {
    val scope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf("") }

    ExampleCard(
        title = "4. Sequential I/O Operations",
        description = "Sequential database, file, and cloud operations",
        isLoading = isLoading,
        result = result,
        onExecute = {
            scope.launch {
                isLoading = true
                result = ""
                try {
                    val timestamp = System.currentTimeMillis()
                    // These run sequentially, one after another
                    val step1 = withContext(Dispatchers.IO) {
                        delay(1000)
                        "Saved 'User preferences' to DB"
                    }
                    delay(500)

                    val step2 = withContext(Dispatchers.IO) {
                        delay(800)
                        "$step1 → Written to file"
                    }
                    delay(500)

                    val step3 = withContext(Dispatchers.IO) {
                        delay(1200)
                        "$step2 → Uploaded to cloud"
                    }
                    val timestamp2 = System.currentTimeMillis()
                    result = "${step3} (Total time: ${timestamp2 - timestamp} ms)"
                } catch (e: Exception) {
                    result = "Error: ${e.message}"
                } finally {
                    isLoading = false
                }
            }
        }
    )
}

// Example 5: Dispatcher switching
@Composable
fun DispatcherSwitchingExample() {
    val scope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf("") }

    ExampleCard(
        title = "5. Dispatcher Switching",
        description = "Switch between Main, IO, and Default dispatchers",
        isLoading = isLoading,
        result = result,
        onExecute = {
            scope.launch(Dispatchers.Main) {
                isLoading = true
                result = ""
                try {
                    // Start on Main thread
                    val mainThreadId = Thread.currentThread().name

                    // Switch to IO for network operation
                    val ioResult = withContext(Dispatchers.IO) {
                        delay(1000)
                        "IO thread: ${Thread.currentThread().name}"
                    }

                    // Switch to Default for computation
                    val defaultResult = withContext(Dispatchers.Default) {
                        delay(500)
                        "Default thread: ${Thread.currentThread().name}"
                    }

                    // Back to Main for UI update
                    result = "Main: $mainThreadId\n$ioResult\n$defaultResult"
                } catch (e: Exception) {
                    result = "Error: ${e.message}"
                } finally {
                    isLoading = false
                }
            }
        }
    )
}

// Example 6: LaunchedEffect
@Composable
fun LaunchedEffectExample() {
    var message by remember { mutableStateOf("Waiting...") }
    var counter by remember { mutableIntStateOf(0) }

    // LaunchedEffect runs when composable enters composition
    // or when the key (Unit) changes (never in this case)
    LaunchedEffect(Unit) {
        message = "LaunchedEffect started!"
        delay(2000)
        message = "LaunchedEffect completed after 2 seconds"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "6. LaunchedEffect Example",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Runs once when composable appears",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            HorizontalDivider()
            Text(
                text = "Status: $message",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Counter: $counter",
                style = MaterialTheme.typography.bodySmall
            )

            Button(
                onClick = { counter++ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Increment Counter (LaunchedEffect won't re-run)")
            }
        }
    }
}

// Example 7: rememberCoroutineScope with user actions
@Composable
fun RememberCoroutineScopeExample() {
    val scope = rememberCoroutineScope()
    var clickCount by remember { mutableIntStateOf(0) }
    var status by remember { mutableStateOf("Ready") }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "7. rememberCoroutineScope Example",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Launch coroutines in response to user actions",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Button(
                onClick = {
                    clickCount++
                    scope.launch {
                        status = "Processing click #$clickCount..."
                        delay(1500)
                        status = "Completed click #$clickCount"
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Click to Launch Coroutine")
            }

            HorizontalDivider()
            Text(
                text = "Status: $status",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Total clicks: $clickCount",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

// Example 8: LaunchedEffect with key parameter
@Composable
fun LaunchedEffectWithKeyExample() {
    var userId by remember { mutableStateOf("user_1") }
    var userData by remember { mutableStateOf("No data loaded") }
    var loadCount by remember { mutableIntStateOf(0) }

    // LaunchedEffect re-runs whenever userId changes
    LaunchedEffect(userId) {
        loadCount++
        userData = "Loading $userId... (load #$loadCount)"
        delay(1500)
        userData = "Data for $userId loaded successfully! (load #$loadCount)"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "8. LaunchedEffect with Key",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Re-runs when the key parameter changes",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { userId = "user_1" },
                    modifier = Modifier.weight(1f),
                    enabled = userId != "user_1"
                ) {
                    Text("User 1")
                }
                Button(
                    onClick = { userId = "user_2" },
                    modifier = Modifier.weight(1f),
                    enabled = userId != "user_2"
                ) {
                    Text("User 2")
                }
                Button(
                    onClick = { userId = "user_3" },
                    modifier = Modifier.weight(1f),
                    enabled = userId != "user_3"
                ) {
                    Text("User 3")
                }
            }

            HorizontalDivider()
            Text(
                text = "Current User: $userId",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = userData,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

// Example 9: DisposableEffect
@Composable
fun DisposableEffectExample() {
    var isActive by remember { mutableStateOf(false) }
    var eventLog by remember { mutableStateOf<List<String>>(emptyList()) }
    var tickCount by remember { mutableIntStateOf(0) }

    // DisposableEffect runs when the key changes or composable enters composition
    // It MUST return an onDispose block for cleanup
    DisposableEffect(isActive) {
        if (isActive) {
            eventLog = eventLog + "${System.currentTimeMillis()}: DisposableEffect - Resource acquired"

            // Simulate starting a background timer/listener
            val job = CoroutineScope(Dispatchers.Default).launch {
                while (isActive) {
                    delay(1000)
                    tickCount++
                }
            }

            // onDispose is called when:
            // 1. The key (isActive) changes
            // 2. The composable leaves composition
            onDispose {
                job.cancel()
                eventLog = eventLog + "${System.currentTimeMillis()}: onDispose - Resource cleaned up (ticks: $tickCount)"
            }
        } else {
            // When isActive is false, we still need onDispose
            onDispose {
                // No cleanup needed in this branch
            }
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "9. DisposableEffect Example",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Manages resources with cleanup via onDispose",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        isActive = true
                        tickCount = 0
                    },
                    modifier = Modifier.weight(1f),
                    enabled = !isActive
                ) {
                    Text("Start Resource")
                }
                Button(
                    onClick = {
                        isActive = false
                    },
                    modifier = Modifier.weight(1f),
                    enabled = isActive
                ) {
                    Text("Stop Resource")
                }
            }

            HorizontalDivider()

            Text(
                text = "Status: ${if (isActive) "Active (ticks: $tickCount)" else "Inactive"}",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (eventLog.isNotEmpty()) {
                Text(
                    text = "Event Log:",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
                eventLog.takeLast(5).forEach { event ->
                    Text(
                        text = event,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Text(
                text = "Note: onDispose is called when isActive changes or composable leaves composition",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
            )
        }
    }
}

// Reusable card component for examples
@Composable
fun ExampleCard(
    title: String,
    description: String,
    isLoading: Boolean,
    result: String,
    onExecute: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Button(
                onClick = onExecute,
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            ) {
                Text(if (isLoading) "Loading..." else "Execute")
            }

            if (isLoading) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }

            if (result.isNotEmpty()) {
                HorizontalDivider()
                Text(
                    text = "Result:",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = result,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

