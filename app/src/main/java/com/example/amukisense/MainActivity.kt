package com.example.amukisense

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.amukisense.ui.navigation.AppNavigation
import com.example.amukisense.ui.theme.AmukiSenseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Forzamos la desactivación del color dinámico
            AmukiSenseTheme(dynamicColor = false) {
                AppNavigation()
            }
        }
    }
}