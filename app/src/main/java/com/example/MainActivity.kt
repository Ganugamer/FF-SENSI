package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.tooling.preview.Preview
import com.example.ui.SensitivityFinderScreen
import com.example.ui.theme.FFSensiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val darkScrim = Color(0xFF0A0A0C).toArgb()
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(darkScrim),
            navigationBarStyle = SystemBarStyle.dark(darkScrim),
        )
        setContent {
            FFSensiTheme {
                SensitivityFinderScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SensitivityFinderPreview() {
    FFSensiTheme {
        SensitivityFinderScreen()
    }
}
