package com.example.kashtakala.ui.tools

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun ToolsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Kala Tools", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("Precision instruments for the modern artisan.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        
        Spacer(modifier = Modifier.height(24.dp))
        
        KalaConverterCard()
        
        Spacer(modifier = Modifier.height(16.dp))
        
        CubicFeetCalculatorCard()
    }
}

@Composable
fun KalaConverterCard() {
    var feet by remember { mutableStateOf("") }
    var inches by remember { mutableStateOf("") }
    
    val totalInches = (feet.toDoubleOrNull() ?: 0.0) * 12 + (inches.toDoubleOrNull() ?: 0.0)
    val mm = totalInches * 25.4

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text("Feet-Inches to MM", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = feet,
                    onValueChange = { feet = it },
                    label = { Text("Feet") },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("0") }
                )
                OutlinedTextField(
                    value = inches,
                    onValueChange = { inches = it },
                    label = { Text("Inches") },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("0") }
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Result", style = MaterialTheme.typography.labelSmall)
                    Text("${"%.2f".format(mm)} mm", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun CubicFeetCalculatorCard() {
    var length by remember { mutableStateOf("") }
    var width by remember { mutableStateOf("") }
    var thickness by remember { mutableStateOf("") }
    
    val l = length.toDoubleOrNull() ?: 0.0
    val w = width.toDoubleOrNull() ?: 0.0
    val t = thickness.toDoubleOrNull() ?: 0.0
    val cft = (l * w * t) / 1728.0 // Assuming L, W, T are in inches

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text("Cubic Feet (CFT) Calculator", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Text("Enter dimensions in inches", style = MaterialTheme.typography.labelSmall)
            Spacer(modifier = Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = length, onValueChange = { length = it }, label = { Text("L (in)") }, modifier = Modifier.weight(1f))
                OutlinedTextField(value = width, onValueChange = { width = it }, label = { Text("W (in)") }, modifier = Modifier.weight(1f))
                OutlinedTextField(value = thickness, onValueChange = { thickness = it }, label = { Text("T (in)") }, modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Volume", style = MaterialTheme.typography.labelSmall)
                    Text("${"%.3f".format(cft)} CFT", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
