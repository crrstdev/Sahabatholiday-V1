package com.example.ui.screens

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.LocationManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.FullscreenExit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.SiteConfig
import com.example.data.VehiclesRepository
import com.example.model.DestinationCategoryId
import com.example.model.DestinationRegion
import com.example.model.LatLngPoint
import com.example.model.MarkerColorTheme
import com.example.model.TourismDestination
import com.example.ui.components.DateSelectField
import com.example.ui.components.OsmdroidMapView
import com.example.ui.components.formatUtcMillisToIsoDate
import com.example.ui.theme.Amber50
import com.example.ui.theme.Amber800
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate900
import com.example.ui.theme.SurfaceBlue
import com.example.ui.theme.SurfaceWhite
import com.example.ui.viewmodel.MapFocusCommand
import com.example.ui.viewmodel.TourismMapViewModel
import com.example.util.MapHelpers
import com.example.util.RouteState
import com.example.util.WhatsAppHelper
import org.osmdroid.views.MapView

private enum class MapWorkspaceTab {
    MAP,
    LIST,
    DETAIL,
    TRIP
}

@Composable
fun TourismMapScreen(
    isExpandedScreen: Boolean = false,
    viewModel: TourismMapViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val selectedRegion by viewModel.selectedRegion.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val filteredDestinations by viewModel.filteredDestinations.collectAsStateWithLifecycle()
    val activeDestination by viewModel.activeDestination.collectAsStateWithLifecycle()
    val tripDestinationIds by viewModel.tripDestinationIds.collectAsStateWithLifecycle()
    val tripDestinations by viewModel.tripDestinations.collectAsStateWithLifecycle()
    val routeState by viewModel.routeState.collectAsStateWithLifecycle()
    val showBoundaries by viewModel.showBoundaries.collectAsStateWithLifecycle()
    val focusCommand by viewModel.focusCommand.collectAsStateWithLifecycle()
    val userLocation by viewModel.userLocation.collectAsStateWithLifecycle()
    val geoNotice by viewModel.geoNotice.collectAsStateWithLifecycle()

    var currentTab by remember { mutableStateOf(MapWorkspaceTab.MAP) }
    var isFullscreen by remember { mutableStateOf(false) }
    var filtersExpanded by remember { mutableStateOf(false) }
    var mapViewInstance by remember { mutableStateOf<MapView?>(null) }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { perms ->
        val granted = perms[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            perms[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (granted) {
            val loc = getBestLastKnownLocation(context)
            if (loc != null) {
                viewModel.setUserLocation(loc)
            } else {
                viewModel.setGeoNotice("Lokasi GPS belum tersedia. Menampilkan wilayah Malang Raya.")
            }
        } else {
            viewModel.setGeoNotice("Izin lokasi tidak diberikan. Menampilkan wilayah Malang Raya.")
        }
    }

    fun requestUserLocation() {
        val hasFine = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        val hasCoarse = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (hasFine || hasCoarse) {
            val loc = getBestLastKnownLocation(context)
            if (loc != null) {
                viewModel.setUserLocation(loc)
            } else {
                viewModel.setGeoNotice("Lokasi GPS belum tersedia. Menampilkan wilayah Malang Raya.")
            }
        } else {
            locationPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .testTag("tourism_map_screen")
    ) {
        // Compact Top Search & Filter Bar (hidden in fullscreen map mode)
        if (!isFullscreen) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SurfaceBlue)
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { viewModel.updateSearchQuery(it) },
                        placeholder = {
                            Text(
                                text = "Cari wisata (Bromo, Batu, Pantai)...",
                                style = MaterialTheme.typography.bodySmall,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = null,
                                tint = Slate500,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                                    Icon(
                                        imageVector = Icons.Filled.Close,
                                        contentDescription = "Hapus pencarian",
                                        tint = Slate600,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = SurfaceWhite,
                            unfocusedContainerColor = SurfaceWhite,
                            focusedBorderColor = NavyPrimary,
                            unfocusedBorderColor = Slate300
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("map_search_input")
                    )

                    RegionDropdown(
                        selectedRegion = selectedRegion,
                        onSelectRegion = { viewModel.selectRegion(it) }
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Horizontal scrollable category chips
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    items(DestinationCategoryId.entries, key = { it.id }) { cat ->
                        val isActive = selectedCategory == cat
                        Row(
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (isActive) NavyPrimary else SurfaceWhite)
                                .border(
                                    1.dp,
                                    if (isActive) NavyPrimary else Slate200,
                                    RoundedCornerShape(10.dp)
                                )
                                .clickable { viewModel.selectCategory(cat) }
                                .padding(horizontal = 12.dp, vertical = 10.dp)
                                .testTag("map_category_${cat.id}"),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (cat != DestinationCategoryId.SEMUA) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(Color(cat.colorTheme.hexColor))
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                            }
                            Text(
                                text = cat.label,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isActive) SurfaceWhite else Slate700
                            )
                        }
                    }
                }

                // Toggleable legend strip
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${filteredDestinations.size} destinasi ditemukan · ${tripDestinations.size} di rute",
                        style = MaterialTheme.typography.labelSmall,
                        color = Slate600
                    )
                    Text(
                        text = if (filtersExpanded) "Tutup Legenda" else "Legenda Marker",
                        style = MaterialTheme.typography.labelSmall,
                        color = NavyPrimary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .clickable { filtersExpanded = !filtersExpanded }
                            .padding(horizontal = 6.dp, vertical = 4.dp)
                    )
                }

                if (filtersExpanded) {
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(MarkerColorTheme.entries) { theme ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(9.dp)
                                        .clip(CircleShape)
                                        .background(Color(theme.hexColor))
                                )
                                Spacer(modifier = Modifier.width(5.dp))
                                Text(
                                    text = theme.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Slate600
                                )
                            }
                        }
                    }
                }
            }
            HorizontalDivider(color = Slate200)
        }

        // Main Workspace Body
        if (isExpandedScreen && !isFullscreen) {
            // Tablet / Desktop Canonical 3-Pane Split
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                // Left Pane: List / Trip tabs
                Column(
                    modifier = Modifier
                        .width(300.dp)
                        .fillMaxHeight()
                        .background(SurfaceWhite)
                ) {
                    var leftTab by remember { mutableStateOf(MapWorkspaceTab.LIST) }
                    Row(modifier = Modifier.fillMaxWidth()) {
                        WorkspaceTabButton(
                            label = "Destinasi (${filteredDestinations.size})",
                            icon = Icons.Filled.List,
                            selected = leftTab == MapWorkspaceTab.LIST,
                            onClick = { leftTab = MapWorkspaceTab.LIST },
                            modifier = Modifier.weight(1f)
                        )
                        WorkspaceTabButton(
                            label = "Rute (${tripDestinations.size})",
                            icon = Icons.Filled.Route,
                            selected = leftTab == MapWorkspaceTab.TRIP,
                            onClick = { leftTab = MapWorkspaceTab.TRIP },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    HorizontalDivider(color = Slate200)
                    if (leftTab == MapWorkspaceTab.LIST) {
                        DestinationListPane(
                            destinations = filteredDestinations,
                            activeDestination = activeDestination,
                            tripDestinationIds = tripDestinationIds,
                            onSelect = { dest -> viewModel.selectDestination(dest, 13.0) }
                        )
                    } else {
                        TripPlannerPane(
                            tripDestinations = tripDestinations,
                            routeState = routeState,
                            onMove = viewModel::moveTripDestination,
                            onRemove = viewModel::removeTripDestination,
                            onClear = viewModel::clearTrip,
                            onLoadPreset = viewModel::loadPresetTrip,
                            onFocus = { dest -> viewModel.selectDestination(dest, 13.0) }
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                ) {
                    MapCanvasWithControls(
                        destinations = filteredDestinations,
                        activeDestination = activeDestination,
                        tripDestinationIds = tripDestinationIds,
                        routeState = routeState,
                        showBoundaries = showBoundaries,
                        userLocation = userLocation,
                        focusCommand = focusCommand,
                        geoNotice = geoNotice,
                        isFullscreen = isFullscreen,
                        onSelectDestination = { dest -> viewModel.setActiveDestinationOnly(dest) },
                        onClusterClick = { lat, lng, zoom ->
                            viewModel.zoomToCoordinates(lat, lng, zoom)
                        },
                        onMapReady = { mapViewInstance = it },
                        onZoomIn = { mapViewInstance?.controller?.zoomIn() },
                        onZoomOut = { mapViewInstance?.controller?.zoomOut() },
                        onLocateUser = ::requestUserLocation,
                        onResetView = viewModel::resetMapView,
                        onToggleBoundaries = viewModel::toggleBoundaries,
                        onToggleFullscreen = { isFullscreen = !isFullscreen }
                    )
                }

                // Right Pane: Destination Detail
                Box(
                    modifier = Modifier
                        .width(300.dp)
                        .fillMaxHeight()
                        .background(SurfaceWhite)
                ) {
                    DestinationDetailPane(
                        destination = activeDestination,
                        tripOrder = activeDestination?.let { d ->
                            val idx = tripDestinationIds.indexOf(d.id)
                            if (idx >= 0) idx + 1 else null
                        },
                        onToggleTrip = viewModel::toggleTripDestination
                    )
                }
            }
        } else {
            // Mobile Tabbed Workspace (Map / Destinasi / Detail / Rute)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                when (currentTab) {
                    MapWorkspaceTab.MAP -> {
                        Box(modifier = Modifier.fillMaxSize()) {
                            MapCanvasWithControls(
                                destinations = filteredDestinations,
                                activeDestination = activeDestination,
                                tripDestinationIds = tripDestinationIds,
                                routeState = routeState,
                                showBoundaries = showBoundaries,
                                userLocation = userLocation,
                                focusCommand = focusCommand,
                                geoNotice = geoNotice,
                                isFullscreen = isFullscreen,
                                onSelectDestination = { dest ->
                                    viewModel.selectDestination(dest, 13.0)
                                },
                                onClusterClick = { lat, lng, zoom ->
                                    viewModel.zoomToCoordinates(lat, lng, zoom)
                                },
                                onMapReady = { mapViewInstance = it },
                                onZoomIn = { mapViewInstance?.controller?.zoomIn() },
                                onZoomOut = { mapViewInstance?.controller?.zoomOut() },
                                onLocateUser = ::requestUserLocation,
                                onResetView = viewModel::resetMapView,
                                onToggleBoundaries = viewModel::toggleBoundaries,
                                onToggleFullscreen = { isFullscreen = !isFullscreen }
                            )

                            // Active destination mini-card overlay at bottom of map
                            activeDestination?.let { dest ->
                                val tripIdx = tripDestinationIds.indexOf(dest.id)
                                Card(
                                    modifier = Modifier
                                        .align(Alignment.BottomCenter)
                                        .fillMaxWidth()
                                        .padding(12.dp)
                                        .clickable { currentTab = MapWorkspaceTab.DETAIL }
                                        .testTag("map_active_overlay_card"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Image(
                                            painter = painterResource(id = dest.imageRes),
                                            contentDescription = dest.imageAlt,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier
                                                .size(56.dp)
                                                .clip(RoundedCornerShape(10.dp))
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "${dest.categoryLabel} · ${dest.district}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Slate500
                                            )
                                            Text(
                                                text = dest.name,
                                                style = MaterialTheme.typography.titleSmall,
                                                color = NavyPrimary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = if (tripIdx >= 0) "Dalam rute (#${tripIdx + 1}) · Tap untuk detail" else "Tap untuk detail & tambah ke rute",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = NavyPrimary.copy(alpha = 0.75f)
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(6.dp))
                                        IconButton(
                                            onClick = { viewModel.toggleTripDestination(dest) },
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(10.dp))
                                                .background(if (tripIdx >= 0) NavyPrimary else GoldAccent)
                                        ) {
                                            Icon(
                                                imageVector = if (tripIdx >= 0) Icons.Filled.Check else Icons.Filled.Add,
                                                contentDescription = if (tripIdx >= 0) "Hapus dari rute" else "Tambah ke rute",
                                                tint = if (tripIdx >= 0) GoldAccent else NavyPrimary
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    MapWorkspaceTab.LIST -> {
                        DestinationListPane(
                            destinations = filteredDestinations,
                            activeDestination = activeDestination,
                            tripDestinationIds = tripDestinationIds,
                            onSelect = { dest ->
                                viewModel.selectDestination(dest, 13.0)
                                currentTab = MapWorkspaceTab.DETAIL
                            }
                        )
                    }

                    MapWorkspaceTab.DETAIL -> {
                        DestinationDetailPane(
                            destination = activeDestination,
                            tripOrder = activeDestination?.let { d ->
                                val idx = tripDestinationIds.indexOf(d.id)
                                if (idx >= 0) idx + 1 else null
                            },
                            onToggleTrip = viewModel::toggleTripDestination
                        )
                    }

                    MapWorkspaceTab.TRIP -> {
                        TripPlannerPane(
                            tripDestinations = tripDestinations,
                            routeState = routeState,
                            onMove = viewModel::moveTripDestination,
                            onRemove = viewModel::removeTripDestination,
                            onClear = viewModel::clearTrip,
                            onLoadPreset = viewModel::loadPresetTrip,
                            onFocus = { dest ->
                                viewModel.selectDestination(dest, 13.0)
                                currentTab = MapWorkspaceTab.MAP
                            }
                        )
                    }
                }
            }

            if (!isFullscreen) {
                HorizontalDivider(color = Slate200)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(SurfaceBlue)
                ) {
                    WorkspaceTabButton(
                        label = "Peta",
                        icon = Icons.Filled.Map,
                        selected = currentTab == MapWorkspaceTab.MAP,
                        onClick = { currentTab = MapWorkspaceTab.MAP },
                        modifier = Modifier.weight(1f)
                    )
                    WorkspaceTabButton(
                        label = "Daftar (${filteredDestinations.size})",
                        icon = Icons.Filled.List,
                        selected = currentTab == MapWorkspaceTab.LIST,
                        onClick = { currentTab = MapWorkspaceTab.LIST },
                        modifier = Modifier.weight(1f)
                    )
                    WorkspaceTabButton(
                        label = "Detail",
                        icon = Icons.Filled.Info,
                        selected = currentTab == MapWorkspaceTab.DETAIL,
                        onClick = { currentTab = MapWorkspaceTab.DETAIL },
                        modifier = Modifier.weight(1f)
                    )
                    WorkspaceTabButton(
                        label = "Rute (${tripDestinations.size})",
                        icon = Icons.Filled.Route,
                        selected = currentTab == MapWorkspaceTab.TRIP,
                        onClick = { currentTab = MapWorkspaceTab.TRIP },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun MapCanvasWithControls(
    destinations: List<TourismDestination>,
    activeDestination: TourismDestination?,
    tripDestinationIds: List<String>,
    routeState: RouteState,
    showBoundaries: Boolean,
    userLocation: LatLngPoint?,
    focusCommand: MapFocusCommand?,
    geoNotice: String?,
    isFullscreen: Boolean,
    onSelectDestination: (TourismDestination) -> Unit,
    onClusterClick: (Double, Double, Double) -> Unit,
    onMapReady: (MapView) -> Unit,
    onZoomIn: () -> Unit,
    onZoomOut: () -> Unit,
    onLocateUser: () -> Unit,
    onResetView: () -> Unit,
    onToggleBoundaries: () -> Unit,
    onToggleFullscreen: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        OsmdroidMapView(
            destinations = destinations,
            activeDestination = activeDestination,
            tripDestinationIds = tripDestinationIds,
            routeState = routeState,
            showBoundaries = showBoundaries,
            userLocation = userLocation,
            focusCommand = focusCommand,
            onSelectDestination = onSelectDestination,
            onClusterClick = onClusterClick,
            onMapReady = onMapReady,
            modifier = Modifier.fillMaxSize()
        )

        // OSRM status pill top-left
        if (routeState is RouteState.Loading) {
            Surface(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp),
                shape = RoundedCornerShape(10.dp),
                color = SurfaceWhite.copy(alpha = 0.95f),
                shadowElevation = 3.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(14.dp),
                        strokeWidth = 2.dp,
                        color = NavyPrimary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Menghitung rute jalan (OSRM)...",
                        style = MaterialTheme.typography.labelSmall,
                        color = NavyPrimary
                    )
                }
            }
        } else if (routeState is RouteState.Success) {
            Surface(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp),
                shape = RoundedCornerShape(10.dp),
                color = NavyPrimary.copy(alpha = 0.92f),
                shadowElevation = 3.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Route,
                        contentDescription = null,
                        tint = GoldAccent,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "${routeState.distanceKm} km · ${MapHelpers.formatDurationReadable(routeState.durationMinutes)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = SurfaceWhite
                    )
                }
            }
        }

        if (!geoNotice.isNullOrBlank()) {
            Surface(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 54.dp, start = 12.dp, end = 68.dp),
                shape = RoundedCornerShape(8.dp),
                color = Amber50,
                border = BorderStroke(1.dp, GoldAccent),
                shadowElevation = 2.dp
            ) {
                Text(
                    text = geoNotice,
                    style = MaterialTheme.typography.labelSmall,
                    color = Amber800,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }

        // Map Controls top-right (Zoom +/-, Locate, Reset, Boundaries, Fullscreen)
        Column(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = SurfaceWhite,
                shadowElevation = 4.dp,
                border = BorderStroke(1.dp, Slate200)
            ) {
                Column {
                    IconButton(onClick = onZoomIn, modifier = Modifier.testTag("map_zoom_in")) {
                        Icon(Icons.Filled.Add, contentDescription = "Perbesar peta", tint = NavyPrimary)
                    }
                    HorizontalDivider(color = Slate200, modifier = Modifier.width(48.dp))
                    IconButton(onClick = onZoomOut, modifier = Modifier.testTag("map_zoom_out")) {
                        Icon(Icons.Filled.Remove, contentDescription = "Perkecil peta", tint = NavyPrimary)
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = SurfaceWhite,
                shadowElevation = 4.dp,
                border = BorderStroke(1.dp, Slate200)
            ) {
                Column {
                    IconButton(onClick = onLocateUser, modifier = Modifier.testTag("map_locate_user")) {
                        Icon(Icons.Filled.MyLocation, contentDescription = "Lokasi saya", tint = NavyPrimary)
                    }
                    HorizontalDivider(color = Slate200, modifier = Modifier.width(48.dp))
                    IconButton(onClick = onResetView, modifier = Modifier.testTag("map_reset_view")) {
                        Icon(Icons.Filled.Refresh, contentDescription = "Reset posisi peta", tint = NavyPrimary)
                    }
                    HorizontalDivider(color = Slate200, modifier = Modifier.width(48.dp))
                    IconButton(
                        onClick = onToggleBoundaries,
                        modifier = Modifier
                            .background(if (showBoundaries) NavyPrimary else SurfaceWhite)
                            .testTag("map_toggle_boundaries")
                    ) {
                        Icon(
                            Icons.Filled.Layers,
                            contentDescription = "Batas wilayah",
                            tint = if (showBoundaries) GoldAccent else NavyPrimary
                        )
                    }
                    HorizontalDivider(color = Slate200, modifier = Modifier.width(48.dp))
                    IconButton(onClick = onToggleFullscreen, modifier = Modifier.testTag("map_toggle_fullscreen")) {
                        Icon(
                            imageVector = if (isFullscreen) Icons.Filled.FullscreenExit else Icons.Filled.Fullscreen,
                            contentDescription = if (isFullscreen) "Keluar layar penuh" else "Layar penuh",
                            tint = NavyPrimary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RegionDropdown(
    selectedRegion: DestinationRegion,
    onSelectRegion: (DestinationRegion) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        Row(
            modifier = Modifier
                .heightIn(min = 52.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(SurfaceWhite)
                .border(1.dp, Slate300, RoundedCornerShape(10.dp))
                .clickable { expanded = true }
                .padding(horizontal = 10.dp, vertical = 12.dp)
                .testTag("map_region_filter"),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (selectedRegion == DestinationRegion.SEMUA) "Wilayah" else selectedRegion.label,
                style = MaterialTheme.typography.labelMedium,
                color = NavyPrimary
            )
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
                imageVector = Icons.Filled.KeyboardArrowDown,
                contentDescription = "Filter wilayah",
                tint = NavyPrimary,
                modifier = Modifier.size(18.dp)
            )
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DestinationRegion.entries.forEach { region ->
                DropdownMenuItem(
                    text = { Text(region.label) },
                    onClick = {
                        onSelectRegion(region)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun WorkspaceTabButton(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .heightIn(min = 52.dp)
            .background(if (selected) SurfaceWhite else SurfaceBlue)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (selected) NavyPrimary else Slate500,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = if (selected) NavyPrimary else Slate600,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun DestinationListPane(
    destinations: List<TourismDestination>,
    activeDestination: TourismDestination?,
    tripDestinationIds: List<String>,
    onSelect: (TourismDestination) -> Unit
) {
    if (destinations.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Tidak ada destinasi wisata pada filter yang dipilih.",
                style = MaterialTheme.typography.bodySmall,
                color = Slate500
            )
        }
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(destinations, key = { it.id }) { dest ->
            val isSelected = activeDestination?.id == dest.id
            val tripIndex = tripDestinationIds.indexOf(dest.id)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (isSelected) SurfaceBlue else SurfaceWhite)
                    .border(
                        width = if (isSelected) 1.5.dp else 1.dp,
                        color = if (isSelected) NavyPrimary else Slate200,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .clickable { onSelect(dest) }
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(Color(dest.colorTheme.hexColor))
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = dest.name,
                        style = MaterialTheme.typography.titleSmall,
                        color = NavyPrimary
                    )
                    Text(
                        text = "${dest.categoryLabel} · ${dest.region.label}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Slate500
                    )
                }
                if (tripIndex >= 0) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(CircleShape)
                            .background(NavyPrimary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${tripIndex + 1}",
                            style = MaterialTheme.typography.labelSmall,
                            color = GoldAccent,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DestinationDetailPane(
    destination: TourismDestination?,
    tripOrder: Int?,
    onToggleTrip: (TourismDestination) -> Unit
) {
    val context = LocalContext.current
    if (destination == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Filled.LocationOn,
                contentDescription = null,
                tint = Slate300,
                modifier = Modifier.size(36.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Pilih Destinasi di Peta",
                style = MaterialTheme.typography.titleMedium,
                color = NavyPrimary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Klik marker wisata pada peta atau pilih destinasi dari daftar untuk melihat detail lokasi, rute, dan pemesanan kendaraan.",
                style = MaterialTheme.typography.bodySmall,
                color = Slate500
            )
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Image(
            painter = painterResource(id = destination.imageRes),
            contentDescription = destination.imageAlt,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 10f)
        )

        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "${destination.categoryLabel} · ${destination.region.label}",
                style = MaterialTheme.typography.labelSmall,
                color = Slate500
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = destination.name,
                style = MaterialTheme.typography.headlineSmall,
                color = NavyPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = null,
                    tint = NavyPrimary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "${destination.district}, ${destination.region.label}",
                    style = MaterialTheme.typography.labelMedium,
                    color = Slate600
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = destination.shortDescription,
                style = MaterialTheme.typography.bodyMedium,
                color = Slate600
            )

            Spacer(modifier = Modifier.height(14.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(SurfaceBlue)
                    .border(1.dp, Slate200, RoundedCornerShape(10.dp))
                    .padding(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.DirectionsCar,
                        contentDescription = null,
                        tint = NavyPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Rekomendasi Armada: ${destination.recommendedVehicle}",
                        style = MaterialTheme.typography.labelMedium,
                        color = NavyPrimary
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${SiteConfig.PRICE_NOTICE_TITLE}. ${SiteConfig.PRICE_NOTICE_DESCRIPTION}",
                    style = MaterialTheme.typography.labelSmall,
                    color = Slate600
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { onToggleTrip(destination) },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("detail_toggle_trip_button"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (tripOrder != null) NavyPrimary else Slate100,
                    contentColor = if (tripOrder != null) SurfaceWhite else NavyPrimary
                )
            ) {
                Icon(
                    imageVector = if (tripOrder != null) Icons.Filled.Check else Icons.Filled.Add,
                    contentDescription = null,
                    tint = if (tripOrder != null) GoldAccent else NavyPrimary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (tripOrder != null) {
                        "Terpilih di Rute Perjalanan (#$tripOrder)"
                    } else {
                        "Tambahkan ke Rencana Perjalanan"
                    }
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedButton(
                onClick = {
                    WhatsAppHelper.openExternalUrl(
                        context,
                        MapHelpers.buildGoogleMapsLink(
                            destination.lat,
                            destination.lng,
                            destination.name
                        )
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("detail_google_maps_button"),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, Slate300)
            ) {
                Icon(
                    imageVector = Icons.Filled.OpenInNew,
                    contentDescription = null,
                    tint = NavyPrimary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Lihat Google Maps", color = NavyPrimary, fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {
                    WhatsAppHelper.openWhatsApp(
                        context,
                        WhatsAppHelper.generateTourismTripMessage(
                            vehicle = destination.recommendedVehicle,
                            travelDate = "",
                            passengers = "",
                            pickupLocation = "",
                            destinations = listOf(destination.name)
                        )
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("detail_book_destination_button"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = GoldAccent,
                    contentColor = NavyPrimary
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.Chat,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Booking Kendaraan", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TripPlannerPane(
    tripDestinations: List<TourismDestination>,
    routeState: RouteState,
    onMove: (Int, Int) -> Unit,
    onRemove: (String) -> Unit,
    onClear: () -> Unit,
    onLoadPreset: () -> Unit,
    onFocus: (TourismDestination) -> Unit
) {
    val context = LocalContext.current
    var vehicle by remember { mutableStateOf("Toyota Hiace") }
    var travelDate by remember { mutableStateOf("") }
    var passengers by remember { mutableStateOf("") }
    var pickupLocation by remember { mutableStateOf("") }
    var vehicleMenuOpen by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }

    if (showDatePicker) {
        val pickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        pickerState.selectedDateMillis?.let {
                            travelDate = formatUtcMillisToIsoDate(it)
                        }
                        showDatePicker = false
                    }
                ) { Text("Pilih") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Batal") }
            }
        ) {
            DatePicker(state = pickerState)
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Route,
                        contentDescription = null,
                        tint = NavyPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Rencana Perjalanan (${tripDestinations.size})",
                        style = MaterialTheme.typography.titleMedium,
                        color = NavyPrimary
                    )
                }
                if (tripDestinations.isEmpty()) {
                    TextButton(onClick = onLoadPreset) {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = null,
                            tint = GoldAccent,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Contoh Rute", color = NavyPrimary)
                    }
                } else {
                    TextButton(onClick = onClear) {
                        Text("Reset Rute", color = Slate600)
                    }
                }
            }
        }

        if (tripDestinations.isEmpty()) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(SurfaceBlue)
                        .border(1.dp, Slate300, RoundedCornerShape(12.dp))
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Pilih beberapa destinasi dari peta atau daftar wisata untuk menyusun rute perjalanan Malang Raya Anda.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate600
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = onLoadPreset,
                        modifier = Modifier.heightIn(min = 48.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
                    ) {
                        Text("Muat Rute Populer Batu & Malang")
                    }
                }
            }
        } else {
            itemsIndexed(tripDestinations, key = { _, d -> d.id }) { index, dest ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(SurfaceWhite)
                        .border(1.dp, Slate200, RoundedCornerShape(10.dp))
                        .clickable { onFocus(dest) }
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(CircleShape)
                            .background(NavyPrimary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${index + 1}",
                            style = MaterialTheme.typography.labelSmall,
                            color = GoldAccent,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = dest.name,
                            style = MaterialTheme.typography.titleSmall,
                            color = NavyPrimary,
                            maxLines = 2
                        )
                        Text(
                            text = dest.region.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate500
                        )
                    }
                    IconButton(
                        onClick = { onMove(index, -1) },
                        enabled = index > 0
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ArrowUpward,
                            contentDescription = "Naikkan urutan",
                            tint = if (index > 0) Slate700 else Slate300,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    IconButton(
                        onClick = { onMove(index, 1) },
                        enabled = index < tripDestinations.lastIndex
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ArrowDownward,
                            contentDescription = "Turunkan urutan",
                            tint = if (index < tripDestinations.lastIndex) Slate700 else Slate300,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    IconButton(onClick = { onRemove(dest.id) }) {
                        Icon(
                            imageVector = Icons.Filled.DeleteOutline,
                            contentDescription = "Hapus destinasi",
                            tint = Slate500,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        if (tripDestinations.size >= 2) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(SurfaceBlue)
                        .border(1.dp, Slate200, RoundedCornerShape(10.dp))
                        .padding(12.dp)
                ) {
                    when (routeState) {
                        is RouteState.Loading -> {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(14.dp),
                                    strokeWidth = 2.dp,
                                    color = NavyPrimary
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Menghitung rute jalan via OSRM...",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Slate600
                                )
                            }
                        }

                        is RouteState.Success -> {
                            Text(
                                text = "Estimasi Rute Jalan (OSRM)",
                                style = MaterialTheme.typography.labelSmall,
                                color = Slate500
                            )
                            Text(
                                text = "${routeState.distanceKm} km · ${MapHelpers.formatDurationReadable(routeState.durationMinutes)}",
                                style = MaterialTheme.typography.titleMedium,
                                color = NavyPrimary
                            )
                        }

                        is RouteState.Unavailable -> {
                            Row(verticalAlignment = Alignment.Top) {
                                Icon(
                                    imageVector = Icons.Filled.ErrorOutline,
                                    contentDescription = null,
                                    tint = Amber800,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = routeState.errorMessage,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Amber800
                                )
                            }
                        }

                        RouteState.Idle -> Unit
                    }
                }
            }
        }

        // Compact Trip Options for WhatsApp
        item {
            HorizontalDivider(color = Slate200)
            Spacer(modifier = Modifier.height(10.dp))

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Pilihan Kendaraan",
                    style = MaterialTheme.typography.labelMedium,
                    color = Slate700
                )
                Box {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .border(1.dp, Slate300, RoundedCornerShape(10.dp))
                            .clickable { vehicleMenuOpen = true }
                            .padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        val vObj = VehiclesRepository.vehicles.find { it.name == vehicle }
                        Text(
                            text = if (vObj != null) "${vObj.name} (${vObj.capacity})" else vehicle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Slate900
                        )
                        Icon(Icons.Filled.KeyboardArrowDown, contentDescription = null, tint = Slate600)
                    }
                    DropdownMenu(
                        expanded = vehicleMenuOpen,
                        onDismissRequest = { vehicleMenuOpen = false }
                    ) {
                        VehiclesRepository.vehicles.forEach { v ->
                            DropdownMenuItem(
                                text = { Text("${v.name} (${v.capacity})") },
                                onClick = {
                                    vehicle = v.name
                                    vehicleMenuOpen = false
                                }
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    DateSelectField(
                        label = "Tanggal",
                        value = travelDate,
                        placeholder = "Pilih Tgl",
                        modifier = Modifier.weight(1f),
                        testTag = "trip_date_field",
                        onClick = { showDatePicker = true }
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Penumpang",
                            style = MaterialTheme.typography.labelMedium,
                            color = Slate700
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = passengers,
                            onValueChange = { passengers = it },
                            placeholder = { Text("Mis. 8") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                Text(
                    text = "Lokasi Penjemputan",
                    style = MaterialTheme.typography.labelMedium,
                    color = Slate700
                )
                OutlinedTextField(
                    value = pickupLocation,
                    onValueChange = { pickupLocation = it },
                    placeholder = { Text("Stasiun Malang / Hotel / Bandara") },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    text = "${SiteConfig.COMPANY_NAME} · ${SiteConfig.PRICE_NOTICE_TITLE}",
                    style = MaterialTheme.typography.labelSmall,
                    color = Slate500
                )

                Button(
                    onClick = {
                        WhatsAppHelper.openWhatsApp(
                            context,
                            WhatsAppHelper.generateTourismTripMessage(
                                vehicle = vehicle,
                                travelDate = travelDate,
                                passengers = passengers,
                                pickupLocation = pickupLocation,
                                destinations = tripDestinations.map { it.name }
                            )
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("trip_book_whatsapp_button"),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GoldAccent,
                        contentColor = NavyPrimary
                    )
                ) {
                    Icon(
                        imageVector = Icons.Filled.Chat,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Pesan Kendaraan untuk Perjalanan Ini", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@SuppressLint("MissingPermission")
private fun getBestLastKnownLocation(context: Context): LatLngPoint? {
    return try {
        val manager = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
            ?: return null
        val providers = listOf(LocationManager.GPS_PROVIDER, LocationManager.NETWORK_PROVIDER)
        val best = providers
            .mapNotNull { provider -> manager.getLastKnownLocation(provider) }
            .maxByOrNull { it.time }
        best?.let { LatLngPoint(lat = it.latitude, lng = it.longitude) }
    } catch (_: Exception) {
        null
    }
}
