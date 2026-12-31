package com.example.ui.screens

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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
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
import com.example.ui.components.LevelBadge
import com.example.ui.components.StatsChipRow
import com.example.ui.theme.LocalSemanticColors

@Composable
fun CourseMapScreen(
    uiState: MainUiState,
    onOpenUnit: (String) -> Unit,
    onOpenReview: () -> Unit,
    modifier: Modifier = Modifier
) {
    var infoUnit by remember { mutableStateOf<UnitSummary?>(null) }
    val units = CourseCatalog.allUnits
    val passedCount = uiState.unitProgress.values.count { it.isPassed }
    val overallProgress = passedCount.toFloat() / units.size.toFloat()
    val activeUnit = units.firstOrNull { u ->
        val p = uiState.unitProgress[u.id]
        val unlocked = p?.isUnlocked ?: (u.id == "A1_1" || u.id == "A2_1")
        u.isBuiltInCurrentPhase && unlocked && p?.isPassed != true
    } ?: units.firstOrNull { it.id == "A2_1" } ?: units.first()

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
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "hero") {
                CourseHeroBanner(
                    uiState = uiState,
                    activeUnit = activeUnit,
                    passedCount = passedCount,
                    totalUnits = units.size,
                    overallProgress = overallProgress,
                    onStartActiveUnit = { onOpenUnit(activeUnit.id) }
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
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.25f))
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CharacterAvatar(speaker = Speaker.SARA, size = 40.dp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${uiState.dueReviewItems.size} sawal dohrane ke liye tayar!",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                                Text(
                                    text = "Ghalat jawabaat spaced repetition mein save hain.",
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

            item(key = "cast_strip") {
                CharacterCastStrip()
            }

            itemsIndexed(units, key = { _, unit -> unit.id }) { index, unit ->
                val showLevelHeader = index == 0 || units[index - 1].level != unit.level
                Column {
                    if (showLevelHeader) {
                        Spacer(modifier = Modifier.height(if (index == 0) 4.dp else 10.dp))
                        LevelSectionHeader(level = unit.level)
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    val progress = uiState.unitProgress[unit.id]
                    val isUnlocked = progress?.isUnlocked ?: (unit.id == "A1_1" || unit.id == "A2_1")
                    UnitMapNodeCard(
                        unit = unit,
                        progress = progress,
                        isUnlocked = isUnlocked,
                        isActiveHero = unit.id == activeUnit.id,
                        isFirstInLevel = showLevelHeader,
                        isLastInList = index == units.lastIndex,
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
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    val selected = infoUnit
    if (selected != null) {
        val progress = uiState.unitProgress[selected.id]
        val isUnlocked = progress?.isUnlocked ?: (selected.id == "A1_1" || selected.id == "A2_1")
        AlertDialog(
            onDismissRequest = { infoUnit = null },
            title = {
                Text(
                    text = "${selected.code}: ${selected.titleGerman}",
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = selected.subtitleRomanUrdu,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "Grammar: ${selected.grammarFocus}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    val note = when {
                        !selected.isBuiltInCurrentPhase ->
                            "Yeh unit jald shamil hoga."
                        !isUnlocked ->
                            "Agla unit tab khulta hai jab pichle unit ke test mein kam az kam 70% score ho. A1-1 se B2-5 tak tamam 19 chapters ab tayar hain!"
                        else -> "Tayari shuru karein!"
                    }
                    Text(
                        text = note,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    infoUnit = null
                    onOpenUnit(activeUnit.id)
                }) {
                    Text("${activeUnit.code} Kholen")
                }
            },
            dismissButton = {
                TextButton(onClick = { infoUnit = null }) {
                    Text("Band Karein")
                }
            }
        )
    }
}

@Composable
private fun CourseHeroBanner(
    uiState: MainUiState,
    activeUnit: UnitSummary,
    passedCount: Int,
    totalUnits: Int,
    overallProgress: Float,
    onStartActiveUnit: () -> Unit
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_hero_berlin)
    } else null

    val activeProg = uiState.unitProgress[activeUnit.id]
    val activeCta = if ((activeProg?.completedStages ?: 0) > 0) "${activeUnit.code} Jari Rakhein" else "${activeUnit.code} Shuru Karein"

    Card(
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
            ) {
                AsyncImage(
                    model = R.drawable.img_hero_berlin,
                    contentDescription = "Berlin skyline sunrise illustration",
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xE80A2D2E),
                                    Color(0xB80A2D2E),
                                    Color(0x330A2D2E)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = Color(0xCCFFFFFF)
                    ) {
                        Text(
                            text = "DeutschDanial • A1 → B2",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0A2D2E),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Column {
                        Text(
                            text = "Hallo! Aaj German seekhein",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White,
                            maxLines = 2
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "A1 Revision se Goethe B2 tak — aasan Roman Urdu mein.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.9f),
                            maxLines = 2
                        )
                    }
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                StatsChipRow(
                    streak = uiState.userStats.currentStreak,
                    totalXp = uiState.userStats.totalXp,
                    todayXp = uiState.userStats.todayXp,
                    dailyGoalXp = uiState.userStats.dailyGoalXp,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Course Progress",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "$passedCount / $totalUnits units pass (70%+)",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { overallProgress.coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(999.dp)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = onStartActiveUnit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("hero_start_a2_1_btn"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(activeCta, style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}

@Composable
private fun CharacterCastStrip() {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Aapke Saathi",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Sara (teacher), Ali (student), Herr Weber (boss)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy((-8).dp)) {
                CharacterAvatar(speaker = Speaker.SARA, size = 38.dp)
                CharacterAvatar(speaker = Speaker.ALI, size = 38.dp)
                CharacterAvatar(speaker = Speaker.HERR_WEBER, size = 38.dp)
            }
        }
    }
}

@Composable
private fun LevelSectionHeader(level: CefrLevel) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        LevelBadge(level = level)
        Text(
            text = level.labelRomanUrdu,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
private fun UnitMapNodeCard(
    unit: UnitSummary,
    progress: UnitProgressEntity?,
    isUnlocked: Boolean,
    isActiveHero: Boolean,
    isFirstInLevel: Boolean,
    isLastInList: Boolean,
    onClick: () -> Unit
) {
    val semantic = LocalSemanticColors.current
    val isBuilt = unit.isBuiltInCurrentPhase
    val isPassed = progress?.isPassed == true
    val completionFraction = progress?.completionFraction ?: 0f

    val nodeColor = when {
        isPassed -> semantic.success
        isBuilt && isUnlocked -> MaterialTheme.colorScheme.primary
        isUnlocked -> MaterialTheme.colorScheme.secondary
        else -> MaterialTheme.colorScheme.outline
    }

    val cardBorder = when {
        isActiveHero -> BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
        isPassed -> BorderStroke(1.5.dp, semantic.success.copy(alpha = 0.55f))
        else -> BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("unit_node_${unit.id}"),
        verticalAlignment = Alignment.Top
    ) {
        // Journey route node + connecting line
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .width(34.dp)
                .padding(top = 18.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(nodeColor),
                contentAlignment = Alignment.Center
            ) {
                when {
                    isPassed -> Icon(
                        Icons.Rounded.CheckCircle,
                        contentDescription = "Passed",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    isBuilt && isUnlocked -> Icon(
                        Icons.Rounded.PlayArrow,
                        contentDescription = "Ready",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    isUnlocked -> Icon(
                        Icons.Rounded.Schedule,
                        contentDescription = "Coming in next phase",
                        tint = Color.White,
                        modifier = Modifier.size(15.dp)
                    )
                    else -> Icon(
                        Icons.Rounded.Lock,
                        contentDescription = "Locked",
                        tint = Color.White,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }
            if (!isLastInList) {
                Box(
                    modifier = Modifier
                        .width(2.5.dp)
                        .height(if (isBuilt) 76.dp else 54.dp)
                        .background(
                            if (isFirstInLevel) nodeColor.copy(alpha = 0.4f)
                            else MaterialTheme.colorScheme.outlineVariant
                        )
                )
            }
        }

        Spacer(modifier = Modifier.width(8.dp))

        Card(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(20.dp))
                .clickable(onClick = onClick),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isActiveHero) {
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                } else {
                    MaterialTheme.colorScheme.surface
                }
            ),
            border = cardBorder
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${unit.code} • ${unit.titleGerman}",
                        style = MaterialTheme.typography.titleMedium,
                        color = if (isUnlocked) {
                            MaterialTheme.colorScheme.onSurface
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    when {
                        isPassed -> Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = semantic.successContainer
                        ) {
                            Text(
                                text = "${progress.bestTestScore}% ✓",
                                style = MaterialTheme.typography.labelSmall,
                                color = semantic.success,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        isBuilt -> Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = MaterialTheme.colorScheme.primary
                        ) {
                            Text(
                                text = "Tayar",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        else -> Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = unit.plannedPhaseLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = unit.subtitleRomanUrdu,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = unit.grammarFocus,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary.copy(alpha = if (isUnlocked) 0.9f else 0.55f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                if (isBuilt) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        val stageFrac = progress?.stageCompletionFraction ?: 0f
                        val stageCount = progress?.completedStages ?: 0
                        LinearProgressIndicator(
                            progress = { stageFrac },
                            modifier = Modifier
                                .weight(1f)
                                .height(6.dp)
                                .clip(RoundedCornerShape(999.dp)),
                            color = if (isPassed) semantic.success else MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                        Text(
                            text = "$stageCount/3 stages",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
