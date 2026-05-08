package com.example.kashtakala.ui.estimator

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.example.kashtakala.util.*
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class EstimatorViewModel @Inject constructor() : ViewModel() {
    var step by mutableIntStateOf(1)
    var selectedType by mutableStateOf(FurnitureType.WARDROBE)
    var length by mutableStateOf("")
    var width by mutableStateOf("")
    var height by mutableStateOf("")
    var unit by mutableStateOf(UnitType.FEET)
    var selectedWood by mutableStateOf(WoodType.TEAK)
    var result by mutableStateOf<EstimationResult?>(null)

    fun calculate() {
        val dims = Dimensions(
            length.toDoubleOrNull() ?: 0.0,
            width.toDoubleOrNull() ?: 0.0,
            height.toDoubleOrNull() ?: 0.0,
            unit
        )
        result = WoodEstimator.calculate(selectedType, dims, selectedWood)
        step = 4 // Result step
    }
}

@Composable
fun EstimatorScreen(viewModel: EstimatorViewModel = hiltViewModel()) {
    Column(modifier = Modifier.padding(16.dp)) {
        LinearProgressIndicator(
            progress = { viewModel.step / 4f },
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        )

        when (viewModel.step) {
            1 -> FurnitureTypeStep(viewModel)
            2 -> DimensionsStep(viewModel)
            3 -> WoodTypeStep(viewModel)
            4 -> ResultStep(viewModel)
        }
    }
}

@Composable
fun FurnitureTypeStep(vm: EstimatorViewModel) {
    Column {
        Text("Select Furniture Type", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        FurnitureType.values().forEach { type ->
            OutlinedButton(
                onClick = { vm.selectedType = type; vm.step = 2 },
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                colors = if (vm.selectedType == type) ButtonDefaults.outlinedButtonColors(containerColor = MaterialTheme.colorScheme.primaryContainer) else ButtonDefaults.outlinedButtonColors()
            ) {
                Text(type.name.replace("_", " "))
            }
        }
    }
}

@Composable
fun DimensionsStep(vm: EstimatorViewModel) {
    Column {
        Text("Enter Dimensions", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(value = vm.length, onValueChange = { vm.length = it }, label = { Text("Length") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = vm.width, onValueChange = { vm.width = it }, label = { Text("Width") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = vm.height, onValueChange = { vm.height = it }, label = { Text("Height") }, modifier = Modifier.fillMaxWidth())
        
        Row(Modifier.padding(vertical = 16.dp)) {
            UnitType.values().forEach { u ->
                FilterChip(
                    selected = vm.unit == u,
                    onClick = { vm.unit = u },
                    label = { Text(u.name) },
                    modifier = Modifier.padding(end = 8.dp)
                )
            }
        }
        
        Button(onClick = { vm.step = 3 }, modifier = Modifier.fillMaxWidth()) {
            Text("Next: Select Wood")
        }
    }
}

@Composable
fun WoodTypeStep(vm: EstimatorViewModel) {
    Column {
        Text("Select Wood Type", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        WoodType.values().forEach { wood ->
            Card(
                onClick = { vm.selectedWood = wood; vm.calculate() },
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(wood.name, style = MaterialTheme.typography.titleMedium)
                    Text("₹${wood.pricePerSqFt}/sqft", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
fun ResultStep(vm: EstimatorViewModel) {
    val res = vm.result ?: return
    Column {
        Text("Estimation Result", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        ResultCard("Total Cost", "₹${"%.2f".format(res.estimatedCost)}")
        ResultCard("Surface Area", "${"%.2f".format(res.surfaceArea)} sqft")
        ResultCard("Wood Needed", "${"%.2f".format(res.totalWoodNeeded)} sqft")
        
        Spacer(modifier = Modifier.weight(1f))
        Button(onClick = { vm.step = 1 }, modifier = Modifier.fillMaxWidth()) {
            Text("New Estimate")
        }
    }
}

@Composable
fun ResultCard(label: String, value: String) {
    Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label)
            Text(value, fontWeight = FontWeight.Bold)
        }
    }
}
