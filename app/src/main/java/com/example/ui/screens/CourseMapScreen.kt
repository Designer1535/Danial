package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.course.CefrLevel
import com.example.data.course.CourseCatalog
import com.example.data.course.Speaker
import com.example.data.course.UnitSummary
import com.example.data.local.UnitProgressEntity
import com.example.ui.MainUiState
import com.example.ui.components.CharacterAvatar
import com.example.ui.components.ChunkyButton
import com.example.ui.components.DuoStatPill
import com.example.ui.theme.AmberSecondaryLight
import com.example.ui.theme.AmberSecondaryLipLight
import com.example.ui.theme.DuoGold
import com.example.ui.theme.DuoGoldLip
import com.example.ui.theme.DuoPurple
import com.example.ui.theme.DuoPurpleLip
import com.example.ui.theme.DuoStreakOrange
import com.example.ui.theme.RoseTertiaryLight
import com.example.ui.theme.RoseTertiaryLipLight
import com.example.ui.theme.TealPrimaryLight
import com.example.ui.theme.TealPrimaryLipLight

// Classic Duolingo winding horizontal offsets (dp) per index inside a section
private val WINDING_OFFSETS_DP = listOf(0, 56, 76, 36, -28, -72, -52, 0)

@Composable
fun CourseMapScreen(
    uiState: MainUiState,
    learnerName: String = "Learner",
    startingLevel: String = "A1",
    passedA2MocksCount: Int = 0,
    passedB1MocksCount: Int = 0,
    onOpenUnit: (String) -> Unit,
    onOpenReview: () -> Unit,
    onOpenCafe3d: () -> Unit = {},
    onOpenMockExams: () -> Unit = {},
    onOpenStudyPlan: () -> Unit = {},
    onOpenCharacters: () -> Unit = {},
    onOpenStoryMode: () -> Unit = {},
    onOpenVideoCall: () -> Unit = {},
    onOpenSpeakingStudio: () -> Unit = {},
    onOpenAiRoleplay: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var infoUnit by remember { mutableStateOf<UnitSummary?>(null) }
    val units = CourseCatalog.allUnits
    val passedCount = uiState.unitProgress.values.count { it.isPassed }
    val b1ExamGateOpen = passedA2MocksCount >= 3
    val b2ExamGateOpen = passedB1MocksCount >= 3

    fun isUnitUnlockedWithExamGate(u: UnitSummary): Boolean {
        val baseUnlocked = uiState.unitProgress[u.id]?.isUnlocked
            ?: (u.id == "A1_0" || u.id == "A1_1" || u.id == "A2_1")
        return when (u.level) {
            CefrLevel.B1 -> baseUnlocked && b1ExamGateOpen
            CefrLevel.B2 -> baseUnlocked && b2ExamGateOpen
            else -> baseUnlocked
        }
    }

    val activeUnit = when (startingLevel) {
        "A1" -> units.firstOrNull { u ->
            u.level == CefrLevel.A1 && isUnitUnlockedWithExamGate(u) && uiState.unitProgress[u.id]?.isPassed != true
        }
        "B1" -> units.firstOrNull { u ->
            u.level == CefrLevel.B1 && isUnitUnlockedWithExamGate(u) && uiState.unitProgress[u.id]?.isPassed != true
        }
        else -> units.firstOrNull { u ->
            u.level == CefrLevel.A2 && isUnitUnlockedWithExamGate(u) && uiState.unitProgress[u.id]?.isPassed != true
        }
    } ?: units.firstOrNull { u ->
        u.isBuiltInCurrentPhase && isUnitUnlockedWithExamGate(u) && uiState.unitProgress[u.id]?.isPassed != true
    } ?: units.firstOrNull { it.id == "A1_0" } ?: units.first()

    val falcoPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.ic_falcon_mascot)
    } else null
    val developerPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_developer_danial)
    } else null

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Sticky Duolingo-style Top Stats Bar
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 0.dp,
            border = BorderStroke(0.dp, Color.Transparent),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 640.dp)
                        .align(Alignment.CenterHorizontally)
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AsyncImage(
                            model = R.drawable.ic_falcon_mascot,
                            contentDescription = "Falcon Deutsch mascot",
                            placeholder = falcoPainter,
                            error = falcoPainter,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(10.dp))
                        )
                        DuoStatPill(
                            label = "DE • $startingLevel",
                            accentColor = MaterialTheme.colorScheme.secondary,
                            leading = {
                                Text(text = "🇩🇪", style = MaterialTheme.typography.labelLarge)
                            }
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        DuoStatPill(
                            label = "${uiState.userStats.currentStreak}",
                            accentColor = DuoStreakOrange,
                            leading = {
                                Icon(
                                    imageVector = Icons.Rounded.LocalFireDepartment,
                                    contentDescription = "Streak",
                                    tint = DuoStreakOrange,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        )
                        DuoStatPill(
                            label = "${uiState.userStats.totalXp}",
                            accentColor = DuoGoldLip,
                            leading = {
                                Icon(
                                    imageVector = Icons.Rounded.Star,
                                    contentDescription = "Total XP",
                                    tint = DuoGold,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(2.dp)
                        .background(MaterialTheme.colorScheme.outlineVariant)
                )
            }
        }

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 600.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Compact Welcome & Daily Goal Card (Duolingo style)
                item(key = "daily_goal_card") {
                    val goal = uiState.userStats.dailyGoalXp.coerceAtLeast(1)
                    val today = uiState.userStats.todayXp
                    val frac = (today.toFloat() / goal.toFloat()).coerceIn(0f, 1f)
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Hi, $learnerName!",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = "Daily goal: $today / $goal XP • $passedCount/${units.size} chapters done",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(999.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer
                                ) {
                                    Text(
                                        text = "${(frac * 100).toInt()}%",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            LinearProgressIndicator(
                                progress = { frac },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(999.dp)),
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                            ChunkyButton(
                                text = "CONTINUE ${activeUnit.code}: ${activeUnit.titleGerman.uppercase()}",
                                onClick = { onOpenUnit(activeUnit.id) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("hero_start_a2_1_btn")
                            )
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("dashboard_developer_badge")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    AsyncImage(
                                        model = R.drawable.img_developer_danial,
                                        contentDescription = "Danial Ahmad, developer of Falcon Deutsch",
                                        placeholder = developerPainter,
                                        error = developerPainter,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(CircleShape)
                                            .border(
                                                width = 2.dp,
                                                color = MaterialTheme.colorScheme.primary,
                                                shape = CircleShape
                                            )
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "Developed by Danial Ahmad",
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = "Falcon Deutsch • A1 to B2",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Prominent Falou-style Speaking Studio launch banner
                item(key = "speaking_studio_banner") {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .clickable(onClick = onOpenSpeakingStudio)
                            .testTag("open_speaking_studio_banner")
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .matchParentSize()
                                .offset(y = 4.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(AmberSecondaryLipLight)
                        )
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            color = AmberSecondaryLight
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = Color.White.copy(alpha = 0.22f),
                                    modifier = Modifier.size(46.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.RecordVoiceOver,
                                            contentDescription = "Speaking Studio",
                                            tint = Color.White,
                                            modifier = Modifier.size(26.dp)
                                        )
                                    }
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Speaking Studio (Falou-style)",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color.White
                                    )
                                    Text(
                                        text = "Real-life dialogues, pronunciation lab & word-by-word mic scoring",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White.copy(alpha = 0.92f)
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = "Open Speaking Studio",
                                    tint = Color.White
                                )
                            }
                        }
                    }
                }

                // Explore Features Hub (Story, Video Call, 3D, AI Chat, Characters, Exams)
                item(key = "features_hub") {
                    CourseFeaturesHubGrid(
                        onOpenStoryMode = onOpenStoryMode,
                        onOpenVideoCall = onOpenVideoCall,
                        onOpenCafe3d = onOpenCafe3d,
                        onOpenAiRoleplay = onOpenAiRoleplay,
                        onOpenCharacters = onOpenCharacters,
                        onOpenMockExams = onOpenMockExams
                    )
                }

                if (uiState.dueReviewItems.isNotEmpty()) {
                    item(key = "review_banner") {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .clickable(onClick = onOpenReview)
                                .testTag("due_review_banner"),
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            border = BorderStroke(2.dp, RoseTertiaryLipLight.copy(alpha = 0.35f))
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                CharacterAvatar(speaker = Speaker.SARA, size = 40.dp)
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${uiState.dueReviewItems.size} mistakes to review!",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer
                                    )
                                    Text(
                                        text = "Practice saved items to keep your streak strong.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.85f)
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.tertiary
                                )
                            }
                        }
                    }
                }

                item(key = "study_plan_strip") {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable(onClick = onOpenStudyPlan)
                            .testTag("open_study_plan_card"),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CalendarMonth,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "6-Month Study Plan",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = "24-week daily schedule & mock checkpoints",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = "Open Study Plan",
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }

                // Duolingo Winding S-Curve Lesson Path
                itemsIndexed(units, key = { _, unit -> unit.id }) { index, unit ->
                    val showLevelHeader = index == 0 || units[index - 1].level != unit.level
                    val sectionStartIdx = units.indexOfFirst { it.level == unit.level }.coerceAtLeast(0)
                    val localIdx = index - sectionStartIdx
                    val offsetDp = WINDING_OFFSETS_DP[localIdx % WINDING_OFFSETS_DP.size].dp
                    val nextUnit = units.getOrNull(index + 1)
                    val hasNextInLevel = nextUnit != null && nextUnit.level == unit.level
                    val nextOffsetDp = if (hasNextInLevel) {
                        WINDING_OFFSETS_DP[(localIdx + 1) % WINDING_OFFSETS_DP.size].dp
                    } else 0.dp

                    val progress = uiState.unitProgress[unit.id]
                    val isUnlocked = isUnitUnlockedWithExamGate(unit)

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        if (showLevelHeader) {
                            Spacer(modifier = Modifier.height(if (index == 0) 6.dp else 16.dp))
                            val levelGateNote = when {
                                unit.level == CefrLevel.B1 && !b1ExamGateOpen -> "Pass 3 A2 mocks ($passedA2MocksCount/3)"
                                unit.level == CefrLevel.B2 && !b2ExamGateOpen -> "Pass 3 B1 mocks ($passedB1MocksCount/3)"
                                else -> null
                            }
                            val levelCount = units.count { it.level == unit.level }
                            DuoUnitSectionBanner(
                                level = unit.level,
                                chapterCount = levelCount,
                                gateNote = levelGateNote
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                        }

                        WindingPathNode(
                            unit = unit,
                            progress = progress,
                            isUnlocked = isUnlocked,
                            isActiveHero = unit.id == activeUnit.id,
                            horizontalOffset = offsetDp,
                            nextHorizontalOffset = nextOffsetDp,
                            drawConnector = hasNextInLevel,
                            onClick = {
                                if (unit.isBuiltInCurrentPhase && isUnlocked) {
                                    onOpenUnit(unit.id)
                                } else {
                                    infoUnit = unit
                                }
                            }
                        )
                    }
                }

                item(key = "bottom_spacer") {
                    Spacer(modifier = Modifier.height(28.dp))
                }
            }
        }
    }

    val selected = infoUnit
    if (selected != null) {
        val blockedByA2Mocks = selected.level == CefrLevel.B1 && !b1ExamGateOpen
        val blockedByB1Mocks = selected.level == CefrLevel.B2 && !b2ExamGateOpen
        val isUnlocked = isUnitUnlockedWithExamGate(selected)
        AlertDialog(
            onDismissRequest = { infoUnit = null },
            title = {
                Text(
                    text = "${selected.code}: ${selected.titleGerman}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = selected.subtitleRomanUrdu, style = MaterialTheme.typography.bodyMedium)
                    Text(
                        text = "Grammar: ${selected.grammarFocus}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    val note = when {
                        blockedByA2Mocks ->
                            "B1 unlocks after passing 3 A2 mock exams (60% in every skill). Progress: $passedA2MocksCount / 3 passed."
                        blockedByB1Mocks ->
                            "B2 unlocks after passing 3 B1 mock exams (60% in every skill). Progress: $passedB1MocksCount / 3 passed."
                        !selected.isBuiltInCurrentPhase ->
                            "This unit will be added in an upcoming content pack."
                        !isUnlocked ->
                            "Score at least 70% on the previous unit test to unlock this lesson."
                        else -> "Ready to start!"
                    }
                    Text(
                        text = note,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                if (blockedByA2Mocks || blockedByB1Mocks) {
                    Button(onClick = { infoUnit = null; onOpenMockExams() }) {
                        Text("Open Mock Exams")
                    }
                } else {
                    Button(onClick = { infoUnit = null; onOpenUnit(activeUnit.id) }) {
                        Text("Open ${activeUnit.code}")
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { infoUnit = null }) { Text("Close") }
            }
        )
    }
}

@Composable
private fun DuoUnitSectionBanner(level: CefrLevel, chapterCount: Int, gateNote: String? = null) {
    val (bg, lip, sectionLabel) = when (level) {
        CefrLevel.A1 -> Triple(TealPrimaryLight, TealPrimaryLipLight, "SECTION 1 • A1 BEGINNER • $chapterCount CHAPTERS")
        CefrLevel.A2 -> Triple(AmberSecondaryLight, AmberSecondaryLipLight, "SECTION 2 • A2 DAILY LIFE • $chapterCount CHAPTERS")
        CefrLevel.B1 -> Triple(DuoPurple, DuoPurpleLip, "SECTION 3 • B1 AUSBILDUNG & EXAMS • $chapterCount CHAPTERS")
        CefrLevel.B2 -> Triple(DuoGold, DuoGoldLip, "SECTION 4 • B2 FLUENCY • $chapterCount CHAPTERS")
    }
    val fg = if (level == CefrLevel.B2) Color(0xFF4A3100) else Color.White

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("section_banner_${level.name}")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .matchParentSize()
                .offset(y = 4.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(lip)
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = bg
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = sectionLabel,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = fg.copy(alpha = 0.85f)
                    )
                    Text(
                        text = level.labelRomanUrdu,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = fg
                    )
                }
                if (gateNote != null) {
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = Color.Black.copy(alpha = 0.2f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lock,
                                contentDescription = null,
                                tint = fg,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = gateNote,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = fg
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WindingPathNode(
    unit: UnitSummary,
    progress: UnitProgressEntity?,
    isUnlocked: Boolean,
    isActiveHero: Boolean,
    horizontalOffset: Dp,
    nextHorizontalOffset: Dp,
    drawConnector: Boolean,
    onClick: () -> Unit
) {
    val isBuilt = unit.isBuiltInCurrentPhase
    val isPassed = progress?.isPassed == true
    val (nodeBg, nodeLip, iconTint) = when {
        isPassed -> Triple(DuoGold, DuoGoldLip, Color(0xFF4A3100))
        isActiveHero -> Triple(TealPrimaryLight, TealPrimaryLipLight, Color.White)
        isBuilt && isUnlocked -> Triple(AmberSecondaryLight, AmberSecondaryLipLight, Color.White)
        isUnlocked -> Triple(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.outline, MaterialTheme.colorScheme.onSurfaceVariant)
        else -> Triple(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.outline, MaterialTheme.colorScheme.outline)
    }

    val pulseTransition = rememberInfiniteTransition(label = "active_node_pulse")
    val pulseScale by pulseTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(850, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )
    val connectorColor = if (isPassed) DuoGold else MaterialTheme.colorScheme.outline

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("unit_node_${unit.id}"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.offset(x = horizontalOffset),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (isActiveHero) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.padding(bottom = 6.dp)
                    ) {
                        Text(
                            text = "START",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = TealPrimaryLight,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                }

                // Active halo + circular 3D-lipped Duolingo node
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(92.dp)
                ) {
                    if (isActiveHero) {
                        Box(
                            modifier = Modifier
                                .size(86.dp)
                                .scale(pulseScale)
                                .clip(CircleShape)
                                .border(4.dp, TealPrimaryLight.copy(alpha = 0.45f), CircleShape)
                        )
                    }

                    // Bottom 3D lip
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .offset(y = 5.dp)
                            .clip(CircleShape)
                            .background(nodeLip)
                    )
                    // Top clickable button face
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(nodeBg)
                            .clickable(onClick = onClick),
                        contentAlignment = Alignment.Center
                    ) {
                        when {
                            isPassed -> Icon(
                                imageVector = Icons.Rounded.WorkspacePremium,
                                contentDescription = "Passed ${unit.code}",
                                tint = iconTint,
                                modifier = Modifier.size(34.dp)
                            )
                            isActiveHero -> Icon(
                                imageVector = Icons.Rounded.Star,
                                contentDescription = "Start ${unit.code}",
                                tint = iconTint,
                                modifier = Modifier.size(34.dp)
                            )
                            isBuilt && isUnlocked -> Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = "Open ${unit.code}",
                                tint = iconTint,
                                modifier = Modifier.size(32.dp)
                            )
                            isUnlocked -> Icon(
                                imageVector = Icons.Rounded.Schedule,
                                contentDescription = "Coming soon",
                                tint = iconTint,
                                modifier = Modifier.size(28.dp)
                            )
                            else -> Icon(
                                imageVector = Icons.Rounded.Lock,
                                contentDescription = "Locked",
                                tint = iconTint,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                }

                // Compact unit label chip
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .clickable(onClick = onClick)
                ) {
                    Text(
                        text = if (isPassed) "${unit.code} • ${progress.bestTestScore}%" else "${unit.code}: ${unit.titleGerman}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .widthIn(max = 180.dp)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
        }

        if (drawConnector) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(34.dp)
            ) {
                val centerX = size.width / 2f
                val startX = centerX + horizontalOffset.toPx()
                val endX = centerX + nextHorizontalOffset.toPx()
                drawLine(
                    color = connectorColor,
                    start = Offset(startX, 0f),
                    end = Offset(endX, size.height),
                    strokeWidth = 6.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 12f), 0f)
                )
            }
        }
    }
}

@Composable
private fun CourseFeaturesHubGrid(
    onOpenStoryMode: () -> Unit,
    onOpenVideoCall: () -> Unit,
    onOpenCafe3d: () -> Unit,
    onOpenAiRoleplay: () -> Unit,
    onOpenCharacters: () -> Unit,
    onOpenMockExams: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("course_features_hub"),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Explore Features",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(horizontal = 2.dp)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            HubActionTile(
                icon = Icons.Rounded.MenuBook,
                title = "Story Mode",
                subtitle = "Speak to play",
                lipColor = TealPrimaryLipLight,
                iconTint = TealPrimaryLight,
                testTag = "hub_story_mode_tile",
                onClick = onOpenStoryMode,
                modifier = Modifier.weight(1f)
            )
            HubActionTile(
                icon = Icons.Rounded.Videocam,
                title = "Video Call",
                subtitle = "5-min live talk",
                lipColor = RoseTertiaryLipLight,
                iconTint = RoseTertiaryLight,
                testTag = "hub_video_call_tile",
                onClick = onOpenVideoCall,
                modifier = Modifier.weight(1f)
            )
            HubActionTile(
                icon = Icons.Rounded.ViewInAr,
                title = "3D Scenes",
                subtitle = "Café & clinic",
                lipColor = AmberSecondaryLipLight,
                iconTint = AmberSecondaryLight,
                testTag = "hub_3d_scenes_tile",
                onClick = onOpenCafe3d,
                modifier = Modifier.weight(1f)
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            HubActionTile(
                icon = Icons.Rounded.AutoAwesome,
                title = "AI Chat",
                subtitle = "Role-play tutor",
                lipColor = DuoPurpleLip,
                iconTint = DuoPurple,
                testTag = "hub_ai_chat_tile",
                onClick = onOpenAiRoleplay,
                modifier = Modifier.weight(1f)
            )
            HubActionTile(
                icon = Icons.Rounded.Groups,
                title = "Characters",
                subtitle = "6 cast + Falco",
                lipColor = DuoGoldLip,
                iconTint = DuoGoldLip,
                testTag = "hub_characters_tile",
                onClick = onOpenCharacters,
                modifier = Modifier.weight(1f)
            )
            HubActionTile(
                icon = Icons.Rounded.EmojiEvents,
                title = "Mock Exams",
                subtitle = "Goethe / telc",
                lipColor = AmberSecondaryLipLight,
                iconTint = AmberSecondaryLight,
                testTag = "hub_mock_exams_tile",
                onClick = onOpenMockExams,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun HubActionTile(
    icon: ImageVector,
    title: String,
    subtitle: String,
    lipColor: Color,
    iconTint: Color,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .testTag(testTag)
            .clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .matchParentSize()
                .offset(y = 3.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(lipColor.copy(alpha = 0.55f))
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
