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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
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
import androidx.compose.ui.semantics.CollectionInfo
import androidx.compose.ui.semantics.CollectionItemInfo
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.collectionInfo
import androidx.compose.ui.semantics.collectionItemInfo
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import com.wayfinder.app.data.Difficulty
import com.wayfinder.app.data.Trail
import com.wayfinder.app.ui.components.DifficultyBadge
import com.wayfinder.app.ui.components.ScenicArtwork
import com.wayfinder.app.ui.components.SectionHeading
import com.wayfinder.app.ui.components.SubHeading

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    trails: List<Trail>,
    savedIds: Set<String>,
    onToggleSave: (Trail) -> Unit,
    onOpenTrail: (Trail) -> Unit,
    onOpenSchedule: () -> Unit,
    onOpenBooking: (String?) -> Unit,
    onOpenMedia: () -> Unit,
    onOpenSearch: () -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val timeframes = listOf("Today", "Weekend", "Season")
    var selectedTimeframe by remember { mutableIntStateOf(1) }
    var selectedDifficulty by remember { mutableStateOf<Difficulty?>(null) }

    val filteredTrails = remember(trails, selectedDifficulty) {
        if (selectedDifficulty == null) trails else trails.filter { it.difficulty == selectedDifficulty }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Autumn Trail Season",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.semantics { heading() }
                )

                val introText = buildAnnotatedString {
                    append("Golden larches are peaking across the Cascades. Browse the ")
                    withLink(
                        LinkAnnotation.Clickable(
                            tag = "schedule",
                            styles = TextLinkStyles(
                                style = SpanStyle(
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold,
                                    textDecoration = TextDecoration.Underline
                                )
                            ),
                            linkInteractionListener = { onOpenSchedule() }
                        )
                    ) {
                        append("guided walk schedule")
                    }
                    append(" or watch our ")
                    withLink(
                        LinkAnnotation.Clickable(
                            tag = "film",
                            styles = TextLinkStyles(
                                style = SpanStyle(
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold,
                                    textDecoration = TextDecoration.Underline
                                )
                            ),
                            linkInteractionListener = { onOpenMedia() }
                        )
                    ) {
                        append("latest field film")
                    }
                    append(" before lacing up this weekend.")
                }

                Text(
                    text = introText,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(onClick = { onOpenBooking(null) }) {
                        Text("Reserve a Walk")
                    }
                    OutlinedButton(onClick = onOpenSearch) {
                        Text("Explore Trails")
                    }
                }
            }
        }

        // Seasonal alert banner
        item {
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary),
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics { liveRegion = LiveRegionMode.Polite }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Morning Frost Advisory",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = "Timberline North dips to 38°F before 8:00 AM. Pack warm gloves.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                    TextButton(
                        onClick = { onShowMessage("Advisory saved to your trail notes") }
                    ) {
                        Text("Note")
                    }
                }
            }
        }

        // Segmented button timeframe selector
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SubHeading("Featured Outings")
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    timeframes.forEachIndexed { index, label ->
                        SegmentedButton(
                            shape = SegmentedButtonDefaults.itemShape(index = index, count = timeframes.size),
                            onClick = { selectedTimeframe = index },
                            selected = index == selectedTimeframe,
                            label = { Text(label) }
                        )
                    }
                }
                Text(
                    text = when (selectedTimeframe) {
                        0 -> "Showing 3 morning walks available today."
                        1 -> "Showing ${trails.size} weekend club departures."
                        else -> "Showing full autumn collection across 5 regions."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
                )
            }
        }

        // Horizontal featured card list
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.semantics {
                    collectionInfo = CollectionInfo(rowCount = 1, columnCount = trails.size)
                }
            ) {
                itemsIndexed(trails, key = { _, trail -> "feat-${trail.id}" }) { index, trail ->
                    val isSaved = savedIds.contains(trail.id)
                    Card(
                        modifier = Modifier
                            .width(248.dp)
                            .clickable(
                                onClickLabel = "Open ${trail.name} details",
                                role = Role.Button,
                                onClick = { onOpenTrail(trail) }
                            )
                            .semantics {
                                collectionItemInfo = CollectionItemInfo(
                                    rowIndex = 0,
                                    rowSpan = 1,
                                    columnIndex = index,
                                    columnSpan = 1
                                )
                                customActions = listOf(
                                    CustomAccessibilityAction(
                                        label = if (isSaved) "Remove bookmark" else "Bookmark trail"
                                    ) {
                                        onToggleSave(trail)
                                        true
                                    },
                                    CustomAccessibilityAction(label = "Share trail") {
                                        onShowMessage("Shared link for ${trail.name}")
                                        true
                                    }
                                )
                            },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column {
                            ScenicArtwork(
                                scene = trail.scene,
                                description = trail.imageDescription,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(132.dp)
                                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                            )
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    DifficultyBadge(trail.difficulty)
                                    IconToggleButton(
                                        checked = isSaved,
                                        onCheckedChange = { onToggleSave(trail) },
                                        modifier = Modifier.semantics {
                                            contentDescription = if (isSaved) {
                                                "Remove ${trail.name} from saved trails"
                                            } else {
                                                "Save ${trail.name}"
                                            }
                                            stateDescription = if (isSaved) "Saved" else "Not saved"
                                        }
                                    ) {
                                        Icon(
                                            imageVector = if (isSaved) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                                Text(
                                    text = trail.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "${trail.region} • ${trail.distanceMiles} mi",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        // Quick filter chips for upcoming list
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeading(
                    title = "Upcoming Walks",
                    subtitle = "Filter by difficulty to plan your next outing."
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedDifficulty == null,
                            onClick = { selectedDifficulty = null },
                            label = { Text("All (${trails.size})") }
                        )
                    }
                    itemsIndexed(Difficulty.entries) { _, diff ->
                        val count = trails.count { it.difficulty == diff }
                        FilterChip(
                            selected = selectedDifficulty == diff,
                            onClick = {
                                selectedDifficulty = if (selectedDifficulty == diff) null else diff
                            },
                            label = { Text("${diff.label} ($count)") }
                        )
                    }
                }
            }
        }

        // Vertical list of upcoming walks with accurate list count semantics
        item {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.semantics {
                    collectionInfo = CollectionInfo(rowCount = filteredTrails.size, columnCount = 1)
                }
            ) {
                filteredTrails.forEachIndexed { index, trail ->
                    val isSaved = savedIds.contains(trail.id)
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(
                                onClickLabel = "View ${trail.name}",
                                role = Role.Button,
                                onClick = { onOpenTrail(trail) }
                            )
                            .semantics {
                                collectionItemInfo = CollectionItemInfo(
                                    rowIndex = index,
                                    rowSpan = 1,
                                    columnIndex = 0,
                                    columnSpan = 1
                                )
                                customActions = listOf(
                                    CustomAccessibilityAction(label = "Reserve spot") {
                                        onOpenBooking(trail.trailhead)
                                        true
                                    },
                                    CustomAccessibilityAction(
                                        label = if (isSaved) "Remove bookmark" else "Save trail"
                                    ) {
                                        onToggleSave(trail)
                                        true
                                    }
                                )
                            },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            ScenicArtwork(
                                scene = trail.scene,
                                description = trail.imageDescription,
                                modifier = Modifier
                                    .size(84.dp)
                                    .clip(RoundedCornerShape(10.dp))
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = trail.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Filled.LocationOn,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${trail.region} • ${trail.nextDate}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    DifficultyBadge(trail.difficulty)
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.semantics(mergeDescendants = true) {
                                            contentDescription = "Rated ${trail.rating} out of 5 stars"
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Star,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.secondary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(2.dp))
                                        Text(
                                            text = "${trail.rating}",
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                    }
                                }
                            }
                            Text(
                                text = "$${trail.priceUsd}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }

        // Club journal footer note
        item {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Wayfinder Club operates small-group outings every Wednesday through Sunday. Seasonal passes include free map downloads and early booking windows.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(72.dp))
        }
    }
}
