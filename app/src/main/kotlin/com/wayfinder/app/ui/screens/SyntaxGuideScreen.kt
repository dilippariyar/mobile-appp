package com.wayfinder.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp

private data class SyntaxSection(
    val title: String,
    val summary: String,
    val items: List<Pair<String, String>>
)

private val syntaxSections = listOf(
    SyntaxSection(
        title = "Headings",
        summary = "Marks text as a screen heading (similar to HTML <h1>, <h2>).",
        items = listOf(
            "Section heading" to "Text(\"Title\", modifier = Modifier.semantics { heading() })"
        )
    ),
    SyntaxSection(
        title = "Paragraphs & Links",
        summary = "Renders readable text and clickable inline links (similar to <p> and <a>).",
        items = listOf(
            "Paragraph" to "Text(text = \"Body text\", style = MaterialTheme.typography.bodyLarge)",
            "Inline link" to "withLink(LinkAnnotation.Clickable(tag = \"terms\", styles = TextLinkStyles(...), linkInteractionListener = { ... })) { append(\"Policy\") }"
        )
    ),
    SyntaxSection(
        title = "Lists & List Items",
        summary = "Declares total count and each item position (similar to <ul> / <li>).",
        items = listOf(
            "List container" to "Modifier.semantics { collectionInfo = CollectionInfo(rowCount = list.size, columnCount = 1) }",
            "List item" to "Modifier.semantics { collectionItemInfo = CollectionItemInfo(rowIndex = index, rowSpan = 1, columnIndex = 0, columnSpan = 1) }"
        )
    ),
    SyntaxSection(
        title = "Images & Icons",
        summary = "Provides meaningful labels or hides decorative icons (similar to <img alt=\"...\">).",
        items = listOf(
            "Informative image" to "Modifier.semantics { role = Role.Image; contentDescription = \"Calm mountain lake\" }",
            "Decorative icon" to "Icon(Icons.Filled.Star, contentDescription = null)"
        )
    ),
    SyntaxSection(
        title = "Buttons & Click Hints",
        summary = "Creates actions and custom double-tap hints (similar to <button>).",
        items = listOf(
            "Standard button" to "Button(onClick = { ... }) { Text(\"Reserve a Walk\") }",
            "Icon button" to "IconButton(onClick = { ... }, modifier = Modifier.semantics { contentDescription = \"Search trails\" }) { Icon(...) }",
            "Clickable card" to "Modifier.clickable(onClickLabel = \"Open details\", role = Role.Button, onClick = { ... })"
        )
    ),
    SyntaxSection(
        title = "Toggle Buttons, Chips & Segmented Controls",
        summary = "Communicates selected/pressed state changes.",
        items = listOf(
            "Icon toggle" to "IconToggleButton(checked = isSaved, onCheckedChange = { ... }, modifier = Modifier.semantics { stateDescription = if (isSaved) \"Saved\" else \"Not saved\" })",
            "Filter chip" to "FilterChip(selected = isSelected, onClick = { ... }, label = { Text(\"Easy\") })",
            "Segmented button" to "SingleChoiceSegmentedButtonRow { SegmentedButton(selected = true, onClick = { ... }, label = { Text(\"Table\") }) }"
        )
    ),
    SyntaxSection(
        title = "Edit Boxes & Form Validation",
        summary = "Labels inputs, announces errors, and masks passwords (similar to <input>).",
        items = listOf(
            "Text input" to "OutlinedTextField(value = name, onValueChange = { ... }, label = { Text(\"Full name *\") })",
            "Validation error" to "OutlinedTextField(isError = true, supportingText = { Text(\"Required\") }, modifier = Modifier.semantics { error(\"Full name is required\") })",
            "Password / PIN" to "OutlinedTextField(visualTransformation = PasswordVisualTransformation(), modifier = Modifier.semantics { password() })"
        )
    ),
    SyntaxSection(
        title = "Comboboxes & Menus",
        summary = "Dropdown selectors and popup option menus (similar to <select> and menus).",
        items = listOf(
            "Dropdown combobox" to "ExposedDropdownMenuBox(expanded, onExpandedChange) { OutlinedTextField(modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable)); ExposedDropdownMenu { DropdownMenuItem(...) } }",
            "Filterable combobox" to "OutlinedTextField(modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryEditable))",
            "Menu button" to "DropdownMenu(expanded = open, onDismissRequest = { ... }) { DropdownMenuItem(text = { Text(\"Share\") }, onClick = { ... }) }"
        )
    ),
    SyntaxSection(
        title = "Checkboxes & Tri-State Checkbox",
        summary = "Supports checked, unchecked, and mixed states (similar to <input type=\"checkbox\">).",
        items = listOf(
            "Checkbox row" to "Row(Modifier.toggleable(value = checked, role = Role.Checkbox, onValueChange = { ... })) { Checkbox(checked = checked, onCheckedChange = null) }",
            "Parent tri-state" to "TriStateCheckbox(state = ToggleableState.Indeterminate, onClick = null)"
        )
    ),
    SyntaxSection(
        title = "Radio Buttons",
        summary = "Groups mutually exclusive choices (similar to <input type=\"radio\">).",
        items = listOf(
            "Radio group" to "Column(Modifier.selectableGroup()) { Row(Modifier.selectable(selected, role = Role.RadioButton, onClick = { ... })) { RadioButton(selected, onClick = null) } }"
        )
    ),
    SyntaxSection(
        title = "Switches",
        summary = "Merges label and toggle into a single on/off switch.",
        items = listOf(
            "Switch row" to "Row(Modifier.toggleable(value = on, role = Role.Switch, onValueChange = { ... })) { Switch(checked = on, onCheckedChange = null) }"
        )
    ),
    SyntaxSection(
        title = "Sliders & Progress Indicators",
        summary = "Announces current values and progress ranges (similar to <input type=\"range\"> and <progress>).",
        items = listOf(
            "Slider" to "Slider(value = pos, onValueChange = { ... }, modifier = Modifier.semantics { stateDescription = \"0:45 of 2:00\" })",
            "Range slider" to "RangeSlider(value = 25f..95f, onValueChange = { ... }, modifier = Modifier.semantics { stateDescription = \"25 to 95 dollars\" })",
            "Progress bar" to "LinearProgressIndicator(progress = { 0.75f }, modifier = Modifier.semantics { progressBarRangeInfo = ProgressBarRangeInfo(0.75f, 0f..1f) })",
            "Circular progress" to "CircularProgressIndicator(progress = { 0.68f }, modifier = Modifier.semantics { progressBarRangeInfo = ProgressBarRangeInfo(0.68f, 0f..1f) })"
        )
    ),
    SyntaxSection(
        title = "Tables & Grids",
        summary = "Maps row and column positions for data tables and card grids (similar to <table>).",
        items = listOf(
            "Table / Grid bounds" to "Modifier.semantics { collectionInfo = CollectionInfo(rowCount = rows, columnCount = cols) }",
            "Table / Grid cell" to "Modifier.semantics { collectionItemInfo = CollectionItemInfo(rowIndex = r, rowSpan = 1, columnIndex = c, columnSpan = 1) }",
            "Sortable header" to "Modifier.semantics { stateDescription = if (asc) \"Sorted ascending\" else \"Sorted descending\" }"
        )
    ),
    SyntaxSection(
        title = "Tabs & Accordions",
        summary = "Switches panels and announces expand/collapse state.",
        items = listOf(
            "Tab bar" to "TabRow(selectedTabIndex = idx) { Tab(selected = idx == i, onClick = { ... }, text = { Text(\"Videos\") }) }",
            "Accordion trigger" to "Modifier.clickable(onClickLabel = \"Expand FAQ\", role = Role.Button).semantics { stateDescription = if (expanded) \"Expanded\" else \"Collapsed\" }"
        )
    ),
    SyntaxSection(
        title = "Dialogs, Pickers, Sheets & Tooltips",
        summary = "Modal overlays for confirmations, dates, times, actions, and help hints.",
        items = listOf(
            "Alert dialog" to "AlertDialog(onDismissRequest = { ... }, title = { ... }, text = { ... }, confirmButton = { ... })",
            "Date picker" to "DatePickerDialog(...) { DatePicker(state = rememberDatePickerState()) }",
            "Time picker" to "TimePicker(state = rememberTimePickerState())",
            "Bottom sheet" to "ModalBottomSheet(onDismissRequest = { ... }, sheetState = rememberModalBottomSheetState()) { ... }",
            "Tooltip" to "TooltipBox(positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(), tooltip = { PlainTooltip { Text(\"...\") } }, state = rememberTooltipState()) { ... }"
        )
    ),
    SyntaxSection(
        title = "Video & Audio Media Controls",
        summary = "Combines transport buttons, labeled seek/volume sliders, and live captions.",
        items = listOf(
            "Play / Pause" to "FilledIconButton(onClick = { ... }, modifier = Modifier.semantics { contentDescription = if (playing) \"Pause\" else \"Play\"; stateDescription = if (playing) \"Playing\" else \"Paused\" })",
            "Captions toggle" to "FilledIconToggleButton(checked = ccOn, onCheckedChange = { ... }, modifier = Modifier.semantics { contentDescription = \"Captions\"; stateDescription = if (ccOn) \"On\" else \"Off\" })",
            "Live caption text" to "Text(caption, modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite })"
        )
    ),
    SyntaxSection(
        title = "Live Regions & Custom Actions",
        summary = "Speaks dynamic updates and attaches swipe actions (similar to aria-live).",
        items = listOf(
            "Polite update" to "Modifier.semantics { liveRegion = LiveRegionMode.Polite }",
            "Urgent error" to "Modifier.semantics { liveRegion = LiveRegionMode.Assertive }",
            "Custom action" to "Modifier.semantics { customActions = listOf(CustomAccessibilityAction(label = \"Pin message\") { true }) }"
        )
    ),
    SyntaxSection(
        title = "Grouping, Merging & Badges",
        summary = "Combines related elements into one focus stop or replaces child speech.",
        items = listOf(
            "Merge children" to "Modifier.semantics(mergeDescendants = true) { contentDescription = \"Rated 4.9 out of 5 stars\" }",
            "Replace semantics" to "Modifier.clearAndSetSemantics { liveRegion = LiveRegionMode.Polite; contentDescription = \"Hikers: 2\" }",
            "Notification badge" to "IconButton(modifier = Modifier.semantics { contentDescription = \"Notifications, 2 unread\" }) { BadgedBox(badge = { Badge { Text(\"2\") } }) { Icon(...) } }"
        )
    )
)

@Composable
fun SyntaxGuideScreen(
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Component Syntax Reference",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.semantics { heading() }
                )
                Text(
                    text = "Quick Kotlin Jetpack Compose syntax used across the screens in this app.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        items(syntaxSections) { section ->
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = section.title,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.semantics { heading() }
                )
                Text(
                    text = section.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                section.items.forEach { (label, code) ->
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "• $label",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = code,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontFamily = FontFamily.Monospace
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            }
        }
    }
}
