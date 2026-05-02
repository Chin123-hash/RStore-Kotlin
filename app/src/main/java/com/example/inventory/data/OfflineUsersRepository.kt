package com.example.inventory.data

import kotlinx.coroutines.flow.Flow

class OfflineUsersRepository(private val UserDao: UserDao) : UsersRepository {
    override suspend fun getAllUsersStream(): List<User> = UserDao.getAllUsers()

    override fun getUserStream(id: Int): Flow<User?> = UserDao.getUser(id)

    override suspend fun insertUser(user: User) = UserDao.insert(user)

    override suspend fun deleteUser(user: User) = UserDao.delete(user)

    override suspend fun updateUser(user: User) = UserDao.update(user)
}
