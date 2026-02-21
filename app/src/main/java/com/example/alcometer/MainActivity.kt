package com.example.alcometer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.alcometer.ui.theme.AlcometerTheme
import com.example.alcometer.ui.AlcometerScreen  // Import your screen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AlcometerTheme {
                AlcometerScreen()  // This should work now
            }
        }
    }
}