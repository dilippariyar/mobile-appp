package com.wayfinder.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.EditCalendar
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.wayfinder.app.data.AppRoute
import com.wayfinder.app.data.Trail
import com.wayfinder.app.data.WayfinderData
import com.wayfinder.app.ui.screens.BookingScreen
import com.wayfinder.app.ui.screens.HomeScreen
import com.wayfinder.app.ui.screens.MediaScreen
import com.wayfinder.app.ui.screens.NotificationsScreen
import com.wayfinder.app.ui.screens.ScheduleScreen
import com.wayfinder.app.ui.screens.SearchScreen
import com.wayfinder.app.ui.screens.SettingsScreen
import com.wayfinder.app.ui.screens.SyntaxGuideScreen
import com.wayfinder.app.ui.screens.TrailDetailScreen
import com.wayfinder.app.ui.theme.WayfinderTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WayfinderApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WayfinderApp() {
    var darkTheme by remember { mutableStateOf(false) }
    var highContrast by remember { mutableStateOf(false) }

    var currentRoute by remember { mutableStateOf(AppRoute.Home) }
    var previousRoute by remember { mutableStateOf(AppRoute.Home) }
    var activeTrail by remember { mutableStateOf<Trail>(WayfinderData.trails.first()) }
    var preselectedTrailhead by remember { mutableStateOf<String?>(null) }

    var savedTrailIds by remember { mutableStateOf(setOf("emerald-basin")) }
    var notifications by remember { mutableStateOf(WayfinderData.initialNotifications) }

    var topMenuOpen by remember { mutableStateOf(false) }
    var showQuickNoteDialog by remember { mutableStateOf(false) }
    var quickNoteText by remember { mutableStateOf("") }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val unreadCount = notifications.count { it.isUnread }
    val isTopLevel = currentRoute in setOf(
        AppRoute.Home,
        AppRoute.Media,
        AppRoute.Schedule,
        AppRoute.Booking,
        AppRoute.Settings
    )

    fun showMessage(msg: String) {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(msg, duration = SnackbarDuration.Short)
        }
    }

    fun navigateTo(route: AppRoute) {
        if (isTopLevel) previousRoute = currentRoute
        currentRoute = route
    }

    BackHandler(enabled = !isTopLevel) {
        currentRoute = previousRoute
    }

    WayfinderTheme(darkTheme = darkTheme, highContrast = highContrast) {
        Scaffold(
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = when (currentRoute) {
                                AppRoute.Home -> "Wayfinder"
                                AppRoute.Media -> "Media"
                                AppRoute.Schedule -> "Schedule"
                                AppRoute.Booking -> "Book a Walk"
                                AppRoute.Settings -> "Settings"
                                AppRoute.TrailDetail -> activeTrail.name
                                AppRoute.Search -> "Search Trails"
                                AppRoute.Notifications -> "Notifications"
                                AppRoute.SyntaxGuide -> "Syntax Guide"
                            }
                        )
                    },
                    navigationIcon = {
                        if (!isTopLevel) {
                            IconButton(
                                onClick = { currentRoute = previousRoute },
                                modifier = Modifier.semantics {
                                    contentDescription = "Navigate back"
                                }
                            ) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                            }
                        }
                    },
                    actions = {
                        if (isTopLevel) {
                            IconButton(
                                onClick = { navigateTo(AppRoute.Search) },
                                modifier = Modifier.semantics {
                                    contentDescription = "Search trails"
                                }
                            ) {
                                Icon(Icons.Filled.Search, contentDescription = null)
                            }
                            IconButton(
                                onClick = { navigateTo(AppRoute.Notifications) },
                                modifier = Modifier.semantics {
                                    contentDescription = if (unreadCount > 0) {
                                        "Notifications, $unreadCount unread"
                                    } else {
                                        "Notifications, no unread messages"
                                    }
                                }
                            ) {
                                BadgedBox(
                                    badge = {
                                        if (unreadCount > 0) {
                                            Badge { Text("$unreadCount") }
                                        }
                                    }
                                ) {
                                    Icon(Icons.Filled.Notifications, contentDescription = null)
                                }
                            }
                            Box {
                                IconButton(
                                    onClick = { topMenuOpen = true },
                                    modifier = Modifier.semantics { contentDescription = "More options menu" }
                                ) {
                                    Icon(Icons.Filled.MoreVert, contentDescription = null)
                                }
                                DropdownMenu(
                                    expanded = topMenuOpen,
                                    onDismissRequest = { topMenuOpen = false }
                                ) {
                                    DropdownMenuItem(
                                        text = { Text("Saved trails (${savedTrailIds.size})") },
                                        onClick = {
                                            topMenuOpen = false
                                            showMessage("${savedTrailIds.size} saved trails in your list")
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(if (darkTheme) "Switch to light theme" else "Switch to dark theme") },
                                        onClick = {
                                            topMenuOpen = false
                                            darkTheme = !darkTheme
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(if (highContrast) "Standard contrast" else "Stronger contrast") },
                                        onClick = {
                                            topMenuOpen = false
                                            highContrast = !highContrast
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text("New trip note") },
                                        onClick = {
                                            topMenuOpen = false
                                            showQuickNoteDialog = true
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text("Syntax Guide") },
                                        onClick = {
                                            topMenuOpen = false
                                            navigateTo(AppRoute.SyntaxGuide)
                                        }
                                    )
                                }
                            }
                        }
                    }
                )
            },
            bottomBar = {
                if (isTopLevel) {
                    NavigationBar {
                        NavigationBarItem(
                            selected = currentRoute == AppRoute.Home,
                            onClick = { currentRoute = AppRoute.Home },
                            icon = { Icon(Icons.Filled.Home, contentDescription = null) },
                            label = { Text("Home") }
                        )
                        NavigationBarItem(
                            selected = currentRoute == AppRoute.Media,
                            onClick = { currentRoute = AppRoute.Media },
                            icon = { Icon(Icons.Filled.PlayCircle, contentDescription = null) },
                            label = { Text("Media") }
                        )
                        NavigationBarItem(
                            selected = currentRoute == AppRoute.Schedule,
                            onClick = { currentRoute = AppRoute.Schedule },
                            icon = { Icon(Icons.Filled.DateRange, contentDescription = null) },
                            label = { Text("Schedule") }
                        )
                        NavigationBarItem(
                            selected = currentRoute == AppRoute.Booking,
                            onClick = { currentRoute = AppRoute.Booking },
                            icon = { Icon(Icons.Filled.EditCalendar, contentDescription = null) },
                            label = { Text("Book") }
                        )
                        NavigationBarItem(
                            selected = currentRoute == AppRoute.Settings,
                            onClick = { currentRoute = AppRoute.Settings },
                            icon = { Icon(Icons.Filled.Settings, contentDescription = null) },
                            label = { Text("Settings") }
                        )
                    }
                }
            },
            floatingActionButton = {
                if (currentRoute == AppRoute.Home) {
                    FloatingActionButton(
                        onClick = { showQuickNoteDialog = true },
                        modifier = Modifier.semantics {
                            contentDescription = "Add quick trip note"
                        }
                    ) {
                        Icon(Icons.Filled.Add, contentDescription = null)
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (currentRoute) {
                    AppRoute.Home -> HomeScreen(
                        trails = WayfinderData.trails,
                        savedIds = savedTrailIds,
                        onToggleSave = { trail ->
                            val added = !savedTrailIds.contains(trail.id)
                            savedTrailIds = if (added) savedTrailIds + trail.id else savedTrailIds - trail.id
                            showMessage(if (added) "Saved ${trail.name}" else "Removed ${trail.name}")
                        },
                        onOpenTrail = { trail ->
                            activeTrail = trail
                            navigateTo(AppRoute.TrailDetail)
                        },
                        onOpenSchedule = { currentRoute = AppRoute.Schedule },
                        onOpenBooking = { trailhead ->
                            preselectedTrailhead = trailhead
                            currentRoute = AppRoute.Booking
                        },
                        onOpenMedia = { currentRoute = AppRoute.Media },
                        onOpenSearch = { navigateTo(AppRoute.Search) },
                        onShowMessage = ::showMessage
                    )

                    AppRoute.Media -> MediaScreen(onShowMessage = ::showMessage)

                    AppRoute.Schedule -> ScheduleScreen(
                        trails = WayfinderData.trails,
                        savedIds = savedTrailIds,
                        onToggleSave = { trail ->
                            val added = !savedTrailIds.contains(trail.id)
                            savedTrailIds = if (added) savedTrailIds + trail.id else savedTrailIds - trail.id
                            showMessage(if (added) "Saved ${trail.name}" else "Removed ${trail.name}")
                        },
                        onOpenTrail = { trail ->
                            activeTrail = trail
                            navigateTo(AppRoute.TrailDetail)
                        }
                    )

                    AppRoute.Booking -> BookingScreen(
                        preselectedTrailhead = preselectedTrailhead,
                        onShowMessage = ::showMessage
                    )

                    AppRoute.Settings -> SettingsScreen(
                        darkTheme = darkTheme,
                        onDarkThemeChange = { darkTheme = it },
                        highContrast = highContrast,
                        onHighContrastChange = { highContrast = it },
                        onOpenNotifications = { navigateTo(AppRoute.Notifications) },
                        onOpenSearch = { navigateTo(AppRoute.Search) },
                        onOpenSyntaxGuide = { navigateTo(AppRoute.SyntaxGuide) },
                        onShowMessage = ::showMessage
                    )

                    AppRoute.TrailDetail -> TrailDetailScreen(
                        trail = activeTrail,
                        isSaved = savedTrailIds.contains(activeTrail.id),
                        onToggleSave = {
                            val added = !savedTrailIds.contains(activeTrail.id)
                            savedTrailIds = if (added) savedTrailIds + activeTrail.id else savedTrailIds - activeTrail.id
                            showMessage(if (added) "Saved ${activeTrail.name}" else "Removed ${activeTrail.name}")
                        },
                        onBookTrail = {
                            preselectedTrailhead = activeTrail.trailhead
                            currentRoute = AppRoute.Booking
                        },
                        onShowMessage = ::showMessage
                    )

                    AppRoute.Search -> SearchScreen(
                        trails = WayfinderData.trails,
                        onOpenTrail = { trail ->
                            activeTrail = trail
                            navigateTo(AppRoute.TrailDetail)
                        }
                    )

                    AppRoute.SyntaxGuide -> SyntaxGuideScreen()

                    AppRoute.Notifications -> NotificationsScreen(
                        notifications = notifications,
                        onMarkAllRead = {
                            notifications = notifications.map { it.copy(isUnread = false) }
                            showMessage("All notifications marked as read")
                        },
                        onToggleRead = { id ->
                            notifications = notifications.map {
                                if (it.id == id) it.copy(isUnread = !it.isUnread) else it
                            }
                        },
                        onTogglePin = { id ->
                            notifications = notifications.map {
                                if (it.id == id) it.copy(isPinned = !it.isPinned) else it
                            }
                        },
                        onDelete = { removed ->
                            val prev = notifications
                            notifications = notifications.filterNot { it.id == removed.id }
                            scope.launch {
                                snackbarHostState.currentSnackbarData?.dismiss()
                                val result = snackbarHostState.showSnackbar(
                                    message = "Deleted \"${removed.title}\"",
                                    actionLabel = "Undo",
                                    duration = SnackbarDuration.Short
                                )
                                if (result == SnackbarResult.ActionPerformed) {
                                    notifications = prev
                                }
                            }
                        }
                    )
                }
            }
        }

        if (showQuickNoteDialog) {
            AlertDialog(
                onDismissRequest = { showQuickNoteDialog = false },
                title = { Text("Add Trip Note") },
                text = {
                    OutlinedTextField(
                        value = quickNoteText,
                        onValueChange = { quickNoteText = it },
                        label = { Text("Reminder or packing note") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                },
                confirmButton = {
                    Button(onClick = {
                        val savedText = quickNoteText.trim()
                        quickNoteText = ""
                        showQuickNoteDialog = false
                        showMessage(
                            if (savedText.isEmpty()) "Note closed" else "Saved note: $savedText"
                        )
                    }) { Text("Save Note") }
                },
                dismissButton = {
                    TextButton(onClick = { showQuickNoteDialog = false }) { Text("Cancel") }
                }
            )
        }
    }
}
