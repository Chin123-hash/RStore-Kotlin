package com.example.inventory.ui.Admin

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.example.inventory.data.Item
import com.example.inventory.data.ItemsRepository
import com.example.inventory.data.SalesData
import com.example.inventory.data.SalesRepository

class SalesViewModel(salesRepository: SalesRepository, itemsRepository: ItemsRepository) : ViewModel(){
    val salesByItem: LiveData<List<SalesData>> = salesRepository.getSalesByItem().asLiveData()
    val totalSales: LiveData<Double> = salesRepository.getTotalSales().asLiveData()
    val items: LiveData<List<Item>> = itemsRepository.getAllItemsStream().asLiveData()

}
