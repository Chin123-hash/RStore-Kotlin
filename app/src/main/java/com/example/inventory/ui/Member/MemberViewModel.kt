package com.example.inventory.ui.Member

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventory.data.User
import com.example.inventory.data.UsersRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MemberViewModel(private val usersRepository: UsersRepository) : ViewModel() {

        // Expose users as LiveData or State
        private val _members = MutableStateFlow<List<User>>(emptyList())  // MutableStateFlow for State
        val members: StateFlow<List<User>> = _members

        // Fetch users from the repository and update StateFlow
        suspend fun getMembers() {
            _members.value =
                usersRepository.getAllUsersStream() // Assuming getMembers() is a suspend function from repository
        }

}
