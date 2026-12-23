package ir.lifeplan
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { LifePlannerApp() } }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LifePlannerApp(vm: PlannerViewModel = viewModel()) {
    val tasks by vm.tasks.collectAsState()
    var draft by remember { mutableStateOf("") }
    val done = tasks.count { it.done }
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme {
            Scaffold(topBar = { TopAppBar(title = { Text("پلن زندگی خوب") }) },
                floatingActionButton = { FloatingActionButton(onClick = { vm.addTask(draft); draft = "" }) { Icon(Icons.Default.Add, contentDescription = "افزودن") } }) { padding ->
                Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                    Text("امروز یک قدم به زندگی دلخواهت نزدیک‌تر شو 🌱", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(12.dp))
                    Card(Modifier.fillMaxWidth()) { Column(Modifier.padding(16.dp)) {
                        Text("پیشرفت کارهای من")
                        Text("${completionPercent(done, tasks.size)}٪", style = MaterialTheme.typography.headlineLarge)
                        LinearProgressIndicator(progress = { completionPercent(done, tasks.size) / 100f }, modifier = Modifier.fillMaxWidth())
                        Text("${done} از ${tasks.size} کار انجام شده")
                    } }
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(value = draft, onValueChange = { draft = it }, modifier = Modifier.fillMaxWidth(), label = { Text("کار جدید") }, singleLine = true)
                    Spacer(Modifier.height(12.dp))
                    Text("کارهای من", style = MaterialTheme.typography.titleLarge)
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(tasks, key = { it.id }) { task ->
                            Card(Modifier.fillMaxWidth()) { Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(checked = task.done, onCheckedChange = { vm.toggle(task) })
                                Text(task.title, modifier = Modifier.weight(1f))
                                IconButton(onClick = { vm.delete(task) }) { Icon(Icons.Default.Delete, contentDescription = "حذف") }
                            } }
                        }
                    }
                }
            }
        }
    }
}
