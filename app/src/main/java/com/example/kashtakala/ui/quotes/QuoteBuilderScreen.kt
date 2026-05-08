package com.example.kashtakala.ui.quotes

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun QuoteBuilderScreen(
    viewModel: QuoteViewModel = hiltViewModel(),
    onPreview: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
        Text("Quote Builder", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = viewModel.furnitureType,
            onValueChange = { viewModel.furnitureType = it },
            label = { Text("Furniture Type") },
            modifier = Modifier.fillMaxWidth()
        )
        
        OutlinedTextField(
            value = viewModel.materialCostInput,
            onValueChange = { viewModel.materialCostInput = it },
            label = { Text("Material Cost (₹)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))
        Text("Labor Details", style = MaterialTheme.typography.titleMedium)
        
        OutlinedTextField(
            value = viewModel.laborRateInput,
            onValueChange = { viewModel.laborRateInput = it },
            label = { Text("Daily Rate (₹/day)") },
            modifier = Modifier.fillMaxWidth()
        )
        
        Text("Days: ${viewModel.laborDays}")
        Slider(
            value = viewModel.laborDays.toFloat(),
            onValueChange = { viewModel.laborDays = it.toInt() },
            valueRange = 1f..60f,
            steps = 59
        )

        Spacer(modifier = Modifier.height(16.dp))
        Text("Profit Margin: ${(viewModel.profitMargin * 100).toInt()}%")
        Slider(
            value = viewModel.profitMargin.toFloat(),
            onValueChange = { viewModel.profitMargin = it.toDouble() },
            valueRange = 0f..0.3f
        )

        Spacer(modifier = Modifier.weight(1f))
        
        Card(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text("Estimated Total", style = MaterialTheme.typography.labelLarge)
                Text("₹${"%.2f".format(viewModel.calculateTotal())}", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
            }
        }

        Button(
            onClick = { viewModel.generateNarrative(); onPreview() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Preview Quote")
        }
    }
}
