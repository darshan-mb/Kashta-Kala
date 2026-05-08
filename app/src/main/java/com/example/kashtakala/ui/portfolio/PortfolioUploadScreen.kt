package com.example.kashtakala.ui.portfolio

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun PortfolioUploadScreen(
    viewModel: PortfolioViewModel = hiltViewModel(),
    onComplete: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var material by remember { mutableStateOf("") }
    var cost by remember { mutableStateOf("") }
    var caption by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
        Text("Upload New Project", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        
        OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Project Title") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = material, onValueChange = { material = it }, label = { Text("Material Used") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = cost, onValueChange = { cost = it }, label = { Text("Cost Range (₹)") }, modifier = Modifier.fillMaxWidth())
        
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { /* Pick Image Logic */ }, modifier = Modifier.fillMaxWidth()) {
            Text("Select Photos")
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        Button(
            onClick = {
                viewModel.addProject(title, "placeholder_path", material, 5, cost, caption)
                onComplete()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save to Portfolio")
        }
    }
}
