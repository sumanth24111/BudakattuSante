package com.budakattusante.presentation.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.budakattusante.presentation.ui.auth.AuthScreen
import com.budakattusante.presentation.ui.auth.AuthViewModel
import com.budakattusante.presentation.ui.auth.UserRole
import com.budakattusante.presentation.ui.catalog.AddProductScreen
import com.budakattusante.presentation.ui.catalog.CatalogScreen
import com.budakattusante.presentation.ui.catalog.ProductDetailScreen
import com.budakattusante.presentation.ui.home.HomeScreen
import com.budakattusante.presentation.ui.msp.MspScreen
import com.budakattusante.presentation.ui.preorder.PreOrderScreen
import com.budakattusante.presentation.ui.profile.ProfileScreen
import com.budakattusante.presentation.ui.supplylog.AddSupplyLogScreen
import com.budakattusante.presentation.ui.supplylog.SupplyLogScreen
import com.budakattusante.presentation.ui.theme.ForestGreen

// ── Route constants ───────────────────────────────────────────────────────
sealed class Screen(val route: String) {
    object Auth          : Screen("auth")
    object Home          : Screen("home")
    object Catalog       : Screen("catalog")
    object ProductDetail : Screen("product/{productId}") {
        fun createRoute(id: String) = "product/$id"
    }
    object PreOrder      : Screen("preorder/{productId}") {
        fun createRoute(id: String) = "preorder/$id"
    }
    object OrderList     : Screen("orders")
    object SupplyLog     : Screen("supply_log")
    object AddSupply     : Screen("add_supply")
    object Msp           : Screen("msp")
    object Profile       : Screen("profile")
    object AddProduct    : Screen("add_product")
}

// ── Bottom nav items ──────────────────────────────────────────────────────
data class BottomNavItem(
    val label: String,
    val icon: ImageVector,
    val route: String
)

val buyerNavItems = listOf(
    BottomNavItem("Home",      Icons.Default.Home,        Screen.Home.route),
    BottomNavItem("Catalog",   Icons.Default.Forest,      Screen.Catalog.route),
    BottomNavItem("My Orders", Icons.Default.ShoppingBag, Screen.OrderList.route),
    BottomNavItem("MSP Info",  Icons.Default.BarChart,    Screen.Msp.route),
    BottomNavItem("Profile",   Icons.Default.Person,      Screen.Profile.route),
)

val leaderNavItems = listOf(
    BottomNavItem("Home",       Icons.Default.Home,        Screen.Home.route),
    BottomNavItem("Catalog",    Icons.Default.Forest,      Screen.Catalog.route),
    BottomNavItem("Orders",     Icons.Default.ShoppingBag, Screen.OrderList.route),
    BottomNavItem("Supply Log", Icons.Default.ListAlt, Screen.SupplyLog.route),
    BottomNavItem("MSP Info",   Icons.Default.BarChart,    Screen.Msp.route),
    BottomNavItem("Profile",    Icons.Default.Person,      Screen.Profile.route),
)

// ── Main scaffold with bottom nav ─────────────────────────────────────────
@Composable
fun BudakattuNavGraph(navController: NavHostController) {
    val authViewModel: AuthViewModel = hiltViewModel()
    val authState by authViewModel.uiState.collectAsState()
    val userRole = authState.userRole

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val navItems = if (userRole == UserRole.LEADER) leaderNavItems else buyerNavItems
    val bottomNavRoutes = navItems.map { it.route }.toSet()
    val showBottomBar = currentRoute in bottomNavRoutes

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    navItems.forEach { item ->
                        NavigationBarItem(
                            selected = currentRoute == item.route,
                            onClick = {
                                if (currentRoute != item.route) {
                                    navController.navigate(item.route) {
                                        popUpTo(Screen.Home.route) {
                                            saveState = true
                                            inclusive = false
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = {
                                Text(
                                    item.label,
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor   = ForestGreen,
                                selectedTextColor   = ForestGreen,
                                indicatorColor      = ForestGreen.copy(alpha = 0.12f),
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Auth.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Auth.route) {
                AuthScreen(
                    onAuthSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Auth.route) { inclusive = true }
                        }
                    },
                    viewModel = authViewModel
                )
            }

            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToCatalog   = { navController.navigate(Screen.Catalog.route) },
                    onNavigateToSupplyLog = { navController.navigate(Screen.SupplyLog.route) },
                    onNavigateToOrders    = { navController.navigate(Screen.OrderList.route) },
                    onNavigateToMsp       = { navController.navigate(Screen.Msp.route) }
                )
            }

            composable(Screen.Catalog.route) {
                CatalogScreen(
                    onProductClick = { navController.navigate(Screen.ProductDetail.createRoute(it)) },
                    onBack         = { navController.popBackStack() },
                    isLeader       = userRole == UserRole.LEADER,
                    onAddProduct   = { navController.navigate(Screen.AddProduct.route) }
                )
            }

            composable(
                Screen.ProductDetail.route,
                arguments = listOf(navArgument("productId") { type = NavType.StringType })
            ) { back ->
                val productId = back.arguments?.getString("productId") ?: return@composable
                ProductDetailScreen(
                    productId  = productId,
                    onPreOrder = { navController.navigate(Screen.PreOrder.createRoute(productId)) },
                    onBack     = { navController.popBackStack() },
                    isLeader   = userRole == UserRole.LEADER
                )
            }

            composable(
                Screen.PreOrder.route,
                arguments = listOf(navArgument("productId") { type = NavType.StringType })
            ) { back ->
                val productId = back.arguments?.getString("productId") ?: return@composable
                PreOrderScreen(
                    productId = productId,
                    onBack    = { navController.popBackStack() },
                    onSuccess = {
                        navController.navigate(Screen.OrderList.route) {
                            popUpTo(Screen.Catalog.route)
                        }
                    }
                )
            }

            composable(Screen.OrderList.route) {
                val currentUserId = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.uid ?: ""
                PreOrderScreen(
                    productId    = "",
                    onBack       = { navController.popBackStack() },
                    onSuccess    = { },
                    isLeader     = userRole == UserRole.LEADER,
                    leaderId     = currentUserId
                )
            }

            composable(Screen.SupplyLog.route) {
                SupplyLogScreen(
                    onAddLog = { navController.navigate(Screen.AddSupply.route) },
                    onBack   = { navController.popBackStack() }
                )
            }

            composable(Screen.AddSupply.route) {
                AddSupplyLogScreen(
                    onBack    = { navController.popBackStack() },
                    onSuccess = { navController.popBackStack() }
                )
            }

            composable(Screen.Msp.route) {
                MspScreen(onBack = { navController.popBackStack() })
            }

            composable(Screen.Profile.route) {
                ProfileScreen(
                    onLogout = {
                        authViewModel.logout()
                        navController.navigate(Screen.Auth.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                    authViewModel = authViewModel
                )
            }

            composable(Screen.AddProduct.route) {
                AddProductScreen(
                    onBack    = { navController.popBackStack() },
                    onSuccess = { navController.popBackStack() }
                )
            }
        }
    }
}