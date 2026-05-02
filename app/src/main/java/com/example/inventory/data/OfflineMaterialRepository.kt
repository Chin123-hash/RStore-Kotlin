package com.example.inventory.data

class OfflineMaterialRepository(private val materialDao: MaterialDao) {

    private val cachedMaterials = mutableListOf<Material>()

    suspend fun getAllMaterials(): List<Material> {
        if (cachedMaterials.isEmpty()) {
            cachedMaterials.addAll(materialDao.getAllMaterials())
        }
        return cachedMaterials
    }

    // Insert a new material and update the cache
    suspend fun insertMaterial(material: Material) {
        materialDao.insertMaterial(material)
        cachedMaterials.add(material)
    }

    // Update an existing material and update the cache
    suspend fun updateMaterial(material: Material) {
        materialDao.updateMaterial(material)
        cachedMaterials.replaceAll { if (it.id == material.id) material else it }
    }

    // Delete a material and update the cache
    suspend fun deleteMaterial(material: Material) {
        materialDao.deleteMaterial(material)
        cachedMaterials.removeIf { it.id == material.id }
    }

    // Get a material by ID from the cache
    suspend fun getMaterialById(id: Int): Material? {
        return cachedMaterials.find { it.id == id } ?: materialDao.getMaterialById(id)
    }
}
