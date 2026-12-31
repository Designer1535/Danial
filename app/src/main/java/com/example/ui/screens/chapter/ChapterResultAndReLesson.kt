package com.example.ui.screens.chapter

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.audio.GermanTtsManager
import com.example.data.course.ChapterFlowContent
import com.example.data.course.ReLessonCard
import com.example.data.course.Speaker
import com.example.data.course.WeakSkillTag
import com.example.ui.components.CharacterMood
import com.example.ui.components.CharacterTipCard
import com.example.ui.components.LivingCharacterAvatar
import com.example.ui.theme.LocalSemanticColors

@Composable
fun ChapterPassCelebrationScreen(
    chapter: ChapterFlowContent,
    summary: TestEvaluationSummary,
    unlockedNext: Boolean,
    onBackToMap: () -> Unit,
    onPracticeAgain: () -> Unit,
    modifier: Modifier = Modifier
) {
    val semantic = LocalSemanticColors.current

    Box(modifier = modifier.fillMaxSize()) {
        ConfettiCelebrationBurst(modifier = Modifier.fillMaxSize())

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            LivingCharacterAvatar(
                speaker = Speaker.SARA,
                size = 86.dp,
                mood = CharacterMood.HAPPY
            )
            Spacer(modifier = Modifier.height(14.dp))
            Icon(
                Icons.Rounded.EmojiEvents,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(46.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Shabash! Pass Ho Gaye!",
                style = MaterialTheme.typography.displaySmall,
                color = semantic.success,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "${summary.scorePercent}%",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "${summary.correctCount}/${summary.gradedCount} sahih" +
                    if (summary.skippedSpeechCount > 0) " • ${summary.skippedSpeechCount} speech skipped (no penalty)" else "",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text(
                        text = "+75 XP Earned",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                    )
                }
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = semantic.successContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Rounded.LockOpen,
                            contentDescription = null,
                            tint = semantic.success,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (unlockedNext) "Agla Chapter Unlocked!" else "Chapter Complete",
                            style = MaterialTheme.typography.labelLarge,
                            color = semantic.success
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))
            CharacterTipCard(
                speaker = Speaker.SARA,
                messageRomanUrdu = "Mujhe aap par fakhar hai! '${chapter.nextUnitTitle}' ab unlock ho gaya hai. Purani ghaltiyan Revision tab aur agle chapters ke Practice mein khud wapas aayengi."
            )

            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onBackToMap,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("chapter_pass_map_btn"),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Course Map Dekhein")
            }
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedButton(
                onClick = onPracticeAgain,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text("Learn / Practice Dobara Dekhein")
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ChapterFailReLessonScreen(
    chapter: ChapterFlowContent,
    summary: TestEvaluationSummary,
    ttsManager: GermanTtsManager,
    activeSpeaker: Speaker? = null,
    isSpeaking: Boolean = false,
    onStartNewRetakeTest: () -> Unit,
    onBackToMap: () -> Unit,
    modifier: Modifier = Modifier
) {
    val weakTags = if (summary.weakTags.isNotEmpty()) {
        summary.weakTags.distinct()
    } else {
        listOf(WeakSkillTag.GRAMMAR)
    }
    val targetedLessons = weakTags.mapNotNull { chapter.reLessonsByTag[it] }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                LivingCharacterAvatar(
                    speaker = Speaker.SARA,
                    size = 74.dp,
                    mood = if (isSpeaking && activeSpeaker == Speaker.SARA) CharacterMood.SPEAKING else CharacterMood.THINKING
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Himmat na harein — ${summary.scorePercent}%",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Pass karne ke liye 70% chahiye. Agla chapter abhi locked hai, lekin hum sirf aapke weak points par chhoti si revision karke naya test denge!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Rounded.Lock,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "${chapter.nextUnitTitle} abhi locked hai",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        Text(
            text = "Aapke Weak Points:",
            style = MaterialTheme.typography.titleMedium
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            weakTags.forEach { tag ->
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.errorContainer
                ) {
                    Text(
                        text = "${tag.badgeGerman} (${tag.labelRomanUrdu})",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }

        Text(
            text = "Chhota Re-Lesson (Nayi Misaalon Ke Saath)",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )

        targetedLessons.forEach { reLesson ->
            ReLessonCardView(
                lesson = reLesson,
                isSpeakerActive = isSpeaking && activeSpeaker == reLesson.speaker,
                onSpeak = { text, slow -> ttsManager.speak(text, reLesson.speaker, slow) }
            )
        }

        Spacer(modifier = Modifier.height(4.dp))
        Button(
            onClick = onStartNewRetakeTest,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("start_retake_test_btn"),
            shape = RoundedCornerShape(16.dp)
        ) {
            Icon(Icons.Rounded.Refresh, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Naya Test Shuru Karein (Alag Sawal)")
        }
        OutlinedButton(
            onClick = onBackToMap,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Text("Baad Mein — Course Map")
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun ReLessonCardView(
    lesson: ReLessonCard,
    isSpeakerActive: Boolean,
    onSpeak: (String, Boolean) -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                LivingCharacterAvatar(
                    speaker = lesson.speaker,
                    size = 44.dp,
                    mood = if (isSpeakerActive) CharacterMood.SPEAKING else CharacterMood.IDLE,
                    onClick = { lesson.newExamples.firstOrNull()?.let { onSpeak(it.german, true) } }
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = lesson.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Text(text = lesson.explanationRomanUrdu, style = MaterialTheme.typography.bodyMedium)
            lesson.newExamples.forEach { ex ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(start = 12.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = ex.german,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "${ex.highlightPart} • ${ex.romanUrdu}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = { onSpeak(ex.german, true) }) {
                            Icon(
                                Icons.Rounded.VolumeUp,
                                contentDescription = "Ahista sunain",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
            Text(
                text = "Tip: ${lesson.quickTipRomanUrdu}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}
