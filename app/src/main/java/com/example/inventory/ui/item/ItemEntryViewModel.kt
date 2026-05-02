/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example.inventory.ui.item

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.inventory.data.Item
import com.example.inventory.data.ItemsRepository
import java.text.NumberFormat
import kotlin.text.toDoubleOrNull
import kotlin.text.toIntOrNull

/**
 * ViewModel to validate and insert items in the Room database.
 */
class ItemEntryViewModel(private val itemsRepository: ItemsRepository) : ViewModel() {

    /**
     * Holds current item ui state
     */
    var itemUiState by mutableStateOf(ItemUiState())
        private set

    /**
     * Updates the [itemUiState] with the value provided in the argument. This method also triggers
     * a validation for input values.
     */
    fun updateUiState(userDetails: itemDetails) {
        itemUiState =
            ItemUiState(userDetails = userDetails, isEntryValid = validateInput(userDetails))
    }

    private fun validateInput(uiState: itemDetails = itemUiState.userDetails): Boolean {
        return with(uiState) {
            name.isNotBlank() && price.isNotBlank() && quantity.isNotBlank() && description.isNotBlank()
        }
    }
    suspend fun saveItem() {
        if (validateInput()) {
            itemsRepository.insertItem(itemUiState.userDetails.toItem())
        }
    }
}


/**
 * Represents Ui State for an Item.
 */
data class ItemUiState(
    val userDetails: itemDetails = itemDetails(),
    val isEntryValid: Boolean = false
)

data class itemDetails(
    val id: Int = 0,
    val name: String = "",
    val description: String = "",
    val price: String = "",
    val quantity: String = "",
    val promotion : String = ""
)

/**
 * Extension function to convert [itemDetails] to [Item]. If the value of [itemDetails.price] is
 * not a valid [Double], then the price will be set to 0.0. Similarly if the value of
 * [itemDetails.quantity] is not a valid [Int], then the quantity will be set to 0
 */
fun itemDetails.toItem(): Item = Item(
    id = id,
    name = name,
    description = description,
    price = price.toDoubleOrNull() ?: 0.0,
    quantity = quantity.toIntOrNull() ?: 0,
    promotion = promotion.toDoubleOrNull() ?: 0.0
)

fun Item.formatedPrice(): String {
    return NumberFormat.getCurrencyInstance().format(price)
}

/**
 * Extension function to convert [Item] to [ItemUiState]
 */
fun Item.toItemUiState(isEntryValid: Boolean = false): ItemUiState = ItemUiState(
    userDetails = this.toItemDetails(),
    isEntryValid = isEntryValid
)

/**
 * Extension function to convert [Item] to [itemDetails]
 */
fun Item.toItemDetails(): itemDetails = itemDetails(
    id = id,
    name = name,
    price = price.toString(),
    quantity = quantity.toString(),
    description = description,
    promotion = promotion.toString()
)
