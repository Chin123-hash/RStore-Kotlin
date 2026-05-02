package com.example.inventory.ui.User

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inventory.R

class StoreActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                StoreScreen()
            }
        }
    }
}

@Composable
fun StoreScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5)) // Light gray background
    ) {
//        // Top App Bar
//        CustomTopAppBar()

        // Image Section
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .background(Color.Gray),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Some Picture", color = Color.White, fontSize = 16.sp)
        }

        // Tab Section with Content
        TabSectionWithContent()
    }
}

//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun CustomTopAppBar() {
//    SmallTopAppBar(
//        title = {
//            Text(
//                text = "R's Store",
//                fontSize = 24.sp,
//                fontWeight = FontWeight.Bold,
//                textAlign = TextAlign.Center,
//                modifier = Modifier.fillMaxWidth()
//            )
//        },
////        navigationIcon = {
////            IconButton(onClick = { /* Notification action */ }) {
////                Icon(Icons.Default.Notifications, contentDescription = "Notification")
////            }
////        },
//        actions = {
//            IconButton(onClick = { /* Menu action */ }) {
//                Icon(R.drawable.ic_menu, contentDescription = "Menu")
//            }
//        }
//    )
//}

@Composable
fun TabSectionWithContent() {
    // Tabs
    val tabs = listOf("Hot Picks", "Newest", "Discounted")
    var selectedTabIndex by remember { mutableStateOf(0) }

    // Tab Row
    TabRow(selectedTabIndex = selectedTabIndex) {
        tabs.forEachIndexed { index, tabName ->
            Tab(
                selected = selectedTabIndex == index,
                onClick = { selectedTabIndex = index },
                text = { Text(text = tabName) }
            )
        }
    }

    // Tab Content
    when (selectedTabIndex) {
        0 -> TabContent("Hot Picks")
        1 -> TabContent("Newest")
        2 -> TabContent("Discounted")
    }
}

@Composable
fun TabContent(content: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        repeat(3) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(vertical = 8.dp)
                    .background(Color(0xFFDFE9FF), RoundedCornerShape(8.dp)) // Light blue background
            ) {
                Text(
                    text = "$content Item ${it + 1}",
                    modifier = Modifier.align(Alignment.Center),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.DarkGray
                )
            }
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
//@Composable
//fun StoreScreenPreview() {
//    MaterialTheme {
//        StoreScreen()
//    }
//}
