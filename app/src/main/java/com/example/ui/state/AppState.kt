package com.example.ui.state

import android.net.Uri
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class AppState {
    var isDarkTheme by mutableStateOf(true)
    var language by mutableStateOf("English")
    var userName by mutableStateOf("John Doe")
    var userEmail by mutableStateOf("johndoe@gmail.com")
    var profileImageUri by mutableStateOf<Uri?>(null)
}

val LocalAppState = compositionLocalOf<AppState> { error("No AppState provided") }
