package com.frcoding.kioskapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.frcoding.kioskapp.navigation.NavigationRoot
import com.frcoding.kioskapp.ui.theme.KioskAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KioskAppTheme {
                NavigationRoot()
            }
        }
    }
}