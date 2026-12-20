package com.wayfinder.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.wayfinder.app.data.Difficulty
import com.wayfinder.app.data.NotificationItem
import com.wayfinder.app.data.Trail
import com.wayfinder.app.data.WayfinderData
import com.wayfinder.app.ui.components.AccordionCard
import com.wayfinder.app.ui.components.DifficultyBadge
import com.wayfinder.app.ui.components.ScenicArtwork
import com.wayfinder.app.ui.components.SectionHeading
import com.wayfinder.app.ui.components.SubHeading

@Composable
fun TrailDetailScreen(
    trail: Trail,
    isSaved: Boolean,
    onToggleSave: () -> Unit,
    onBookTrail: () -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Overview", "Trailhead", "Reviews")
    var packingExpanded by remember { mutableStateOf(true) }
    var weatherExpanded by remember { mutableStateOf(false) }
    var menuOpen by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                ScenicArtwork(
                    scene = trail.scene,
                    description = trail.imageDescription,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(210.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        SectionHeading(title = trail.name, subtitle = trail.region)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            DifficultyBadge(trail.difficulty)
                            Text("${trail.rating} (${trail.reviewCount} reviews)", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                    Row {
                        IconToggleButton(
                            checked = isSaved,
                            onCheckedChange = { onToggleSave() },
                            modifier = Modifier.semantics {
                                contentDescription = if (isSaved) "Remove bookmark" else "Bookmark trail"
                                stateDescription = if (isSaved) "Saved" else "Not saved"
                            }
                        ) {
                            Icon(
                                imageVector = if (isSaved) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        Box {
                            IconButton(
                                onClick = { menuOpen = true },
                                modifier = Modifier.semantics { contentDescription = "More trail options" }
                            ) {
                                Icon(Icons.Filled.MoreVert, contentDescription = null)
                            }
                            DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                                DropdownMenuItem(
                                    text = { Text("Download GPX route") },
                                    onClick = { menuOpen = false; onShowMessage("GPX downloaded for ${trail.name}") }
                                )
                                DropdownMenuItem(
                                    text = { Text("Share trail") },
                                    leadingIcon = { Icon(Icons.Filled.Share, contentDescription = null) },
                                    onClick = { menuOpen = false; onShowMessage("Trail link copied") }
                                )
                                DropdownMenuItem(
                                    text = { Text("Report trail condition") },
                                    onClick = { menuOpen = false; onShowMessage("Thank you for reporting") }
                                )
                            }
                        }
                    }
                }
            }

            // Quick stats row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatCard("Distance", "${trail.distanceMiles} mi", Modifier.weight(1f))
                    StatCard("Elevation", "${trail.elevationFt} ft", Modifier.weight(1f))
                    StatCard("Time", trail.durationLabel, Modifier.weight(1f))
                }
            }

            item {
                TabRow(selectedTabIndex = selectedTab) {
                    tabs.forEachIndexed { idx, label ->
                        Tab(
                            selected = selectedTab == idx,
                            onClick = { selectedTab = idx },
                            text = { Text(label) }
                        )
                    }
                }
            }

            when (selectedTab) {
                0 -> item {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Text(trail.summary, style = MaterialTheme.typography.bodyLarge)
                        SubHeading("Trail Highlights")
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            trail.highlights.forEach { bullet ->
                                Text("• $bullet", style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                        AccordionCard(
                            title = "Recommended Packing List",
                            expanded = packingExpanded,
                            onToggle = { packingExpanded = !packingExpanded }
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                trail.packingList.forEach { item ->
                                    Text("• $item", style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                        AccordionCard(
                            title = "Current Weather Note",
                            expanded = weatherExpanded,
                            onToggle = { weatherExpanded = !weatherExpanded }
                        ) {
                            Text(trail.weatherNote, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }

                1 -> item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        SubHeading("Meetup Point")
                        Text(
                            "Trailhead: ${trail.trailhead}\nRegion: ${trail.region}\nNext guided departure: ${trail.nextDate} (${trail.spotsLeft} spots open)",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        TextButton(onClick = { onShowMessage("Copied coordinates for ${trail.trailhead}") }) {
                            Text("Copy GPS Coordinates", textDecoration = TextDecoration.Underline)
                        }
                    }
                }

                else -> items(trail.reviews) { review ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(review.author, style = MaterialTheme.typography.titleMedium)
                                Text(review.date, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.semantics(mergeDescendants = true) {
                                    contentDescription = "Rated ${review.rating} out of 5 stars"
                                }
                            ) {
                                Icon(Icons.Filled.Star, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("${review.rating} / 5", style = MaterialTheme.typography.labelLarge)
                            }
                            Text(review.comment, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }

        // Sticky bottom booking bar
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 3.dp,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("$${trail.priceUsd} per person", style = MaterialTheme.typography.titleMedium)
                    Text("${trail.spotsLeft} spots left", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Button(onClick = onBookTrail) {
                    Text("Book This Trail")
                }
            }
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.semantics(mergeDescendants = true) {},
        color = MaterialTheme.colorScheme.primaryContainer,
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
            Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    trails: List<Trail>,
    onOpenTrail: (Trail) -> Unit,
    modifier: Modifier = Modifier
) {
    var query by remember { mutableStateOf("") }
    var selectedDiff by remember { mutableStateOf<Difficulty?>(null) }
    var selectedRegion by remember { mutableStateOf("All Regions") }
    var regionExpanded by remember { mutableStateOf(false) }
    var sortBy by remember { mutableStateOf("Top Rated") }
    var sortMenuOpen by remember { mutableStateOf(false) }

    val results = remember(trails, query, selectedDiff, selectedRegion, sortBy) {
        val base = trails.filter { trail ->
            val matchQuery = query.isBlank() ||
                trail.name.contains(query, ignoreCase = true) ||
                trail.region.contains(query, ignoreCase = true)
            val matchDiff = selectedDiff == null || trail.difficulty == selectedDiff
            val matchRegion = selectedRegion == "All Regions" || trail.region == selectedRegion
            matchQuery && matchDiff && matchRegion
        }
        when (sortBy) {
            "Shortest" -> base.sortedBy { it.distanceMiles }
            "Lowest Price" -> base.sortedBy { it.priceUsd }
            else -> base.sortedByDescending { it.rating }
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionHeading(title = "Explore Trails")
        }

        item {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Search by trail or region") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(
                            onClick = { query = "" },
                            modifier = Modifier.semantics { contentDescription = "Clear search text" }
                        ) {
                            Icon(Icons.Filled.Clear, contentDescription = null)
                        }
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ExposedDropdownMenuBox(
                    expanded = regionExpanded,
                    onExpandedChange = { regionExpanded = it },
                    modifier = Modifier.weight(1f)
                ) {
                    OutlinedTextField(
                        value = selectedRegion,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Region") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(regionExpanded) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                    )
                    ExposedDropdownMenu(
                        expanded = regionExpanded,
                        onDismissRequest = { regionExpanded = false }
                    ) {
                        WayfinderData.regions.forEach { reg ->
                            DropdownMenuItem(
                                text = { Text(reg) },
                                onClick = {
                                    selectedRegion = reg
                                    regionExpanded = false
                                }
                            )
                        }
                    }
                }

                Box {
                    OutlinedButton(onClick = { sortMenuOpen = true }) {
                        Icon(Icons.Filled.Sort, contentDescription = null)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Sort")
                    }
                    DropdownMenu(expanded = sortMenuOpen, onDismissRequest = { sortMenuOpen = false }) {
                        listOf("Top Rated", "Shortest", "Lowest Price").forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = { sortBy = option; sortMenuOpen = false }
                            )
                        }
                    }
                }
            }
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedDiff == null,
                        onClick = { selectedDiff = null },
                        label = { Text("All levels") }
                    )
                }
                items(Difficulty.entries) { diff ->
                    FilterChip(
                        selected = selectedDiff == diff,
                        onClick = { selectedDiff = if (selectedDiff == diff) null else diff },
                        label = { Text(diff.label) }
                    )
                }
            }
        }

        item {
            Text(
                text = "${results.size} ${if (results.size == 1) "trail" else "trails"} found • Sorted by $sortBy",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
            )
        }

        if (results.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("No matching trails", style = MaterialTheme.typography.titleLarge)
                        Text(
                            "Try clearing one of your filters or searching a different region.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Button(onClick = {
                            query = ""
                            selectedDiff = null
                            selectedRegion = "All Regions"
                        }) {
                            Text("Reset Filters")
                        }
                    }
                }
            }
        } else {
            items(results, key = { it.id }) { trail ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(
                            onClickLabel = "Open ${trail.name}",
                            role = Role.Button,
                            onClick = { onOpenTrail(trail) }
                        ),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ScenicArtwork(
                            scene = trail.scene,
                            description = trail.imageDescription,
                            modifier = Modifier
                                .size(64.dp)
                                .clip(RoundedCornerShape(8.dp))
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(trail.name, style = MaterialTheme.typography.titleMedium)
                            Text(
                                "${trail.region} • ${trail.distanceMiles} mi • ${trail.rating} stars",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        DifficultyBadge(trail.difficulty)
                    }
                }
            }
        }
    }
}

@Composable
fun NotificationsScreen(
    notifications: List<NotificationItem>,
    onMarkAllRead: () -> Unit,
    onToggleRead: (String) -> Unit,
    onTogglePin: (String) -> Unit,
    onDelete: (NotificationItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val tabs = listOf("All", "Unread", "Alerts")
    var selectedTab by remember { mutableIntStateOf(0) }

    val filtered = remember(notifications, selectedTab) {
        when (selectedTab) {
            1 -> notifications.filter { it.isUnread }
            2 -> notifications.filter { it.category == "Alerts" }
            else -> notifications
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = { Text(label) }
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SectionHeading(title = "Inbox", modifier = Modifier.weight(1f))
                    TextButton(onClick = onMarkAllRead) {
                        Icon(Icons.Filled.DoneAll, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Mark all read")
                    }
                }
            }

            if (filtered.isEmpty()) {
                item {
                    Text(
                        "You're all caught up in this category.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                items(filtered, key = { it.id }) { item ->
                    var itemMenuOpen by remember { mutableStateOf(false) }
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .semantics {
                                stateDescription = buildString {
                                    append(if (item.isUnread) "Unread" else "Read")
                                    if (item.isPinned) append(", pinned")
                                }
                                customActions = listOf(
                                    CustomAccessibilityAction(
                                        label = if (item.isUnread) "Mark as read" else "Mark as unread"
                                    ) {
                                        onToggleRead(item.id)
                                        true
                                    },
                                    CustomAccessibilityAction(
                                        label = if (item.isPinned) "Unpin" else "Pin message"
                                    ) {
                                        onTogglePin(item.id)
                                        true
                                    },
                                    CustomAccessibilityAction(label = "Delete message") {
                                        onDelete(item)
                                        true
                                    }
                                )
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = if (item.isUnread) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surface
                        ),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = buildString {
                                        if (item.isUnread) append("Unread • ")
                                        if (item.isPinned) append("Pinned • ")
                                        append(item.title)
                                    },
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(item.body, style = MaterialTheme.typography.bodyMedium)
                                Text(
                                    "${item.category} • ${item.timeLabel}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Box {
                                IconButton(
                                    onClick = { itemMenuOpen = true },
                                    modifier = Modifier.semantics {
                                        contentDescription = "Options for ${item.title}"
                                    }
                                ) {
                                    Icon(Icons.Filled.MoreVert, contentDescription = null)
                                }
                                DropdownMenu(
                                    expanded = itemMenuOpen,
                                    onDismissRequest = { itemMenuOpen = false }
                                ) {
                                    DropdownMenuItem(
                                        text = { Text(if (item.isUnread) "Mark as read" else "Mark as unread") },
                                        onClick = { itemMenuOpen = false; onToggleRead(item.id) }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(if (item.isPinned) "Unpin" else "Pin") },
                                        onClick = { itemMenuOpen = false; onTogglePin(item.id) }
                                    )
                                    DropdownMenuItem(
                                        text = { Text("Delete") },
                                        onClick = { itemMenuOpen = false; onDelete(item) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
