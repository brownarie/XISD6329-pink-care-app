package com.example.pinkc2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.pinkc2.navigation.AppNavigation
import com.example.pinkc2.ui.theme.Pinkc2Theme
import com.example.pinkc2.viewmodel.AuthViewModel
import com.example.pinkc2.viewmodel.PeriodViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize ViewModels without repository dependencies
        val authViewModel = AuthViewModel()
        val periodViewModel = PeriodViewModel()

        setContent {
            Pinkc2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(
                        authViewModel = authViewModel,
                        periodViewModel = periodViewModel
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Pinkc2Theme {
        // Simple preview
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            // You can add a simple preview component here if needed
        }
    }
}