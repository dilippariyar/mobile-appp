package com.wayfinder.app.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.wayfinder.app.data.WayfinderData
import com.wayfinder.app.ui.components.AccordionCard
import com.wayfinder.app.ui.components.ProfileAvatar
import com.wayfinder.app.ui.components.SectionHeading
import com.wayfinder.app.ui.components.SubHeading
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    highContrast: Boolean,
    onHighContrastChange: (Boolean) -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenSearch: () -> Unit,
    onOpenSyntaxGuide: () -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var offlineMaps by remember { mutableStateOf(true) }
    var pushAlerts by remember { mutableStateOf(true) }
    var locationSharing by remember { mutableStateOf(false) }

    var distanceUnit by remember { mutableStateOf("Miles") }
    var showUnitsDialog by remember { mutableStateOf(false) }

    var selectedTopics by remember { mutableStateOf(setOf("Weather alerts", "New walks")) }
    var showTopicsDialog by remember { mutableStateOf(false) }

    var showShareSheet by remember { mutableStateOf(false) }
    var showClearCacheDialog by remember { mutableStateOf(false) }
    var showHelpDialog by remember { mutableStateOf(false) }

    var expandedFaqId by remember { mutableStateOf<String?>(null) }

    // Offline map sync simulation
    var syncing by remember { mutableStateOf(false) }
    var syncProgress by remember { mutableFloatStateOf(0f) }
    var syncStatus by remember { mutableStateOf("Maps last synced today at 7:15 AM.") }

    LaunchedEffect(syncing) {
        if (syncing) {
            syncStatus = "Syncing offline trail maps..."
            syncProgress = 0.05f
            while (syncProgress < 1f) {
                delay(280L)
                syncProgress = (syncProgress + 0.19f).coerceAtMost(1f)
            }
            syncing = false
            syncStatus = "All 6 regional trail maps are up to date."
            onShowMessage("Offline maps synced")
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            SectionHeading(title = "Account & Settings")
        }

        // Profile summary card
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ProfileAvatar(
                        description = "Profile photo illustration for Alex Morgan",
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Alex Morgan", style = MaterialTheme.typography.titleLarge)
                        Text(
                            "Trailblazer Member • alex@example.com",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    OutlinedButton(onClick = { showShareSheet = true }) {
                        Icon(Icons.Filled.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Share")
                    }
                }
            }
        }

        // Display & App Preferences
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    SubHeading("Display & Preferences")
                    Spacer(modifier = Modifier.height(8.dp))
                    SettingsSwitchRow("Dark theme", "Use darker surfaces for evening reading", darkTheme, onDarkThemeChange)
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    SettingsSwitchRow("Stronger contrast", "Sharper borders and deeper colors", highContrast, onHighContrastChange)
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    SettingsSwitchRow("Offline trail maps", "Save routes for areas without signal", offlineMaps) { offlineMaps = it }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    SettingsSwitchRow("Trip notifications", "Reminders and trailhead weather notes", pushAlerts) { pushAlerts = it }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    SettingsSwitchRow("Share live location", "Visible only to your assigned guide", locationSharing) { locationSharing = it }
                }
            }
        }

        // Dialog & Sub-screen launchers
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(vertical = 8.dp)) {
                    SettingsActionRow(
                        title = "Distance units",
                        subtitle = distanceUnit,
                        onClick = { showUnitsDialog = true }
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    SettingsActionRow(
                        title = "Notification topics",
                        subtitle = if (selectedTopics.isEmpty()) "None selected" else selectedTopics.joinToString(", "),
                        onClick = { showTopicsDialog = true }
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    SettingsActionRow(
                        title = "Notifications & Inbox",
                        subtitle = "View recent alerts and confirmations",
                        icon = Icons.Filled.Notifications,
                        onClick = onOpenNotifications
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    SettingsActionRow(
                        title = "Search & Filter Trails",
                        subtitle = "Browse by region, level, or rating",
                        icon = Icons.Filled.Search,
                        onClick = onOpenSearch
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    SettingsActionRow(
                        title = "Syntax Guide",
                        subtitle = "Kotlin component syntax used in this app",
                        icon = Icons.Filled.Code,
                        onClick = onOpenSyntaxGuide
                    )
                }
            }
        }

        // Sync Progress Card
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    SubHeading("Offline Map Storage")
                    Text(
                        text = syncStatus,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
                    )
                    if (syncing) {
                        LinearProgressIndicator(
                            progress = { syncProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .semantics {
                                    stateDescription = "${(syncProgress * 100).toInt()} percent complete"
                                    progressBarRangeInfo = ProgressBarRangeInfo(syncProgress, 0f..1f)
                                }
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        FilledTonalButton(
                            onClick = { if (!syncing) syncing = true },
                            enabled = !syncing
                        ) {
                            if (syncing) {
                                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                            } else {
                                Icon(Icons.Filled.Sync, contentDescription = null, modifier = Modifier.size(18.dp))
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (syncing) "Syncing..." else "Sync Maps")
                        }
                        OutlinedButton(onClick = { showClearCacheDialog = true }) {
                            Text("Clear Cache")
                        }
                    }
                }
            }
        }

        // Expandable FAQ Accordions
        item { SubHeading("Frequently Asked Questions") }

        items(WayfinderData.faqs, key = { it.id }) { faq ->
            AccordionCard(
                title = faq.question,
                expanded = expandedFaqId == faq.id,
                onToggle = {
                    expandedFaqId = if (expandedFaqId == faq.id) null else faq.id
                }
            ) {
                Text(
                    text = faq.answer,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Footer links
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = { showHelpDialog = true }) {
                    Text("Contact Support", textDecoration = TextDecoration.Underline)
                }
                Text(
                    text = "Wayfinder v1.0.0",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }

    if (showUnitsDialog) {
        val options = listOf("Miles", "Kilometers")
        var pending by remember(distanceUnit) { mutableStateOf(distanceUnit) }
        AlertDialog(
            onDismissRequest = { showUnitsDialog = false },
            title = { Text("Distance Units") },
            text = {
                Column(modifier = Modifier.selectableGroup()) {
                    options.forEach { option ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = pending == option,
                                    role = Role.RadioButton,
                                    onClick = { pending = option }
                                )
                                .padding(vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(selected = pending == option, onClick = null)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(option, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    distanceUnit = pending
                    showUnitsDialog = false
                    onShowMessage("Distance units set to $pending")
                }) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showUnitsDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showTopicsDialog) {
        val allTopics = listOf("Weather alerts", "New walks", "Podcast episodes", "Member perks")
        var pending by remember(selectedTopics) { mutableStateOf(selectedTopics) }
        AlertDialog(
            onDismissRequest = { showTopicsDialog = false },
            title = { Text("Notification Topics") },
            text = {
                Column {
                    allTopics.forEach { topic ->
                        val checked = pending.contains(topic)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .toggleable(
                                    value = checked,
                                    role = Role.Checkbox,
                                    onValueChange = {
                                        pending = if (it) pending + topic else pending - topic
                                    }
                                )
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(checked = checked, onCheckedChange = null)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(topic, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    selectedTopics = pending
                    showTopicsDialog = false
                    onShowMessage("Updated ${pending.size} notification topics")
                }) { Text("Apply") }
            },
            dismissButton = {
                TextButton(onClick = { showTopicsDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showClearCacheDialog) {
        AlertDialog(
            onDismissRequest = { showClearCacheDialog = false },
            title = { Text("Clear Offline Cache?") },
            text = { Text("This removes 142 MB of downloaded trail maps. You can re-sync them whenever you have Wi-Fi.") },
            confirmButton = {
                Button(
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    onClick = {
                        showClearCacheDialog = false
                        syncStatus = "Cache cleared. Sync maps to download again."
                        onShowMessage("Offline cache cleared")
                    }
                ) { Text("Clear Cache") }
            },
            dismissButton = {
                TextButton(onClick = { showClearCacheDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showHelpDialog) {
        AlertDialog(
            onDismissRequest = { showHelpDialog = false },
            title = { Text("Club Support Desk") },
            text = { Text("Email: hello@wayfinderclub.example\nPhone: (555) 014-8920\nHours: Daily, 7:00 AM to 6:00 PM") },
            confirmButton = {
                Button(onClick = { showHelpDialog = false }) { Text("Close") }
            }
        )
    }

    if (showShareSheet) {
        val sheetState = rememberModalBottomSheetState()
        ModalBottomSheet(
            onDismissRequest = { showShareSheet = false },
            sheetState = sheetState
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SubHeading("Share Your Club Pass")
                Text(
                    "Invite a friend to join an upcoming weekend walk.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Button(
                    onClick = {
                        showShareSheet = false
                        onShowMessage("Invite link copied")
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Copy Invite Link")
                }
                OutlinedButton(
                    onClick = {
                        showShareSheet = false
                        onShowMessage("Guest pass sent")
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Send Guest Pass")
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun SettingsSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .toggleable(
                value = checked,
                role = Role.Switch,
                onValueChange = onCheckedChange
            )
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(checked = checked, onCheckedChange = null)
    }
}

@Composable
private fun SettingsActionRow(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (icon != null) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(12.dp))
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Icon(
            Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
