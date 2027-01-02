package com.example.ui.screens.cafe

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.rounded.ClosedCaption
import androidx.compose.material.icons.rounded.ClosedCaptionDisabled
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.AppSoundEffects
import com.example.audio.GermanSpeechRecognizer
import com.example.audio.GermanTtsManager
import com.example.audio.SpeechUiState
import com.example.audio.VoiceSource
import com.example.audio.evaluateSpokenMatch
import com.example.data.course.CafeObjectItem
import com.example.data.course.CafeTestKind
import com.example.data.course.Scene3dCatalog
import com.example.data.course.Scene3dSpec
import com.example.data.course.Speaker
import com.example.data.course.WordGender
import com.example.ui.components.CharacterMood
import com.example.ui.theme.LocalSemanticColors

private enum class SceneStep {
    EXPLORE,
    DIALOGUE,
    RESPOND,
    TEST,
    RESULT
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Cafe3dLessonScreen(
    sceneId: String = "cafe",
    ttsManager: GermanTtsManager,
    speechRecognizer: GermanSpeechRecognizer,
    onAwardXp: (Int, String) -> Unit,
    onRecordMistake: (key: String, category: String, prompt: String, correct: String, userWrong: String, explanation: String) -> Unit,
    onBack: () -> Unit
) {
    val scene = remember(sceneId) { Scene3dCatalog.sceneFor(sceneId) }
    val primarySp = scene.primarySpeaker
    val secondarySp = scene.secondarySpeaker
    val context = LocalContext.current
    val semantic = LocalSemanticColors.current
    val controller = remember { Cafe3dController() }
    val soundEffects = remember { AppSoundEffects() }

    val isSpeaking by ttsManager.isSpeaking.collectAsStateWithLifecycle()
    val activeSpeaker by ttsManager.activeSpeaker.collectAsStateWithLifecycle()
    val activeDialogueIndex by ttsManager.activeDialogueIndex.collectAsStateWithLifecycle()
    val voiceSource by ttsManager.voiceSource.collectAsStateWithLifecycle()
    val speechState by speechRecognizer.state.collectAsStateWithLifecycle()

    var use2dMode by rememberSaveable(sceneId) { mutableStateOf(false) }
    var sceneReady by remember(sceneId) { mutableStateOf(false) }
    var webGlErrorMsg by rememberSaveable(sceneId) { mutableStateOf<String?>(null) }
    var subtitlesOn by rememberSaveable(sceneId) { mutableStateOf(true) }
    var step by rememberSaveable(sceneId) { mutableStateOf(SceneStep.EXPLORE) }

    var selectedObjId by rememberSaveable(sceneId) { mutableStateOf<String?>(null) }
    val tappedObjIds = remember(sceneId) { mutableStateListOf<String>() }

    var respondIndex by rememberSaveable(sceneId) { mutableIntStateOf(0) }
    var respondStatus by remember(sceneId) { mutableStateOf<String?>(null) }
    var respondFeedback by remember(sceneId) { mutableStateOf<String?>(null) }

    var testIndex by rememberSaveable(sceneId) { mutableIntStateOf(0) }
    var testCorrect by rememberSaveable(sceneId) { mutableIntStateOf(0) }
    var testGraded by rememberSaveable(sceneId) { mutableIntStateOf(0) }
    var testSkippedSpeak by rememberSaveable(sceneId) { mutableIntStateOf(0) }
    var testAnswered by remember(sceneId) { mutableStateOf(false) }
    var testWasCorrect by remember(sceneId) { mutableStateOf(false) }
    var testFeedbackText by remember(sceneId) { mutableStateOf<String?>(null) }
    var xpAwardedForRun by rememberSaveable(sceneId) { mutableStateOf(false) }

    var subtitleSpeaker by remember(sceneId) { mutableStateOf<Speaker?>(null) }
    var subtitleGerman by remember(sceneId) { mutableStateOf("") }
    var subtitleEnglish by remember(sceneId) { mutableStateOf("") }

    var primaryMood by remember(sceneId) { mutableStateOf(CharacterMood.IDLE) }
    var secondaryMood by remember(sceneId) { mutableStateOf(CharacterMood.IDLE) }

    var micPermissionNotice by remember(sceneId) { mutableStateOf<String?>(null) }
    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            ttsManager.stop()
            micPermissionNotice = null
            speechRecognizer.startListening()
        } else {
            micPermissionNotice = "Microphone permission denied. You can choose an option instead."
        }
    }

    fun startSpeakingWithPermission() {
        val granted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (granted) {
            ttsManager.stop()
            micPermissionNotice = null
            speechRecognizer.startListening()
        } else {
            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    fun setMood(speaker: Speaker, mood: CharacterMood) {
        if (speaker == primarySp) primaryMood = mood
        else if (speaker == secondarySp) secondaryMood = mood
    }

    fun applySceneConfig() {
        controller.setTheme(scene.id, scene.boardTitle)
        controller.setCast(listOf(scene.primary3dId, scene.secondary3dId))
    }

    LaunchedEffect(sceneReady, scene.id, use2dMode) {
        if (sceneReady && !use2dMode) {
            applySceneConfig()
        }
    }

    fun triggerReaction(speaker: Speaker, happy: Boolean, celebrate: Boolean = false) {
        val anim = when {
            celebrate -> "happy"
            happy -> "happy"
            else -> "sad"
        }
        val mood = when {
            celebrate -> CharacterMood.CELEBRATING
            happy -> CharacterMood.HAPPY
            else -> CharacterMood.SAD
        }
        if (!use2dMode) controller.setCharacterAnim(Scene3dSpec.speakerToSceneId(speaker), anim)
        setMood(speaker, mood)
    }

    fun speakLine(text: String, speaker: Speaker, englishSubtitle: String = "", slow: Boolean = false) {
        subtitleSpeaker = speaker
        subtitleGerman = text
        subtitleEnglish = englishSubtitle
        ttsManager.speak(text, speaker = speaker, slow = slow)
    }

    fun handleObjectSelected(objectId: String, from3d: Boolean) {
        val obj = scene.objectById(objectId) ?: return
        selectedObjId = obj.id
        if (!tappedObjIds.contains(obj.id)) tappedObjIds.add(obj.id)
        if (!use2dMode && !from3d) controller.focusObject(obj.id)
        else if (!use2dMode) controller.highlightObject(obj.id)
        speakLine(
            text = "${obj.withArticle}. ${obj.exampleGerman}",
            speaker = primarySp,
            englishSubtitle = "${obj.english} — ${obj.exampleEnglish}"
        )
    }

    fun handleCharacterTap(speaker: Speaker) {
        if (!use2dMode) controller.setCharacterAnim(Scene3dSpec.speakerToSceneId(speaker), "wave")
        val line = when (speaker) {
            Speaker.LENA -> "Hallo! Ich bin Lena. Tippe auf ein Objekt!"
            Speaker.OMAR -> "Hey! Ich bin Omar. Schau dir die Werkstatt an!"
            Speaker.HERR_WEBER -> "Guten Tag! Ich bin Herr Weber. Wie geht es Ihnen?"
            Speaker.ALI -> "Hallo! Lass uns zusammen Deutsch üben!"
            Speaker.SARA -> "Hallo! Tippe auf die Dinge im Raum!"
            Speaker.BRUNO -> "Brumm! Ich bin Bruno. Pass gut auf die Artikel auf!"
        }
        val eng = "Hello! I'm ${speaker.displayName}. Tap any object to learn its German word!"
        speakLine(line, speaker, eng)
    }

    // Sync speaking / loading state into 3D mouth lip-sync & 2D mood
    LaunchedEffect(isSpeaking, activeSpeaker, voiceSource, use2dMode, sceneReady) {
        val sp = activeSpeaker
        if (isSpeaking && sp != null) {
            if (sceneReady && !use2dMode) {
                controller.setTalking(Scene3dSpec.speakerToSceneId(sp), true)
            }
            if (voiceSource == VoiceSource.LOADING_CLOUD) {
                setMood(sp, CharacterMood.THINKING)
            } else {
                setMood(sp, CharacterMood.SPEAKING)
            }
        } else {
            if (sceneReady && !use2dMode) {
                controller.setTalking(null, false)
            }
            if (step != SceneStep.RESPOND && step != SceneStep.RESULT) {
                primaryMood = CharacterMood.IDLE
                secondaryMood = CharacterMood.IDLE
            }
        }
    }

    // Update subtitle during sequential dialogue playback
    LaunchedEffect(activeDialogueIndex, step) {
        val idx = activeDialogueIndex
        if (step == SceneStep.DIALOGUE && idx != null && idx in scene.dialogueLines.indices) {
            val line = scene.dialogueLines[idx]
            subtitleSpeaker = line.speaker
            subtitleGerman = line.german
            subtitleEnglish = line.romanUrdu
        }
    }

    // Highlight current test object automatically
    LaunchedEffect(step, testIndex, use2dMode, sceneReady) {
        if (step == SceneStep.TEST && testIndex in scene.testQuestions.indices) {
            val q = scene.testQuestions[testIndex]
            if (q.highlightObjectId != null) {
                selectedObjId = q.highlightObjectId
                if (sceneReady && !use2dMode) controller.focusObject(q.highlightObjectId)
            }
        }
    }

    // Speech recognition match handler for Respond & Test steps
    LaunchedEffect(speechState, step, respondIndex, testIndex, testAnswered) {
        val result = speechState as? SpeechUiState.Result ?: return@LaunchedEffect
        val spokenText = result.transcript
        if (step == SceneStep.RESPOND && respondIndex in scene.respondPrompts.indices && respondStatus == null) {
            val p = scene.respondPrompts[respondIndex]
            val match = evaluateSpokenMatch(p.targetSpeakGerman, spokenText)
            if (match.scorePercent >= 70) {
                respondStatus = "happy"
                respondFeedback = "Great pronunciation (${match.scorePercent}%)! \"$spokenText\""
                soundEffects.playCorrect()
                triggerReaction(p.speaker, happy = true)
                speakLine(p.happyReplyGerman, p.speaker, p.happyReplyEnglish)
            } else {
                respondStatus = "sad"
                respondFeedback = "Heard \"$spokenText\" (${match.scorePercent}%). Try: \"${p.targetSpeakGerman}\""
                soundEffects.playWrong()
                triggerReaction(p.speaker, happy = false)
            }
            speechRecognizer.reset()
        } else if (step == SceneStep.TEST && testIndex in scene.testQuestions.indices && !testAnswered) {
            val q = scene.testQuestions[testIndex]
            if (q.kind == CafeTestKind.SPEAK && q.targetSpeakGerman != null) {
                val match = evaluateSpokenMatch(q.targetSpeakGerman, spokenText)
                val passedSpeak = match.scorePercent >= 70
                testAnswered = true
                testGraded++
                testWasCorrect = passedSpeak
                if (passedSpeak) {
                    testCorrect++
                    testFeedbackText = "Nice speaking (${match.scorePercent}%)! ${q.explanationEnglish}"
                    soundEffects.playCorrect()
                    triggerReaction(primarySp, happy = true)
                } else {
                    testFeedbackText = "Heard \"$spokenText\" (${match.scorePercent}%). ${q.explanationEnglish}"
                    soundEffects.playWrong()
                    triggerReaction(primarySp, happy = false)
                    onRecordMistake(
                        "${scene.id}_3d_${q.id}",
                        "Speaking (${scene.titleGerman})",
                        q.promptEnglish,
                        q.targetSpeakGerman,
                        spokenText,
                        q.explanationEnglish
                    )
                }
                speechRecognizer.reset()
            }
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
        ttsManager.stop()
        speechRecognizer.destroy()
        onBack()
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
                            text = "${scene.titleGerman} • 3D",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${primarySp.displayName} & ${secondarySp.displayName} • ${scene.levelTag}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            ttsManager.stop()
                            speechRecognizer.destroy()
                            onBack()
                        },
                        modifier = Modifier.testTag("scene_back_btn")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = { subtitlesOn = !subtitlesOn },
                        modifier = Modifier.testTag("scene_subtitles_toggle")
                    ) {
                        Icon(
                            imageVector = if (subtitlesOn) Icons.Rounded.ClosedCaption else Icons.Rounded.ClosedCaptionDisabled,
                            contentDescription = if (subtitlesOn) "Turn subtitles off" else "Turn subtitles on"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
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
        ) {
            // 3D / 2D Stage Viewport
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(265.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            ) {
                if (use2dMode) {
                    Cafe2dFallbackView(
                        objects = scene.objects,
                        primarySpeaker = primarySp,
                        secondarySpeaker = secondarySp,
                        selectedObjectId = selectedObjId,
                        primaryMood = primaryMood,
                        secondaryMood = secondaryMood,
                        sceneLabel = "2D Mode • ${scene.boardTitle}",
                        onObjectTapped = { handleObjectSelected(it.id, from3d = false) },
                        onCharacterTapped = { handleCharacterTap(it) },
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Cafe3dWebView(
                        controller = controller,
                        onObjectTapped = { oid -> handleObjectSelected(oid, from3d = true) },
                        onCharacterTapped = { cid -> handleCharacterTap(Scene3dSpec.sceneIdToSpeaker(cid)) },
                        onSceneReady = {
                            sceneReady = true
                            applySceneConfig()
                        },
                        onWebGlError = { msg ->
                            webGlErrorMsg = msg
                            use2dMode = true
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Viewport controls (48dp touch targets)
                Row(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (!use2dMode) {
                        ViewportPill(
                            label = "Reset",
                            icon = Icons.Rounded.RestartAlt,
                            onClick = { controller.resetCamera() },
                            tag = "scene_reset_cam_btn"
                        )
                    }
                    ViewportPill(
                        label = if (use2dMode) "3D Mode" else "2D Mode",
                        icon = Icons.Rounded.ViewInAr,
                        onClick = {
                            use2dMode = !use2dMode
                            if (!use2dMode) {
                                webGlErrorMsg = null
                                sceneReady = false
                            }
                        },
                        tag = "scene_toggle_2d_btn"
                    )
                }

                // Live voice source chip
                if (voiceSource != VoiceSource.IDLE) {
                    val label = when (voiceSource) {
                        VoiceSource.LOADING_CLOUD -> "Loading HD…"
                        VoiceSource.GEMINI_LIVE -> "HD Voice"
                        VoiceSource.GEMINI_CACHED -> "Cached HD"
                        VoiceSource.DEVICE_FALLBACK -> "Device TTS"
                        VoiceSource.IDLE -> ""
                    }
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = Color(0xCC0F2A2E),
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.GraphicEq, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                            Text(label, style = MaterialTheme.typography.labelSmall, color = Color.White)
                        }
                    }
                }

                // Subtitles overlay
                if (subtitlesOn && subtitleGerman.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color(0xD90F2A2E),
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 8.dp)
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)) {
                            Text(
                                text = "${subtitleSpeaker?.displayName ?: primarySp.displayName}: $subtitleGerman",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 2
                            )
                            if (subtitleEnglish.isNotBlank()) {
                                Text(
                                    text = subtitleEnglish,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFD6EEF0),
                                    maxLines = 2
                                )
                            }
                        }
                    }
                }
            }

            if (webGlErrorMsg != null && use2dMode) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "$webGlErrorMsg — switched safely to 2D Mode.",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }

            // Step selector chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                val tabs = listOf(
                    SceneStep.EXPLORE to "1. Tap",
                    SceneStep.DIALOGUE to "2. Watch",
                    SceneStep.RESPOND to "3. Reply",
                    SceneStep.TEST to "4. Test"
                )
                tabs.forEach { (st, lbl) ->
                    FilterChip(
                        selected = step == st || (step == SceneStep.RESULT && st == SceneStep.TEST),
                        onClick = {
                            ttsManager.stop()
                            speechRecognizer.reset()
                            step = st
                        },
                        label = { Text(lbl, maxLines = 1) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("scene_step_${st.name.lowercase()}")
                    )
                }
            }

            LinearProgressIndicator(
                progress = {
                    when (step) {
                        SceneStep.EXPLORE -> 0.25f
                        SceneStep.DIALOGUE -> 0.50f
                        SceneStep.RESPOND -> 0.75f
                        SceneStep.TEST -> 0.90f
                        SceneStep.RESULT -> 1f
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )

            // Active lesson step body
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val noticeText = micPermissionNotice
                if (noticeText != null) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.errorContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = noticeText,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }

                when (step) {
                    SceneStep.EXPLORE -> {
                        val activeObj = selectedObjId?.let { scene.objectById(it) }
                        Text(
                            text = "Tap objects in the scene (or below) to hear the German name with its article (${tappedObjIds.size}/${scene.objects.size}):",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        if (activeObj != null) {
                            val badgeColor = when (activeObj.gender) {
                                WordGender.DER -> Color(0xFF1D4ED8)
                                WordGender.DIE -> Color(0xFFBE123C)
                                WordGender.DAS -> Color(0xFF047857)
                                WordGender.NONE -> MaterialTheme.colorScheme.primary
                            }
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Surface(shape = RoundedCornerShape(999.dp), color = badgeColor.copy(alpha = 0.14f)) {
                                            Text(
                                                text = activeObj.gender.article.uppercase(),
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = badgeColor,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                        Text(
                                            text = activeObj.withArticle,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "• ${activeObj.english}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Text(text = activeObj.exampleGerman, style = MaterialTheme.typography.bodyMedium)
                                    Text(
                                        text = activeObj.exampleEnglish,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    CafeReplaySlowRow(
                                        isSpeaking = isSpeaking,
                                        onReplay = { speakLine("${activeObj.withArticle}. ${activeObj.exampleGerman}", primarySp, activeObj.exampleEnglish) },
                                        onSlow = { speakLine("${activeObj.withArticle}. ${activeObj.exampleGerman}", primarySp, activeObj.exampleEnglish, slow = true) },
                                        onStop = { ttsManager.stop() }
                                    )
                                }
                            }
                        }

                        // Quick 4x2 grid for all 8 scene objects
                        scene.objects.chunked(4).forEach { rowItems ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                rowItems.forEach { item ->
                                    ObjectQuickButton(
                                        obj = item,
                                        visited = tappedObjIds.contains(item.id),
                                        onClick = { handleObjectSelected(item.id, from3d = false) },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                repeat(4 - rowItems.size) { Spacer(modifier = Modifier.weight(1f)) }
                            }
                        }

                        Button(
                            onClick = { step = SceneStep.DIALOGUE },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("scene_to_dialogue_btn"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Next: Watch Dialogue")
                        }
                    }

                    SceneStep.DIALOGUE -> {
                        Text(
                            text = "Watch ${primarySp.displayName} & ${secondarySp.displayName} talk in the 3D scene:",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        CafeReplaySlowRow(
                            isSpeaking = isSpeaking,
                            normalLabel = "Play All",
                            onReplay = { ttsManager.playDialogue(scene.dialogueLines, slow = false) },
                            onSlow = { ttsManager.playDialogue(scene.dialogueLines, slow = true) },
                            onStop = { ttsManager.stop() }
                        )
                        scene.dialogueLines.forEachIndexed { idx, line ->
                            val isCurrent = activeDialogueIndex == idx && isSpeaking
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (isCurrent) MaterialTheme.colorScheme.primaryContainer
                                else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    if (isCurrent) 1.5.dp else 1.dp,
                                    if (isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable { speakLine(line.german, line.speaker, line.romanUrdu) }
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = line.speaker.displayName,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(text = line.german, style = MaterialTheme.typography.bodyMedium)
                                    if (subtitlesOn) {
                                        Text(
                                            text = line.romanUrdu,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                        Button(
                            onClick = {
                                ttsManager.stop()
                                step = SceneStep.RESPOND
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("scene_to_respond_btn"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Next: Answer & React")
                        }
                    }

                    SceneStep.RESPOND -> {
                        val p = scene.respondPrompts[respondIndex]
                        Text(
                            text = "Prompt ${respondIndex + 1} / ${scene.respondPrompts.size} — Speak or choose your reply:",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(text = "${p.speaker.displayName}: ${p.promptGerman}", style = MaterialTheme.typography.titleSmall)
                                if (subtitlesOn) {
                                    Text(text = p.promptEnglish, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                CafeReplaySlowRow(
                                    isSpeaking = isSpeaking,
                                    onReplay = { speakLine(p.promptGerman, p.speaker, p.promptEnglish) },
                                    onSlow = { speakLine(p.promptGerman, p.speaker, p.promptEnglish, slow = true) },
                                    onStop = { ttsManager.stop() }
                                )
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                            Button(
                                onClick = { startSpeakingWithPermission() },
                                enabled = respondStatus == null && speechState !is SpeechUiState.Listening,
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("scene_respond_mic_btn"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.Rounded.Mic, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(if (speechState is SpeechUiState.Listening) "Listening…" else "Speak German")
                            }
                        }

                        p.options.forEachIndexed { idx, opt ->
                            OutlinedButton(
                                onClick = {
                                    if (idx == p.correctIndex) {
                                        respondStatus = "happy"
                                        respondFeedback = "${p.speaker.displayName}: ${p.happyReplyEnglish}"
                                        soundEffects.playCorrect()
                                        triggerReaction(p.speaker, happy = true)
                                        speakLine(p.happyReplyGerman, p.speaker, p.happyReplyEnglish)
                                    } else {
                                        respondStatus = "sad"
                                        respondFeedback = p.sadHintEnglish
                                        soundEffects.playWrong()
                                        triggerReaction(p.speaker, happy = false)
                                    }
                                },
                                enabled = respondStatus != "happy",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("scene_respond_opt_$idx"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text(opt, maxLines = 1)
                            }
                        }

                        val currentRespondFeedback = respondFeedback
                        if (currentRespondFeedback != null) {
                            val ok = respondStatus == "happy"
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (ok) semantic.successContainer else MaterialTheme.colorScheme.errorContainer,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = currentRespondFeedback,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (ok) semantic.success else MaterialTheme.colorScheme.onErrorContainer,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }

                        if (respondStatus == "happy") {
                            Button(
                                onClick = {
                                    ttsManager.stop()
                                    speechRecognizer.reset()
                                    if (respondIndex < scene.respondPrompts.lastIndex) {
                                        respondIndex++
                                        respondStatus = null
                                        respondFeedback = null
                                        primaryMood = CharacterMood.IDLE
                                    } else {
                                        step = SceneStep.TEST
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("scene_respond_next_btn"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text(if (respondIndex < scene.respondPrompts.lastIndex) "Next Prompt" else "Start Short Test (70%)")
                            }
                        }
                    }

                    SceneStep.TEST -> {
                        val q = scene.testQuestions[testIndex]
                        Text(
                            text = "Question ${testIndex + 1} / ${scene.testQuestions.size} • Pass mark 70%",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(text = q.promptEnglish, style = MaterialTheme.typography.titleSmall)

                        if (q.audioGerman != null) {
                            CafeReplaySlowRow(
                                isSpeaking = isSpeaking,
                                normalLabel = "Listen",
                                onReplay = { speakLine(q.audioGerman, primarySp, "") },
                                onSlow = { speakLine(q.audioGerman, primarySp, "", slow = true) },
                                onStop = { ttsManager.stop() }
                            )
                        }

                        if (q.kind == CafeTestKind.SPEAK && q.targetSpeakGerman != null) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "Say: \"${q.targetSpeakGerman}\"",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                            Button(
                                onClick = { startSpeakingWithPermission() },
                                enabled = !testAnswered && speechState !is SpeechUiState.Listening,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("scene_test_mic_btn"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.Rounded.Mic, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(if (speechState is SpeechUiState.Listening) "Listening…" else "Hold & Speak German")
                            }
                            OutlinedButton(
                                onClick = {
                                    testSkippedSpeak++
                                    testAnswered = true
                                    testWasCorrect = true
                                    testFeedbackText = "Skipped with no penalty. ${q.explanationEnglish}"
                                },
                                enabled = !testAnswered,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("scene_test_skip_speak_btn"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("Skip Speaking (No Penalty)")
                            }
                        } else {
                            q.options.forEachIndexed { idx, opt ->
                                OutlinedButton(
                                    onClick = {
                                        testAnswered = true
                                        testGraded++
                                        val ok = idx == q.correctIndex
                                        testWasCorrect = ok
                                        if (ok) {
                                            testCorrect++
                                            testFeedbackText = "Correct! ${q.explanationEnglish}"
                                            soundEffects.playCorrect()
                                            triggerReaction(primarySp, happy = true)
                                        } else {
                                            val correctStr = q.options.getOrElse(q.correctIndex) { "" }
                                            testFeedbackText = "Not quite. ${q.explanationEnglish}"
                                            soundEffects.playWrong()
                                            triggerReaction(primarySp, happy = false)
                                            onRecordMistake(
                                                "${scene.id}_3d_${q.id}",
                                                "${scene.titleGerman} 3D",
                                                q.promptEnglish,
                                                correctStr,
                                                opt,
                                                q.explanationEnglish
                                            )
                                        }
                                    },
                                    enabled = !testAnswered,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("scene_test_opt_$idx"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Text(opt)
                                }
                            }
                        }

                        val currentTestFeedback = testFeedbackText
                        if (testAnswered && currentTestFeedback != null) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (testWasCorrect) semantic.successContainer
                                else MaterialTheme.colorScheme.errorContainer,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = currentTestFeedback,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (testWasCorrect) semantic.success
                                    else MaterialTheme.colorScheme.onErrorContainer,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                            Button(
                                onClick = {
                                    ttsManager.stop()
                                    speechRecognizer.reset()
                                    if (testIndex < scene.testQuestions.lastIndex) {
                                        testIndex++
                                        testAnswered = false
                                        testFeedbackText = null
                                    } else {
                                        val pct = if (testGraded > 0) (testCorrect * 100) / testGraded else 100
                                        if (pct >= 70 && !xpAwardedForRun) {
                                            xpAwardedForRun = true
                                            soundEffects.playCelebrate()
                                            triggerReaction(primarySp, happy = true, celebrate = true)
                                            triggerReaction(secondarySp, happy = true, celebrate = true)
                                            onAwardXp(50, "You passed ${scene.titleGerman} (3D)! +50 XP")
                                        } else if (pct < 70) {
                                            triggerReaction(primarySp, happy = false)
                                        }
                                        step = SceneStep.RESULT
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("scene_test_next_btn"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text(if (testIndex < scene.testQuestions.lastIndex) "Next Question" else "See Score")
                            }
                        }
                    }

                    SceneStep.RESULT -> {
                        val pct = if (testGraded > 0) (testCorrect * 100) / testGraded else 100
                        val passed = pct >= 70
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = if (passed) Icons.Rounded.EmojiEvents else Icons.Rounded.Refresh,
                                contentDescription = null,
                                tint = if (passed) semantic.success else MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(44.dp)
                            )
                            Text(
                                text = if (passed) "${scene.titleGerman} Passed! $pct%" else "Keep Practicing — $pct%",
                                style = MaterialTheme.typography.headlineSmall,
                                color = if (passed) semantic.success else MaterialTheme.colorScheme.onBackground,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "$testCorrect / $testGraded correct" +
                                    (if (testSkippedSpeak > 0) " • $testSkippedSpeak speaking skipped (no penalty)" else "") +
                                    (if (passed) " • +50 XP earned" else " • Pass mark is 70%"),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                            Button(
                                onClick = {
                                    ttsManager.stop()
                                    testIndex = 0
                                    testCorrect = 0
                                    testGraded = 0
                                    testSkippedSpeak = 0
                                    testAnswered = false
                                    testFeedbackText = null
                                    xpAwardedForRun = false
                                    primaryMood = CharacterMood.IDLE
                                    secondaryMood = CharacterMood.IDLE
                                    step = SceneStep.EXPLORE
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("scene_retry_btn"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text(if (passed) "Replay Scene" else "Try Again")
                            }
                            OutlinedButton(
                                onClick = {
                                    ttsManager.stop()
                                    speechRecognizer.destroy()
                                    onBack()
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("scene_done_back_btn"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("Back to Scenes")
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
        }
    }
}

@Composable
private fun ViewportPill(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    tag: String
) {
    Surface(
        shape = RoundedCornerShape(999.dp),
        color = Color(0xCC0F2A2E),
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .clickable(onClick = onClick)
            .testTag(tag)
    ) {
        Row(
            modifier = Modifier
                .height(48.dp)
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
            Text(label, style = MaterialTheme.typography.labelSmall, color = Color.White, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun CafeReplaySlowRow(
    isSpeaking: Boolean,
    normalLabel: String = "Replay",
    onReplay: () -> Unit,
    onSlow: () -> Unit,
    onStop: () -> Unit
) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        if (isSpeaking) {
            Button(
                onClick = onStop,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                modifier = Modifier.height(48.dp)
            ) {
                Icon(Icons.Rounded.Stop, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Stop")
            }
        } else {
            Button(
                onClick = onReplay,
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                modifier = Modifier.height(48.dp)
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(normalLabel)
            }
            OutlinedButton(
                onClick = onSlow,
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                modifier = Modifier.height(48.dp)
            ) {
                Icon(Icons.Rounded.SlowMotionVideo, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Slow")
            }
        }
    }
}

@Composable
private fun ObjectQuickButton(
    obj: CafeObjectItem,
    visited: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val semantic = LocalSemanticColors.current
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .testTag("scene_chip_${obj.id}"),
        shape = RoundedCornerShape(12.dp),
        color = if (visited) semantic.successContainer else MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            1.dp,
            if (visited) semantic.success.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Row(
            modifier = Modifier
                .height(48.dp)
                .padding(horizontal = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (visited) {
                Icon(
                    Icons.Rounded.CheckCircle,
                    contentDescription = "Explored",
                    tint = semantic.success,
                    modifier = Modifier.size(13.dp)
                )
                Spacer(modifier = Modifier.width(3.dp))
            }
            Text(
                text = obj.german,
                style = MaterialTheme.typography.labelSmall,
                maxLines = 1,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
