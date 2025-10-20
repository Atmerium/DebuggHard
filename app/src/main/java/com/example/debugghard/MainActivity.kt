package com.example.debugghard


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import com.example.debugghard.ui.theme.DebuggHardTheme

data class Task(val id: Int, val title: String, var done: Boolean)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstaceState: Bundle?) {
        super.onCreate(savedInstaceState)
        setContent {
            DebuggHardTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    TodoApp()
                }
            }
        }
    }
}

@Composable
fun TodoApp() {
    val newTaskText = remember { mutableStateOf("") }
    val tasks = remember { mutableStateListOf<Task>() }
    val message = remember { mutableStateOf("Üdv a teendőlistában!") }
    var idCounter = 0

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Teendőlista", style = MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(8.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = newTaskText.value,
                onValueChange = { value -> newTaskText.value = value },
                label = { Text("Új teendő") },
                modifier = Modifier.weight(0.7f)
            )
            Button(
                onClick = {
                    if (newTaskText.value == "") {
                        message.value = "Adj meg egy teendőt!"
                    } else {
                        val newTask = Task(idCounter, newTaskText.value, false)
                        idCounter++
                        tasks.add(newTask)
                        message.value = "Hozzáadva: ${newTask.title}"
                        newTaskText.value = ""
                    }
                },
                modifier = Modifier.weight(0.3f)
            ) {
                Text("Hozzáadás")
            }
        }

        Spacer(Modifier.height(12.dp))

        Text(message.value)

        Spacer(Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth().height(300.dp)
        ) {
            itemsIndexed(tasks) { id, task ->
                Row(
                    Modifier.fillMaxWidth().padding(4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = task.done,
                            onCheckedChange = { isChecked ->
                                val updatedTask = task.copy(done = !task.done)
                                tasks[id] = updatedTask
                            }
                        )
                        Text(task.title, style = MaterialTheme.typography.bodyLarge)
                    }
                    Button(onClick = {
                        tasks.removeAt(0)
                        message.value = "Törölve: ${task.title}"
                    }) {
                        Text("Törlés")
                    }
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        Button(onClick = {
            tasks.clear()
            message.value = "Minden törölve"
        },
            enabled = tasks.isNotEmpty()
        ) {
            Text("Mindent töröl")
        }

        Spacer(Modifier.height(12.dp))

        val completed = tasks.count { it.done }
        val remaining = tasks.size
        Text("Kész: ${completed}/${remaining}")
    }
}