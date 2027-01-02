package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Assignment
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Repeat
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.course.StudyDayTask
import com.example.data.course.StudyMonthPlan
import com.example.data.course.StudyPlanAction
import com.example.data.course.StudyPlanData
import com.example.data.course.StudyTaskKind
import com.example.data.course.StudyWeekPlan
import com.example.data.local.MockExamRecord
import com.example.data.local.UnitProgressEntity
import com.example.ui.theme.LocalSemanticColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudyPlanScreen(
    unitProgress: Map<String, UnitProgressEntity>,
    mockRecords: Map<String, MockExamRecord>,
    onAction: (StudyPlanAction) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val months = StudyPlanData.months
    var selectedMonthNumber by rememberSaveable { mutableIntStateOf(1) }
    val selectedMonth = months.firstOrNull { it.monthNumber == selectedMonthNumber } ?: months.first()
    var expandedWeekNumber by rememberSaveable(selectedMonthNumber) {
        mutableIntStateOf(selectedMonth.weeks.first().weekNumber)
    }

    val totalUnitsPassed = unitProgress.values.count { it.isPassed }
    val totalMocksPassed = mockRecords.values.count { it.passed }
    val semantic = LocalSemanticColors.current

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("study_plan_back_btn")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Go back"
                        )
                    }
                },
                title = {
                    Column {
                        Text(
                            text = "6-Month Study Plan",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Daily lessons • Weekly reviews • Monthly mock tests",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 640.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item(key = "overview") {
                    StudyPlanOverviewCard(
                        unitsPassed = totalUnitsPassed,
                        totalUnits = 19,
                        mocksPassed = totalMocksPassed,
                        totalMocks = 12
                    )
                }

                item(key = "month_chips") {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(vertical = 2.dp)
                    ) {
                        items(months, key = { it.monthNumber }) { month ->
                            val selected = month.monthNumber == selectedMonthNumber
                            val done = month.trackedUnitIds.count { unitProgress[it]?.isPassed == true } +
                                month.trackedMockIds.count { mockRecords[it]?.passed == true }
                            val total = month.trackedUnitIds.size + month.trackedMockIds.size
                            FilterChip(
                                selected = selected,
                                onClick = { selectedMonthNumber = month.monthNumber },
                                label = {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        if (total > 0 && done >= total) {
                                            Icon(
                                                imageVector = Icons.Rounded.CheckCircle,
                                                contentDescription = "Month completed",
                                                tint = semantic.success,
                                                modifier = Modifier.size(15.dp)
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                        }
                                        Text("Month ${month.monthNumber}")
                                    }
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                ),
                                modifier = Modifier.testTag("study_plan_month_${month.monthNumber}")
                            )
                        }
                    }
                }

                item(key = "month_summary_${selectedMonth.monthNumber}") {
                    MonthMilestoneCard(
                        month = selectedMonth,
                        unitProgress = unitProgress,
                        mockRecords = mockRecords
                    )
                }

                items(selectedMonth.weeks, key = { it.weekNumber }) { week ->
                    val isExpanded = expandedWeekNumber == week.weekNumber
                    WeekPlanCard(
                        week = week,
                        isExpanded = isExpanded,
                        unitProgress = unitProgress,
                        mockRecords = mockRecords,
                        onToggle = {
                            expandedWeekNumber = if (isExpanded) -1 else week.weekNumber
                        },
                        onAction = onAction
                    )
                }

                item(key = "bottom_spacer") {
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
private fun StudyPlanOverviewCard(
    unitsPassed: Int,
    totalUnits: Int,
    mocksPassed: Int,
    totalMocks: Int
) {
    val totalTarget = (totalUnits + totalMocks).coerceAtLeast(1)
    val totalDone = (unitsPassed + mocksPassed).coerceAtMost(totalTarget)
    val fraction = totalDone.toFloat() / totalTarget.toFloat()

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.22f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                            MaterialTheme.colorScheme.surface
                        )
                    )
                )
                .padding(16.dp)
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.CalendarMonth,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Column {
                        Text(
                            text = "24 Weeks: A1 Revision to B2",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "About 20–25 minutes a day • Tap any day to start",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Units: $unitsPassed / $totalUnits passed",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Mocks: $mocksPassed / $totalMocks passed",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { fraction.coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(999.dp)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }
        }
    }
}

@Composable
private fun MonthMilestoneCard(
    month: StudyMonthPlan,
    unitProgress: Map<String, UnitProgressEntity>,
    mockRecords: Map<String, MockExamRecord>
) {
    val unitsDone = month.trackedUnitIds.count { unitProgress[it]?.isPassed == true }
    val mocksDone = month.trackedMockIds.count { mockRecords[it]?.passed == true }
    val totalTargets = (month.trackedUnitIds.size + month.trackedMockIds.size).coerceAtLeast(1)
    val doneTargets = unitsDone + mocksDone
    val fraction = doneTargets.toFloat() / totalTargets.toFloat()
    val semantic = LocalSemanticColors.current

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = month.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text(
                        text = month.cefrRange,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = month.milestone,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Month Goal: $doneTargets / $totalTargets completed",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (doneTargets >= totalTargets) semantic.success else MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "${(fraction * 100).toInt()}%",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(5.dp))
            LinearProgressIndicator(
                progress = { fraction.coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(999.dp)),
                color = if (doneTargets >= totalTargets) semantic.success else MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
        }
    }
}

@Composable
private fun WeekPlanCard(
    week: StudyWeekPlan,
    isExpanded: Boolean,
    unitProgress: Map<String, UnitProgressEntity>,
    mockRecords: Map<String, MockExamRecord>,
    onToggle: () -> Unit,
    onAction: (StudyPlanAction) -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (isExpanded) 1.5.dp else 1.dp,
            color = if (isExpanded) MaterialTheme.colorScheme.primary.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle)
                    .padding(horizontal = 14.dp, vertical = 14.dp)
                    .testTag("study_week_header_${week.weekNumber}"),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (isExpanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "W${week.weekNumber}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (isExpanded) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = week.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = week.focusSummary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (isExpanded) "Collapse week" else "Expand week",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(modifier = Modifier.padding(bottom = 8.dp)) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    week.days.forEachIndexed { idx, day ->
                        val isDone = isTaskDone(day.action, day.kind, unitProgress, mockRecords)
                        StudyDayRow(
                            day = day,
                            isDone = isDone,
                            testTag = "study_w${week.weekNumber}_${day.dayShort.lowercase()}",
                            onClick = { onAction(day.action) }
                        )
                        if (idx < week.days.lastIndex) {
                            HorizontalDivider(
                                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f),
                                modifier = Modifier.padding(horizontal = 14.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StudyDayRow(
    day: StudyDayTask,
    isDone: Boolean,
    testTag: String,
    onClick: () -> Unit
) {
    val semantic = LocalSemanticColors.current
    val icon = remember(day.kind) {
        when (day.kind) {
            StudyTaskKind.LESSON, StudyTaskKind.PRACTICE -> Icons.Rounded.MenuBook
            StudyTaskKind.SCENE_3D -> Icons.Rounded.ViewInAr
            StudyTaskKind.AI_CHAT -> Icons.Rounded.AutoAwesome
            StudyTaskKind.WEEKLY_REVIEW, StudyTaskKind.REST -> Icons.Rounded.Repeat
            StudyTaskKind.MOCK_TEST -> Icons.Rounded.Assignment
        }
    }
    val chipContainer = when (day.kind) {
        StudyTaskKind.MOCK_TEST -> MaterialTheme.colorScheme.tertiaryContainer
        StudyTaskKind.SCENE_3D -> MaterialTheme.colorScheme.secondaryContainer
        StudyTaskKind.AI_CHAT -> MaterialTheme.colorScheme.primaryContainer
        StudyTaskKind.WEEKLY_REVIEW -> semantic.successContainer
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val chipContent = when (day.kind) {
        StudyTaskKind.MOCK_TEST -> MaterialTheme.colorScheme.onTertiaryContainer
        StudyTaskKind.SCENE_3D -> MaterialTheme.colorScheme.onSecondaryContainer
        StudyTaskKind.AI_CHAT -> MaterialTheme.colorScheme.onPrimaryContainer
        StudyTaskKind.WEEKLY_REVIEW -> semantic.success
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp)
            .testTag(testTag),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.width(42.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = day.dayShort,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "${day.minutes}m",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = chipContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = chipContent,
                            modifier = Modifier.size(12.dp)
                        )
                        Text(
                            text = day.kind.badge,
                            style = MaterialTheme.typography.labelSmall,
                            color = chipContent
                        )
                    }
                }
                if (isDone) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = "Completed",
                        tint = semantic.success,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = day.title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = day.detail,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
            contentDescription = "Open ${day.title}",
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

private fun isTaskDone(
    action: StudyPlanAction,
    kind: StudyTaskKind,
    unitProgress: Map<String, UnitProgressEntity>,
    mockRecords: Map<String, MockExamRecord>
): Boolean = when (action) {
    is StudyPlanAction.OpenUnit -> {
        val progress = unitProgress[action.unitId]
        when (kind) {
            StudyTaskKind.PRACTICE -> progress?.practiceDone == true || progress?.isPassed == true
            else -> progress?.isPassed == true
        }
    }
    is StudyPlanAction.OpenMockExam -> mockRecords[action.examId]?.passed == true
    else -> false
}
