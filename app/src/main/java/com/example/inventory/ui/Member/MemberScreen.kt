package com.example.inventory.ui.Member

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.inventory.BottomNavigationBar
import com.example.inventory.InventoryTopAppBar
import com.example.inventory.data.User

@Composable
fun MembersScreen(viewModel: MemberViewModel, navigateBack: () -> Unit, currentRoute: String,
                  onNavigate: (String) -> Unit,  onNavigateUp: () -> Unit, navigateToAcc: () -> Unit

                  ) {
    // Observe members from the ViewModel
    val members = viewModel.members.collectAsState().value  // Correct way to collect a StateFlow in Compose

    // Fetch members only once on Composable first launch
    LaunchedEffect(Unit) {
        viewModel.getMembers()  // Fetch members
    }
    Scaffold(
        topBar = {
            AdminTopAppBar(navigateBack, navigateToAcc)

        },
        bottomBar = {
            BottomNavigationBar(
                currentRoute = currentRoute,
                onItemSelected = { onNavigate(it.route)})
        },
        content = { innerPadding ->
            // Content of the screen (LazyColumn with members)
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .padding(innerPadding) // To avoid content overlap with the bars
                    .padding(16.dp)
            ) {
                items(members.size) { index ->  // Iterate using the size of the members list
                    val member = members[index]  // Get member by index
                    MemberCard(user = member)  // Pass member to the card
                }
            }
        }
    )

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminTopAppBar(navigateBack: () -> Unit, navigateToAcc:()->Unit) {
    InventoryTopAppBar(
        title = "Members",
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
fun MemberCard(user: User, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.size(200.dp, 120.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = Color(0xFFE7EBF0) // Set the background color here
        )
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = user.name,  // Display user name
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 8.dp)
            )

        }
    }
}

