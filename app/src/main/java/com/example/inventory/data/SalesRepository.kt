package com.example.inventory.data

import kotlinx.coroutines.flow.Flow

class SalesRepository(private val salesDao: SalesDao) {
    fun getSalesByItem(): Flow<List<SalesData>> = salesDao.getSalesByItem()
    fun getTotalSales(): Flow<Double> = salesDao.getTotalSales()
    suspend fun insertSale(sales: Sales) = salesDao.insertSale(sales)
}