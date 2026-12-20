package com.wayfinder.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TriStateCheckbox
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.password
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import com.wayfinder.app.data.WayfinderData
import com.wayfinder.app.ui.components.RatingSelector
import com.wayfinder.app.ui.components.SectionHeading
import com.wayfinder.app.ui.components.StepperRow
import com.wayfinder.app.ui.components.SubHeading
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun BookingScreen(
    preselectedTrailhead: String?,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var tripPin by remember { mutableStateOf("") }
    var pinVisible by remember { mutableStateOf(false) }
    var notes by remember { mutableStateOf("") }

    var trailheadExpanded by remember { mutableStateOf(false) }
    var selectedTrailhead by remember(preselectedTrailhead) {
        mutableStateOf(preselectedTrailhead ?: WayfinderData.trailheads.first())
    }

    var guideQuery by remember { mutableStateOf("") }
    var guideExpanded by remember { mutableStateOf(false) }
    val filteredGuides = remember(guideQuery) {
        if (guideQuery.isBlank()) WayfinderData.guides
        else WayfinderData.guides.filter { it.contains(guideQuery, ignoreCase = true) }
    }

    var showDatePicker by remember { mutableStateOf(false) }
    var selectedDateLabel by remember { mutableStateOf("Oct 18, 2026") }
    val datePickerState = rememberDatePickerState()

    var showTimePicker by remember { mutableStateOf(false) }
    val timePickerState = rememberTimePickerState(initialHour = 8, initialMinute = 0)
    var selectedTimeLabel by remember { mutableStateOf("8:00 AM") }

    var hikers by remember { mutableIntStateOf(2) }
    var experience by remember { mutableStateOf("Intermediate") }
    val experienceOptions = listOf("Beginner", "Intermediate", "Experienced")

    // Tri-state gear checklist
    var gearWater by remember { mutableStateOf(true) }
    var gearFirstAid by remember { mutableStateOf(false) }
    var gearRainShell by remember { mutableStateOf(true) }
    val parentGearState = when {
        gearWater && gearFirstAid && gearRainShell -> ToggleableState.On
        !gearWater && !gearFirstAid && !gearRainShell -> ToggleableState.Off
        else -> ToggleableState.Indeterminate
    }

    var pace by remember { mutableFloatStateOf(2f) }
    var budgetRange by remember { mutableStateOf(25f..95f) }
    var includeLunch by remember { mutableStateOf(true) }
    var smsAlerts by remember { mutableStateOf(false) }

    val days = listOf("Wed", "Thu", "Fri", "Sat", "Sun")
    var selectedDays by remember { mutableStateOf(setOf("Sat")) }

    var priorRating by remember { mutableIntStateOf(4) }
    var acceptedTerms by remember { mutableStateOf(false) }

    // Validation & dialogs
    var formSubmittedOnce by remember { mutableStateOf(false) }
    var showTermsDialog by remember { mutableStateOf(false) }
    var showSuccessDialog by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }

    val nameError = formSubmittedOnce && fullName.trim().length < 2
    val emailError = formSubmittedOnce && (!email.contains("@") || !email.contains("."))
    val termsError = formSubmittedOnce && !acceptedTerms
    val hasErrors = nameError || emailError || termsError

    val paceLabel = when {
        pace < 1.5f -> "Relaxed"
        pace < 2.5f -> "Steady"
        else -> "Brisk"
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            SectionHeading(
                title = "Reserve a Guided Walk",
                subtitle = "Complete your hiker details below. Fields marked * are required."
            )
        }

        if (hasErrors) {
            item {
                Surface(
                    color = MaterialTheme.colorScheme.errorContainer,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.error),
                    modifier = Modifier
                        .fillMaxWidth()
                        .semantics { liveRegion = LiveRegionMode.Assertive }
                ) {
                    Text(
                        text = "Please review the highlighted fields before submitting your reservation.",
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
        }

        // Personal info edit boxes
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SubHeading("Hiker Details")

                    OutlinedTextField(
                        value = fullName,
                        onValueChange = { fullName = it },
                        label = { Text("Full name *") },
                        singleLine = true,
                        isError = nameError,
                        supportingText = {
                            if (nameError) Text("Enter your full name (at least 2 characters).")
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .semantics { if (nameError) error("Full name is required") }
                    )

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email address *") },
                        singleLine = true,
                        isError = emailError,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        supportingText = {
                            if (emailError) Text("Enter a valid email such as alex@example.com.")
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .semantics { if (emailError) error("Valid email is required") }
                    )

                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("Phone number") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        supportingText = { Text("Optional for trailhead updates.") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = tripPin,
                        onValueChange = { if (it.length <= 8) tripPin = it },
                        label = { Text("Group check-in PIN") },
                        singleLine = true,
                        visualTransformation = if (pinVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        trailingIcon = {
                            IconButton(
                                onClick = { pinVisible = !pinVisible },
                                modifier = Modifier.semantics {
                                    contentDescription = if (pinVisible) "Hide check-in PIN" else "Show check-in PIN"
                                }
                            ) {
                                Icon(
                                    imageVector = if (pinVisible) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                    contentDescription = null
                                )
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .semantics { password() }
                    )
                }
            }
        }

        // Comboboxes + Date & Time Pickers
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SubHeading("Departure & Guide")

                    // Exposed dropdown combobox
                    ExposedDropdownMenuBox(
                        expanded = trailheadExpanded,
                        onExpandedChange = { trailheadExpanded = it }
                    ) {
                        OutlinedTextField(
                            value = selectedTrailhead,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Departure trailhead") },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = trailheadExpanded)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                        )
                        ExposedDropdownMenu(
                            expanded = trailheadExpanded,
                            onDismissRequest = { trailheadExpanded = false }
                        ) {
                            WayfinderData.trailheads.forEach { head ->
                                DropdownMenuItem(
                                    text = { Text(head) },
                                    onClick = {
                                        selectedTrailhead = head
                                        trailheadExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    // Editable filterable autocomplete combobox
                    ExposedDropdownMenuBox(
                        expanded = guideExpanded && filteredGuides.isNotEmpty(),
                        onExpandedChange = { guideExpanded = it }
                    ) {
                        OutlinedTextField(
                            value = guideQuery,
                            onValueChange = {
                                guideQuery = it
                                guideExpanded = true
                            },
                            label = { Text("Preferred guide (type to filter)") },
                            placeholder = { Text("Any available guide") },
                            singleLine = true,
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = guideExpanded)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(MenuAnchorType.PrimaryEditable)
                        )
                        ExposedDropdownMenu(
                            expanded = guideExpanded && filteredGuides.isNotEmpty(),
                            onDismissRequest = { guideExpanded = false }
                        ) {
                            filteredGuides.forEach { guide ->
                                DropdownMenuItem(
                                    text = { Text(guide) },
                                    onClick = {
                                        guideQuery = guide
                                        guideExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showDatePicker = true },
                            modifier = Modifier
                                .weight(1f)
                                .semantics {
                                    contentDescription = "Choose departure date, currently $selectedDateLabel"
                                }
                        ) {
                            Icon(Icons.Filled.CalendarToday, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(selectedDateLabel)
                        }
                        OutlinedButton(
                            onClick = { showTimePicker = true },
                            modifier = Modifier
                                .weight(1f)
                                .semantics {
                                    contentDescription = "Choose start time, currently $selectedTimeLabel"
                                }
                        ) {
                            Icon(Icons.Filled.Schedule, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(selectedTimeLabel)
                        }
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    StepperRow(
                        label = "Hikers",
                        value = hikers,
                        minValue = 1,
                        maxValue = 8,
                        unitLabel = "hikers",
                        onValueChange = { hikers = it }
                    )
                }
            }
        }

        // Radio group + Tri-state Checkboxes
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SubHeading("Experience Level")
                    Column(modifier = Modifier.selectableGroup()) {
                        experienceOptions.forEach { option ->
                            val selected = experience == option
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .selectable(
                                        selected = selected,
                                        role = Role.RadioButton,
                                        onClick = { experience = option }
                                    )
                                    .padding(vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(selected = selected, onClick = null)
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(option, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    SubHeading("Gear Checklist")
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(
                                role = Role.Checkbox,
                                onClick = {
                                    val target = parentGearState != ToggleableState.On
                                    gearWater = target
                                    gearFirstAid = target
                                    gearRainShell = target
                                }
                            )
                            .padding(vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TriStateCheckbox(
                            state = parentGearState,
                            onClick = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("All essential gear packed", fontWeight = FontWeight.SemiBold)
                    }

                    Column(modifier = Modifier.padding(start = 24.dp)) {
                        GearCheckboxRow("Water bottle (1.5L+)", gearWater) { gearWater = it }
                        GearCheckboxRow("Compact first-aid kit", gearFirstAid) { gearFirstAid = it }
                        GearCheckboxRow("Packable rain shell", gearRainShell) { gearRainShell = it }
                    }
                }
            }
        }

        // Sliders, Switches, Multi-select FilterChips
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    SubHeading("Preferences")

                    Column {
                        Text("Preferred pace: $paceLabel", style = MaterialTheme.typography.titleMedium)
                        Slider(
                            value = pace,
                            onValueChange = { pace = it },
                            valueRange = 1f..3f,
                            steps = 1,
                            modifier = Modifier.semantics {
                                contentDescription = "Preferred walking pace"
                                stateDescription = paceLabel
                            }
                        )
                    }

                    Column {
                        Text(
                            "Budget per person: $${budgetRange.start.toInt()} – $${budgetRange.endInclusive.toInt()}",
                            style = MaterialTheme.typography.titleMedium
                        )
                        RangeSlider(
                            value = budgetRange,
                            onValueChange = { budgetRange = it },
                            valueRange = 15f..150f,
                            modifier = Modifier.semantics {
                                contentDescription = "Budget range per person"
                                stateDescription = "${budgetRange.start.toInt()} to ${budgetRange.endInclusive.toInt()} dollars"
                            }
                        )
                    }

                    SwitchPreferenceRow("Include trail lunch (+$14)", includeLunch) { includeLunch = it }
                    SwitchPreferenceRow("SMS weather alerts", smsAlerts) { smsAlerts = it }

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Flexible backup days", style = MaterialTheme.typography.titleMedium)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            days.forEach { day ->
                                val selected = selectedDays.contains(day)
                                FilterChip(
                                    selected = selected,
                                    onClick = {
                                        selectedDays = if (selected) selectedDays - day else selectedDays + day
                                    },
                                    label = { Text(day) }
                                )
                            }
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Rate your previous club walk", style = MaterialTheme.typography.titleMedium)
                        RatingSelector(rating = priorRating, onRatingChange = { priorRating = it })
                    }

                    OutlinedTextField(
                        value = notes,
                        onValueChange = { if (it.length <= 200) notes = it },
                        label = { Text("Trail notes & dietary needs") },
                        minLines = 3,
                        maxLines = 5,
                        supportingText = { Text("${notes.length} / 200 characters") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        // Terms & Submit Buttons
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = acceptedTerms,
                        onCheckedChange = { acceptedTerms = it },
                        modifier = Modifier.semantics {
                            contentDescription = "Accept club safety guidelines and cancellation policy"
                            if (termsError) error("Required before submitting")
                        }
                    )
                    val termsText = buildAnnotatedString {
                        append("I agree to the ")
                        withLink(
                            LinkAnnotation.Clickable(
                                tag = "terms",
                                styles = TextLinkStyles(
                                    style = SpanStyle(
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.SemiBold,
                                        textDecoration = TextDecoration.Underline
                                    )
                                ),
                                linkInteractionListener = { showTermsDialog = true }
                            )
                        ) {
                            append("safety guidelines & policy")
                        }
                        append(" *")
                    }
                    Text(text = termsText, style = MaterialTheme.typography.bodyMedium)
                }
                if (termsError) {
                    Text(
                        text = "Please accept the safety guidelines to complete your booking.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = {
                            formSubmittedOnce = true
                            val validName = fullName.trim().length >= 2
                            val validEmail = email.contains("@") && email.contains(".")
                            if (validName && validEmail && acceptedTerms) {
                                showSuccessDialog = true
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Submit Reservation")
                    }
                    OutlinedButton(onClick = { showResetDialog = true }) {
                        Text("Reset")
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            selectedDateLabel = SimpleDateFormat("MMM d, yyyy", Locale.US).format(Date(millis))
                        }
                        showDatePicker = false
                    }
                ) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showTimePicker) {
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            title = { Text("Choose Start Time") },
            text = { TimePicker(state = timePickerState) },
            confirmButton = {
                TextButton(
                    onClick = {
                        val h = timePickerState.hour
                        val m = timePickerState.minute.toString().padStart(2, '0')
                        val amPm = if (h >= 12) "PM" else "AM"
                        val displayH = when {
                            h == 0 -> 12
                            h > 12 -> h - 12
                            else -> h
                        }
                        selectedTimeLabel = "$displayH:$m $amPm"
                        showTimePicker = false
                    }
                ) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) { Text("Cancel") }
            }
        )
    }

    if (showTermsDialog) {
        AlertDialog(
            onDismissRequest = { showTermsDialog = false },
            title = { Text("Safety Guidelines & Policy") },
            text = {
                Text(
                    "Groups stay together with lead and sweep guides at every junction. Free cancellations are available up to 48 hours before departure. Please inform your guide of any allergies before starting the walk."
                )
            },
            confirmButton = {
                Button(onClick = {
                    acceptedTerms = true
                    showTermsDialog = false
                }) { Text("Accept") }
            },
            dismissButton = {
                TextButton(onClick = { showTermsDialog = false }) { Text("Close") }
            }
        )
    }

    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = { showSuccessDialog = false },
            title = { Text("Reservation Confirmed") },
            text = {
                Text(
                    "Thanks, $fullName! Reserved $hikers ${if (hikers == 1) "spot" else "spots"} from $selectedTrailhead on $selectedDateLabel at $selectedTimeLabel ($experience level)."
                )
            },
            confirmButton = {
                Button(onClick = {
                    showSuccessDialog = false
                    onShowMessage("Confirmation emailed to $email")
                }) { Text("Done") }
            }
        )
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Clear Reservation Form?") },
            text = { Text("All details you typed on this screen will be cleared.") },
            confirmButton = {
                Button(onClick = {
                    fullName = ""
                    email = ""
                    phone = ""
                    tripPin = ""
                    notes = ""
                    guideQuery = ""
                    hikers = 2
                    acceptedTerms = false
                    formSubmittedOnce = false
                    showResetDialog = false
                    onShowMessage("Form cleared")
                }) { Text("Clear Form") }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) { Text("Keep Editing") }
            }
        )
    }
}

@Composable
private fun GearCheckboxRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .toggleable(
                value = checked,
                role = Role.Checkbox,
                onValueChange = onCheckedChange
            )
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = checked, onCheckedChange = null)
        Spacer(modifier = Modifier.width(10.dp))
        Text(label, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
private fun SwitchPreferenceRow(
    label: String,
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
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = null)
    }
}
