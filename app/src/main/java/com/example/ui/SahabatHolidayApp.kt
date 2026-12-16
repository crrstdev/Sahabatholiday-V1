package com.example.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.R
import com.example.data.SiteConfig
import com.example.ui.navigation.AboutRoute
import com.example.ui.navigation.ContactRoute
import com.example.ui.navigation.FleetRoute
import com.example.ui.navigation.HomeRoute
import com.example.ui.navigation.ServicesRoute
import com.example.ui.navigation.TourismMapRoute
import com.example.ui.navigation.VehicleDetailRoute
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.FleetCatalogScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ServicesScreen
import com.example.ui.screens.TourismMapScreen
import com.example.ui.screens.VehicleDetailScreen
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate500
import com.example.ui.theme.SurfaceBlue
import com.example.ui.theme.SurfaceWhite
import com.example.util.WhatsAppHelper

private data class TopLevelNavItem(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val route: Any,
    val testTag: String
)

private val TOP_LEVEL_ITEMS = listOf(
    TopLevelNavItem(
        label = "Beranda",
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
        route = HomeRoute,
        testTag = "nav_home"
    ),
    TopLevelNavItem(
        label = "Armada",
        selectedIcon = Icons.Filled.DirectionsCar,
        unselectedIcon = Icons.Outlined.DirectionsCar,
        route = FleetRoute,
        testTag = "nav_fleet"
    ),
    TopLevelNavItem(
        label = "Peta",
        selectedIcon = Icons.Filled.Map,
        unselectedIcon = Icons.Outlined.Map,
        route = TourismMapRoute,
        testTag = "nav_map"
    ),
    TopLevelNavItem(
        label = "Layanan",
        selectedIcon = Icons.Filled.Build,
        unselectedIcon = Icons.Outlined.Build,
        route = ServicesRoute(),
        testTag = "nav_services"
    ),
    TopLevelNavItem(
        label = "Kontak",
        selectedIcon = Icons.Filled.Phone,
        unselectedIcon = Icons.Outlined.Phone,
        route = ContactRoute,
        testTag = "nav_contact"
    )
)

@Composable
fun SahabatHolidayApp(windowSizeClass: WindowSizeClass) {
    val context = LocalContext.current
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val isExpanded = windowSizeClass.widthSizeClass == WindowWidthSizeClass.Expanded

    val isTourismMapScreen = currentDestination?.hasRoute<TourismMapRoute>() == true
    val isDetailOrAbout = currentDestination?.hasRoute<VehicleDetailRoute>() == true ||
        currentDestination?.hasRoute<AboutRoute>() == true

    fun navigateTopLevel(route: Any) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        topBar = {
            if (!isDetailOrAbout) {
                SahabatTopBar(
                    onLogoClick = { navigateTopLevel(HomeRoute) },
                    onAboutClick = { navController.navigate(AboutRoute) },
                    onWhatsAppClick = {
                        WhatsAppHelper.openWhatsApp(
                            context,
                            WhatsAppHelper.generateVehicleInquiryMessage(
                                vehicleName = "Konsultasi Pilihan Armada"
                            )
                        )
                    }
                )
            }
        },
        bottomBar = {
            if (!isExpanded) {
                NavigationBar(
                    containerColor = SurfaceWhite,
                    tonalElevation = 0.dp,
                    windowInsets = WindowInsets.navigationBars
                ) {
                    TOP_LEVEL_ITEMS.forEach { item ->
                        val selected = when (item.route) {
                            is HomeRoute -> currentDestination?.hasRoute<HomeRoute>() == true
                            is FleetRoute -> currentDestination?.hasRoute<FleetRoute>() == true ||
                                currentDestination?.hasRoute<VehicleDetailRoute>() == true
                            is TourismMapRoute -> currentDestination?.hasRoute<TourismMapRoute>() == true
                            is ServicesRoute -> currentDestination?.hasRoute<ServicesRoute>() == true
                            is ContactRoute -> currentDestination?.hasRoute<ContactRoute>() == true ||
                                currentDestination?.hasRoute<AboutRoute>() == true
                            else -> false
                        }
                        NavigationBarItem(
                            selected = selected,
                            onClick = { navigateTopLevel(item.route) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = {
                                Text(
                                    text = item.label,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = NavyPrimary,
                                selectedTextColor = NavyPrimary,
                                indicatorColor = GoldAccent.copy(alpha = 0.28f),
                                unselectedIconColor = Slate500,
                                unselectedTextColor = Slate500
                            ),
                            modifier = Modifier.testTag(item.testTag)
                        )
                    }
                }
            }
        },
        floatingActionButton = {
            if (!isTourismMapScreen) {
                FloatingActionButton(
                    onClick = {
                        WhatsAppHelper.openWhatsApp(
                            context,
                            WhatsAppHelper.generateVehicleInquiryMessage(
                                vehicleName = "Konsultasi Rental Mobil Sahabat Holiday"
                            )
                        )
                    },
                    containerColor = GoldAccent,
                    contentColor = NavyPrimary,
                    modifier = Modifier.testTag("floating_whatsapp_fab")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Chat,
                        contentDescription = "Hubungi Admin via WhatsApp"
                    )
                }
            }
        }
    ) { innerPadding ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (isExpanded) {
                NavigationRail(
                    containerColor = SurfaceWhite,
                    modifier = Modifier.fillMaxHeight()
                ) {
                    Spacer(modifier = Modifier.height(12.dp))
                    TOP_LEVEL_ITEMS.forEach { item ->
                        val selected = when (item.route) {
                            is HomeRoute -> currentDestination?.hasRoute<HomeRoute>() == true
                            is FleetRoute -> currentDestination?.hasRoute<FleetRoute>() == true ||
                                currentDestination?.hasRoute<VehicleDetailRoute>() == true
                            is TourismMapRoute -> currentDestination?.hasRoute<TourismMapRoute>() == true
                            is ServicesRoute -> currentDestination?.hasRoute<ServicesRoute>() == true
                            is ContactRoute -> currentDestination?.hasRoute<ContactRoute>() == true ||
                                currentDestination?.hasRoute<AboutRoute>() == true
                            else -> false
                        }
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigateTopLevel(item.route) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = { Text(item.label) },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = NavyPrimary,
                                selectedTextColor = NavyPrimary,
                                indicatorColor = GoldAccent.copy(alpha = 0.28f),
                                unselectedIconColor = Slate500,
                                unselectedTextColor = Slate500
                            ),
                            modifier = Modifier.testTag(item.testTag)
                        )
                    }
                }
            }

            NavHost(
                navController = navController,
                startDestination = HomeRoute,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                composable<HomeRoute> {
                    HomeScreen(
                        onNavigateToFleet = { navigateTopLevel(FleetRoute) },
                        onNavigateToVehicleDetail = { slug ->
                            navController.navigate(VehicleDetailRoute(slug))
                        },
                        onNavigateToMap = { navigateTopLevel(TourismMapRoute) },
                        onNavigateToServices = { serviceId ->
                            navController.navigate(ServicesRoute(highlightServiceId = serviceId))
                        },
                        onNavigateToAbout = { navController.navigate(AboutRoute) },
                        onNavigateToContact = { navigateTopLevel(ContactRoute) }
                    )
                }

                composable<FleetRoute> {
                    FleetCatalogScreen(
                        onOpenVehicleDetail = { slug ->
                            navController.navigate(VehicleDetailRoute(slug))
                        }
                    )
                }

                composable<VehicleDetailRoute> { entry ->
                    val route: VehicleDetailRoute = entry.toRoute()
                    VehicleDetailScreen(
                        slug = route.slug,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable<TourismMapRoute> {
                    TourismMapScreen(isExpandedScreen = isExpanded)
                }

                composable<ServicesRoute> { entry ->
                    val route: ServicesRoute = entry.toRoute()
                    ServicesScreen(
                        highlightServiceId = route.highlightServiceId,
                        onNavigateToFleet = { navigateTopLevel(FleetRoute) }
                    )
                }

                composable<AboutRoute> {
                    AboutScreen(
                        onBack = { navController.popBackStack() },
                        onNavigateToFleet = { navigateTopLevel(FleetRoute) }
                    )
                }

                composable<ContactRoute> {
                    ContactScreen(
                        onNavigateToAbout = { navController.navigate(AboutRoute) }
                    )
                }
            }
        }
    }
}

@Composable
private fun SahabatTopBar(
    onLogoClick: () -> Unit,
    onAboutClick: () -> Unit,
    onWhatsAppClick: () -> Unit
) {
    Surface(
        color = SurfaceWhite,
        shadowElevation = 0.dp
    ) {
        Column(modifier = Modifier.statusBarsPadding()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(onClick = onLogoClick)
                        .testTag("topbar_brand_button"),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_sahabat_holiday_logo),
                        contentDescription = "Logo Sahabat Holiday",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(9.dp))
                            .border(1.dp, NavyPrimary.copy(alpha = 0.15f), RoundedCornerShape(9.dp))
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = SiteConfig.SHORT_NAME,
                            style = MaterialTheme.typography.titleMedium,
                            color = NavyPrimary,
                            maxLines = 1
                        )
                        Text(
                            text = SiteConfig.TAGLINE,
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate500,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onAboutClick,
                        modifier = Modifier.testTag("topbar_about_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = "Tentang Kami",
                            tint = NavyPrimary
                        )
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(NavyPrimary)
                            .clickable(onClick = onWhatsAppClick)
                            .padding(horizontal = 12.dp, vertical = 10.dp)
                            .testTag("topbar_whatsapp_button")
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Chat,
                                contentDescription = null,
                                tint = GoldAccent,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Booking",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = SurfaceWhite
                            )
                        }
                    }
                }
            }
            HorizontalDivider(color = Slate200)
        }
    }
}
