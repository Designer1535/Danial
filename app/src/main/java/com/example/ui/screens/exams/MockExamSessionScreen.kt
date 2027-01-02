package com.example.ui.screens.exams

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.AppSoundEffects
import com.example.audio.GermanSpeechRecognizer
import com.example.audio.GermanTtsManager
import com.example.audio.GermanWritingEvaluator
import com.example.audio.SpeechUiState
import com.example.audio.VoiceSource
import com.example.audio.evaluateSpokenMatch
import com.example.data.course.ExamSkill
import com.example.data.course.MockExamAttemptSummary
import com.example.data.course.MockExamCatalog
import com.example.data.course.MockExamMistake
import com.example.data.course.MockExamQuestion
import com.example.data.course.MockExamSkillScore
import com.example.data.course.MockExamSpec
import com.example.data.course.MockQuestionType
import com.example.ui.theme.LocalSemanticColors
import kotlinx.coroutines.delay
import java.util.Locale

private fun formatTimer(seconds: Int): String {
    val s = seconds.coerceAtLeast(0)
    return String.format(Locale.US, "%02d:%02d", s / 60, s % 60)
}

private fun evaluateWriting(q: MockExamQuestion, text: String): Boolean {
    return GermanWritingEvaluator.evaluateFlat(
        text = text,
        requiredKeywords = q.requiredKeywords,
        minWords = q.minWords,
        requireAllKeywords = false
    ).passed
}

private fun gradeMockExam(
    exam: MockExamSpec,
    mcqAnswers: Map<String, Int>,
    writingAnswers: Map<String, String>,
    spokenTranscripts: Map<String, String>,
    skippedSpeakIds: Set<String>
): MockExamAttemptSummary {
    val mistakes = mutableListOf<MockExamMistake>()
    var totalEarned = 0
    var totalPossible = 0

    val skillScores = ExamSkill.entries.map { skill ->
        val qs = exam.questionsForSkill(skill)
        var skillEarned = 0
        qs.forEach { q ->
            when (q.type) {
                MockQuestionType.MCQ -> {
                    val chosen = mcqAnswers[q.id]
                    val ok = chosen == q.correctIndex
                    if (ok) {
                        skillEarned++
                    } else {
                        val userStr = if (chosen != null) q.options.getOrElse(chosen) { "" } else ""
                        val correctStr = q.options.getOrElse(q.correctIndex) { "" }
                        mistakes.add(MockExamMistake(q, userStr, correctStr))
                    }
                }
                MockQuestionType.WRITING_TEXT -> {
                    val typed = writingAnswers[q.id].orEmpty()
                    val ok = evaluateWriting(q, typed)
                    if (ok) {
                        skillEarned++
                    } else {
                        mistakes.add(
                            MockExamMistake(
                                question = q,
                                userAnswer = typed.ifBlank { "(No writing entered)" },
                                correctAnswer = q.sampleAnswerGerman ?: q.requiredKeywords.joinToString(", ")
                            )
                        )
                    }
                }
                MockQuestionType.SPEAKING_MIC -> {
                    val transcript = spokenTranscripts[q.id].orEmpty()
                    val skipped = q.id in skippedSpeakIds
                    val target = q.targetSpeakGerman.orEmpty()
                    val ok = !skipped && transcript.isNotBlank() &&
                        evaluateSpokenMatch(target, transcript).scorePercent >= 65
                    if (ok) {
                        skillEarned++
                    } else {
                        mistakes.add(
                            MockExamMistake(
                                question = q,
                                userAnswer = if (skipped) "(Skipped)" else transcript,
                                correctAnswer = target
                            )
                        )
                    }
                }
            }
        }
        totalEarned += skillEarned
        totalPossible += qs.size
        MockExamSkillScore(skill = skill, earnedPoints = skillEarned, totalPoints = qs.size)
    }

    val overall = if (totalPossible > 0) (totalEarned * 100) / totalPossible else 0
    val passedAll = skillScores.all { it.passed }
    return MockExamAttemptSummary(
        examId = exam.id,
        overallPercent = overall,
        skillScores = skillScores,
        passedAllSkills = passedAll,
        mistakes = mistakes
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MockExamSessionScreen(
    examId: String,
    ttsManager: GermanTtsManager,
    speechRecognizer: GermanSpeechRecognizer,
    onExamFinished: (MockExamAttemptSummary) -> Unit,
    onBack: () -> Unit
) {
    val exam = remember(examId) { MockExamCatalog.examById(examId) }
    val context = LocalContext.current
    val semantic = LocalSemanticColors.current
    val soundEffects = remember { AppSoundEffects() }
    val scrollState = rememberScrollState()

    val isSpeaking by ttsManager.isSpeaking.collectAsStateWithLifecycle()
    val voiceSource by ttsManager.voiceSource.collectAsStateWithLifecycle()
    val speechState by speechRecognizer.state.collectAsStateWithLifecycle()

    var currentSkill by rememberSaveable(examId) { mutableStateOf(ExamSkill.LISTENING) }
    var remainingSeconds by rememberSaveable(examId) { mutableIntStateOf(exam.durationMinutes * 60) }
    var submittedSummary by remember(examId) { mutableStateOf<MockExamAttemptSummary?>(null) }
    var timedOut by rememberSaveable(examId) { mutableStateOf(false) }
    var showExitConfirm by remember { mutableStateOf(false) }
    var showSubmitConfirm by remember { mutableStateOf(false) }
    var activeMicQuestionId by remember { mutableStateOf<String?>(null) }
    var micNotice by remember { mutableStateOf<String?>(null) }

    val mcqAnswers = remember(examId) { mutableStateMapOf<String, Int>() }
    val writingAnswers = remember(examId) { mutableStateMapOf<String, String>() }
    val spokenTranscripts = remember(examId) { mutableStateMapOf<String, String>() }
    val skippedSpeakIds = remember(examId) { mutableStateMapOf<String, Boolean>() }

    fun submitNow(wasTimeout: Boolean) {
        if (submittedSummary != null) return
        ttsManager.stop()
        speechRecognizer.reset()
        timedOut = wasTimeout
        val summary = gradeMockExam(
            exam = exam,
            mcqAnswers = mcqAnswers,
            writingAnswers = writingAnswers,
            spokenTranscripts = spokenTranscripts,
            skippedSpeakIds = skippedSpeakIds.filterValues { it }.keys
        )
        submittedSummary = summary
        if (summary.passedAllSkills) soundEffects.playCelebrate() else soundEffects.playWrong()
        onExamFinished(summary)
    }

    // Live countdown timer (auto-submits at 00:00)
    LaunchedEffect(submittedSummary, examId) {
        while (submittedSummary == null && remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds--
        }
        if (submittedSummary == null && remainingSeconds <= 0) {
            submitNow(wasTimeout = true)
        }
    }

    // Reset scroll when switching skill tab
    LaunchedEffect(currentSkill, submittedSummary) {
        scrollState.scrollTo(0)
    }

    // Capture mic transcript or show clear error for the active speaking prompt
    LaunchedEffect(speechState, activeMicQuestionId) {
        val qid = activeMicQuestionId ?: return@LaunchedEffect
        when (val st = speechState) {
            is SpeechUiState.Result -> {
                spokenTranscripts[qid] = st.transcript
                skippedSpeakIds[qid] = false
                micNotice = null
                speechRecognizer.reset()
                activeMicQuestionId = null
            }
            is SpeechUiState.Error -> {
                micNotice = st.messageRomanUrdu
                speechRecognizer.reset()
                activeMicQuestionId = null
            }
            else -> Unit
        }
    }

    val micLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            micNotice = null
            ttsManager.stop()
            speechRecognizer.startListening()
        } else {
            micNotice = "Microphone permission denied. You can skip the mic item (0 pts)."
            activeMicQuestionId = null
        }
    }

    fun startMicFor(qid: String) {
        activeMicQuestionId = qid
        val ok = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
            PackageManager.PERMISSION_GRANTED
        if (ok) {
            micNotice = null
            ttsManager.stop()
            speechRecognizer.startListening()
        } else {
            micLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            ttsManager.stop()
            speechRecognizer.destroy()
            soundEffects.release()
        }
    }

    BackHandler {
        if (submittedSummary == null) showExitConfirm = true
        else onBack()
    }

    val timerColor = when {
        remainingSeconds <= 60 -> MaterialTheme.colorScheme.error
        remainingSeconds <= 180 -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.primary
    }

    val unansweredCount = remember(
        mcqAnswers.size,
        writingAnswers.size,
        spokenTranscripts.size,
        skippedSpeakIds.size
    ) {
        exam.questions.count { q ->
            when (q.type) {
                MockQuestionType.MCQ -> !mcqAnswers.containsKey(q.id)
                MockQuestionType.WRITING_TEXT -> writingAnswers[q.id].isNullOrBlank()
                MockQuestionType.SPEAKING_MIC ->
                    spokenTranscripts[q.id].isNullOrBlank() && skippedSpeakIds[q.id] != true
            }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = exam.title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                        Text(
                            text = if (submittedSummary != null) "Exam Results"
                            else "${exam.level.code} • 60% per skill to pass",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            if (submittedSummary == null) showExitConfirm = true
                            else onBack()
                        },
                        modifier = Modifier.testTag("mock_exam_back_btn")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (submittedSummary == null) {
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = timerColor.copy(alpha = 0.14f),
                            modifier = Modifier.padding(end = 10.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    Icons.Rounded.Timer,
                                    contentDescription = "Time left",
                                    tint = timerColor,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = formatTimer(remainingSeconds),
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = timerColor
                                )
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp)
                    .verticalScroll(scrollState)
            ) {
                val summary = submittedSummary
                if (summary != null) {
                    MockExamResultView(
                        exam = exam,
                        summary = summary,
                        timedOut = timedOut,
                        onRetake = {
                            mcqAnswers.clear()
                            writingAnswers.clear()
                            spokenTranscripts.clear()
                            skippedSpeakIds.clear()
                            remainingSeconds = exam.durationMinutes * 60
                            currentSkill = ExamSkill.LISTENING
                            timedOut = false
                            submittedSummary = null
                        },
                        onDone = onBack
                    )
                } else {
                    // 4-skill switcher
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        ExamSkill.entries.forEach { skill ->
                            FilterChip(
                                selected = currentSkill == skill,
                                onClick = {
                                    ttsManager.stop()
                                    currentSkill = skill
                                },
                                label = { Text(skill.englishName, maxLines = 1) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("mock_skill_${skill.name.lowercase()}")
                            )
                        }
                    }

                    val currentMicNotice = micNotice
                    if (currentMicNotice != null) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.errorContainer,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = currentMicNotice,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        val qs = exam.questionsForSkill(currentSkill)
                        Text(
                            text = "${currentSkill.englishName} (${currentSkill.germanName}) — ${qs.size} items",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        qs.forEachIndexed { idx, q ->
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "${idx + 1}. ${q.promptEnglish}",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold
                                    )

                                    if (q.passageGerman != null) {
                                        Surface(
                                            shape = RoundedCornerShape(12.dp),
                                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(
                                                text = q.passageGerman,
                                                style = MaterialTheme.typography.bodyMedium,
                                                modifier = Modifier.padding(12.dp)
                                            )
                                        }
                                    }

                                    if (q.audioGerman != null) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            if (isSpeaking) {
                                                Button(
                                                    onClick = { ttsManager.stop() },
                                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
                                                    modifier = Modifier.height(48.dp)
                                                ) {
                                                    Icon(Icons.Rounded.Stop, contentDescription = null)
                                                    Spacer(modifier = Modifier.width(4.dp))
                                                    Text("Stop")
                                                }
                                            } else {
                                                Button(
                                                    onClick = { ttsManager.speak(q.audioGerman, speaker = q.speaker, slow = false) },
                                                    contentPadding = PaddingValues(horizontal = 14.dp),
                                                    modifier = Modifier.height(48.dp)
                                                ) {
                                                    Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                                                    Spacer(modifier = Modifier.width(4.dp))
                                                    Text("Play Audio")
                                                }
                                                OutlinedButton(
                                                    onClick = { ttsManager.speak(q.audioGerman, speaker = q.speaker, slow = true) },
                                                    contentPadding = PaddingValues(horizontal = 12.dp),
                                                    modifier = Modifier.height(48.dp)
                                                ) {
                                                    Icon(Icons.Rounded.SlowMotionVideo, contentDescription = null)
                                                    Spacer(modifier = Modifier.width(4.dp))
                                                    Text("Slow")
                                                }
                                            }
                                            if (voiceSource != VoiceSource.IDLE) {
                                                Icon(
                                                    Icons.Rounded.GraphicEq,
                                                    contentDescription = "Audio active",
                                                    tint = MaterialTheme.colorScheme.primary,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }
                                    }

                                    when (q.type) {
                                        MockQuestionType.MCQ -> {
                                            val selected = mcqAnswers[q.id]
                                            q.options.forEachIndexed { optIdx, opt ->
                                                val isChosen = selected == optIdx
                                                OutlinedButton(
                                                    onClick = { mcqAnswers[q.id] = optIdx },
                                                    border = BorderStroke(
                                                        if (isChosen) 2.dp else 1.dp,
                                                        if (isChosen) MaterialTheme.colorScheme.primary
                                                        else MaterialTheme.colorScheme.outlineVariant
                                                    ),
                                                    colors = ButtonDefaults.outlinedButtonColors(
                                                        containerColor = if (isChosen) MaterialTheme.colorScheme.primaryContainer
                                                        else MaterialTheme.colorScheme.surface
                                                    ),
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .height(48.dp)
                                                        .testTag("mock_${q.id}_opt_$optIdx"),
                                                    shape = RoundedCornerShape(12.dp)
                                                ) {
                                                    if (isChosen) {
                                                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                                                        Spacer(modifier = Modifier.width(6.dp))
                                                    }
                                                    Text(opt, maxLines = 2)
                                                }
                                            }
                                        }

                                        MockQuestionType.WRITING_TEXT -> {
                                            Text(
                                                text = "Tip: Write at least ${q.minWords} German words. Useful keywords: ${q.requiredKeywords.take(3).joinToString(", ")}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                            OutlinedTextField(
                                                value = writingAnswers[q.id].orEmpty(),
                                                onValueChange = { writingAnswers[q.id] = it },
                                                label = { Text("Your German answer") },
                                                minLines = 3,
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .testTag("mock_write_${q.id}")
                                            )
                                        }

                                        MockQuestionType.SPEAKING_MIC -> {
                                            Surface(
                                                shape = RoundedCornerShape(12.dp),
                                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Text(
                                                    text = "Say: \"${q.targetSpeakGerman.orEmpty()}\"",
                                                    style = MaterialTheme.typography.titleSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    modifier = Modifier.padding(12.dp)
                                                )
                                            }
                                            val heard = spokenTranscripts[q.id]
                                            if (!heard.isNullOrBlank()) {
                                                val matchPct = evaluateSpokenMatch(q.targetSpeakGerman.orEmpty(), heard).scorePercent
                                                Surface(
                                                    shape = RoundedCornerShape(10.dp),
                                                    color = if (matchPct >= 65) semantic.successContainer else MaterialTheme.colorScheme.secondaryContainer
                                                ) {
                                                    Text(
                                                        text = "Recorded ($matchPct% match): \"$heard\"",
                                                        style = MaterialTheme.typography.bodySmall,
                                                        modifier = Modifier.padding(10.dp)
                                                    )
                                                }
                                            } else if (skippedSpeakIds[q.id] == true) {
                                                Text(
                                                    text = "Marked skipped (0 pts). You can still tap Speak to record.",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                            val activeListening = speechState as? SpeechUiState.Listening
                                            if (activeListening != null && activeMicQuestionId == q.id) {
                                                Text(
                                                    text = if (activeListening.partialText.isNotBlank()) {
                                                        "Hearing: \"${activeListening.partialText}\""
                                                    } else {
                                                        "Listening in German (de-DE)… speak clearly"
                                                    },
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.primary
                                                )
                                            }
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                val isThisMicListening = activeListening != null && activeMicQuestionId == q.id
                                                Button(
                                                    onClick = {
                                                        if (isThisMicListening) {
                                                            speechRecognizer.stopListening()
                                                        } else {
                                                            startMicFor(q.id)
                                                        }
                                                    },
                                                    enabled = activeListening == null || isThisMicListening,
                                                    colors = ButtonDefaults.buttonColors(
                                                        containerColor = if (isThisMicListening) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary
                                                    ),
                                                    modifier = Modifier
                                                        .weight(1f)
                                                        .height(48.dp)
                                                        .testTag("mock_mic_${q.id}"),
                                                    shape = RoundedCornerShape(12.dp)
                                                ) {
                                                    Icon(if (isThisMicListening) Icons.Rounded.Stop else Icons.Rounded.Mic, contentDescription = null)
                                                    Spacer(modifier = Modifier.width(4.dp))
                                                    Text(if (isThisMicListening) "Stop" else "Speak")
                                                }
                                                OutlinedButton(
                                                    onClick = {
                                                        skippedSpeakIds[q.id] = true
                                                        spokenTranscripts.remove(q.id)
                                                    },
                                                    modifier = Modifier
                                                        .height(48.dp)
                                                        .testTag("mock_skip_${q.id}"),
                                                    shape = RoundedCornerShape(12.dp)
                                                ) {
                                                    Text("Skip")
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // Next skill / Submit actions
                        val skillList = ExamSkill.entries
                        val curIdx = skillList.indexOf(currentSkill)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (curIdx > 0) {
                                OutlinedButton(
                                    onClick = {
                                        ttsManager.stop()
                                        currentSkill = skillList[curIdx - 1]
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Text("Previous")
                                }
                            }
                            if (curIdx < skillList.lastIndex) {
                                Button(
                                    onClick = {
                                        ttsManager.stop()
                                        currentSkill = skillList[curIdx + 1]
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("mock_next_skill_btn"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Text("Next: ${skillList[curIdx + 1].englishName}")
                                }
                            } else {
                                Button(
                                    onClick = {
                                        if (unansweredCount > 0) showSubmitConfirm = true
                                        else submitNow(wasTimeout = false)
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("mock_submit_btn"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Text("Submit Exam")
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(18.dp))
                    }
                }
            }
        }
    }

    if (showSubmitConfirm) {
        AlertDialog(
            onDismissRequest = { showSubmitConfirm = false },
            title = { Text("Submit Exam?") },
            text = { Text("You still have $unansweredCount unanswered item(s). Unanswered items count as 0 points.") },
            confirmButton = {
                Button(onClick = {
                    showSubmitConfirm = false
                    submitNow(wasTimeout = false)
                }) { Text("Submit Now") }
            },
            dismissButton = {
                TextButton(onClick = { showSubmitConfirm = false }) { Text("Keep Working") }
            }
        )
    }

    if (showExitConfirm) {
        AlertDialog(
            onDismissRequest = { showExitConfirm = false },
            title = { Text("Leave Exam?") },
            text = { Text("Your current answers will not be saved until you submit the exam.") },
            confirmButton = {
                Button(onClick = {
                    showExitConfirm = false
                    ttsManager.stop()
                    speechRecognizer.destroy()
                    onBack()
                }) { Text("Leave") }
            },
            dismissButton = {
                TextButton(onClick = { showExitConfirm = false }) { Text("Stay") }
            }
        )
    }
}
