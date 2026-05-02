package com.example.inventory.data

import androidx.room.*

@Dao
interface MaterialDao {

    // Retrieve all materials
    @Query("SELECT * FROM materials")
    suspend fun getAllMaterials(): List<Material>

    // Insert a new material
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMaterial(material: Material)

    // Update an existing material
    @Update
    suspend fun updateMaterial(material: Material)

    // Delete a material
    @Delete
    suspend fun deleteMaterial(material: Material)

    // Get a single material by ID
    @Query("SELECT * FROM materials WHERE id = :id")
    suspend fun getMaterialById(id: Int): Material?
}