package com.example.inventory.ui.AdminStock

import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventory.BottomNavigationBar
import com.example.inventory.InventoryTopAppBar
import com.example.inventory.data.Material
import com.example.inventory.ui.AppViewModelProvider

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MaterialScreen(
    viewModel: MaterialViewModel = viewModel(factory = AppViewModelProvider.Factory),
    currentRoute: String,
    onNavigate: (String) -> Unit,
    navigateBack: () -> Unit,
    onNavigateUp: () -> Unit,
    navigateToAcc: () -> Unit,

    ) {
    val materials by viewModel.materials.collectAsState()

    val selectedMaterial = remember { mutableStateOf<Material?>(null) }

    Scaffold(
        topBar = { AdminTopAppBar(navigateBack,navigateToAcc) },
        bottomBar = {
            BottomNavigationBar(
                currentRoute = currentRoute,
                onItemSelected = { onNavigate(it.route) }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            MaterialTable(materials, onRowClick = { selectedMaterial.value = it })
            Spacer(modifier = Modifier.height(16.dp))
            BarChart(materials)
        }
    }

    selectedMaterial.value?.let { material ->
        UpdateMaterialDialog(
            material = material,
            onDismiss = { selectedMaterial.value = null }
        ) { updatedAmount ->
            viewModel.updateMaterialAmount(material, updatedAmount)
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminTopAppBar(navigateBack: () -> Unit,navigateToAcc: () -> Unit) {
    InventoryTopAppBar(
        title = "Ingredient Stock",
        canNavigateBack = true,
        navigateUp = navigateBack,
        actions = {
            IconButton(onClick = { navigateToAcc() }) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Profile"
                )
            }
        }
    )
}
@Composable
fun MaterialTable(materials: List<Material>, onRowClick: (Material) -> Unit) {
    Column {
        materials.forEach { material ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onRowClick(material) }
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = material.name)
                    Text(text = material.brand,color = Color.Gray)
                }
                Text(
                    text = "${material.amount} units",
                    color = if (material.amount <= 10) Color.Red else Color.Black
                )
            }
        }
    }
}

@Composable
fun UpdateMaterialDialog(material: Material, onDismiss: () -> Unit, onUpdate: (Int) -> Unit) {
    var updatedAmount by remember { mutableStateOf(material.amount.toString()) }

    AlertDialog(
        onDismissRequest = { onDismiss() },
        title = { Text("Edit") },
        text = {
            Column {
                Text("Insert the updated amount of ingredients")
                TextField(
                    value = updatedAmount,
                    onValueChange = { updatedAmount = it.filter { char -> char.isDigit() } },
                    label = { Text("Insert Amount") }
                )
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val newAmount = updatedAmount.toIntOrNull() ?: material.amount
                onUpdate(newAmount)
                onDismiss()
            }) {
                Text("Confirm")
            }
        },
        dismissButton = {
            TextButton(onClick = { onDismiss() }) {
                Text("Cancel")
            }
        }
    )
}


@Composable
fun BarChart(materials: List<Material>) {
    // Find the maximum usage value, default to 1 to avoid division by zero
    val maxUsage = materials.maxOfOrNull { it.usage }?.takeIf { it > 0 } ?: 1

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        materials.forEach { material ->
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
             if(material.usage>=0){   // Show the usage value above the bar
                Text(
                    text = material.usage.toString(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )}
                Spacer(modifier = Modifier.height(4.dp))
                // Render the bar
                Box(
                    modifier = Modifier
                        .height((material.usage.toFloat() / maxUsage * 100).dp)
                        .width(24.dp)
                        .background(MaterialTheme.colorScheme.primary)
                )
                Spacer(modifier = Modifier.height(4.dp))
                // Show the material name below the bar
                Text(text = material.name, style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

