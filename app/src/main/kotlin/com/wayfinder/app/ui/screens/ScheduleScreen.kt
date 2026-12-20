package com.wayfinder.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.CollectionInfo
import androidx.compose.ui.semantics.CollectionItemInfo
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.collectionInfo
import androidx.compose.ui.semantics.collectionItemInfo
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.wayfinder.app.data.Trail
import com.wayfinder.app.data.WayfinderData
import com.wayfinder.app.ui.components.DifficultyBadge
import com.wayfinder.app.ui.components.ScenicArtwork
import com.wayfinder.app.ui.components.SectionHeading
import com.wayfinder.app.ui.components.SubHeading
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScheduleScreen(
    trails: List<Trail>,
    savedIds: Set<String>,
    onToggleSave: (Trail) -> Unit,
    onOpenTrail: (Trail) -> Unit,
    modifier: Modifier = Modifier
) {
    val views = listOf("Table", "Grid", "Plans")
    var selectedView by remember { mutableIntStateOf(0) }

    var sortColumn by remember { mutableStateOf("distance") }
    var sortAsc by remember { mutableStateOf(true) }

    val sortedTrails = remember(trails, sortColumn, sortAsc) {
        val list = when (sortColumn) {
            "name" -> trails.sortedBy { it.name }
            "spots" -> trails.sortedBy { it.spotsLeft }
            else -> trails.sortedBy { it.distanceMiles }
        }
        if (sortAsc) list else list.reversed()
    }

    val tooltipState = rememberTooltipState(isPersistent = false)
    val scope = rememberCoroutineScope()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SectionHeading(
                    title = "Club Schedule",
                    subtitle = "Departures, regional highlights, and passes.",
                    modifier = Modifier.weight(1f)
                )
                TooltipBox(
                    positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
                    tooltip = {
                        PlainTooltip {
                            Text("Easy: under 5 mi. Moderate: 5–7 mi. Challenging: steeper climbs over 7 mi.")
                        }
                    },
                    state = tooltipState
                ) {
                    IconButton(
                        onClick = { scope.launch { tooltipState.show() } },
                        modifier = Modifier.semantics {
                            contentDescription = "Trail difficulty legend"
                        }
                    ) {
                        Icon(Icons.Filled.Info, contentDescription = null)
                    }
                }
            }
        }

        // Seasonal progress cards
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Autumn Mileage Goal", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "18 of 24 miles walked",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        LinearProgressIndicator(
                            progress = { 0.75f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .semantics {
                                    contentDescription = "Autumn mileage goal progress"
                                    stateDescription = "75 percent complete"
                                    progressBarRangeInfo = ProgressBarRangeInfo(0.75f, 0f..1f)
                                }
                        )
                    }
                    Box(contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(
                            progress = { 0.68f },
                            modifier = Modifier
                                .size(56.dp)
                                .semantics {
                                    contentDescription = "October seats filled"
                                    stateDescription = "68 percent booked"
                                    progressBarRangeInfo = ProgressBarRangeInfo(0.68f, 0f..1f)
                                },
                            strokeWidth = 5.dp
                        )
                        Text("68%", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }

        item {
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                views.forEachIndexed { index, label ->
                    SegmentedButton(
                        shape = SegmentedButtonDefaults.itemShape(index = index, count = views.size),
                        onClick = { selectedView = index },
                        selected = selectedView == index,
                        label = { Text(label) }
                    )
                }
            }
        }

        when (selectedView) {
            0 -> item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SubHeading("Upcoming Departure Table")
                    Text(
                        text = "Sorted by $sortColumn (${if (sortAsc) "ascending" else "descending"}). Scroll sideways for all columns.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
                    )
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        color = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        val hScroll = rememberScrollState()
                        Column(
                            modifier = Modifier
                                .horizontalScroll(hScroll)
                                .semantics {
                                    collectionInfo = CollectionInfo(
                                        rowCount = sortedTrails.size + 1,
                                        columnCount = 5
                                    )
                                }
                        ) {
                            // Header row
                            Row(
                                modifier = Modifier
                                    .background(MaterialTheme.colorScheme.primaryContainer)
                                    .padding(vertical = 10.dp, horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                SortHeaderCell(
                                    label = "Trail",
                                    isActive = sortColumn == "name",
                                    asc = sortAsc,
                                    widthDp = 175,
                                    colIndex = 0
                                ) {
                                    if (sortColumn == "name") sortAsc = !sortAsc else {
                                        sortColumn = "name"; sortAsc = true
                                    }
                                }
                                HeaderCell("Date", widthDp = 110, colIndex = 1)
                                SortHeaderCell(
                                    label = "Distance",
                                    isActive = sortColumn == "distance",
                                    asc = sortAsc,
                                    widthDp = 105,
                                    colIndex = 2
                                ) {
                                    if (sortColumn == "distance") sortAsc = !sortAsc else {
                                        sortColumn = "distance"; sortAsc = true
                                    }
                                }
                                HeaderCell("Level", widthDp = 115, colIndex = 3)
                                SortHeaderCell(
                                    label = "Spots",
                                    isActive = sortColumn == "spots",
                                    asc = sortAsc,
                                    widthDp = 85,
                                    colIndex = 4
                                ) {
                                    if (sortColumn == "spots") sortAsc = !sortAsc else {
                                        sortColumn = "spots"; sortAsc = true
                                    }
                                }
                            }

                            sortedTrails.forEachIndexed { rowIdx, trail ->
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                Row(
                                    modifier = Modifier
                                        .clickable(
                                            onClickLabel = "Open ${trail.name}",
                                            role = Role.Button,
                                            onClick = { onOpenTrail(trail) }
                                        )
                                        .padding(vertical = 12.dp, horizontal = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    DataCell(trail.name, 175, rowIdx + 1, 0, bold = true)
                                    DataCell(trail.nextDate, 110, rowIdx + 1, 1)
                                    DataCell("${trail.distanceMiles} mi", 105, rowIdx + 1, 2)
                                    Box(
                                        modifier = Modifier
                                            .width(115.dp)
                                            .semantics {
                                                collectionItemInfo = CollectionItemInfo(rowIdx + 1, 1, 3, 1)
                                            }
                                    ) {
                                        DifficultyBadge(trail.difficulty)
                                    }
                                    DataCell("${trail.spotsLeft} left", 85, rowIdx + 1, 4)
                                }
                            }
                        }
                    }
                }
            }

            1 -> item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.semantics {
                        val rows = (trails.size + 1) / 2
                        collectionInfo = CollectionInfo(rowCount = rows, columnCount = 2)
                    }
                ) {
                    SubHeading("Trail Regions Grid")
                    trails.chunked(2).forEachIndexed { rowIndex, pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            pair.forEachIndexed { colIndex, trail ->
                                val saved = savedIds.contains(trail.id)
                                Card(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable(
                                            onClickLabel = "Open ${trail.name}",
                                            role = Role.Button,
                                            onClick = { onOpenTrail(trail) }
                                        )
                                        .semantics {
                                            collectionItemInfo = CollectionItemInfo(rowIndex, 1, colIndex, 1)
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
                                                .height(106.dp)
                                                .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                                        )
                                        Column(modifier = Modifier.padding(10.dp)) {
                                            Text(
                                                text = trail.name,
                                                style = MaterialTheme.typography.titleMedium,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = trail.region,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    modifier = Modifier.semantics(mergeDescendants = true) {
                                                        contentDescription = "Rated ${trail.rating} stars"
                                                    }
                                                ) {
                                                    Icon(
                                                        Icons.Filled.Star,
                                                        contentDescription = null,
                                                        tint = MaterialTheme.colorScheme.secondary,
                                                        modifier = Modifier.size(16.dp)
                                                    )
                                                    Spacer(modifier = Modifier.width(2.dp))
                                                    Text("${trail.rating}", style = MaterialTheme.typography.labelLarge)
                                                }
                                                IconToggleButton(
                                                    checked = saved,
                                                    onCheckedChange = { onToggleSave(trail) },
                                                    modifier = Modifier.semantics {
                                                        contentDescription = if (saved) "Unsave ${trail.name}" else "Save ${trail.name}"
                                                        stateDescription = if (saved) "Saved" else "Not saved"
                                                    }
                                                ) {
                                                    Icon(
                                                        imageVector = if (saved) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                                        contentDescription = null,
                                                        tint = MaterialTheme.colorScheme.primary
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            else -> item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SubHeading("Annual Pass Comparison")
                    Text(
                        text = "Scroll sideways to compare Explorer, Trailblazer, and Summit tiers.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        color = MaterialTheme.colorScheme.surface
                    ) {
                        val hScroll = rememberScrollState()
                        Column(
                            modifier = Modifier
                                .horizontalScroll(hScroll)
                                .semantics {
                                    collectionInfo = CollectionInfo(
                                        rowCount = WayfinderData.membershipMatrix.size + 1,
                                        columnCount = 4
                                    )
                                }
                        ) {
                            Row(
                                modifier = Modifier
                                    .background(MaterialTheme.colorScheme.primaryContainer)
                                    .padding(vertical = 12.dp, horizontal = 12.dp)
                            ) {
                                HeaderCell("Benefit", 170, 0)
                                HeaderCell("Explorer", 110, 1)
                                HeaderCell("Trailblazer", 115, 2)
                                HeaderCell("Summit", 110, 3)
                            }
                            WayfinderData.membershipMatrix.forEachIndexed { rowIdx, tier ->
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                Row(
                                    modifier = Modifier.padding(vertical = 12.dp, horizontal = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    DataCell(tier.feature, 170, rowIdx + 1, 0, bold = true)
                                    PlanCell(tier.explorer, 110, rowIdx + 1, 1)
                                    PlanCell(tier.trailblazer, 115, rowIdx + 1, 2)
                                    PlanCell(tier.summit, 110, rowIdx + 1, 3)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HeaderCell(label: String, widthDp: Int, colIndex: Int) {
    Text(
        text = label,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onPrimaryContainer,
        modifier = Modifier
            .width(widthDp.dp)
            .semantics {
                collectionItemInfo = CollectionItemInfo(0, 1, colIndex, 1)
            }
    )
}

@Composable
private fun SortHeaderCell(
    label: String,
    isActive: Boolean,
    asc: Boolean,
    widthDp: Int,
    colIndex: Int,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .width(widthDp.dp)
            .clickable(
                onClickLabel = "Sort by $label",
                role = Role.Button,
                onClick = onClick
            )
            .semantics {
                collectionItemInfo = CollectionItemInfo(0, 1, colIndex, 1)
                stateDescription = if (isActive) {
                    if (asc) "Sorted ascending" else "Sorted descending"
                } else {
                    "Not sorted"
                }
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
        if (isActive) {
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
                imageVector = if (asc) Icons.Filled.ArrowUpward else Icons.Filled.ArrowDownward,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Composable
private fun DataCell(
    value: String,
    widthDp: Int,
    rowIndex: Int,
    colIndex: Int,
    bold: Boolean = false
) {
    Text(
        text = value,
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = if (bold) FontWeight.SemiBold else FontWeight.Normal,
        modifier = Modifier
            .width(widthDp.dp)
            .padding(end = 6.dp)
            .semantics {
                collectionItemInfo = CollectionItemInfo(rowIndex, 1, colIndex, 1)
            }
    )
}

@Composable
private fun PlanCell(value: String, widthDp: Int, rowIndex: Int, colIndex: Int) {
    Row(
        modifier = Modifier
            .width(widthDp.dp)
            .semantics(mergeDescendants = true) {
                collectionItemInfo = CollectionItemInfo(rowIndex, 1, colIndex, 1)
                contentDescription = value
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        when (value) {
            "Included" -> Icon(
                Icons.Filled.CheckCircle,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp)
            )
            "Not included" -> Icon(
                Icons.Filled.Close,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.outline,
                modifier = Modifier.size(20.dp)
            )
            else -> Text(value, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
