package com.example.ui.screens.exams

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.course.MockExamAttemptSummary
import com.example.data.course.MockExamCatalog
import com.example.data.course.MockExamSpec
import com.example.data.course.Speaker
import com.example.ui.components.CharacterMood
import com.example.ui.components.LivingCharacterAvatar
import com.example.ui.theme.LocalSemanticColors

@Composable
fun MockExamResultView(
    exam: MockExamSpec,
    summary: MockExamAttemptSummary,
    timedOut: Boolean,
    onRetake: () -> Unit,
    onDone: () -> Unit
) {
    val semantic = LocalSemanticColors.current
    val passed = summary.passedAllSkills

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (passed) semantic.successContainer else MaterialTheme.colorScheme.errorContainer
            ),
            border = BorderStroke(
                1.5.dp,
                if (passed) semantic.success.copy(alpha = 0.6f) else MaterialTheme.colorScheme.error.copy(alpha = 0.45f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                LivingCharacterAvatar(
                    speaker = Speaker.SARA,
                    size = 64.dp,
                    mood = if (passed) CharacterMood.CELEBRATING else CharacterMood.SAD
                )
                Icon(
                    imageVector = if (passed) Icons.Rounded.EmojiEvents else Icons.Rounded.ErrorOutline,
                    contentDescription = null,
                    tint = if (passed) semantic.success else MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(32.dp)
                )
                Text(
                    text = if (passed) "Exam Passed! (${summary.overallPercent}%)"
                    else "Not Passed Yet (${summary.overallPercent}%)",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = if (passed) semantic.success else MaterialTheme.colorScheme.onErrorContainer,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = buildString {
                        if (timedOut) append("Time ran out and your exam was submitted. ")
                        if (passed) {
                            append("You scored 60%+ in all 4 skills! +100 XP earned.")
                        } else {
                            append("You need at least 60% in every skill (L, R, W, S) to pass. +25 XP for practice.")
                        }
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = if (passed) semantic.success else MaterialTheme.colorScheme.onErrorContainer,
                    textAlign = TextAlign.Center
                )
            }
        }

        Text(
            text = "4-Skill Breakdown (Pass mark: ${MockExamCatalog.PASS_MARK_PER_SKILL}% each)",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )

        summary.skillScores.chunked(2).forEach { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                pair.forEach { sk ->
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            1.2.dp,
                            if (sk.passed) semantic.success.copy(alpha = 0.55f)
                            else MaterialTheme.colorScheme.error.copy(alpha = 0.45f)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = sk.skill.englishName,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Icon(
                                    imageVector = if (sk.passed) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                                    contentDescription = if (sk.passed) "Skill passed" else "Skill below 60%",
                                    tint = if (sk.passed) semantic.success else MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Text(
                                text = "${sk.percent}% (${sk.earnedPoints}/${sk.totalPoints})",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (sk.passed) semantic.success else MaterialTheme.colorScheme.error
                            )
                            LinearProgressIndicator(
                                progress = { (sk.percent / 100f).coerceIn(0f, 1f) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(999.dp)),
                                color = if (sk.passed) semantic.success else MaterialTheme.colorScheme.error,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                        }
                    }
                }
            }
        }

        if (summary.mistakes.isNotEmpty()) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Mistake Review (${summary.mistakes.size}) — saved to Review tab",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            summary.mistakes.forEach { m ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "${m.question.skill.englishName} • ${m.question.promptEnglish}",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "Your answer: ${m.userAnswer.ifBlank { "(Skipped)" }}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                        Text(
                            text = "Correct / Model: ${m.correctAnswer}",
                            style = MaterialTheme.typography.bodySmall,
                            color = semantic.success,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = m.question.explanationEnglish,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = semantic.successContainer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Perfect run — zero mistakes on ${exam.title}!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = semantic.success,
                    modifier = Modifier.padding(14.dp),
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))
        Button(
            onClick = onRetake,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("mock_retake_btn"),
            shape = RoundedCornerShape(14.dp)
        ) {
            Icon(Icons.Rounded.Refresh, contentDescription = null)
            Spacer(modifier = Modifier.width(6.dp))
            Text("Retake Exam")
        }
        OutlinedButton(
            onClick = onDone,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("mock_back_to_hub_btn"),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("Back to Mock Exams")
        }
        Spacer(modifier = Modifier.height(12.dp))
    }
}
