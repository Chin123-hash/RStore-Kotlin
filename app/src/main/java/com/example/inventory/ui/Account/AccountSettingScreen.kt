package com.example.inventory.ui.Account
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.inventory.InventoryTopAppBar
import com.example.inventory.R
import com.example.inventory.data.Item
import com.example.inventory.ui.item.formatedPrice
import com.example.inventory.ui.navigation.NavigationDestination
import com.example.inventory.ui.theme.InventoryTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventory.ui.AppViewModelProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.inventory.BottomNavigationBar
import java.text.NumberFormat

@Composable
fun AccountSettingsScreen(
    navigateBack: () -> Unit,
    currentRoute: String,
    onNavigate: (String) -> Unit,
    onNavigateUp: () -> Unit,
    LogOut:() -> Unit,
    navigateToAcc: () -> Unit,

) {
    var modifier: Modifier
    Scaffold(
        topBar = {
            // Top bar with navigation back action
            AdminTopAppBar(navigateBack,navigateToAcc)
        },
        bottomBar = {

            BottomNavigationBar(
                currentRoute = currentRoute,
                onItemSelected = { onNavigate(it.route) }
            )
        },
        content = { innerPadding ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth().padding(innerPadding)
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                AccountOptions() // Account options UI component
                Spacer(modifier = Modifier.height(50.dp))

                Button(
                    onClick = LogOut,
                    modifier = Modifier
                        .fillMaxWidth(0.8f) // Makes the button 80% of the screen width
                        .height(50.dp) // Custom button height
                ) {
                    Text(text = "Log Out")
                }
            }
        }
    )
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminTopAppBar(navigateBack: () -> Unit, navigateToAcc:()->Unit) {
    InventoryTopAppBar(
        title = "Account Setting",
        canNavigateBack = true,
        navigateUp = navigateBack,
        actions = {
            IconButton(onClick = { navigateToAcc() }) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Profile"
                )
            }
        }
    )
}


@Composable
fun AccountOptions() {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        AccountOptionItem("Change Password")
        AccountOptionItem("Change Username")
        AccountOptionItem("Change Profile Picture")
        AccountOptionItem("Change Phone No.")
        AccountOptionItem("Change Email")
    }
}

@Composable
fun AccountOptionItem(option: String) {
    Card(

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
        shape = CutCornerShape(20.dp)
    ) {
        Text(
            text = option,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier
                .padding(16.dp)
        )
    }
}
