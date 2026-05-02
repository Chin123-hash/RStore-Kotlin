package com.example.inventory.ui.Login

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.inventory.InventoryTopAppBar
import com.example.inventory.R
import com.example.inventory.data.RStoreDatabase
import com.example.inventory.ui.navigation.NavigationDestination
import com.example.inventory.ui.theme.InventoryTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import android.util.Log
import kotlinx.coroutines.withContext

object LoginDestination : NavigationDestination {
    override val route = "login"
    override val titleRes = R.string.menu
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    navigateToLogin : (String)-> Unit = {},
    navigateToSignUp : ()-> Unit = {}
) {

    val HandwritingFont = FontFamily(
        Font(R.font.dancing_script_regular, FontWeight.Normal),
        Font(R.font.dancing_script_bold, FontWeight.Bold)
    )
    Scaffold(
        topBar = {
            InventoryTopAppBar(
                title = "Welcome to RStore",
                modifier = Modifier.padding(top = 25.dp),
                textStyle = TextStyle(
                   fontFamily = HandwritingFont,
                   fontWeight = FontWeight.Bold,
                    fontSize = 40.sp
                ) ,
                canNavigateBack = false,
            )
        },)
        { innerPadding ->
          LoginBody(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(top = 130.dp),

              navigateToSignUp = navigateToSignUp,
              navigateToLogin = navigateToLogin
            )
        }

}
@Composable
    fun LoginBody(modifier: Modifier,
                  navigateToSignUp: () -> Unit,
                  navigateToLogin: (String) -> Unit ){
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = LocalContext.current
        Column (
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally,

            ){
            EditField(
            value = username,
            onValueChange = { username = it },
            label = "Username",
            modifier = Modifier.padding(30.dp)
        )
        PasswordTextField(
            password = password,
            onPasswordChange = { password = it },
            modifier = Modifier.padding(30.dp)
        )
        Button(
            onClick = {
                CoroutineScope(Dispatchers.IO).launch {
                    val role = getUserRole(context, username, password)
                    withContext(Dispatchers.Main) {
                        if (role != null) {
                            navigateToLogin(role)
                        } else {
                            Toast.makeText(context, "Invalid username or password", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            },
            modifier = Modifier.padding(16.dp).width(200.dp)
        ) {
            Text("Login")

        }
        Spacer(modifier = Modifier.height(16.dp))

            // Sign-up text link
            Text(
                text = "Don't have an account? Sign Up",
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.clickable { navigateToSignUp() }
            )
    }
}




@Composable
fun EditField(
    label: String,
//    @DrawableRes leadingIcon: Int,
    value:String,
    onValueChange: (String) -> Unit,
    modifier: Modifier
) {
    TextField(
        label = { Text(text = label)},
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        modifier = modifier
//        keyboardOptions = keyboardOptions,
//        leadingIcon = { Icon(painter = painterResource(id = leadingIcon), null) },
    )

}

@Composable
fun PasswordTextField(
    password: String,
    onPasswordChange: (String) -> Unit,
    modifier: Modifier
) {
    // State to track password visibility
    var isPasswordVisible by remember { mutableStateOf(false) }

    // TextField
    TextField(
        value = password,
        onValueChange = onPasswordChange,
        label = { Text("Password") },
        singleLine = true,
        visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            val icon = if (isPasswordVisible) {
                Icons.Default.Visibility
            } else {
                Icons.Default.VisibilityOff
            }
            val description = if (isPasswordVisible) "Hide password" else "Show password"

            IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                Icon(imageVector = icon, contentDescription = description)
            }
        },
        modifier = modifier
    )
}

fun getUserRole(context: Context, name: String, password: String): String? {

    val db = RStoreDatabase.getDatabase(context)
    val userDao = db.userDao()
    return userDao.getUserRole(name, password)

}

@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() {
    InventoryTheme {
        LoginScreen(
        )
    }
}