package com.example.kashtakala.ui.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.kashtakala.data.local.UserPreferences
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(
    userPreferences: UserPreferences // Injected via Hilt in a real app
) {
    val scope = rememberCoroutineScope()
    val name by userPreferences.carpenterName.collectAsState(initial = "")
    val shop by userPreferences.shopName.collectAsState(initial = "")

    Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
        Text("Settings", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))

        Text("Profile info", style = MaterialTheme.typography.titleMedium)
        ListItem(
            headlineContent = { Text("Carpenter Name") },
            supportingContent = { Text(name) }
        )
        ListItem(
            headlineContent = { Text("Shop Name") },
            supportingContent = { Text(shop) }
        )

        Divider(Modifier.padding(vertical = 16.dp))
        
        Text("App Preferences", style = MaterialTheme.typography.titleMedium)
        ListItem(
            headlineContent = { Text("Dark Mode") },
            trailingContent = { Switch(checked = true, onCheckedChange = {}) } // Placeholder
        )
        ListItem(
            headlineContent = { Text("Language") },
            supportingContent = { Text("English / ಕನ್ನಡ") }
        )

        Spacer(modifier = Modifier.weight(1f))
        Text("Version 1.0.0", style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(16.dp))
    }
}
