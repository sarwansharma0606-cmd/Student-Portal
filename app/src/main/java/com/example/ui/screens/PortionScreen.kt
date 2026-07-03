package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.MockData
import com.example.ui.components.GlassCard

@Composable
fun PortionScreen() {
    val appState = com.example.ui.state.LocalAppState.current
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = if (appState.language == "English") 
        listOf("1st Portion", "2nd Portion", "3rd Portion")
    else
        listOf("पहला भाग", "दूसरा भाग", "तीसरा भाग")

    var selectedCategory by remember { mutableStateOf("Unit Test") }
    val categories = if (appState.language == "English")
        listOf("Unit Test", "Exam")
    else
        listOf("यूनिट टेस्ट", "परीक्षा")

    val currentPortionsRaw = when (selectedTab) {
        0 -> MockData.portionsTerm1
        1 -> MockData.portionsTerm2
        else -> MockData.portionsTerm3
    }
    
    val currentPortions = currentPortionsRaw.filter { 
        it.category == if (selectedCategory == "Unit Test" || selectedCategory == "यूनिट टेस्ट") "Unit Test" else "Exam"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TopBarTitle(if (appState.language == "English") "Portion System" else "भाग प्रणाली", Icons.Default.LibraryBooks)
        Spacer(modifier = Modifier.height(24.dp))
        
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.LibraryBooks,
                    contentDescription = null,
                    modifier = Modifier.size(40.dp).background(MaterialTheme.colorScheme.primary.copy(0.2f), RoundedCornerShape(12.dp)).padding(8.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(if (appState.language == "English") "Class 9 - Portions" else "कक्षा 9 - पाठ्यक्रम", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
                    Text(if (appState.language == "English") "1st, 2nd & 3rd Portion Details" else "पहला, दूसरा और तीसरा भाग विवरण", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            tabs.forEachIndexed { index, title ->
                Button(
                    onClick = { selectedTab = index },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedTab == index) MaterialTheme.colorScheme.primary else Color.Transparent,
                        contentColor = if (selectedTab == index) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(title, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f), RoundedCornerShape(16.dp)),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            categories.forEach { title ->
                Button(
                    onClick = { selectedCategory = title },
                    modifier = Modifier.weight(1f).padding(4.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedCategory == title) MaterialTheme.colorScheme.secondary else Color.Transparent,
                        contentColor = if (selectedCategory == title) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(title, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(currentPortions) { portion ->
                PortionCard(portion, appState.language)
            }
            
            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}

@Composable
fun PortionCard(portion: com.example.model.Portion, language: String) {
    val progressText = when {
        portion.progress >= 1.0f -> if (language == "English") "Completed" else "पूरा हुआ"
        portion.progress <= 0.0f -> if (language == "English") "Coming Soon" else "जल्द आ रहा है"
        else -> "${(portion.progress * 100).toInt()}%"
    }

    val progressColor = when {
        portion.progress >= 1.0f -> Color(0xFF00C853)
        portion.progress <= 0.0f -> MaterialTheme.colorScheme.onSurfaceVariant
        else -> Color(0xFFFF9800)
    }

    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(20.dp).fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(portion.subject, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.onBackground)
                    Text("${portion.chapters.size} ${if (language == "English") "Chapters" else "अध्याय"}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Box(
                    modifier = Modifier.background(progressColor.copy(alpha = 0.1f), RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(progressText, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = progressColor)
                }
            }
            
            if (portion.progress > 0.0f && portion.progress < 1.0f) {
                Spacer(modifier = Modifier.height(16.dp))
                LinearProgressIndicator(
                    progress = { portion.progress },
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                    color = progressColor,
                    trackColor = progressColor.copy(alpha = 0.2f),
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Chapters Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f), RoundedCornerShape(12.dp))
                    .padding(16.dp)
            ) {
                Column {
                    Text(if (language == "English") "Syllabus:" else "पाठ्यक्रम:", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(bottom = 8.dp))
                    portion.chapters.forEachIndexed { index, chapter ->
                        Row(modifier = Modifier.padding(vertical = 4.dp), verticalAlignment = Alignment.Top) {
                            Text("${index + 1}.", fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.width(24.dp))
                            Text(chapter, fontSize = 14.sp, color = MaterialTheme.colorScheme.onBackground)
                        }
                    }
                }
            }
        }
    }
}
