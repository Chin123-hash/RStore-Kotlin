package com.example.inventory.ui.Admin

import android.R.attr.textSize
import android.util.Log
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.inventory.BottomNavigationBar
import com.example.inventory.InventoryTopAppBar
import com.example.inventory.data.Item
import com.example.inventory.data.SalesData
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.nativeCanvas
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventory.R
import com.example.inventory.ui.AppViewModelProvider
import com.example.inventory.ui.navigation.NavigationDestination
import kotlin.math.cos
import kotlin.math.sin
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.example.inventory.ui.home.HomeDestination
import com.example.inventory.ui.home.HomeViewModel
import com.example.inventory.ui.item.formatedPrice
import java.text.NumberFormat

object AdminHomeDestination : NavigationDestination {
    override val route = "adminhome"
    override val titleRes = R.string.menu
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainHome(
    items: List<Item>,
    currentRoute: String,
    onNavigate: (String) -> Unit,
    navigateToAcc: () -> Unit,
    navigateBack: () -> Unit = {},
    onNavigateUp: () -> Unit = {},
    navigateToItemEntry: () -> Unit = {},
    navigateToItemUpdate: (Int) -> Unit = {}
) {
    // Tabs
    val tabs = listOf("Menu Preview", "Sales")
    var selectedTabIndex by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            Column {
                // Top App Bar
                AdminTopAppBar(

                    navigateToAcc = navigateToAcc
                )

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
            }
        }
    ) { paddingValues ->
        // Apply padding from Scaffold
        Box(modifier = Modifier.padding(paddingValues)) {
            // Tab Content
            when (selectedTabIndex) {
                0 -> HomeScreen(
                    navigateBack = navigateBack,
                    onNavigateUp = onNavigateUp,
                    navigateToItemEntry = navigateToItemEntry,
                    currentRoute = currentRoute,
                    onNavigate = onNavigate,
                    navigateToItemUpdate = navigateToItemUpdate
                )
                1 -> AdminHomeScreen(
                    items = items,
                    currentRoute = currentRoute,
                    onNavigate = onNavigate,
                    navigateToAcc = navigateToAcc
                )
            }
        }
    }
}




@Composable
fun AdminHomeScreen(
    viewModel: SalesViewModel = viewModel(factory = AppViewModelProvider.Factory),
    items: List<Item>,
    currentRoute: String,
    onNavigate: (String) -> Unit,
    navigateToAcc: () -> Unit

    ) {
    Scaffold(
        topBar = {},
        bottomBar = {
            BottomNavigationBar(
                currentRoute = currentRoute,
                onItemSelected = { onNavigate(it.route)
                }
            )
        }
    ) { innerPadding ->
        // Main content
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            // Sales Data

            val salesByItem: List<Pair<String, Double>> = viewModel.salesByItem.observeAsState(emptyList()).value.map { salesData ->
                salesData.productName to salesData.totalSold
            }

            val totalSales by viewModel.totalSales.observeAsState(0.0)

            Text(
                text = "Sales of This Month: RM ${totalSales}",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(16.dp)
            )
            Text(
                text = "Customer Preference (Based on Sales)",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(16.dp)
            )
            SalesPieChart(
                salesData = salesByItem,

            )
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminTopAppBar(navigateToAcc:()->Unit) {
    InventoryTopAppBar(
        title = "R's Store",
        canNavigateBack = false,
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
fun SalesPieChart(
    salesData: List<Pair<String, Double>>, // Pair of Item Name and Sales Amount
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.fillMaxSize()
    ) {
        Canvas(modifier = Modifier.size(350.dp)) {
            val totalSales = salesData.sumOf { it.second } // Total sales amount
            var startAngle = 0f

            salesData.forEach { (label, salesAmount) ->
                val sweepAngle = (salesAmount / totalSales * 360).toFloat()
                val color = Color(
                    (0..200).random(),
                    (0..255).random(),
                    (0..255).random()
                )

                // Draw the arc
                drawArc(
                    color = color,
                    startAngle = startAngle,
                    sweepAngle = sweepAngle,
                    useCenter = true
                )

                // Calculate position for text
                val angleInRadians = Math.toRadians((startAngle + sweepAngle / 2).toDouble())
                val adjustedRadius = size.width / 3.5 // Adjust radius
                val x = (size.width / 2 + cos(angleInRadians) * adjustedRadius).toFloat()
                val y = (size.height / 2 + sin(angleInRadians) * adjustedRadius).toFloat()

                // Prepare display text (item + sales amount)
                val displayText = "$label: ${salesAmount.toInt()} units"

                // Draw the label
                drawContext.canvas.nativeCanvas.apply {
                    val textPaint = android.graphics.Paint().apply {
                        this.color = android.graphics.Color.BLACK // Text color
                        textSize = 40f // Increased font size
                        textAlign = android.graphics.Paint.Align.CENTER
                    }
                    drawText(displayText, x, y, textPaint)
                }

                startAngle += sweepAngle // Update start angle for the next slice
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navigateBack: () -> Unit ,
    onNavigateUp: () -> Unit,
    navigateToItemEntry: () -> Unit ,
    navigateToItemUpdate: (Int) -> Unit,
    modifier: Modifier = Modifier,
    currentRoute: String,
    onNavigate: (String) -> Unit,
    viewModel: HomeViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    val homeUiState by viewModel.homeUiState.collectAsState()

    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            InventoryTopAppBar(
                title = stringResource(HomeDestination.titleRes),
                canNavigateBack = false,
                scrollBehavior = scrollBehavior,
                navigateUp = onNavigateUp
            )
        },

        bottomBar = {
            BottomNavigationBar(
                currentRoute = currentRoute,
                onItemSelected = { onNavigate(it.route)
                }
            )
        }
    ) { innerPadding ->
        HomeBody(
            itemList = homeUiState.itemList,
            onItemClick = navigateToItemUpdate,
            modifier = modifier.fillMaxSize(),
            contentPadding = innerPadding,
        )
    }
}
@Composable
private fun HomeBody(
    itemList: List<Item>,
    onItemClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp),
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier,
    ) {
        if (itemList.isEmpty()) {
            Text(
                text = stringResource(R.string.no_item_description),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(contentPadding),
            )
        } else {
            InventoryList(
                itemList = itemList,
                onItemClick = { onItemClick(it.id) },
                contentPadding = contentPadding,
                modifier = Modifier.padding(horizontal = dimensionResource(id = R.dimen.padding_small))
            )
        }
    }
}

@Composable
private fun InventoryList(
    itemList: List<Item>,
    onItemClick: (Item) -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = contentPadding
    ) {
        items(items = itemList, key = { it.id }) { item ->
            InventoryItem(item = item,
                modifier = Modifier
                    .padding(dimensionResource(id = R.dimen.padding_small))
                    .clickable { onItemClick(item) })
        }
    }
}

@Composable
private fun InventoryItem(
    item: Item, modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
        shape = CutCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(dimensionResource(id = R.dimen.padding_large)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.padding_small))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Description:",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                )
                Text(
                    text = item.description,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(8.dp))

                if (item.promotion <= 0) {
                    Text(
                        text = "Price:",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                    )
                    Text(
                        text = item.formatedPrice(),
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                } else {
                    val discPrice = item.price * ((100 - item.promotion) / 100)
                    val formatDiscPrice = NumberFormat.getCurrencyInstance().format(discPrice)
                    Text(
                        text = "Original Price:",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                    )
                    Text(
                        text = item.formatedPrice(),
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Discounted Price:",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                    )
                    Text(
                        text = formatDiscPrice,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Promotion:",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                    )
                    Text(
                        text = "${item.promotion}%",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Text(
                    text = "In Stock:",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                )
                Text(
                    text = stringResource(R.string.in_stock, item.quantity),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}




