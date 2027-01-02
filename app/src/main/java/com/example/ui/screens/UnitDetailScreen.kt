package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.GermanSpeechRecognizer
import com.example.audio.GermanTtsManager
import com.example.data.course.CourseCatalog
import com.example.data.course.QuizQuestion
import com.example.data.local.SectionKind
import com.example.data.local.UnitProgressEntity
import com.example.ui.screens.unit.GrammarSectionContent
import com.example.ui.screens.unit.HoerenSectionContent
import com.example.ui.screens.unit.LesenSectionContent
import com.example.ui.screens.unit.SchreibenSectionContent
import com.example.ui.screens.unit.SprechenSectionContent
import com.example.ui.screens.unit.UnitTestSectionContent
import com.example.ui.screens.unit.VocabSectionContent
import com.example.ui.theme.LocalSemanticColors

private data class UnitTab(val kind: SectionKind, val label: String)

private val unitTabs = listOf(
    UnitTab(SectionKind.VOCAB, "Words"),
    UnitTab(SectionKind.GRAMMAR, "Grammar"),
    UnitTab(SectionKind.HOEREN, "Hören"),
    UnitTab(SectionKind.SPRECHEN, "Sprechen"),
    UnitTab(SectionKind.LESEN, "Lesen"),
    UnitTab(SectionKind.SCHREIBEN, "Schreiben"),
    UnitTab(SectionKind.TEST, "Test")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UnitDetailScreen(
    unitId: String,
    progress: UnitProgressEntity?,
    ttsManager: GermanTtsManager,
    speechRecognizer: GermanSpeechRecognizer,
    onMarkCompleted: (SectionKind, Int) -> Unit,
    onRecordWrongAnswer: (QuizQuestion, String) -> Unit,
    onSubmitTestScore: (Int, (Boolean) -> Unit) -> Unit,
    onBack: () -> Unit
) {
    val lesson = CourseCatalog.lessonFor(unitId)
    if (lesson == null) {
        BackHandler(onBack = onBack)
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("This unit will be available in an upcoming update.")
        }
        return
    }

    BackHandler(onBack = {
        ttsManager.stop()
        speechRecognizer.destroy()
        onBack()
    })

    DisposableEffect(Unit) {
        onDispose {
            ttsManager.stop()
            speechRecognizer.destroy()
        }
    }

    var activeTab by rememberSaveable { mutableStateOf(SectionKind.VOCAB) }
    val ttsStatus by ttsManager.status.collectAsStateWithLifecycle()
    val isSpeaking by ttsManager.isSpeaking.collectAsStateWithLifecycle()
    val activeDialogueIndex by ttsManager.activeDialogueIndex.collectAsStateWithLifecycle()
    val speechState by speechRecognizer.state.collectAsStateWithLifecycle()
    val semantic = LocalSemanticColors.current

    fun isSectionDone(kind: SectionKind): Boolean = when (kind) {
        SectionKind.VOCAB -> progress?.vocabDone == true
        SectionKind.GRAMMAR -> progress?.grammarDone == true
        SectionKind.HOEREN -> progress?.hoerenDone == true
        SectionKind.SPRECHEN -> progress?.sprechenDone == true
        SectionKind.LESEN -> progress?.lesenDone == true
        SectionKind.SCHREIBEN -> progress?.schreibenDone == true
        SectionKind.TEST -> progress?.testDone == true
    }

    Scaffold(
        topBar = {
            Column(modifier = Modifier.background(MaterialTheme.colorScheme.surface)) {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                ttsManager.stop()
                                speechRecognizer.destroy()
                                onBack()
                            },
                            modifier = Modifier.testTag("unit_back_btn")
                        ) {
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Go back"
                            )
                        }
                    },
                    title = {
                        Column {
                            Text(
                                text = "${lesson.summary.code}: ${lesson.summary.titleGerman}",
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1
                            )
                            Text(
                                text = "${progress?.completedSections ?: 0}/7 parts done • Best Test: ${progress?.bestTestScore ?: 0}%",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                )
                LinearProgressIndicator(
                    progress = { progress?.completionFraction ?: 0f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(999.dp)),
                    color = if (progress?.isPassed == true) semantic.success else MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(unitTabs, key = { it.kind.name }) { tab ->
                        val selected = activeTab == tab.kind
                        val done = isSectionDone(tab.kind)
                        FilterChip(
                            selected = selected,
                            onClick = {
                                ttsManager.stop()
                                activeTab = tab.kind
                            },
                            label = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    if (done) {
                                        Icon(
                                            Icons.Rounded.CheckCircle,
                                            contentDescription = "Completed",
                                            tint = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else semantic.success,
                                            modifier = Modifier.size(15.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                    }
                                    Text(tab.label)
                                }
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier.testTag("unit_tab_${tab.kind.name}")
                        )
                    }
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
                when (activeTab) {
                    SectionKind.VOCAB -> VocabSectionContent(
                        lesson = lesson,
                        isCompleted = isSectionDone(SectionKind.VOCAB),
                        onSpeak = { text, slow -> ttsManager.speak(text, slow = slow) },
                        onCompleteSection = {
                            onMarkCompleted(SectionKind.VOCAB, 20)
                            activeTab = SectionKind.GRAMMAR
                        }
                    )
                    SectionKind.GRAMMAR -> GrammarSectionContent(
                        lesson = lesson,
                        isCompleted = isSectionDone(SectionKind.GRAMMAR),
                        onSpeak = { text, slow -> ttsManager.speak(text, slow = slow) },
                        onCompleteSection = {
                            onMarkCompleted(SectionKind.GRAMMAR, 20)
                            activeTab = SectionKind.HOEREN
                        }
                    )
                    SectionKind.HOEREN -> HoerenSectionContent(
                        lesson = lesson,
                        ttsManager = ttsManager,
                        ttsStatus = ttsStatus,
                        isSpeaking = isSpeaking,
                        activeDialogueIndex = activeDialogueIndex,
                        isCompleted = isSectionDone(SectionKind.HOEREN),
                        onWrongAnswer = onRecordWrongAnswer,
                        onCompleteSection = {
                            onMarkCompleted(SectionKind.HOEREN, 25)
                            activeTab = SectionKind.SPRECHEN
                        }
                    )
                    SectionKind.SPRECHEN -> SprechenSectionContent(
                        lesson = lesson,
                        ttsManager = ttsManager,
                        speechState = speechState,
                        onStartListening = {
                            ttsManager.stop()
                            speechRecognizer.startListening()
                        },
                        onStopListening = { speechRecognizer.stopListening() },
                        onResetSpeech = { speechRecognizer.reset() },
                        isCompleted = isSectionDone(SectionKind.SPRECHEN),
                        onCompleteSection = {
                            onMarkCompleted(SectionKind.SPRECHEN, 25)
                            activeTab = SectionKind.LESEN
                        }
                    )
                    SectionKind.LESEN -> LesenSectionContent(
                        lesson = lesson,
                        isCompleted = isSectionDone(SectionKind.LESEN),
                        onSpeak = { text, slow -> ttsManager.speak(text, slow = slow) },
                        onWrongAnswer = onRecordWrongAnswer,
                        onCompleteSection = {
                            onMarkCompleted(SectionKind.LESEN, 25)
                            activeTab = SectionKind.SCHREIBEN
                        }
                    )
                    SectionKind.SCHREIBEN -> SchreibenSectionContent(
                        lesson = lesson,
                        isCompleted = isSectionDone(SectionKind.SCHREIBEN),
                        onSpeak = { text, slow -> ttsManager.speak(text, slow = slow) },
                        onCompleteSection = {
                            onMarkCompleted(SectionKind.SCHREIBEN, 25)
                            activeTab = SectionKind.TEST
                        }
                    )
                    SectionKind.TEST -> UnitTestSectionContent(
                        lesson = lesson,
                        bestScore = progress?.bestTestScore ?: 0,
                        onSpeak = { text, slow -> ttsManager.speak(text, slow = slow) },
                        onWrongAnswer = onRecordWrongAnswer,
                        onSubmitScore = onSubmitTestScore,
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
