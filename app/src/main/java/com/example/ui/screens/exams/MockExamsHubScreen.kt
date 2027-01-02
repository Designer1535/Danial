package com.example.ui.screens.exams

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Assignment
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.course.ExamSkill
import com.example.data.course.MockExamCatalog
import com.example.data.course.MockExamLevel
import com.example.data.course.MockExamSpec
import com.example.data.course.Speaker
import com.example.data.local.MockExamRecord
import com.example.ui.components.CharacterTipCard
import com.example.ui.theme.LocalSemanticColors

@Composable
fun MockExamsHubScreen(
    records: Map<String, MockExamRecord>,
    passedA2Count: Int,
    passedB1Count: Int,
    onStartExam: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val semantic = LocalSemanticColors.current
    var selectedFilter by rememberSaveable { mutableStateOf("ALL") }
    var selectedStyle by rememberSaveable { mutableStateOf("GOETHE") }

    val exams = when (selectedFilter) {
        "A2" -> MockExamCatalog.a2Mocks
        "B1" -> MockExamCatalog.b1Mocks
        else -> MockExamCatalog.allMocks
    }
    val required = MockExamCatalog.REQUIRED_PASSED_FOR_UNLOCK
    val b1Unlocked = passedA2Count >= required
    val b2Unlocked = passedB1Count >= required

    // Compute live readiness score from saved mock exam attempts across all 4 skills
    val attemptedRecords = records.values.filter { it.attempts > 0 }
    val skillAverages: Map<ExamSkill, Int> = ExamSkill.entries.associateWith { sk ->
        if (attemptedRecords.isEmpty()) 0
        else attemptedRecords.map { it.bestForSkill(sk) }.average().toInt()
    }
    val avgSkillScore = if (attemptedRecords.isEmpty()) 0 else skillAverages.values.average().toInt()
    val passBonus = ((passedA2Count + passedB1Count).coerceAtMost(6) * 100) / 6
    val readinessScore = if (attemptedRecords.isEmpty()) {
        0
    } else {
        ((avgSkillScore * 0.7f) + (passBonus * 0.3f)).toInt().coerceIn(0, 100)
    }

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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Goethe, telc & ÖSD Exams",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(6.dp))
                CharacterTipCard(
                    speaker = Speaker.HERR_WEBER,
                    messageRomanUrdu = "6 A2 mocks and 6 B1 mocks with timer & 4 skills. Score 60% in every skill to pass. Pass 3 A2 mocks to unlock B1, and 3 B1 mocks to unlock B2!"
                )
            }

            item {
                ReadinessScoreCard(
                    readinessScore = readinessScore,
                    attemptedCount = attemptedRecords.size,
                    skillAverages = skillAverages
                )
            }

            item {
                ExamStyleSelectorCard(
                    selectedStyle = selectedStyle,
                    onSelectStyle = { selectedStyle = it }
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    UnlockStatusTile(
                        title = "Unlock B1",
                        passed = passedA2Count,
                        required = required,
                        unlocked = b1Unlocked,
                        subtitle = "A2 mocks passed",
                        modifier = Modifier.weight(1f)
                    )
                    UnlockStatusTile(
                        title = "Unlock B2",
                        passed = passedB1Count,
                        required = required,
                        unlocked = b2Unlocked,
                        subtitle = "B1 mocks passed",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf(
                        "ALL" to "All (12)",
                        "A2" to "A2 Mocks (6)",
                        "B1" to "B1 Mocks (6)"
                    ).forEach { (key, label) ->
                        FilterChip(
                            selected = selectedFilter == key,
                            onClick = { selectedFilter = key },
                            label = { Text(label, maxLines = 1) },
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("mock_filter_${key.lowercase()}")
                        )
                    }
                }
            }

            items(exams, key = { it.id }) { exam ->
                MockExamCard(
                    exam = exam,
                    record = records[exam.id],
                    onStart = { onStartExam(exam.id) },
                    isSuccessHighlight = semantic.successContainer
                )
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun UnlockStatusTile(
    title: String,
    passed: Int,
    required: Int,
    unlocked: Boolean,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    val semantic = LocalSemanticColors.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = if (unlocked) semantic.successContainer else MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            1.dp,
            if (unlocked) semantic.success.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = if (unlocked) Icons.Rounded.LockOpen else Icons.Rounded.Lock,
                    contentDescription = null,
                    tint = if (unlocked) semantic.success else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = if (unlocked) semantic.success else MaterialTheme.colorScheme.onSurface
                )
            }
            Text(
                text = if (unlocked) "Unlocked ($passed/$required)" else "$passed / $required $subtitle",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            LinearProgressIndicator(
                progress = { (passed.toFloat() / required.toFloat()).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(999.dp)),
                color = if (unlocked) semantic.success else MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
        }
    }
}

@Composable
private fun MockExamCard(
    exam: MockExamSpec,
    record: MockExamRecord?,
    onStart: () -> Unit,
    isSuccessHighlight: androidx.compose.ui.graphics.Color
) {
    val semantic = LocalSemanticColors.current
    val passed = record?.passed == true
    val badgeColor = if (exam.level == MockExamLevel.A2) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.secondary
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onStart)
            .testTag("mock_card_${exam.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (passed) isSuccessHighlight.copy(alpha = 0.45f)
            else MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            width = if (passed) 1.5.dp else 1.dp,
            color = if (passed) semantic.success.copy(alpha = 0.5f)
            else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (passed) semantic.success else badgeColor,
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (passed) Icons.Rounded.CheckCircle else Icons.Rounded.Assignment,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = exam.title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        if (passed) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = semantic.successContainer
                            ) {
                                Text(
                                    text = "PASSED",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = semantic.success,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                    Text(
                        text = exam.topicSummary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                            Icon(
                                Icons.Rounded.Timer,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "${exam.durationMinutes} min • 12 items",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = "Pass: 60%/skill",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            if (record != null && record.attempts > 0) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ExamSkill.entries.forEach { sk ->
                        val pct = record.bestForSkill(sk)
                        val ok = pct >= MockExamCatalog.PASS_MARK_PER_SKILL
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (ok) semantic.successContainer else MaterialTheme.colorScheme.errorContainer,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = "${sk.shortLabel}: $pct%",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = if (ok) semantic.success else MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            Button(
                onClick = onStart,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("start_mock_${exam.id}"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text(if (record != null && record.attempts > 0) "Retake Mock Exam" else "Start Timed Exam")
            }
        }
    }
}

@Composable
private fun ReadinessScoreCard(
    readinessScore: Int,
    attemptedCount: Int,
    skillAverages: Map<ExamSkill, Int>
) {
    val semantic = LocalSemanticColors.current
    val statusLabel = when {
        attemptedCount == 0 -> "Take 1 mock to calculate"
        readinessScore >= 80 -> "Exam Ready!"
        readinessScore >= 60 -> "Almost Ready"
        else -> "Building Momentum"
    }
    val weakest = skillAverages.entries.minByOrNull { it.value }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Exam Readiness Score",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "$attemptedCount / 12 mocks attempted",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = if (readinessScore >= 60) semantic.successContainer
                    else MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "$readinessScore% • $statusLabel",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (readinessScore >= 60) semantic.success
                        else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            LinearProgressIndicator(
                progress = { (readinessScore / 100f).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(999.dp)),
                color = if (readinessScore >= 60) semantic.success else MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )

            if (attemptedCount > 0) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ExamSkill.entries.forEach { sk ->
                        val pct = skillAverages[sk] ?: 0
                        val ok = pct >= MockExamCatalog.PASS_MARK_PER_SKILL
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (ok) semantic.successContainer.copy(alpha = 0.7f)
                            else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(
                                modifier = Modifier.padding(vertical = 6.dp, horizontal = 4.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = sk.shortLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = "$pct%",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = if (ok) semantic.success else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
                if (weakest != null && weakest.value < MockExamCatalog.PASS_MARK_PER_SKILL) {
                    Text(
                        text = "Focus tip: Boost ${weakest.key.englishName} (${weakest.value}% avg) to reach 60% in every skill.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
private fun ExamStyleSelectorCard(
    selectedStyle: String,
    onSelectStyle: (String) -> Unit
) {
    val styleTitle: String
    val styleTip: String
    when (selectedStyle) {
        "TELC" -> {
            styleTitle = "telc Deutsch Style Guide"
            styleTip = "Focuses on everyday paired dialogues, practical letters/emails, and Sprachbausteine (grammar & vocabulary in context). Read carefully before choosing missing words."
        }
        "OESD" -> {
            styleTitle = "ÖSD (Austria / D-A-CH) Style Guide"
            styleTip = "Includes German, Austrian & Swiss everyday accents and clear task instructions. Practice understanding main ideas in announcements and writing polite responses."
        }
        else -> {
            styleTitle = "Goethe-Zertifikat Style Guide"
            styleTip = "4 balanced modules (Hören, Lesen, Schreiben, Sprechen) with a 60% pass target. Plan your time, answer every question, and use polite connectors."
        }
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Exam Format Guide",
                style = MaterialTheme.typography.labelLarge
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    "GOETHE" to "Goethe",
                    "TELC" to "telc",
                    "OESD" to "ÖSD"
                ).forEach { (key, label) ->
                    FilterChip(
                        selected = selectedStyle == key,
                        onClick = { onSelectStyle(key) },
                        label = { Text(label) },
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("exam_style_${key.lowercase()}")
                    )
                }
            }
            Text(
                text = styleTitle,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = styleTip,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "Note: All 12 timed mocks currently share one core question bank with style-specific exam tips above.",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

