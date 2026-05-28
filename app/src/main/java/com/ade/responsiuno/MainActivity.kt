package com.ade.responsiuno

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.rememberNavController
import UniversitasViewModel
import com.ade.responsiuno.ui.navigation.AppNavigation

class MainActivity : ComponentActivity() {
    private val viewModel: UniversitasViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {
                    val navController = rememberNavController()
                    AppNavigation(navController, viewModel)
                }
            }
        }
    }
}