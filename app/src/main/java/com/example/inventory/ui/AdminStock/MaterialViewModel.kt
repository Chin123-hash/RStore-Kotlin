package com.example.inventory.ui.AdminStock

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventory.data.Material
import com.example.inventory.data.MaterialRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MaterialViewModel(private val repository: MaterialRepository) : ViewModel() {

    private val _materials = MutableStateFlow<List<Material>>(emptyList())
    val materials: StateFlow<List<Material>> = _materials

    init {
        viewModelScope.launch {
            repository.populateDefaultMaterials() // Safe for background threads
            fetchMaterials() // Load materials
        }
    }

    private suspend fun fetchMaterials() {
        _materials.value = repository.getAllMaterials()
    }

    fun updateMaterialAmount(material: Material, updatedAmount: Int) {
        viewModelScope.launch {
            // Calculate the difference in amount
            val usageIncrement = updatedAmount - material.amount  // Positive if stock is added, negative if stock is reduced
            val updatedMaterial = material.copy(
                amount = updatedAmount,
                // Only adjust usage when stock is reduced, and ensure usage is positive
                usage = if (usageIncrement < 0) material.usage + (-usageIncrement) else material.usage
            )
            // Update the material in the repository
            repository.updateMaterial(updatedMaterial)
            // Refresh the materials to reflect the change in the UI
            fetchMaterials()
        }
    }



}
