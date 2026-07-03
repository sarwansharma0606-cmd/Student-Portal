package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.MainScreen
import com.example.ui.screens.RegisterScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.state.AppState
import com.example.ui.state.LocalAppState
import com.example.ui.theme.MyApplicationTheme
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val appState = remember { AppState() }
            
            // Set initial theme based on system if needed, but here we just use appState
            CompositionLocalProvider(LocalAppState provides appState) {
                MyApplicationTheme(darkTheme = appState.isDarkTheme) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        com.example.ui.components.AppBackground {
                            AppNavigation()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    var currentScreen by remember { mutableStateOf("splash") }
    val auth = remember { FirebaseAuth.getInstance() }

    when (currentScreen) {
        "splash" -> SplashScreen(onNavigateNext = {
            if (auth.currentUser != null) {
                currentScreen = "main"
            } else {
                currentScreen = "login"
            }
        })
        "login" -> LoginScreen(
            onLoginSuccess = { currentScreen = "main" },
            onNavigateToRegister = { currentScreen = "register" }
        )
        "register" -> RegisterScreen(
            onRegisterSuccess = { currentScreen = "main" },
            onNavigateToLogin = { currentScreen = "login" }
        )
        "main" -> MainScreen(onLogout = {
            auth.signOut()
            currentScreen = "login"
        })
    }
}