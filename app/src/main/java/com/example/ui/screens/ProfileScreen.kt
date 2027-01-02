package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.TtsCacheStats
import com.example.audio.VoiceSource
import com.example.data.course.CourseCatalog
import com.example.data.course.Speaker
import com.example.data.local.AchievementBadge
import com.example.data.local.ExtrasState
import com.example.data.local.LearnerState
import com.example.ui.MainUiState
import com.example.ui.components.CharacterMood
import com.example.ui.components.LivingCharacterAvatar
import com.example.ui.components.speakerAccentColor
import com.example.ui.theme.LocalSemanticColors

@Composable
fun ProfileScreen(
    uiState: MainUiState,
    cloudVoicesEnabled: Boolean,
    voiceSource: VoiceSource,
    activeSpeaker: Speaker?,
    isSpeaking: Boolean,
    lastVoiceNotice: String?,
    cacheStats: TtsCacheStats,
    extras: ExtrasState,
    learnerState: LearnerState,
    badges: List<AchievementBadge>,
    onUpdateLearnerName: (String) -> Unit,
    onUpdateStartingLevel: (String) -> Unit,
    onSwitchLearnerProfile: (String) -> Unit,
    onAddLearnerProfile: (name: String, startingLevel: String, email: String) -> Unit,
    onLocalLoginByEmail: (email: String) -> Boolean = { false },
    googleEmail: String? = null,
    googlePhotoUrl: String? = null,
    onSignOutGoogle: () -> Unit = {},
    onSetDarkMode: (String) -> Unit,
    onSetDailyGoal: (Int) -> Unit,
    onUseStreakFreeze: () -> Unit,
    onToggleReminder: (Boolean) -> Unit,
    onChangeReminderTime: (Int, Int) -> Unit,
    onExportCalendarIcs: () -> Unit,
    onExportBackupJson: () -> Unit,
    onImportBackupJson: () -> Unit,
    onOpenAiRoleplay: () -> Unit,
    onToggleCloudVoices: (Boolean) -> Unit,
    onClearVoiceCache: () -> Unit,
    onPreviewVoice: (Speaker, Boolean) -> Unit,
    onStopVoice: () -> Unit,
    modifier: Modifier = Modifier
) {
    val stats = uiState.userStats
    val passedUnits = uiState.unitProgress.values.count { it.isPassed }
    val semantic = LocalSemanticColors.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(
                    text = "Your Progress & Settings",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Rounded.CloudDone,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (!googleEmail.isNullOrBlank()) "Synced with Google • $googleEmail" else "Saved offline",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ProfileStatCard(
                        icon = Icons.Rounded.LocalFireDepartment,
                        value = "${stats.currentStreak}d",
                        label = "Day Streak",
                        modifier = Modifier.weight(1f)
                    )
                    ProfileStatCard(
                        icon = Icons.Rounded.Star,
                        value = "${stats.totalXp}",
                        label = "Total XP",
                        modifier = Modifier.weight(1f)
                    )
                    ProfileStatCard(
                        icon = Icons.Rounded.WorkspacePremium,
                        value = "$passedUnits/${CourseCatalog.allUnits.size}",
                        label = "Units Passed",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                LearnerProfileAndAboutCard(
                    learnerState = learnerState,
                    googleEmail = googleEmail,
                    googlePhotoUrl = googlePhotoUrl,
                    onUpdateName = onUpdateLearnerName,
                    onUpdateStartLevel = onUpdateStartingLevel,
                    onSwitchProfile = onSwitchLearnerProfile,
                    onAddProfile = onAddLearnerProfile,
                    onLocalLoginByEmail = onLocalLoginByEmail,
                    onSignOutGoogle = onSignOutGoogle
                )
            }

            item {
                FalcoCoachRewardsCard(
                    learnerName = learnerState.activeProfile.name,
                    currentStreak = stats.currentStreak,
                    todayXp = stats.todayXp,
                    dailyGoalXp = stats.dailyGoalXp,
                    unlockedBadges = badges.count { it.unlocked },
                    totalBadges = badges.size
                )
            }

            item {
                StreakFreezeCard(
                    extras = extras,
                    currentStreak = stats.currentStreak,
                    lastActiveDate = stats.lastActiveDate,
                    onUseFreeze = onUseStreakFreeze
                )
            }

            item {
                BadgesGridCard(badges = badges)
            }

            item {
                AiRoleplayShortcutCard(onOpenAiRoleplay = onOpenAiRoleplay)
            }

            item {
                DailyReminderCard(
                    extras = extras,
                    onToggleReminder = onToggleReminder,
                    onChangeTime = onChangeReminderTime,
                    onExportCalendarIcs = onExportCalendarIcs
                )
            }

            item {
                ProgressBackupCard(
                    onExportJson = onExportBackupJson,
                    onImportJson = onImportBackupJson
                )
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Rounded.DarkMode,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "App Theme",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(
                                "SYSTEM" to "Auto",
                                "LIGHT" to "Light",
                                "DARK" to "Dark"
                            ).forEach { (key, label) ->
                                FilterChip(
                                    selected = stats.darkModeSetting == key,
                                    onClick = { onSetDarkMode(key) },
                                    label = { Text(label) },
                                    modifier = Modifier.testTag("theme_chip_$key")
                                )
                            }
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Daily XP Goal",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(30, 50, 80, 120).forEach { goal ->
                                FilterChip(
                                    selected = stats.dailyGoalXp == goal,
                                    onClick = { onSetDailyGoal(goal) },
                                    label = { Text("$goal XP") },
                                    modifier = Modifier.testTag("goal_chip_$goal")
                                )
                            }
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.voices_card_title),
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.weight(1f)
                            )
                            if (voiceSource != VoiceSource.IDLE) {
                                VoiceSourceChip(voiceSource = voiceSource)
                            }
                        }

                        // Cloud Gemini TTS toggle
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = stringResource(R.string.voices_cloud_toggle_label),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = stringResource(R.string.voices_cloud_toggle_desc),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Switch(
                                    checked = cloudVoicesEnabled,
                                    onCheckedChange = onToggleCloudVoices,
                                    modifier = Modifier.testTag("toggle_cloud_voices")
                                )
                            }
                        }

                        // Offline audio cache stats + clear button
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Rounded.CloudDone,
                                    contentDescription = null,
                                    tint = semantic.success,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "${cacheStats.fileCount} clips cached • ${cacheStats.totalKb} KB",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            TextButton(
                                onClick = onClearVoiceCache,
                                enabled = cacheStats.fileCount > 0,
                                modifier = Modifier.testTag("clear_voice_cache_btn")
                            ) {
                                Icon(
                                    Icons.Rounded.DeleteOutline,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(stringResource(R.string.voices_clear_cache))
                            }
                        }

                        if (!lastVoiceNotice.isNullOrBlank()) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = lastVoiceNotice,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                        Speaker.entries.forEach { speaker ->
                            val isActiveSpeaker = activeSpeaker == speaker
                            val mood = when {
                                isActiveSpeaker && voiceSource == VoiceSource.LOADING_CLOUD -> CharacterMood.THINKING
                                isActiveSpeaker && isSpeaking -> CharacterMood.SPEAKING
                                else -> CharacterMood.IDLE
                            }
                            val accent = speakerAccentColor(speaker)

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                LivingCharacterAvatar(
                                    speaker = speaker,
                                    size = 46.dp,
                                    mood = mood,
                                    onClick = {
                                        if (isActiveSpeaker && (isSpeaking || voiceSource == VoiceSource.LOADING_CLOUD)) {
                                            onStopVoice()
                                        } else {
                                            onPreviewVoice(speaker, false)
                                        }
                                    }
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = speaker.displayName,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                        Surface(
                                            shape = RoundedCornerShape(999.dp),
                                            color = accent.copy(alpha = 0.14f)
                                        ) {
                                            Text(
                                                text = speaker.geminiVoiceName,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = accent,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = "${speaker.roleRomanUrdu} • ${speaker.voiceProfile}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                if (isActiveSpeaker && voiceSource == VoiceSource.LOADING_CLOUD) {
                                    Box(
                                        modifier = Modifier.size(48.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(22.dp),
                                            strokeWidth = 2.5.dp,
                                            color = accent
                                        )
                                    }
                                } else if (isActiveSpeaker && isSpeaking) {
                                    IconButton(
                                        onClick = onStopVoice,
                                        modifier = Modifier.testTag("stop_voice_${speaker.name}")
                                    ) {
                                        Icon(
                                            Icons.Rounded.Stop,
                                            contentDescription = "Stop ${speaker.displayName}'s voice",
                                            tint = MaterialTheme.colorScheme.tertiary
                                        )
                                    }
                                } else {
                                    IconButton(
                                        onClick = { onPreviewVoice(speaker, false) },
                                        modifier = Modifier.testTag("preview_voice_${speaker.name}")
                                    ) {
                                        Icon(
                                            Icons.Rounded.PlayArrow,
                                            contentDescription = "Preview ${speaker.displayName}'s voice",
                                            tint = accent
                                        )
                                    }
                                    IconButton(
                                        onClick = { onPreviewVoice(speaker, true) },
                                        modifier = Modifier.testTag("preview_voice_slow_${speaker.name}")
                                    ) {
                                        Icon(
                                            Icons.Rounded.SlowMotionVideo,
                                            contentDescription = "Preview ${speaker.displayName} slowly",
                                            tint = MaterialTheme.colorScheme.secondary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun VoiceSourceChip(voiceSource: VoiceSource) {
    val semantic = LocalSemanticColors.current
    val (label, bg, fg) = when (voiceSource) {
        VoiceSource.LOADING_CLOUD -> Triple(
            "Loading…",
            MaterialTheme.colorScheme.secondaryContainer,
            MaterialTheme.colorScheme.onSecondaryContainer
        )
        VoiceSource.GEMINI_LIVE -> Triple(
            "Gemini HD",
            semantic.successContainer,
            semantic.success
        )
        VoiceSource.GEMINI_CACHED -> Triple(
            "Cached HD",
            MaterialTheme.colorScheme.primaryContainer,
            MaterialTheme.colorScheme.primary
        )
        VoiceSource.DEVICE_FALLBACK -> Triple(
            "Phone TTS",
            MaterialTheme.colorScheme.surfaceVariant,
            MaterialTheme.colorScheme.onSurfaceVariant
        )
        VoiceSource.IDLE -> return
    }
    Surface(
        shape = RoundedCornerShape(999.dp),
        color = bg
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = fg,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}

@Composable
private fun ProfileStatCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
