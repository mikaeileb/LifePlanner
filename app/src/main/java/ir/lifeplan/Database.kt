package ir.lifeplan
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "tasks")
data class TaskEntity(@PrimaryKey(autoGenerate = true) val id: Long = 0, val title: String, val done: Boolean = false)

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks ORDER BY done ASC, id DESC") fun observeAll(): Flow<List<TaskEntity>>
    @Insert suspend fun insert(task: TaskEntity)
    @Update suspend fun update(task: TaskEntity)
    @Delete suspend fun delete(task: TaskEntity)
}
@Database(entities = [TaskEntity::class], version = 1, exportSchema = false)
abstract class PlannerDatabase : RoomDatabase() { abstract fun taskDao(): TaskDao }
