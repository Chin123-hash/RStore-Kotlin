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

package com.example.inventory

import android.app.Application
import com.example.inventory.data.AppContainer
import com.example.inventory.data.AppDataContainer
import com.example.inventory.data.ItemDao
import com.example.inventory.data.ItemsRepository
import com.example.inventory.data.OfflineItemsRepository
import com.example.inventory.data.OfflineUsersRepository
import com.example.inventory.data.UsersRepository
import android.content.Context
import android.util.Log
import com.example.inventory.data.*



class InventoryApplication : Application() {

    /**
     * AppContainer instance used by the rest of classes to obtain dependencies
     */
    lateinit var container: AppContainer
    private set
    override fun onCreate() {
        super.onCreate()
        Log.d("InventoryApplication", "Application onCreate called")
        container = AppContainer(this)
    }

    class AppContainer(context: Context) {
        init {
            Log.d("AppContainer", "Initializing AppContainer")
        }
        // Database instance
        private val database: RStoreDatabase = RStoreDatabase.getDatabase(context)

        // DAO instances
        private val itemDao: ItemDao = database.itemDao()
        private val userDao: UserDao = database.userDao()
        private val salesDao: SalesDao = database.salesDao()
        private val materialDao: MaterialDao = database.materialDao()


        // Repository instances
        val itemsRepository: ItemsRepository = OfflineItemsRepository(itemDao)
        val UsersRepository: UsersRepository = OfflineUsersRepository(userDao) // Replace with your implementation
        val SalesRepository: SalesRepository = SalesRepository(salesDao)
        val MaterialRepository: MaterialRepository = MaterialRepository(materialDao)

    }
    }



