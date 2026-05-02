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

package com.example.inventory.ui.navigation

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.inventory.BottomNavItem
import com.example.inventory.ui.Account.AccountSettingsScreen
import com.example.inventory.ui.Admin.AdminHomeScreen
import com.example.inventory.ui.Login.LoginDestination
import com.example.inventory.ui.Login.LoginEntryDestination
import com.example.inventory.ui.Login.LoginEntryScreen
import com.example.inventory.ui.Login.LoginScreen
import com.example.inventory.ui.home.HomeScreen
import com.example.inventory.ui.item.ItemDetailsDestination
import com.example.inventory.ui.item.ItemDetailsScreen
import com.example.inventory.ui.item.ItemEditDestination
import com.example.inventory.ui.item.ItemEditScreen
import com.example.inventory.ui.item.ItemEntryDestination
import com.example.inventory.ui.item.ItemEntryScreen
import com.example.inventory.ui.Admin.SalesViewModel
import com.example.inventory.ui.Admin.AdminHomeDestination
import com.example.inventory.ui.Admin.MainHome
import com.example.inventory.ui.AdminStock.MaterialScreen
import com.example.inventory.ui.AdminStock.MaterialViewModel
import com.example.inventory.ui.AppViewModelProvider
import com.example.inventory.ui.Member.MemberViewModel
import com.example.inventory.ui.Member.MembersScreen
import com.example.inventory.ui.User.StoreScreen

/**
 * Provides Navigation graph for the application.
 */
@Composable
fun InventoryNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = LoginDestination.route,
        modifier = modifier
    ) {
        composable(route = "store"){
            StoreScreen()
        }
        composable(route = "Account"){
            AccountSettingsScreen(
                currentRoute = BottomNavItem.Home.route,
                onNavigate = { navController.navigate(it) },
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() },
                navigateToAcc = {navController.navigate("Account")},
                LogOut = {navController.navigate(LoginDestination.route)}

            )
        }
        composable(route = "stock"){
            val viewModel: MaterialViewModel = viewModel(factory = AppViewModelProvider.Factory)

            MaterialScreen(
                viewModel = viewModel,
                currentRoute = BottomNavItem.Home.route,
                onNavigate = { navController.navigate(it) },
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() },
                navigateToAcc = {navController.navigate("Account")}
            )
        }
        composable(route = LoginDestination.route){
            val context = LocalContext.current

            LoginScreen(
                    navigateToLogin = { it ->
                        // Navigate based on role
                        when (it) {
                            "user" -> navController.navigate(AdminHomeDestination.route) {
                                popUpTo(LoginDestination.route) { inclusive = true }
                            }

                            
                            else -> {
                                Toast.makeText(
                                    context,
                                    "Unknown role",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    },
                navigateToSignUp = { navController.navigate(LoginEntryDestination.route) }
            )
        }
        composable(route = LoginEntryDestination.route){
            LoginEntryScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }

        composable(route = AdminHomeDestination.route) {
            val viewModel: SalesViewModel = viewModel(factory = AppViewModelProvider.Factory)
            MainHome(
                items = viewModel.items.observeAsState(emptyList()).value,
                currentRoute = BottomNavItem.Home.route,
                onNavigate = { navController.navigate(it) },
                navigateToAcc = {navController.navigate("Account")},
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() },
                navigateToItemEntry = { navController.navigate(ItemEntryDestination.route) },
                navigateToItemUpdate = {
                    navController.navigate("${ItemDetailsDestination.route}/${it}")
                })
             }

        composable(route = BottomNavItem.Home.route) {
            val viewModel: SalesViewModel = viewModel(factory = AppViewModelProvider.Factory)
            MainHome(
                items = viewModel.items.observeAsState(emptyList()).value,
                currentRoute = BottomNavItem.Home.route,
                onNavigate = { navController.navigate(it) },
                navigateToAcc = {navController.navigate("Account")},
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() },
                navigateToItemEntry = { navController.navigate(ItemEntryDestination.route) },
                navigateToItemUpdate = {
                    navController.navigate("${ItemDetailsDestination.route}/${it}")
                })
        }
        composable(BottomNavItem.Stock.route) {
        val viewModel: MaterialViewModel = viewModel(factory = AppViewModelProvider.Factory)

        MaterialScreen(
            viewModel = viewModel,
            currentRoute = BottomNavItem.Stock.route,
            onNavigate = { navController.navigate(it) },
            navigateBack = { navController.popBackStack() },
            onNavigateUp = { navController.navigateUp() },
            navigateToAcc = {navController.navigate("Account")}
        )
}
         composable(BottomNavItem.Members.route) {
             val viewModel: MemberViewModel = viewModel(factory = AppViewModelProvider.Factory)

             MembersScreen(
                 viewModel = viewModel,
                 currentRoute = BottomNavItem.Members.route,
                 onNavigate = { navController.navigate(it) },
                 navigateBack = { navController.popBackStack() },
                 onNavigateUp = { navController.navigateUp() },
             navigateToAcc = {navController.navigate("Account")})
         }

//        composable(BottomNavItem.Comments.route) { CommentsScreen() }
        composable(route = BottomNavItem.Menu.route) {
            HomeScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() },
                navigateToItemEntry = { navController.navigate(ItemEntryDestination.route) },
                navigateToItemUpdate = {
                    navController.navigate("${ItemDetailsDestination.route}/${it}")
                }
            )
        }
        composable(route = ItemEntryDestination.route) {
            ItemEntryScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
        composable(
            route = ItemDetailsDestination.routeWithArgs,
            arguments = listOf(navArgument(ItemDetailsDestination.itemIdArg) {
                type = NavType.IntType
            })
        ) {
            ItemDetailsScreen(
                navigateToEditItem = { navController.navigate("${ItemEditDestination.route}/$it") },
                navigateBack = { navController.navigateUp() }
            )
        }
        composable(
            route = ItemEditDestination.routeWithArgs,
            arguments = listOf(navArgument(ItemEditDestination.itemIdArg) {
                type = NavType.IntType
            })
        ) {
            ItemEditScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}
