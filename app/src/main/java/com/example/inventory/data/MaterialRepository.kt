package com.example.inventory.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MaterialRepository(private val materialDao: MaterialDao) {

    // Use suspend functions to make these operations safe for background threads
    suspend fun getAllMaterials(): List<Material> = materialDao.getAllMaterials()

    suspend fun updateMaterial(material: Material) {
        materialDao.updateMaterial(material)
    }

    suspend fun insertMaterial(material: Material) {
        materialDao.insertMaterial(material)
    }

    suspend fun populateDefaultMaterials() {
        // Check and populate default materials in a background thread
        if (materialDao.getAllMaterials().isEmpty()) {
            val defaultMaterials = listOf(
                Material(1, "Butter", "Anchor", 0, 0),
                Material(2, "Condensed Milk", "Nestlé", 0, 0),
                Material(3, "Glutinous Rice", "Elephant Brand", 0, 0),
                Material(4, "Sugar", "Gula Prai", 0, 0),
                Material(5, "Whipping Cream", "Anchor", 0, 0),
                Material(6, "Cookies", "Oreo", 0, 0),
            )
            defaultMaterials.forEach { materialDao.insertMaterial(it) }
        }
    }
}
