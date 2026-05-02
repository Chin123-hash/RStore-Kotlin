package com.example.inventory.ui.Login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.inventory.data.User

import com.example.inventory.data.UsersRepository


/**
 * ViewModel to validate and insert items in the Room database.
 */
class LoginEntryViewModel(private val UsersRepository: UsersRepository) : ViewModel() {

    /**
     * Holds current item ui state
     */
    var UserUiState by mutableStateOf(UserUiState())
        private set

    /**
     * Updates the [UserUiState] with the value provided in the argument. This method also triggers
     * a validation for input values.
     */
    fun updateUiState(UserDetails: UserDetails) {
        UserUiState =
            UserUiState(
                UserDetails = UserDetails,
                isEntryValid = validateInput(UserDetails)
            )
    }

    private fun validateInput(uiState: UserDetails = UserUiState.UserDetails): Boolean {
        return with(uiState) {
            name.isNotBlank() &&
                    password.isNotBlank() &&
                    confirmPassword.isNotBlank() &&
                    password == confirmPassword
        }
    }

    suspend fun saveUser(showErrorPopup: (String) -> Unit) {
        if (!validateInput()) {
            showErrorPopup("Passwords do not match! Please ensure both fields are the same.")
            return
        }
        try {
            UsersRepository.insertUser(UserUiState.UserDetails.toItem())
        } catch (e: Exception) {
            showErrorPopup("Error saving user: ${e.message}")
        }
    }
}

/**
 * Represents Ui State for a User.
 */
data class UserUiState(
    val UserDetails: UserDetails = UserDetails(),
    val isEntryValid: Boolean = false
)

data class UserDetails(
    val id: Int = 0,
    val name: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val role: String = "user",
)

/**
 * Extension function to convert [UserDetails] to [User].
 */
fun UserDetails.toItem(): User = User(
    id = id,
    name = name,
    password = password,
   // confirmPassword = confirmPassword,
    role = role
)




