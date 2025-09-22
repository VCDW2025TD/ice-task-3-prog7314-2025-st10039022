import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit
import com.example.icetask3.workers.MemeSyncWorker
import com.example.icetask3.data.MemeRepository
import com.example.icetask3.data.MemeDatabase

class MainActivity : ComponentActivity() {

    private lateinit var repository: MemeRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize Room & Repository
        val dao = MemeDatabase.getDatabase(this).memeDao()
        repository = MemeRepository(dao)

        // Schedule background sync
        val syncWorkRequest = PeriodicWorkRequestBuilder<MemeSyncWorker>(15, TimeUnit.MINUTES)
            .build()

        WorkManager.getInstance(this).enqueue(syncWorkRequest)
    }
}
