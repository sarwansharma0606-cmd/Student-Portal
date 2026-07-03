package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.components.GlassCard
import com.example.ui.state.LocalAppState
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import android.widget.Toast

@Composable
fun SettingsScreen(onLogout: () -> Unit) {
    val context = LocalContext.current
    val appState = LocalAppState.current
    val auth = FirebaseAuth.getInstance()

    
    var showAboutDialog by remember { mutableStateOf(false) }
    var showEditProfileDialog by remember { mutableStateOf(false) }
    var showChangeEmailDialog by remember { mutableStateOf(false) }
    var showChangePasswordDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            appState.profileImageUri = it
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            TopBarTitle(if (appState.language == "English") "Settings" else "सेटिंग्स", Icons.Default.Settings)
            Spacer(modifier = Modifier.height(24.dp))
            ProfileCard(
                name = appState.userName, 
                email = appState.userEmail, 
                imageUri = appState.profileImageUri,
                onClick = { showEditProfileDialog = true },
                onChangePhotoClick = { photoPickerLauncher.launch("image/*") }
            )
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(if (appState.language == "English") "Account Settings" else "खाता सेटिंग्स", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
            Spacer(modifier = Modifier.height(16.dp))
            
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column {
                    SettingsItem(Icons.Default.Person, if (appState.language == "English") "Edit Profile" else "प्रोफ़ाइल संपादित करें", onClick = { showEditProfileDialog = true })
                    HorizontalDivider(color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f), modifier = Modifier.padding(horizontal = 16.dp))
                    SettingsItem(Icons.Default.Email, if (appState.language == "English") "Change Email" else "ईमेल बदलें", onClick = { showChangeEmailDialog = true })
                    HorizontalDivider(color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f), modifier = Modifier.padding(horizontal = 16.dp))
                    SettingsItem(Icons.Default.Lock, if (appState.language == "English") "Change Password" else "पासवर्ड बदलें", onClick = { showChangePasswordDialog = true })
                    HorizontalDivider(color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f), modifier = Modifier.padding(horizontal = 16.dp))
                    SettingsItem(Icons.Default.Security, if (appState.language == "English") "Privacy & Security" else "गोपनीयता और सुरक्षा", onClick = { showPrivacyDialog = true })
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            Text(if (appState.language == "English") "Preferences" else "प्राथमिकताएं", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
            Spacer(modifier = Modifier.height(16.dp))
            
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column {
                    SettingsItem(Icons.Default.DarkMode, if (appState.language == "English") "Theme" else "थीम", if (appState.isDarkTheme) "Dark" else "Light", onClick = {
                        appState.isDarkTheme = !appState.isDarkTheme
                    })
                    HorizontalDivider(color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f), modifier = Modifier.padding(horizontal = 16.dp))
                    SettingsItem(Icons.Default.Language, if (appState.language == "English") "Language" else "भाषा", appState.language, onClick = {
                        appState.language = if (appState.language == "English") "हिन्दी" else "English"
                    })
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text(if (appState.language == "English") "Others" else "अन्य", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
            Spacer(modifier = Modifier.height(16.dp))
            
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column {
                    SettingsItem(Icons.Default.Info, if (appState.language == "English") "About App" else "ऐप के बारे में", onClick = { showAboutDialog = true })
                    HorizontalDivider(color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f), modifier = Modifier.padding(horizontal = 16.dp))
                    SettingsItem(Icons.Default.Help, if (appState.language == "English") "Help & Support" else "सहायता और समर्थन", onClick = {
                        val intent = Intent(Intent.ACTION_SENDTO).apply {
                            data = Uri.parse("mailto:psmstudio.business@gmail.com")
                            putExtra(Intent.EXTRA_SUBJECT, "Support Request - Student Portal")
                        }
                        context.startActivity(intent)
                    })
                    HorizontalDivider(color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f), modifier = Modifier.padding(horizontal = 16.dp))
                    SettingsItem(Icons.Default.Logout, if (appState.language == "English") "Logout" else "लॉग आउट", textColor = Color(0xFFFF3D00), onClick = onLogout)
                }
            }
            
            Spacer(modifier = Modifier.height(80.dp))
        }
    }

    if (showAboutDialog) {
        AlertDialog(
            onDismissRequest = { showAboutDialog = false },
            title = { Text(if (appState.language == "English") "About App" else "ऐप के बारे में", fontWeight = FontWeight.Bold) },
            text = { 
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(24.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("SP", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Student Portal", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
                    Text("Version 1.0.0", fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(if (appState.language == "English") "A premium platform crafted exclusively for Class 9 students to access terminal portions, exam syllabus, schedules, and important school updates." else "कक्षा 9 के छात्रों के लिए विशेष रूप से तैयार किया गया एक प्रीमियम प्लेटफ़ॉर्म ताकि वे टर्मिनल पाठ्यक्रम, परीक्षा पाठ्यक्रम, शेड्यूल और महत्वपूर्ण स्कूल अपडेट तक पहुंच सकें।", fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Made by PSM Studio", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                }
            },
            confirmButton = {
                TextButton(onClick = { showAboutDialog = false }) {
                    Text(if (appState.language == "English") "Close" else "बंद करें")
                }
            },
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = MaterialTheme.colorScheme.onBackground,
            textContentColor = MaterialTheme.colorScheme.onBackground
        )
    }

    if (showPrivacyDialog) {
        var privacyCode by remember { mutableStateOf("") }
        var errorMsg by remember { mutableStateOf("") }
        var accessGranted by remember { mutableStateOf(false) }

        AlertDialog(
            onDismissRequest = { showPrivacyDialog = false },
            title = { Text(if (appState.language == "English") "Privacy & Security" else "गोपनीयता और सुरक्षा") },
            text = {
                if (accessGranted) {
                    Column {
                        Text(if (appState.language == "English") "Coming Soon" else "जल्द आ रहा है", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    }
                } else {
                    Column {
                        Text(if (appState.language == "English") "Enter Access Code" else "एक्सेस कोड दर्ज करें")
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = privacyCode,
                            onValueChange = { privacyCode = it; errorMsg = "" },
                            label = { Text("Code") },
                            isError = errorMsg.isNotEmpty()
                        )
                        if (errorMsg.isNotEmpty()) {
                            Text(errorMsg, color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
                        }
                    }
                }
            },
            confirmButton = {
                if (!accessGranted) {
                    TextButton(onClick = { 
                        if (privacyCode == "0006") {
                            accessGranted = true
                        } else {
                            errorMsg = if (appState.language == "English") "Invalid Code" else "अमान्य कोड"
                        }
                    }) { Text(if (appState.language == "English") "Submit" else "जमा करें") }
                } else {
                    TextButton(onClick = { showPrivacyDialog = false }) { Text(if (appState.language == "English") "Close" else "बंद करें") }
                }
            },
            dismissButton = {
                if (!accessGranted) {
                    TextButton(onClick = { showPrivacyDialog = false }) { Text(if (appState.language == "English") "Cancel" else "रद्द करें") }
                }
            }
        )
    }

    if (showEditProfileDialog) {
        var tempName by remember { mutableStateOf(appState.userName) }
        var isLoading by remember { mutableStateOf(false) }
        AlertDialog(
            onDismissRequest = { if (!isLoading) showEditProfileDialog = false },
            title = { Text(if (appState.language == "English") "Edit Profile" else "प्रोफ़ाइल संपादित करें") },
            text = {
                OutlinedTextField(
                    value = tempName,
                    onValueChange = { tempName = it },
                    label = { Text(if (appState.language == "English") "Name" else "नाम") }
                )
            },
            confirmButton = {
                TextButton(
                    enabled = !isLoading,
                    onClick = {
                        isLoading = true
                        val profileUpdates = UserProfileChangeRequest.Builder()
                            .setDisplayName(tempName)
                            .build()
                        auth.currentUser?.updateProfile(profileUpdates)?.addOnCompleteListener { task ->
                            isLoading = false
                            if (task.isSuccessful) {
                                appState.userName = tempName
                                showEditProfileDialog = false
                            } else {
                                Toast.makeText(context, "Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                ) { Text(if (appState.language == "English") "Save" else "सहेजें") }
            },
            dismissButton = {
                TextButton(onClick = { if (!isLoading) showEditProfileDialog = false }) { Text(if (appState.language == "English") "Cancel" else "रद्द करें") }
            }
        )
    }

    if (showChangeEmailDialog) {
        var tempEmail by remember { mutableStateOf(appState.userEmail) }
        var isLoading by remember { mutableStateOf(false) }
        AlertDialog(
            onDismissRequest = { if (!isLoading) showChangeEmailDialog = false },
            title = { Text(if (appState.language == "English") "Change Email" else "ईमेल बदलें") },
            text = {
                OutlinedTextField(
                    value = tempEmail,
                    onValueChange = { tempEmail = it },
                    label = { Text(if (appState.language == "English") "New Email / Gmail" else "नया ईमेल / जीमेल") }
                )
            },
            confirmButton = {
                TextButton(
                    enabled = !isLoading,
                    onClick = {
                        isLoading = true
                        auth.currentUser?.verifyBeforeUpdateEmail(tempEmail)?.addOnCompleteListener { task ->
                            isLoading = false
                            if (task.isSuccessful) {
                                appState.userEmail = tempEmail
                                showChangeEmailDialog = false
                                Toast.makeText(context, "Verification email sent. Please verify.", Toast.LENGTH_LONG).show()
                            } else {
                                Toast.makeText(context, "Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                ) { Text(if (appState.language == "English") "Save" else "सहेजें") }
            },
            dismissButton = {
                TextButton(onClick = { if (!isLoading) showChangeEmailDialog = false }) { Text(if (appState.language == "English") "Cancel" else "रद्द करें") }
            }
        )
    }

    if (showChangePasswordDialog) {
        var tempPassword by remember { mutableStateOf("") }
        var isLoading by remember { mutableStateOf(false) }
        AlertDialog(
            onDismissRequest = { if (!isLoading) showChangePasswordDialog = false },
            title = { Text("Change Password") },
            text = {
                OutlinedTextField(
                    value = tempPassword,
                    onValueChange = { tempPassword = it },
                    label = { Text("New Password") }
                )
            },
            confirmButton = {
                TextButton(
                    enabled = !isLoading,
                    onClick = {
                        isLoading = true
                        auth.currentUser?.updatePassword(tempPassword)?.addOnCompleteListener { task ->
                            isLoading = false
                            if (task.isSuccessful) {
                                showChangePasswordDialog = false
                                Toast.makeText(context, "Password updated successfully", Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(context, "Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                ) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { if (!isLoading) showChangePasswordDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
fun ProfileCard(name: String, email: String, imageUri: Uri?, onClick: () -> Unit, onChangePhotoClick: () -> Unit) {
    val appState = LocalAppState.current
    GlassCard(modifier = Modifier.fillMaxWidth().clickable { onClick() }) {
        Row(
            modifier = Modifier.padding(20.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(20.dp))
                    .clickable { onChangePhotoClick() },
                contentAlignment = Alignment.Center
            ) {
                if (imageUri != null) {
                    AsyncImage(
                        model = imageUri,
                        contentDescription = "Profile Photo",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(20.dp)).background(MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(20.dp))
                    )
                } else {
                    Icon(Icons.Default.Person, contentDescription = null, tint = Color.White, modifier = Modifier.size(32.dp))
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(name, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = MaterialTheme.colorScheme.onBackground)
                Text(if (appState.language == "English") "Class 9 Student" else "कक्षा 9 का छात्र", fontSize = 14.sp, color = MaterialTheme.colorScheme.primary)
                Text(email, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(Icons.Default.Edit, contentDescription = "Edit Profile", tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun SettingsItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector, 
    title: String, 
    value: String? = null, 
    textColor: Color = MaterialTheme.colorScheme.onBackground,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.width(16.dp))
            Text(title, color = textColor, fontSize = 16.sp)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (value != null) {
                Text(value, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 14.sp)
                Spacer(modifier = Modifier.width(8.dp))
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
