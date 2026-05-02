package com.example.inventory.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "sales",
    foreignKeys = [
        ForeignKey(
            entity = Item::class, // Reference the parent entity
            parentColumns = ["id"], // Column in parent entity (Item)
            childColumns = ["itemId"], // Column in child entity (Sales)
            onDelete = ForeignKey.CASCADE // Handle what happens on deletion
        )
    ]
)
data class Sales(
    @PrimaryKey(autoGenerate = true)
    val salesId: Int = 0, // Primary key for Sales
    val itemId: Int, // Foreign key referencing Item's id
    val quantitySold: Int,
    val totalPrice: Double,
)