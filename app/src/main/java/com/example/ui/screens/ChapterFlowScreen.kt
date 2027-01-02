package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.AppSoundEffects
import com.example.audio.GermanSpeechRecognizer
import com.example.audio.GermanTtsManager
import com.example.data.course.ChapterFlowContent
import com.example.data.local.ReviewItemEntity
import com.example.data.local.UnitProgressEntity
import com.example.ui.screens.chapter.ChapterFailReLessonScreen
import com.example.ui.screens.chapter.ChapterLearnStage
import com.example.ui.screens.chapter.ChapterPassCelebrationScreen
import com.example.ui.screens.chapter.ChapterPracticeStage
import com.example.ui.screens.chapter.ChapterTestStage
import com.example.ui.screens.chapter.TestEvaluationSummary
import com.example.ui.theme.LocalSemanticColors

private enum class ChapterStage {
    LEARN,
    PRACTICE,
    TEST,
    RESULT_PASS,
    RESULT_FAIL_RELSSON
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterFlowScreen(
    chapter: ChapterFlowContent,
    progress: UnitProgressEntity?,
    dueOldMistakes: List<ReviewItemEntity>,
    ttsManager: GermanTtsManager,
    speechRecognizer: GermanSpeechRecognizer,
    onMarkLearnDone: () -> Unit,
    onMarkPracticeDone: () -> Unit,
    onRecordWrongAnswer: (key: String, category: String, prompt: String, correct: String, userWrong: String, explanation: String) -> Unit,
    onGradeOldMistake: (itemKey: String, remembered: Boolean) -> Unit,
    onRecordTestOutcome: (scorePercent: Int, weakTags: List<String>, onDone: (Boolean) -> Unit) -> Unit,
    onBack: () -> Unit
) {
    BackHandler {
        ttsManager.stop()
        speechRecognizer.destroy()
        onBack()
    }

    val soundEffects = remember { AppSoundEffects() }

    DisposableEffect(Unit) {
        onDispose {
            ttsManager.stop()
            speechRecognizer.destroy()
            soundEffects.release()
        }
    }

    val isSpeaking by ttsManager.isSpeaking.collectAsStateWithLifecycle()
    val activeSpeaker by ttsManager.activeSpeaker.collectAsStateWithLifecycle()
    val activeDialogueIndex by ttsManager.activeDialogueIndex.collectAsStateWithLifecycle()
    val speechState by speechRecognizer.state.collectAsStateWithLifecycle()

    var stage by rememberSaveable(chapter.unitId) { mutableStateOf(ChapterStage.LEARN) }
    var useRetakeSetB by rememberSaveable(chapter.unitId) {
        mutableStateOf((progress?.testAttemptCount ?: 0) % 2 == 1)
    }
    var lastTestAttemptKey by rememberSaveable(chapter.unitId) { mutableIntStateOf(0) }
    var lastSummary by remember { mutableStateOf<TestEvaluationSummary?>(null) }
    var unlockedNextChapter by remember { mutableStateOf(false) }

    val practiceUnlocked = progress?.learnDone == true || stage == ChapterStage.PRACTICE || stage == ChapterStage.TEST
    val testUnlocked = progress?.practiceDone == true || stage == ChapterStage.TEST

    val semantic = LocalSemanticColors.current

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            Column(modifier = Modifier.background(MaterialTheme.colorScheme.surface)) {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface),
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                ttsManager.stop()
                                speechRecognizer.destroy()
                                onBack()
                            },
                            modifier = Modifier.testTag("chapter_back_btn")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Go back")
                        }
                    },
                    title = {
                        Column {
                            Text(
                                text = "${chapter.code}: ${chapter.titleGerman}",
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1
                            )
                            Text(
                                text = "Learn → Practice → Test (70%)",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                )

                // Clean 3-stage unlocked stepper bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StageChip(
                        label = "1 Learn",
                        selected = stage == ChapterStage.LEARN,
                        done = progress?.learnDone == true,
                        unlocked = true,
                        onClick = {
                            ttsManager.stop()
                            speechRecognizer.reset()
                            stage = ChapterStage.LEARN
                        },
                        modifier = Modifier.weight(1f).testTag("stage_chip_learn")
                    )
                    StageChip(
                        label = "2 Practice",
                        selected = stage == ChapterStage.PRACTICE,
                        done = progress?.practiceDone == true,
                        unlocked = practiceUnlocked,
                        onClick = {
                            ttsManager.stop()
                            speechRecognizer.reset()
                            stage = ChapterStage.PRACTICE
                        },
                        modifier = Modifier.weight(1f).testTag("stage_chip_practice")
                    )
                    StageChip(
                        label = "3 Test",
                        selected = stage == ChapterStage.TEST || stage == ChapterStage.RESULT_PASS || stage == ChapterStage.RESULT_FAIL_RELSSON,
                        done = progress?.isPassed == true,
                        unlocked = testUnlocked,
                        onClick = {
                            ttsManager.stop()
                            speechRecognizer.reset()
                            stage = ChapterStage.TEST
                        },
                        modifier = Modifier.weight(1f).testTag("stage_chip_test")
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 640.dp)
            ) {
                when (stage) {
                    ChapterStage.LEARN -> ChapterLearnStage(
                        chapter = chapter,
                        ttsManager = ttsManager,
                        isSpeaking = isSpeaking,
                        activeSpeaker = activeSpeaker,
                        activeDialogueIndex = activeDialogueIndex,
                        onLearnFinished = {
                            onMarkLearnDone()
                            stage = ChapterStage.PRACTICE
                        }
                    )

                    ChapterStage.PRACTICE -> ChapterPracticeStage(
                        chapter = chapter,
                        dueOldMistakes = dueOldMistakes,
                        ttsManager = ttsManager,
                        speechState = speechState,
                        onStartListening = {
                            ttsManager.stop()
                            speechRecognizer.startListening()
                        },
                        onStopListening = { speechRecognizer.stopListening() },
                        onResetSpeech = { speechRecognizer.reset() },
                        onWrongDrill = { drill, prompt, correct, userWrong, explanation ->
                            onRecordWrongAnswer(
                                "${chapter.unitId}_pr_${drill.id}",
                                drill.tag.badgeGerman,
                                prompt,
                                correct,
                                userWrong,
                                explanation
                            )
                        },
                        onGradeOldMistake = onGradeOldMistake,
                        onSoundCorrect = { soundEffects.playCorrect() },
                        onSoundWrong = { soundEffects.playWrong() },
                        onPracticeFinished = {
                            soundEffects.playCorrect()
                            onMarkPracticeDone()
                            stage = ChapterStage.TEST
                        }
                    )

                    ChapterStage.TEST -> {
                        val activeTestItems = if (useRetakeSetB) chapter.testSetB else chapter.testSetA
                        val label = if (useRetakeSetB) "RETAKE TEST (New Questions)" else "CHAPTER TEST"
                        ChapterTestStage(
                            items = activeTestItems,
                            testLabel = label,
                            ttsManager = ttsManager,
                            speechState = speechState,
                            onStartListening = {
                                ttsManager.stop()
                                speechRecognizer.startListening()
                            },
                            onStopListening = { speechRecognizer.stopListening() },
                            onResetSpeech = { speechRecognizer.reset() },
                            onWrongTestItem = { item, prompt, correct, userWrong, explanation ->
                                onRecordWrongAnswer(
                                    "${chapter.unitId}_ts_${item.id}_$lastTestAttemptKey",
                                    item.tag.badgeGerman,
                                    prompt,
                                    correct,
                                    userWrong,
                                    explanation
                                )
                            },
                            onTestFinished = { summary ->
                                lastSummary = summary
                                val weakNames = summary.weakTags.map { it.name }
                                onRecordTestOutcome(summary.scorePercent, weakNames) { unlocked ->
                                    unlockedNextChapter = unlocked
                                }
                                stage = if (summary.scorePercent >= 70) {
                                    soundEffects.playCelebrate()
                                    ChapterStage.RESULT_PASS
                                } else {
                                    soundEffects.playWrong()
                                    ChapterStage.RESULT_FAIL_RELSSON
                                }
                            }
                        )
                    }

                    ChapterStage.RESULT_PASS -> {
                        val totalItems = chapter.testSetA.size.coerceAtLeast(1)
                        val summary = lastSummary ?: TestEvaluationSummary(
                            scorePercent = progress?.bestTestScore ?: 100,
                            correctCount = totalItems,
                            gradedCount = totalItems,
                            skippedSpeechCount = 0,
                            weakTags = emptyList()
                        )
                        ChapterPassCelebrationScreen(
                            chapter = chapter,
                            summary = summary,
                            unlockedNext = unlockedNextChapter,
                            onBackToMap = {
                                ttsManager.stop()
                                speechRecognizer.destroy()
                                onBack()
                            },
                            onPracticeAgain = { stage = ChapterStage.LEARN }
                        )
                    }

                    ChapterStage.RESULT_FAIL_RELSSON -> {
                        val totalItems = chapter.testSetA.size.coerceAtLeast(1)
                        val summary = lastSummary ?: TestEvaluationSummary(
                            scorePercent = 50,
                            correctCount = totalItems / 2,
                            gradedCount = totalItems,
                            skippedSpeechCount = 0,
                            weakTags = emptyList()
                        )
                        ChapterFailReLessonScreen(
                            chapter = chapter,
                            summary = summary,
                            ttsManager = ttsManager,
                            activeSpeaker = activeSpeaker,
                            isSpeaking = isSpeaking,
                            onStartNewRetakeTest = {
                                // Switch to the DIFFERENT question set!
                                useRetakeSetB = !useRetakeSetB
                                lastTestAttemptKey++
                                speechRecognizer.reset()
                                stage = ChapterStage.TEST
                            },
                            onBackToMap = {
                                ttsManager.stop()
                                speechRecognizer.destroy()
                                onBack()
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StageChip(
    label: String,
    selected: Boolean,
    done: Boolean,
    unlocked: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val semantic = LocalSemanticColors.current
    FilterChip(
        selected = selected,
        enabled = unlocked,
        onClick = onClick,
        label = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                when {
                    done -> Icon(
                        Icons.Rounded.CheckCircle,
                        contentDescription = "Done",
                        tint = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else semantic.success,
                        modifier = Modifier.size(14.dp)
                    )
                    !unlocked -> Icon(
                        Icons.Rounded.Lock,
                        contentDescription = "Locked",
                        modifier = Modifier.size(13.dp)
                    )
                }
                if (done || !unlocked) Spacer(modifier = Modifier.width(3.dp))
                Text(label, maxLines = 1, style = MaterialTheme.typography.labelSmall)
            }
        },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        modifier = modifier
    )
}
