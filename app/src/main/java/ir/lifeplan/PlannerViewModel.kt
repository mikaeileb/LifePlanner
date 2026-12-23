package ir.lifeplan
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PlannerViewModel(application: Application) : AndroidViewModel(application) {
    private val db = Room.databaseBuilder(application, PlannerDatabase::class.java, "life-planner.db").build()
    val tasks = db.taskDao().observeAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    fun addTask(title: String) {
        val value = title.trim()
        if (value.isNotEmpty()) viewModelScope.launch { db.taskDao().insert(TaskEntity(title = value)) }
    }
    fun toggle(task: TaskEntity) = viewModelScope.launch { db.taskDao().update(task.copy(done = !task.done)) }
    fun delete(task: TaskEntity) = viewModelScope.launch { db.taskDao().delete(task) }
}
