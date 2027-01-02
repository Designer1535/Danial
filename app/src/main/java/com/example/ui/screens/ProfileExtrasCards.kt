package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Upload
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.PersonAdd
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import coil.compose.AsyncImage
import com.example.R
import com.example.data.local.AchievementBadge
import com.example.data.local.ExtrasPreferencesStore
import com.example.data.local.ExtrasState
import com.example.data.local.LearnerState
import com.example.ui.theme.LocalSemanticColors

@Composable
fun FalcoCoachRewardsCard(
    learnerName: String,
    currentStreak: Int,
    todayXp: Int,
    dailyGoalXp: Int,
    unlockedBadges: Int,
    totalBadges: Int
) {
    val previewPainter = if (LocalInspectionMode.current) painterResource(R.drawable.ic_falcon_mascot) else null
    val goalReached = todayXp >= dailyGoalXp && dailyGoalXp > 0
    val message = when {
        goalReached -> "Awesome work, $learnerName! You crushed today's XP goal ($todayXp/$dailyGoalXp XP)."
        currentStreak >= 7 -> "Woohoo! A $currentStreak-day streak! Falco is proud of you."
        todayXp > 0 -> "Nice start, $learnerName! Just ${(dailyGoalXp - todayXp).coerceAtLeast(0)} XP more to hit today's goal."
        else -> "Hi $learnerName! One short 5-minute lesson keeps your streak glowing!"
    }
    val progress = if (dailyGoalXp > 0) (todayXp.toFloat() / dailyGoalXp.toFloat()).coerceIn(0f, 1f) else 0f

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = R.drawable.ic_falcon_mascot,
                    contentDescription = "Falco streak coach",
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Falco's Daily Cheer • $unlockedBadges/$totalBadges Badges",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = message,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(999.dp)),
                color = MaterialTheme.colorScheme.secondary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
        }
    }
}

@Composable
fun StreakFreezeCard(
    extras: ExtrasState,
    currentStreak: Int,
    lastActiveDate: String,
    onUseFreeze: () -> Unit
) {
    val semantic = LocalSemanticColors.current
    val today = ExtrasPreferencesStore.todayDateKey()
    val yesterday = ExtrasPreferencesStore.yesterdayDateKey()
    val isAtRisk = currentStreak > 0 && lastActiveDate != today && lastActiveDate != yesterday
    val usedToday = extras.lastFreezeUsedDate == today

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.AcUnit,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Streak Freeze",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "${extras.freezesAvailable}/${ExtrasPreferencesStore.MAX_FREEZES} left",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Text(
                text = when {
                    usedToday -> "Your streak is protected today! Complete one lesson to keep growing it."
                    isAtRisk -> "You missed yesterday — activate a freeze now to save your $currentStreak-day streak!"
                    else -> "You earn +1 free Streak Freeze every 7-day streak (max 3). Use one if you miss a day."
                },
                style = MaterialTheme.typography.bodySmall,
                color = if (isAtRisk) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant
            )

            OutlinedButton(
                onClick = onUseFreeze,
                enabled = extras.freezesAvailable > 0 && isAtRisk && !usedToday,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("use_streak_freeze_btn"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Rounded.AcUnit, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = when {
                        usedToday -> "Freeze Active Today"
                        isAtRisk && extras.freezesAvailable > 0 -> "Use Freeze to Protect Streak"
                        isAtRisk -> "No Freezes Left"
                        else -> "Streak Safe (Not Needed Today)"
                    }
                )
            }
        }
    }
}

@Composable
fun BadgesGridCard(badges: List<AchievementBadge>) {
    val semantic = LocalSemanticColors.current
    val unlockedCount = badges.count { it.unlocked }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.EmojiEvents,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Badges & Achievements",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "$unlockedCount/${badges.size}",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            badges.chunked(3).forEach { rowBadges ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    rowBadges.forEach { badge ->
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp),
                            color = if (badge.unlocked) {
                                semantic.successContainer.copy(alpha = 0.7f)
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                            },
                            border = BorderStroke(
                                1.dp,
                                if (badge.unlocked) semantic.success.copy(alpha = 0.5f)
                                else MaterialTheme.colorScheme.outlineVariant
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 10.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = if (badge.unlocked) Icons.Rounded.EmojiEvents else Icons.Rounded.Lock,
                                    contentDescription = if (badge.unlocked) "${badge.title} unlocked" else "${badge.title} locked",
                                    tint = if (badge.unlocked) semantic.success else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = badge.title,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = badge.progressLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                    repeat(3 - rowBadges.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun DailyReminderCard(
    extras: ExtrasState,
    onToggleReminder: (Boolean) -> Unit,
    onChangeTime: (hour: Int, minute: Int) -> Unit,
    onExportCalendarIcs: () -> Unit
) {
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
                    imageVector = Icons.Rounded.NotificationsActive,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Daily Study Reminder",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "Local notification + backup .ics calendar file",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Switch(
                    checked = extras.reminderEnabled,
                    onCheckedChange = onToggleReminder,
                    modifier = Modifier.testTag("toggle_daily_reminder")
                )
            }

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Time",
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.padding(start = 6.dp)
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { onChangeTime((extras.reminderHour + 23) % 24, extras.reminderMinute) },
                            modifier = Modifier.testTag("reminder_hour_minus")
                        ) {
                            Icon(Icons.Rounded.Remove, contentDescription = "Earlier hour")
                        }
                        Text(
                            text = ExtrasPreferencesStore.formatTime(extras.reminderHour, extras.reminderMinute),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        IconButton(
                            onClick = { onChangeTime((extras.reminderHour + 1) % 24, extras.reminderMinute) },
                            modifier = Modifier.testTag("reminder_hour_plus")
                        ) {
                            Icon(Icons.Rounded.Add, contentDescription = "Later hour")
                        }
                    }
                }
            }

            OutlinedButton(
                onClick = onExportCalendarIcs,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("export_calendar_ics_btn"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Rounded.CalendarMonth, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Save Calendar Reminder (.ics)")
            }
        }
    }
}

@Composable
fun ProgressBackupCard(
    onExportJson: () -> Unit,
    onImportJson: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "Progress Backup",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Export your XP, streak, chapters, review queue, mock exams & settings to a JSON file, or restore anytime.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onExportJson,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("export_backup_btn"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Export")
                }
                OutlinedButton(
                    onClick = onImportJson,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("import_backup_btn"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Rounded.Upload, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Restore")
                }
            }
        }
    }
}

@Composable
fun AiRoleplayShortcutCard(onOpenAiRoleplay: () -> Unit) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f)
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "AI German Role-Play",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Practice real chats with Lena, Omar, Herr Weber & Sara",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Button(
                onClick = onOpenAiRoleplay,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("profile_open_ai_roleplay_btn"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Start AI Chat")
            }
        }
    }
}

@Composable
fun LearnerProfileAndAboutCard(
    learnerState: LearnerState,
    googleEmail: String? = null,
    googlePhotoUrl: String? = null,
    onUpdateName: (String) -> Unit,
    onUpdateStartLevel: (String) -> Unit,
    onSwitchProfile: (String) -> Unit,
    onAddProfile: (name: String, startingLevel: String, email: String) -> Unit,
    onLocalLoginByEmail: (email: String) -> Boolean = { false },
    onSignOutGoogle: () -> Unit = {}
) {
    val active = learnerState.activeProfile
    var showEditNameDialog by remember { mutableStateOf(false) }
    var showAddProfileDialog by remember { mutableStateOf(false) }
    var showLoginDialog by remember { mutableStateOf(false) }
    var nameDraft by remember(active.id, active.name) { mutableStateOf(active.name) }
    var newProfileName by remember { mutableStateOf("") }
    var newProfileEmail by remember { mutableStateOf("") }
    var newProfileLevel by remember { mutableStateOf("A1") }
    var loginEmailDraft by remember { mutableStateOf("") }
    var loginError by remember { mutableStateOf<String?>(null) }

    val aiUsed = learnerState.usedAiToday
    val aiLimit = learnerState.dailyAiLimit
    val aiFraction = if (aiLimit > 0) (aiUsed.toFloat() / aiLimit.toFloat()).coerceIn(0f, 1f) else 0f
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.ic_falcon_mascot)
    } else null
    val developerPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_developer_danial)
    } else null

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Active Learner Row (Google Account synced)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = googlePhotoUrl?.takeIf { it.isNotBlank() } ?: R.drawable.ic_falcon_mascot,
                    contentDescription = "Profile photo",
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = active.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                    val shownEmail = googleEmail?.takeIf { it.isNotBlank() } ?: active.email
                    if (shownEmail.isNotBlank()) {
                        Text(
                            text = shownEmail,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Text(
                        text = "Level: ${active.startingLevel}" +
                            (active.placementScorePercent?.let { " • Placement $it%" } ?: ""),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(
                    onClick = {
                        nameDraft = active.name
                        showEditNameDialog = true
                    },
                    modifier = Modifier.testTag("edit_learner_name_btn")
                ) {
                    Icon(Icons.Rounded.Edit, contentDescription = "Edit learner name")
                }
                IconButton(
                    onClick = {
                        newProfileName = ""
                        newProfileEmail = ""
                        newProfileLevel = "A1"
                        showAddProfileDialog = true
                    },
                    modifier = Modifier.testTag("add_learner_profile_btn")
                ) {
                    Icon(Icons.Rounded.PersonAdd, contentDescription = "Add learner profile")
                }
            }

            if (!googleEmail.isNullOrBlank()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Signed in with Google ($googleEmail). Progress & streaks sync to your cloud account.",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
                OutlinedButton(
                    onClick = onSignOutGoogle,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("google_sign_out_btn")
                ) {
                    Text("Sign Out of Google Account")
                }
            }

            // Switch Profiles Row (if multiple learners exist)
            if (learnerState.profiles.size > 1) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Switch Learner",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        learnerState.profiles.take(4).forEach { profile ->
                            FilterChip(
                                selected = profile.id == active.id,
                                onClick = { onSwitchProfile(profile.id) },
                                label = {
                                    Text(
                                        text = profile.name,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                modifier = Modifier.testTag("switch_profile_${profile.id}")
                            )
                        }
                    }
                    Text(
                        text = "Note: Lesson progress in the local database is currently shared on this device. Per-user separate progress sync is planned for a later phase.",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Starting Level Switcher (without losing progress)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.School,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Starting Level (keeps all progress)",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(
                        "A1" to "A1 Beginner",
                        "A2" to "A2",
                        "B1" to "B1"
                    ).forEach { (code, label) ->
                        FilterChip(
                            selected = active.startingLevel == code,
                            onClick = { onUpdateStartLevel(code) },
                            label = { Text(label) },
                            modifier = Modifier.testTag("start_level_chip_$code")
                        )
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            // Daily AI Usage Meter
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Daily AI Usage Limit",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Text(
                        text = "$aiUsed / $aiLimit turns today",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (learnerState.remainingAiToday == 0) {
                            MaterialTheme.colorScheme.error
                        } else {
                            MaterialTheme.colorScheme.primary
                        }
                    )
                }
                LinearProgressIndicator(
                    progress = { aiFraction },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(999.dp)),
                    color = if (learnerState.remainingAiToday == 0) {
                        MaterialTheme.colorScheme.error
                    } else {
                        MaterialTheme.colorScheme.primary
                    },
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
                Text(
                    text = "Resets automatically every day. API keys stay server-side via Firebase AI Logic.",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            // About Falcon Deutsch + Developer Portrait
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = R.drawable.img_developer_danial,
                    contentDescription = "Danial Ahmad, developer of Falcon Deutsch",
                    placeholder = developerPainter,
                    error = developerPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "About ${stringResource(R.string.app_name)}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = stringResource(R.string.developer_credit),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "A1 from zero to B2 • Native Android app",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }

    if (showEditNameDialog) {
        AlertDialog(
            onDismissRequest = { showEditNameDialog = false },
            title = { Text("Edit Learner Name") },
            text = {
                OutlinedTextField(
                    value = nameDraft,
                    onValueChange = { nameDraft = it.take(30) },
                    label = { Text("Your name") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("edit_name_input")
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpdateName(nameDraft)
                        showEditNameDialog = false
                    },
                    enabled = nameDraft.isNotBlank()
                ) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditNameDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showAddProfileDialog) {
        AlertDialog(
            onDismissRequest = { showAddProfileDialog = false },
            title = { Text("Register Local Profile") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = newProfileName,
                        onValueChange = { newProfileName = it.take(30) },
                        label = { Text("Learner name") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("new_profile_name_input")
                    )
                    OutlinedTextField(
                        value = newProfileEmail,
                        onValueChange = { newProfileEmail = it.take(64) },
                        label = { Text("Gmail / email label (optional)") },
                        placeholder = { Text("you@gmail.com") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("new_profile_email_input")
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("A1", "A2", "B1").forEach { lvl ->
                            FilterChip(
                                selected = newProfileLevel == lvl,
                                onClick = { newProfileLevel = lvl },
                                label = { Text(lvl) }
                            )
                        }
                    }
                    Text(
                        text = "Saved locally on this device. Each profile has its own name, email label, starting level, and daily AI limit.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onAddProfile(
                            newProfileName.trim().ifBlank { "Learner" },
                            newProfileLevel,
                            newProfileEmail.trim()
                        )
                        showAddProfileDialog = false
                    },
                    enabled = newProfileName.isNotBlank()
                ) {
                    Text("Register")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddProfileDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showLoginDialog) {
        AlertDialog(
            onDismissRequest = { showLoginDialog = false },
            title = { Text("Log In (Local Profile)") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = loginEmailDraft,
                        onValueChange = {
                            loginEmailDraft = it.take(64)
                            loginError = null
                        },
                        label = { Text("Registered Gmail / email") },
                        placeholder = { Text("you@gmail.com") },
                        singleLine = true,
                        isError = loginError != null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("login_email_input")
                    )
                    if (loginError != null) {
                        Text(
                            text = loginError.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                    Text(
                        text = "Switches to the matching local profile on this device. Real Google/Gmail cloud authentication requires Firebase.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (onLocalLoginByEmail(loginEmailDraft)) {
                            showLoginDialog = false
                        } else {
                            loginError = "No local profile found with that email. Try Register first."
                        }
                    },
                    enabled = loginEmailDraft.isNotBlank()
                ) {
                    Text("Log In")
                }
            },
            dismissButton = {
                TextButton(onClick = { showLoginDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

