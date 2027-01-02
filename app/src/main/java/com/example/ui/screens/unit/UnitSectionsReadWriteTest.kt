package com.example.ui.screens.unit

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.course.QuizQuestion
import com.example.data.course.Speaker
import com.example.data.course.UnitLessonContent
import com.example.ui.components.CharacterTipCard
import com.example.ui.components.SectionStatusHeaderCard
import com.example.ui.theme.LocalSemanticColors
import java.util.Locale

@Composable
fun LesenSectionContent(
    lesson: UnitLessonContent,
    isCompleted: Boolean,
    onSpeak: (text: String, slow: Boolean) -> Unit,
    onWrongAnswer: (QuizQuestion, String) -> Unit,
    onCompleteSection: () -> Unit
) {
    var showGlossary by remember { mutableStateOf(false) }
    val selectedAnswers = remember(lesson.summary.id) { mutableStateMapOf<String, Int>() }
    val reading = lesson.reading

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionStatusHeaderCard(
                title = "Lesen (Read & Understand)",
                subtitleRomanUrdu = reading.title,
                isCompleted = isCompleted
            )
        }
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = reading.title,
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(
                                text = reading.authorLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        IconButton(onClick = { onSpeak(reading.paragraphsGerman.joinToString(" "), false) }) {
                            Icon(
                                Icons.Rounded.VolumeUp,
                                contentDescription = "Listen to full email",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    reading.paragraphsGerman.forEach { para ->
                        Text(
                            text = para,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(bottom = 10.dp)
                        )
                    }
                    OutlinedButton(
                        onClick = { showGlossary = !showGlossary },
                        modifier = Modifier.testTag("toggle_glossary_btn")
                    ) {
                        Text(if (showGlossary) "Hide Word Help" else "Word Help (Glossary)")
                    }
                    if (showGlossary) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                reading.glossary.forEach { (de, ur) ->
                                    Text(
                                        text = "• $de  —  $ur",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        itemsIndexed(reading.questions, key = { _, q -> q.id }) { idx, q ->
            InlineQuizQuestionCard(
                index = idx + 1,
                question = q,
                selectedOption = selectedAnswers[q.id],
                onSelectOption = { chosen ->
                    if (selectedAnswers[q.id] == null) {
                        selectedAnswers[q.id] = chosen
                        if (chosen != q.correctIndex) {
                            onWrongAnswer(q, q.options[chosen])
                        }
                    }
                }
            )
        }
        item {
            Spacer(modifier = Modifier.height(4.dp))
            Button(
                onClick = onCompleteSection,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("complete_lesen_btn"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (isCompleted) "Reading Completed Again (+5 XP)" else "Reading Done — Go to Writing (+25 XP)")
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SchreibenSectionContent(
    lesson: UnitLessonContent,
    isCompleted: Boolean,
    onSpeak: (text: String, slow: Boolean) -> Unit,
    onCompleteSection: () -> Unit
) {
    val task = lesson.writing
    val semantic = LocalSemanticColors.current
    var draft by remember { mutableStateOf("") }
    var checked by remember { mutableStateOf(false) }
    var showModel by remember { mutableStateOf(false) }

    val wordCount = draft.trim().split(Regex("\\s+")).count { it.isNotBlank() }
    val normalizedDraft = draft.lowercase(Locale.GERMAN)
    val matchedKeywords = task.requiredKeywords.filter { kw ->
        normalizedDraft.contains(kw.lowercase(Locale.GERMAN))
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionStatusHeaderCard(
                title = "Schreiben (Writing)",
                subtitleRomanUrdu = task.title,
                isCompleted = isCompleted
            )
        }
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = task.scenarioRomanUrdu,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    task.requirementsRomanUrdu.forEach { req ->
                        Text(
                            text = "• $req",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(bottom = 3.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Required words (live check):",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        task.requiredKeywords.forEach { kw ->
                            val found = matchedKeywords.contains(kw)
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = if (found) semantic.successContainer else MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Text(
                                    text = if (found) "$kw ✓" else kw,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (found) semantic.success else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = draft,
                        onValueChange = {
                            draft = it
                            checked = false
                        },
                        label = { Text("Write in German here...") },
                        minLines = 5,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("schreiben_input")
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Words: $wordCount / ${task.minWords} minimum",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (wordCount >= task.minWords) semantic.success else MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { checked = true },
                            modifier = Modifier.testTag("schreiben_check_btn")
                        ) {
                            Text("Check Writing")
                        }
                        OutlinedButton(
                            onClick = { showModel = !showModel },
                            modifier = Modifier.testTag("schreiben_model_btn")
                        ) {
                            Text(if (showModel) "Hide Model" else "Model Answer")
                        }
                    }

                    if (checked) {
                        Spacer(modifier = Modifier.height(12.dp))
                        val allGood = wordCount >= task.minWords && matchedKeywords.size == task.requiredKeywords.size
                        CharacterTipCard(
                            speaker = Speaker.SARA,
                            messageRomanUrdu = if (allGood) {
                                "Excellent! You met the word count and included every required word (separable verbs + um/am). Compare your style with the model answer below!"
                            } else {
                                "Nice try! Write at least ${task.minWords} words and include the missing keywords: ${
                                    task.requiredKeywords.filterNot { matchedKeywords.contains(it) }.joinToString(", ")
                                }."
                            }
                        )
                    }

                    if (showModel) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Sara's Model Answer:",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    IconButton(onClick = { onSpeak(task.modelAnswerGerman, false) }) {
                                        Icon(
                                            Icons.Rounded.VolumeUp,
                                            contentDescription = "Listen to model answer",
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                                Text(
                                    text = task.modelAnswerGerman,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = task.modelAnswerRomanUrdu,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(4.dp))
            Button(
                onClick = onCompleteSection,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("complete_schreiben_btn"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (isCompleted) "Writing Completed Again (+5 XP)" else "Writing Done — Take Unit Test (+25 XP)")
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun UnitTestSectionContent(
    lesson: UnitLessonContent,
    bestScore: Int,
    onSpeak: (text: String, slow: Boolean) -> Unit,
    onWrongAnswer: (QuizQuestion, String) -> Unit,
    onSubmitScore: (scorePercent: Int, onDone: (unlockedNext: Boolean) -> Unit) -> Unit,
    onBackToMap: () -> Unit
) {
    val questions = lesson.unitTestQuestions
    val selectedAnswers = remember(lesson.summary.id) { mutableStateMapOf<String, Int>() }
    var submittedScore by remember { mutableStateOf<Int?>(null) }
    var unlockedNext by remember { mutableStateOf(false) }

    val semantic = LocalSemanticColors.current
    val answeredCount = selectedAnswers.size

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionStatusHeaderCard(
                title = "Unit Test (${lesson.summary.code})",
                subtitleRomanUrdu = "Score 70% or higher to unlock the next unit • Best: $bestScore%",
                isCompleted = bestScore >= 70
            )
        }

        item {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Answered: $answeredCount / ${questions.size}",
                        style = MaterialTheme.typography.labelMedium
                    )
                    Text(
                        text = "Passing: 70%",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { answeredCount.toFloat() / questions.size.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(999.dp))
                )
            }
        }

        if (submittedScore != null) {
            val score = submittedScore!!
            val passed = score >= 70
            item(key = "result_card") {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (passed) semantic.successContainer else MaterialTheme.colorScheme.errorContainer
                    ),
                    border = BorderStroke(
                        1.5.dp,
                        if (passed) semantic.success else MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("unit_test_result_card")
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = null,
                            tint = if (passed) semantic.success else MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(44.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "$score%",
                            style = MaterialTheme.typography.displaySmall,
                            color = if (passed) semantic.success else MaterialTheme.colorScheme.error
                        )
                        Text(
                            text = if (passed) {
                                if (unlockedNext) "Congratulations! You passed and unlocked the next unit!"
                                else "Great job! You passed ${lesson.summary.code}!"
                            } else {
                                "Almost there! Score is below 70% — missed questions were saved to the Review tab."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedButton(
                                onClick = {
                                    selectedAnswers.clear()
                                    submittedScore = null
                                },
                                modifier = Modifier.testTag("unit_test_retry_btn")
                            ) {
                                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Try Again")
                            }
                            Button(
                                onClick = onBackToMap,
                                modifier = Modifier.testTag("unit_test_map_btn")
                            ) {
                                Text("Course Map")
                            }
                        }
                    }
                }
            }
        }

        itemsIndexed(questions, key = { _, q -> q.id }) { idx, question ->
            InlineQuizQuestionCard(
                index = idx + 1,
                question = question,
                selectedOption = selectedAnswers[question.id],
                onPlayAudio = question.audioTextGerman?.let { text ->
                    { slow -> onSpeak(text, slow) }
                },
                onSelectOption = { chosen ->
                    if (selectedAnswers[question.id] == null) {
                        selectedAnswers[question.id] = chosen
                        if (chosen != question.correctIndex) {
                            onWrongAnswer(question, question.options[chosen])
                        }
                    }
                }
            )
        }

        item {
            Spacer(modifier = Modifier.height(4.dp))
            Button(
                onClick = {
                    val correct = questions.count { q -> selectedAnswers[q.id] == q.correctIndex }
                    val scorePct = ((correct * 100f) / questions.size.coerceAtLeast(1)).toInt()
                    submittedScore = scorePct
                    onSubmitScore(scorePct) { unlocked ->
                        unlockedNext = unlocked
                    }
                },
                enabled = answeredCount == questions.size && submittedScore == null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("submit_unit_test_btn"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    if (answeredCount < questions.size) {
                        "Answer All Questions ($answeredCount/${questions.size})"
                    } else {
                        "Submit Test & See Score"
                    }
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
