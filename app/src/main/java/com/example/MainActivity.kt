package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.AppDatabase
import com.example.data.DownloadRepository
import com.example.ui.DownloadViewModel
import com.example.ui.DownloadViewModelFactory
import com.example.ui.InstaDownloaderApp
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize Local Room Database & Abstract Repository
        val database = AppDatabase.getDatabase(this)
        val repository = DownloadRepository(database.downloadHistoryDao(), database.userDao())

        // Setup ViewModel with custom Factory
        val viewModel: DownloadViewModel by viewModels {
            DownloadViewModelFactory(application, repository)
        }

        // Enable edge-to-edge system transparent coloring
        enableEdgeToEdge()

        setContent {
            // React to user theme choice stream in real-time
            val isDark by viewModel.isDarkTheme.collectAsStateWithLifecycle()

            MyApplicationTheme(darkTheme = isDark) {
                InstaDownloaderApp(viewModel = viewModel)
            }
        }
    }
}
