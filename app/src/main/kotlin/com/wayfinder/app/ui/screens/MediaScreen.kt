package com.wayfinder.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ClosedCaption
import androidx.compose.material.icons.filled.Forward10
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.RepeatOne
import androidx.compose.material.icons.filled.Replay10
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledIconToggleButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.wayfinder.app.audio.AmbientAudioEngine
import com.wayfinder.app.data.WayfinderData
import com.wayfinder.app.ui.components.AccordionCard
import com.wayfinder.app.ui.components.ScenicArtwork
import com.wayfinder.app.ui.components.SectionHeading
import com.wayfinder.app.ui.components.SubHeading
import com.wayfinder.app.ui.components.formatSeconds
import kotlinx.coroutines.delay

@Composable
fun MediaScreen(
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val tabs = listOf("Videos", "Audio", "Transcripts")
    var selectedTab by remember { mutableIntStateOf(0) }

    val audioEngine = remember { AmbientAudioEngine() }

    // Video state
    var videoIndex by remember { mutableIntStateOf(0) }
    var videoPlaying by remember { mutableStateOf(false) }
    var videoPosition by remember { mutableFloatStateOf(0f) }
    var captionsEnabled by remember { mutableStateOf(true) }
    var videoMuted by remember { mutableStateOf(false) }
    var videoSpeed by remember { mutableFloatStateOf(1.0f) }
    var videoQuality by remember { mutableStateOf("1080p") }
    var speedMenuOpen by remember { mutableStateOf(false) }
    var qualityMenuOpen by remember { mutableStateOf(false) }
    var showFullscreen by remember { mutableStateOf(false) }
    var transcriptExpanded by remember { mutableStateOf(false) }

    // Audio state
    var episodeIndex by remember { mutableIntStateOf(0) }
    var audioPlaying by remember { mutableStateOf(false) }
    var audioPosition by remember { mutableFloatStateOf(0f) }
    var audioVolume by remember { mutableFloatStateOf(0.7f) }
    var shuffleOn by remember { mutableStateOf(false) }
    var repeatMode by remember { mutableIntStateOf(0) } // 0=Off, 1=All, 2=One
    var sleepTimer by remember { mutableStateOf("Off") }
    var sleepMenuOpen by remember { mutableStateOf(false) }

    val currentVideo = WayfinderData.videos[videoIndex]
    val currentEpisode = WayfinderData.episodes[episodeIndex]

    // Drive real synthesized audio + smooth playback timers
    LaunchedEffect(videoPlaying, videoIndex, videoMuted, videoSpeed) {
        if (videoPlaying) {
            audioPlaying = false
            if (!videoMuted) {
                audioEngine.start(196.0 + videoIndex * 30.0, volume = 0.45f, speed = videoSpeed)
            } else {
                audioEngine.stop()
            }
            while (videoPlaying) {
                delay(250L)
                videoPosition += 0.25f * videoSpeed
                if (videoPosition >= currentVideo.durationSec) {
                    videoPosition = 0f
                    videoPlaying = false
                    audioEngine.stop()
                }
            }
        } else if (!audioPlaying) {
            audioEngine.stop()
        }
    }

    LaunchedEffect(audioPlaying, episodeIndex, audioVolume) {
        if (audioPlaying) {
            videoPlaying = false
            audioEngine.start(currentEpisode.baseFreqHz, volume = audioVolume, speed = 1.0f)
            while (audioPlaying) {
                delay(250L)
                audioPosition += 0.25f
                if (audioPosition >= currentEpisode.durationSec) {
                    when (repeatMode) {
                        2 -> audioPosition = 0f
                        1 -> {
                            episodeIndex = (episodeIndex + 1) % WayfinderData.episodes.size
                            audioPosition = 0f
                        }
                        else -> {
                            audioPosition = 0f
                            audioPlaying = false
                            audioEngine.stop()
                        }
                    }
                }
            }
        } else if (!videoPlaying) {
            audioEngine.stop()
        }
    }

    LaunchedEffect(audioVolume) {
        audioEngine.setVolume(audioVolume)
    }

    DisposableEffect(Unit) {
        onDispose { audioEngine.stop() }
    }

    val activeCaption = remember(currentVideo, videoPosition) {
        currentVideo.captions.lastOrNull { it.first <= videoPosition.toInt() }?.second ?: ""
    }

    Column(modifier = modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        when (selectedTab) {
            0 -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    SectionHeading(
                        title = currentVideo.title,
                        subtitle = "${currentVideo.creator} • ${formatSeconds(currentVideo.durationSec)}"
                    )
                }

                // Video viewport
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(16f / 9f)
                                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                            ) {
                                ScenicArtwork(
                                    scene = currentVideo.scene,
                                    description = "Video frame showing ${currentVideo.title}",
                                    animationPhase = videoPosition * 0.6f,
                                    modifier = Modifier.fillMaxSize()
                                )
                                if (captionsEnabled && activeCaption.isNotEmpty()) {
                                    Surface(
                                        color = Color(0xCC000000),
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier
                                            .align(Alignment.BottomCenter)
                                            .padding(horizontal = 12.dp, vertical = 10.dp)
                                    ) {
                                        Text(
                                            text = activeCaption,
                                            color = Color.White,
                                            style = MaterialTheme.typography.bodyMedium,
                                            modifier = Modifier
                                                .padding(horizontal = 12.dp, vertical = 6.dp)
                                                .semantics { liveRegion = LiveRegionMode.Polite }
                                        )
                                    }
                                }
                                IconButton(
                                    onClick = { showFullscreen = true },
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(8.dp)
                                        .background(Color(0x99000000), RoundedCornerShape(24.dp))
                                        .semantics { contentDescription = "Open fullscreen video player" }
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Fullscreen,
                                        contentDescription = null,
                                        tint = Color.White
                                    )
                                }
                            }

                            Column(modifier = Modifier.padding(14.dp)) {
                                // Seek bar
                                Slider(
                                    value = videoPosition,
                                    onValueChange = { videoPosition = it },
                                    valueRange = 0f..currentVideo.durationSec.toFloat(),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .semantics {
                                            contentDescription = "Video playback position"
                                            stateDescription = "${formatSeconds(videoPosition.toInt())} of ${formatSeconds(currentVideo.durationSec)}"
                                        }
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(formatSeconds(videoPosition.toInt()), style = MaterialTheme.typography.labelMedium)
                                    Text(formatSeconds(currentVideo.durationSec), style = MaterialTheme.typography.labelMedium)
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                // Transport controls
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    IconButton(
                                        onClick = { videoPosition = (videoPosition - 10f).coerceAtLeast(0f) },
                                        modifier = Modifier.semantics { contentDescription = "Rewind 10 seconds" }
                                    ) {
                                        Icon(Icons.Filled.Replay10, contentDescription = null)
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    FilledIconButton(
                                        onClick = { videoPlaying = !videoPlaying },
                                        modifier = Modifier
                                            .size(56.dp)
                                            .semantics {
                                                contentDescription = if (videoPlaying) "Pause video" else "Play video"
                                                stateDescription = if (videoPlaying) "Playing" else "Paused"
                                            }
                                    ) {
                                        Icon(
                                            imageVector = if (videoPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                            contentDescription = null,
                                            modifier = Modifier.size(30.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    IconButton(
                                        onClick = {
                                            videoPosition = (videoPosition + 10f).coerceAtMost(currentVideo.durationSec.toFloat())
                                        },
                                        modifier = Modifier.semantics { contentDescription = "Forward 10 seconds" }
                                    ) {
                                        Icon(Icons.Filled.Forward10, contentDescription = null)
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                // Toggle & Menu controls
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        FilledIconToggleButton(
                                            checked = captionsEnabled,
                                            onCheckedChange = { captionsEnabled = it },
                                            modifier = Modifier.semantics {
                                                contentDescription = "Captions"
                                                stateDescription = if (captionsEnabled) "On" else "Off"
                                            }
                                        ) {
                                            Icon(Icons.Filled.ClosedCaption, contentDescription = null)
                                        }
                                        Spacer(modifier = Modifier.width(4.dp))
                                        FilledIconToggleButton(
                                            checked = videoMuted,
                                            onCheckedChange = { videoMuted = it },
                                            modifier = Modifier.semantics {
                                                contentDescription = "Mute audio"
                                                stateDescription = if (videoMuted) "Muted" else "Unmuted"
                                            }
                                        ) {
                                            Icon(
                                                imageVector = if (videoMuted) Icons.Filled.VolumeOff else Icons.Filled.VolumeUp,
                                                contentDescription = null
                                            )
                                        }
                                    }

                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box {
                                            OutlinedButton(
                                                onClick = { speedMenuOpen = true },
                                                modifier = Modifier.semantics {
                                                    contentDescription = "Playback speed, currently ${videoSpeed}x"
                                                }
                                            ) {
                                                Icon(Icons.Filled.Speed, contentDescription = null, modifier = Modifier.size(18.dp))
                                                Spacer(modifier = Modifier.width(4.dp))
                                                Text("${videoSpeed}x")
                                            }
                                            DropdownMenu(
                                                expanded = speedMenuOpen,
                                                onDismissRequest = { speedMenuOpen = false }
                                            ) {
                                                listOf(0.75f, 1.0f, 1.25f, 1.5f, 2.0f).forEach { spd ->
                                                    DropdownMenuItem(
                                                        text = { Text("${spd}x") },
                                                        onClick = {
                                                            videoSpeed = spd
                                                            speedMenuOpen = false
                                                            onShowMessage("Playback speed set to ${spd}x")
                                                        }
                                                    )
                                                }
                                            }
                                        }

                                        Spacer(modifier = Modifier.width(6.dp))

                                        Box {
                                            OutlinedButton(
                                                onClick = { qualityMenuOpen = true },
                                                modifier = Modifier.semantics {
                                                    contentDescription = "Video quality, currently $videoQuality"
                                                }
                                            ) {
                                                Text(videoQuality)
                                            }
                                            DropdownMenu(
                                                expanded = qualityMenuOpen,
                                                onDismissRequest = { qualityMenuOpen = false }
                                            ) {
                                                listOf("360p", "720p", "1080p").forEach { q ->
                                                    DropdownMenuItem(
                                                        text = { Text(q) },
                                                        onClick = {
                                                            videoQuality = q
                                                            qualityMenuOpen = false
                                                            onShowMessage("Video quality set to $q")
                                                        }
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

                item {
                    Text(
                        text = currentVideo.summary,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                item {
                    AccordionCard(
                        title = "Field Film Captions Log",
                        expanded = transcriptExpanded,
                        onToggle = { transcriptExpanded = !transcriptExpanded }
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            currentVideo.captions.forEach { (sec, line) ->
                                Row(verticalAlignment = Alignment.Top) {
                                    Text(
                                        text = formatSeconds(sec),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.width(48.dp)
                                    )
                                    Text(text = line, style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                    }
                }

                item { SubHeading("Up Next") }

                itemsIndexed(WayfinderData.videos) { idx, clip ->
                    val isCurrent = idx == videoIndex
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(
                                onClickLabel = "Play ${clip.title}",
                                role = Role.Button,
                                onClick = {
                                    videoIndex = idx
                                    videoPosition = 0f
                                    videoPlaying = true
                                }
                            )
                            .semantics {
                                stateDescription = if (isCurrent) "Selected" else "Not selected"
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = if (isCurrent) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surface
                        ),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            ScenicArtwork(
                                scene = clip.scene,
                                description = clip.title,
                                modifier = Modifier
                                    .size(width = 88.dp, height = 56.dp)
                                    .clip(RoundedCornerShape(8.dp))
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(clip.title, style = MaterialTheme.typography.titleMedium)
                                Text(
                                    text = "${clip.creator} • ${formatSeconds(clip.durationSec)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            1 -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    SectionHeading(
                        title = "Field Notes Podcast",
                        subtitle = "Trail stories and morning listening."
                    )
                }

                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            ScenicArtwork(
                                scene = currentEpisode.scene,
                                description = "Cover art for ${currentEpisode.title}",
                                animationPhase = if (audioPlaying) audioPosition * 0.8f else 0f,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(180.dp)
                                    .clip(RoundedCornerShape(12.dp))
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Text(currentEpisode.title, style = MaterialTheme.typography.titleLarge)
                            Text(
                                currentEpisode.host,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                currentEpisode.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(12.dp))

                            // Timeline slider
                            Slider(
                                value = audioPosition,
                                onValueChange = { audioPosition = it },
                                valueRange = 0f..currentEpisode.durationSec.toFloat(),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .semantics {
                                        contentDescription = "Audio track progress"
                                        stateDescription = "${formatSeconds(audioPosition.toInt())} of ${formatSeconds(currentEpisode.durationSec)}"
                                    }
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(formatSeconds(audioPosition.toInt()), style = MaterialTheme.typography.labelMedium)
                                Text(formatSeconds(currentEpisode.durationSec), style = MaterialTheme.typography.labelMedium)
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconToggleButton(
                                    checked = shuffleOn,
                                    onCheckedChange = { shuffleOn = it },
                                    modifier = Modifier.semantics {
                                        contentDescription = "Shuffle playlist"
                                        stateDescription = if (shuffleOn) "On" else "Off"
                                    }
                                ) {
                                    Icon(
                                        Icons.Filled.Shuffle,
                                        contentDescription = null,
                                        tint = if (shuffleOn) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        episodeIndex = if (episodeIndex == 0) WayfinderData.episodes.lastIndex else episodeIndex - 1
                                        audioPosition = 0f
                                    },
                                    modifier = Modifier.semantics { contentDescription = "Previous episode" }
                                ) {
                                    Icon(Icons.Filled.SkipPrevious, contentDescription = null)
                                }
                                FilledIconButton(
                                    onClick = { audioPlaying = !audioPlaying },
                                    modifier = Modifier
                                        .size(60.dp)
                                        .semantics {
                                            contentDescription = if (audioPlaying) "Pause audio" else "Play audio"
                                            stateDescription = if (audioPlaying) "Playing" else "Paused"
                                        }
                                ) {
                                    Icon(
                                        imageVector = if (audioPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                        contentDescription = null,
                                        modifier = Modifier.size(32.dp)
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        episodeIndex = (episodeIndex + 1) % WayfinderData.episodes.size
                                        audioPosition = 0f
                                    },
                                    modifier = Modifier.semantics { contentDescription = "Next episode" }
                                ) {
                                    Icon(Icons.Filled.SkipNext, contentDescription = null)
                                }
                                IconButton(
                                    onClick = { repeatMode = (repeatMode + 1) % 3 },
                                    modifier = Modifier.semantics {
                                        contentDescription = "Repeat mode"
                                        stateDescription = when (repeatMode) {
                                            1 -> "Repeat all"
                                            2 -> "Repeat one"
                                            else -> "Off"
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (repeatMode == 2) Icons.Filled.RepeatOne else Icons.Filled.Repeat,
                                        contentDescription = null,
                                        tint = if (repeatMode > 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // Volume slider
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Filled.VolumeUp, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(modifier = Modifier.width(8.dp))
                                Slider(
                                    value = audioVolume,
                                    onValueChange = { audioVolume = it },
                                    valueRange = 0f..1f,
                                    modifier = Modifier
                                        .weight(1f)
                                        .semantics {
                                            contentDescription = "Audio volume"
                                            stateDescription = "${(audioVolume * 100).toInt()} percent"
                                        }
                                )
                                Text("${(audioVolume * 100).toInt()}%", style = MaterialTheme.typography.labelLarge)
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Sleep timer: $sleepTimer",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Box {
                                    FilledTonalButton(onClick = { sleepMenuOpen = true }) {
                                        Icon(Icons.Filled.Timer, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Timer")
                                    }
                                    DropdownMenu(
                                        expanded = sleepMenuOpen,
                                        onDismissRequest = { sleepMenuOpen = false }
                                    ) {
                                        listOf("Off", "15 min", "30 min", "60 min").forEach { option ->
                                            DropdownMenuItem(
                                                text = { Text(option) },
                                                onClick = {
                                                    sleepTimer = option
                                                    sleepMenuOpen = false
                                                    onShowMessage("Sleep timer set to $option")
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                item { SubHeading("Episode Queue") }

                itemsIndexed(WayfinderData.episodes) { idx, ep ->
                    val active = idx == episodeIndex
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(
                                onClickLabel = "Play ${ep.title}",
                                role = Role.Button,
                                onClick = {
                                    episodeIndex = idx
                                    audioPosition = 0f
                                    audioPlaying = true
                                }
                            )
                            .semantics {
                                stateDescription = if (active) "Current episode" else "Queued"
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = if (active) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surface
                        ),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(ep.title, style = MaterialTheme.typography.titleMedium)
                                Text(
                                    text = "${ep.host} • ${formatSeconds(ep.durationSec)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (active && audioPlaying) {
                                Text(
                                    text = "Playing",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }

            else -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    SectionHeading(
                        title = "Episode Transcript",
                        subtitle = "${currentEpisode.title} — tap any timestamp to jump right to that moment."
                    )
                }
                itemsIndexed(currentEpisode.transcript) { _, (sec, text) ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            TextButton(
                                onClick = {
                                    audioPosition = sec.toFloat()
                                    audioPlaying = true
                                    selectedTab = 1
                                    onShowMessage("Jumped to ${formatSeconds(sec)}")
                                },
                                modifier = Modifier.semantics {
                                    contentDescription = "Jump audio to ${formatSeconds(sec)}"
                                }
                            ) {
                                Text(
                                    text = formatSeconds(sec),
                                    textDecoration = TextDecoration.Underline,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = text,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.padding(top = 10.dp)
                            )
                        }
                    }
                }
            }
        }
    }

    if (showFullscreen) {
        Dialog(
            onDismissRequest = { showFullscreen = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black)
                    .padding(16.dp)
            ) {
                ScenicArtwork(
                    scene = currentVideo.scene,
                    description = "Fullscreen video showing ${currentVideo.title}",
                    animationPhase = videoPosition * 0.6f,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .align(Alignment.Center)
                )
                IconButton(
                    onClick = { showFullscreen = false },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .background(Color(0x99000000), RoundedCornerShape(24.dp))
                        .semantics { contentDescription = "Close fullscreen video" }
                ) {
                    Icon(Icons.Filled.Close, contentDescription = null, tint = Color.White)
                }
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (captionsEnabled && activeCaption.isNotEmpty()) {
                        Text(
                            text = activeCaption,
                            color = Color.White,
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        FilledIconButton(
                            onClick = { videoPlaying = !videoPlaying },
                            modifier = Modifier.semantics {
                                contentDescription = if (videoPlaying) "Pause video" else "Play video"
                            }
                        ) {
                            Icon(
                                imageVector = if (videoPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                contentDescription = null
                            )
                        }
                        OutlinedButton(onClick = { showFullscreen = false }) {
                            Text("Exit", color = Color.White)
                        }
                    }
                }
            }
        }
    }
}
