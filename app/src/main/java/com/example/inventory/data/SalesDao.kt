package com.example.inventory.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SalesDao{
    @Insert
    suspend fun insertSale(sales: Sales)

    @Query("SELECT SUM(quantitySold) FROM sales WHERE itemId = :itemId")
    fun getTotalQuantitySold(itemId: Int): Flow<Int>

    @Query("SELECT SUM(totalPrice) FROM sales")
    fun getTotalSales(): Flow<Double>

    @Query("""
    SELECT 
        item.name AS productName, 
        SUM(sales.quantitySold) AS totalSold 
    FROM sales 
    INNER JOIN item ON sales.itemId = item.id 
    GROUP BY item.name
""")
    fun getSalesByItem(): Flow<List<SalesData>>
}

data class SalesData(
    val productName: String, // New field for product name
    val totalSold: Double      // Total quantity sold
)
