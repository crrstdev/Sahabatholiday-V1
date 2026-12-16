package com.example.ui.components

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.drawable.BitmapDrawable
import android.view.MotionEvent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.data.DestinationsRepository
import com.example.model.LatLngPoint
import com.example.model.TourismDestination
import com.example.ui.viewmodel.MapFocusCommand
import com.example.util.MapHelpers
import com.example.util.RouteState
import org.osmdroid.config.Configuration
import org.osmdroid.events.MapListener
import org.osmdroid.events.ScrollEvent
import org.osmdroid.events.ZoomEvent
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.CustomZoomButtonsController
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.Polygon
import org.osmdroid.views.overlay.Polyline
import kotlin.math.max
import kotlin.math.roundToInt

@Composable
fun OsmdroidMapView(
    destinations: List<TourismDestination>,
    activeDestination: TourismDestination?,
    tripDestinationIds: List<String>,
    routeState: RouteState,
    showBoundaries: Boolean,
    userLocation: LatLngPoint?,
    focusCommand: MapFocusCommand?,
    onSelectDestination: (TourismDestination) -> Unit,
    onClusterClick: (Double, Double, Double) -> Unit,
    onMapReady: (MapView) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var currentZoom by remember { mutableDoubleStateOf(MapHelpers.MALANG_RAYA_DEFAULT_ZOOM) }
    var mapViewRef by remember { mutableStateOf<MapView?>(null) }

    LaunchedEffect(Unit) {
        Configuration.getInstance().userAgentValue = context.packageName
    }

    val mapView = remember {
        MapView(context).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            zoomController.setVisibility(CustomZoomButtonsController.Visibility.NEVER)
            minZoomLevel = 9.0
            maxZoomLevel = 17.5
            controller.setZoom(MapHelpers.MALANG_RAYA_DEFAULT_ZOOM)
            controller.setCenter(
                GeoPoint(MapHelpers.MALANG_RAYA_CENTER_LAT, MapHelpers.MALANG_RAYA_CENTER_LNG)
            )
            // Prevent parent scroll containers from stealing map pan gestures
            setOnTouchListener { v, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> v.parent?.requestDisallowInterceptTouchEvent(true)
                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL ->
                        v.parent?.requestDisallowInterceptTouchEvent(false)
                }
                false
            }
            addMapListener(object : MapListener {
                override fun onScroll(event: ScrollEvent?): Boolean = false
                override fun onZoom(event: ZoomEvent?): Boolean {
                    currentZoom = zoomLevelDouble
                    return false
                }
            })
        }
    }

    DisposableEffect(lifecycleOwner, mapView) {
        mapViewRef = mapView
        onMapReady(mapView)
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> mapView.onResume()
                Lifecycle.Event.ON_PAUSE -> mapView.onPause()
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            mapView.onDetach()
        }
    }

    LaunchedEffect(focusCommand) {
        val cmd = focusCommand ?: return@LaunchedEffect
        mapViewRef?.controller?.animateTo(
            GeoPoint(cmd.lat, cmd.lng),
            cmd.zoom,
            650L
        )
    }

    AndroidView(
        factory = { mapView },
        modifier = modifier,
        update = { view ->
            view.overlays.clear()

            // 1. GeoJSON Region Boundaries
            if (showBoundaries) {
                DestinationsRepository.boundaries.forEach { boundary ->
                    val polygon = Polygon(view).apply {
                        points = boundary.coordinates.map { GeoPoint(it.lat, it.lng) }
                        fillPaint.color = boundary.fillColor
                        outlinePaint.color = boundary.strokeColor
                        outlinePaint.strokeWidth = 4f
                        infoWindow = null
                    }
                    view.overlays.add(polygon)
                }

                if (currentZoom >= 10.0) {
                    val visibleLabels = DestinationsRepository.kecamatanLabels.filter { district ->
                        currentZoom >= 11.0 || district.id in setOf(
                            "klojen", "batu", "singosari", "tumpang", "kepanjen", "bantur"
                        )
                    }
                    visibleLabels.forEach { district ->
                        val labelMarker = Marker(view).apply {
                            position = GeoPoint(district.lat, district.lng)
                            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_CENTER)
                            icon = createDistrictLabelDrawable(context, district.name)
                            infoWindow = null
                            setOnMarkerClickListener { _, _ -> true }
                        }
                        view.overlays.add(labelMarker)
                    }
                }
            }

            // 2. Real OSRM Road Route Polyline
            if (routeState is RouteState.Success && routeState.coordinates.size >= 2) {
                val polyline = Polyline(view).apply {
                    setPoints(routeState.coordinates.map { GeoPoint(it.lat, it.lng) })
                    outlinePaint.color = android.graphics.Color.parseColor("#0A2540")
                    outlinePaint.strokeWidth = 10f
                    outlinePaint.strokeCap = Paint.Cap.ROUND
                    outlinePaint.strokeJoin = Paint.Join.ROUND
                    infoWindow = null
                }
                view.overlays.add(polyline)
            }

            // 3. User Geolocation Dot
            if (userLocation != null) {
                val userMarker = Marker(view).apply {
                    position = GeoPoint(userLocation.lat, userLocation.lng)
                    setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_CENTER)
                    icon = createUserLocationDrawable(context)
                    title = "Lokasi Anda Saat Ini"
                }
                view.overlays.add(userMarker)
            }

            // 4. Clustered or Individual Destination Markers
            val clusters = MapHelpers.clusterDestinations(
                destinations = destinations,
                zoom = currentZoom,
                tripDestinationIds = tripDestinationIds
            )
            clusters.forEach { cluster ->
                if (cluster.items.size > 1) {
                    val clusterMarker = Marker(view).apply {
                        position = GeoPoint(cluster.lat, cluster.lng)
                        setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_CENTER)
                        icon = createClusterDrawable(context, cluster.items.size)
                        infoWindow = null
                        setOnMarkerClickListener { _, _ ->
                            onClusterClick(cluster.lat, cluster.lng, max(currentZoom + 2.0, 12.0))
                            true
                        }
                    }
                    view.overlays.add(clusterMarker)
                } else {
                    val dest = cluster.items.first()
                    val isActive = activeDestination?.id == dest.id
                    val tripIndex = tripDestinationIds.indexOf(dest.id)
                    val markerColor = dest.colorTheme.hexColor.toInt()

                    val destMarker = Marker(view).apply {
                        position = GeoPoint(dest.lat, dest.lng)
                        setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_CENTER)
                        icon = createDestinationMarkerDrawable(
                            context = context,
                            fillColor = markerColor,
                            isActive = isActive,
                            tripOrder = if (tripIndex >= 0) tripIndex + 1 else null
                        )
                        title = dest.name
                        snippet = "${dest.categoryLabel} · ${dest.district}"
                        infoWindow = null
                        setOnMarkerClickListener { _, _ ->
                            onSelectDestination(dest)
                            true
                        }
                    }
                    view.overlays.add(destMarker)
                }
            }

            view.invalidate()
        }
    )
}

private fun dpToPx(context: Context, dp: Float): Int =
    (dp * context.resources.displayMetrics.density).roundToInt()

private fun createDestinationMarkerDrawable(
    context: Context,
    fillColor: Int,
    isActive: Boolean,
    tripOrder: Int?
): BitmapDrawable {
    val sizeDp = if (isActive) 38f else 32f
    val sizePx = dpToPx(context, sizeDp)
    val bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    val cx = sizePx / 2f
    val cy = sizePx / 2f

    // Outer halo when active
    if (isActive) {
        val haloPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = android.graphics.Color.argb(95, 245, 183, 0)
        }
        canvas.drawCircle(cx, cy, sizePx * 0.48f, haloPaint)
    }

    // White / Gold border circle
    val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = if (isActive) android.graphics.Color.parseColor("#F5B700") else android.graphics.Color.WHITE
    }
    canvas.drawCircle(cx, cy, sizePx * 0.37f, borderPaint)

    // Core colored circle
    val corePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = fillColor
    }
    canvas.drawCircle(cx, cy, sizePx * 0.29f, corePaint)

    // Trip order number if selected in itinerary
    if (tripOrder != null) {
        val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = android.graphics.Color.WHITE
            textSize = dpToPx(context, 10.5f).toFloat()
            typeface = Typeface.DEFAULT_BOLD
            textAlign = Paint.Align.CENTER
        }
        val yOffset = (textPaint.descent() + textPaint.ascent()) / 2f
        canvas.drawText(tripOrder.toString(), cx, cy - yOffset, textPaint)
    }

    return BitmapDrawable(context.resources, bitmap)
}

private fun createClusterDrawable(context: Context, count: Int): BitmapDrawable {
    val sizePx = dpToPx(context, 38f)
    val bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    val cx = sizePx / 2f
    val cy = sizePx / 2f

    val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = android.graphics.Color.WHITE }
    canvas.drawCircle(cx, cy, sizePx * 0.46f, borderPaint)

    val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.parseColor("#0A2540")
    }
    canvas.drawCircle(cx, cy, sizePx * 0.40f, bgPaint)

    val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.parseColor("#F5B700")
        textSize = dpToPx(context, 12.5f).toFloat()
        typeface = Typeface.DEFAULT_BOLD
        textAlign = Paint.Align.CENTER
    }
    val yOffset = (textPaint.descent() + textPaint.ascent()) / 2f
    canvas.drawText(count.toString(), cx, cy - yOffset, textPaint)

    return BitmapDrawable(context.resources, bitmap)
}

private fun createUserLocationDrawable(context: Context): BitmapDrawable {
    val sizePx = dpToPx(context, 24f)
    val bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    val cx = sizePx / 2f
    val cy = sizePx / 2f

    val haloPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.argb(75, 37, 99, 235)
    }
    canvas.drawCircle(cx, cy, sizePx * 0.48f, haloPaint)

    val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = android.graphics.Color.WHITE }
    canvas.drawCircle(cx, cy, sizePx * 0.34f, borderPaint)

    val corePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.parseColor("#2563EB")
    }
    canvas.drawCircle(cx, cy, sizePx * 0.24f, corePaint)

    return BitmapDrawable(context.resources, bitmap)
}

private fun createDistrictLabelDrawable(context: Context, label: String): BitmapDrawable {
    val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.parseColor("#0A2540")
        textSize = dpToPx(context, 10f).toFloat()
        typeface = Typeface.DEFAULT_BOLD
    }
    val padX = dpToPx(context, 6f)
    val padY = dpToPx(context, 3f)
    val textWidth = textPaint.measureText(label)
    val fm = textPaint.fontMetrics
    val textHeight = fm.descent - fm.ascent

    val width = (textWidth + padX * 2).roundToInt().coerceAtLeast(10)
    val height = (textHeight + padY * 2).roundToInt().coerceAtLeast(10)
    val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)

    val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.argb(228, 255, 255, 255)
    }
    val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.argb(40, 10, 37, 64)
        style = Paint.Style.STROKE
        strokeWidth = 2f
    }
    val rect = RectF(1f, 1f, width - 1f, height - 1f)
    val radius = dpToPx(context, 4f).toFloat()
    canvas.drawRoundRect(rect, radius, radius, bgPaint)
    canvas.drawRoundRect(rect, radius, radius, borderPaint)

    canvas.drawText(label, padX.toFloat(), padY - fm.ascent, textPaint)
    return BitmapDrawable(context.resources, bitmap)
}
