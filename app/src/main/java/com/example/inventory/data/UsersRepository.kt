package com.example.inventory.data

import kotlinx.coroutines.flow.Flow
import com.example.inventory.data.User

/**
 * Repository that provides insert, update, delete, and retrieve of [Item] from a given data source.
 */
interface UsersRepository {

    suspend fun getAllUsersStream(): List<User>


    fun getUserStream(id: Int): Flow<User?>


    suspend fun insertUser(user: User)


    suspend fun deleteUser(user: User)


    suspend fun updateUser(user: User)
}