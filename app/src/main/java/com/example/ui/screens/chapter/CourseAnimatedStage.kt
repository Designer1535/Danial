package com.example.ui.screens.chapter

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.course.DialogueLine
import com.example.data.course.Speaker
import com.example.ui.components.CharacterMood
import com.example.ui.components.LivingCharacterAvatar
import com.example.ui.screens.cafe.Cafe3dController
import com.example.ui.screens.cafe.Cafe3dWebView

private fun themeForUnit(unitId: String): Pair<String, String> = when (unitId) {
    "A2_5", "B1_4", "B2_1" -> "office" to "BÜRO & BERUF"
    "A2_4" -> "clinic" to "BEIM ARZT"
    "A2_6", "A2_3" -> "travel" to "REISEN & STADT"
    "A2_1", "A2_2", "A1_1" -> "home" to "ALLTAG & WOHNEN"
    "A2_7", "B1_3" -> "cafe" to "TREFFEN & CAFÉ"
    else -> "office" to "DEUTSCH KURS"
}

private fun speakerTo3dId(speaker: Speaker?): String? = when (speaker) {
    Speaker.SARA -> "sara"
    Speaker.ALI -> "ali"
    Speaker.HERR_WEBER -> "weber"
    Speaker.LENA -> "lena"
    Speaker.OMAR -> "omar"
    Speaker.BRUNO -> "bruno"
    null -> null
}

/**
 * Reusable live animated stage embedded inside every course chapter's dialogue lesson.
 * Displays the articulated 3D scene themed for the chapter (with real lip-sync, eye contact,
 * elbow gestures, breathing, and listening nods) and automatically falls back to an animated
 * 2D character stage if the user toggles 2D mode or WebGL restarts.
 */
@Composable
fun CourseAnimatedStage(
    unitId: String,
    chapterTitle: String,
    dialogueLines: List<DialogueLine>,
    isSpeaking: Boolean,
    activeSpeaker: Speaker?,
    activeSubtitleGerman: String?,
    onCharacterTapped: (Speaker) -> Unit,
    modifier: Modifier = Modifier
) {
    val controller = remember { Cafe3dController() }
    val (themeId, defaultSign) = remember(unitId) { themeForUnit(unitId) }
    val castSpeakers = remember(dialogueLines) {
        val list = dialogueLines.map { it.speaker }.distinct()
        if (list.isEmpty()) listOf(Speaker.SARA, Speaker.ALI) else list
    }
    val cast3dIds = remember(castSpeakers) {
        castSpeakers.mapNotNull { speakerTo3dId(it) }.ifEmpty { listOf("sara", "ali") }
    }

    var use2dMode by rememberSaveable(unitId) { mutableStateOf(false) }
    var stageReady by remember { mutableStateOf(false) }
    var webGlNote by rememberSaveable(unitId) { mutableStateOf<String?>(null) }

    // Apply theme & cast once 3D scene is ready
    LaunchedEffect(stageReady, themeId, cast3dIds, use2dMode) {
        if (stageReady && !use2dMode) {
            controller.setTheme(themeId, defaultSign)
            controller.setCast(cast3dIds)
        }
    }

    // Sync speaking speaker -> 3D mouth lip-sync, gaze, and listening nods!
    LaunchedEffect(isSpeaking, activeSpeaker, stageReady, use2dMode) {
        if (stageReady && !use2dMode) {
            val spId = if (isSpeaking) speakerTo3dId(activeSpeaker) else null
            controller.setTalking(spId, isSpeaking && spId != null)
        }
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(215.dp),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            if (use2dMode) {
                AnimatedCourse2dStage(
                    cast = castSpeakers,
                    isSpeaking = isSpeaking,
                    activeSpeaker = activeSpeaker,
                    sceneTitle = chapterTitle,
                    onCharacterTapped = onCharacterTapped,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Cafe3dWebView(
                    controller = controller,
                    onObjectTapped = { _ ->
                        val firstId = cast3dIds.firstOrNull() ?: "sara"
                        controller.setCharacterAnim(firstId, "wave")
                    },
                    onCharacterTapped = { charId ->
                        val sp = when (charId) {
                            "ali" -> Speaker.ALI
                            "weber" -> Speaker.HERR_WEBER
                            "lena" -> Speaker.LENA
                            "omar" -> Speaker.OMAR
                            "bruno" -> Speaker.BRUNO
                            else -> Speaker.SARA
                        }
                        onCharacterTapped(sp)
                    },
                    onSceneReady = {
                        stageReady = true
                        controller.setTheme(themeId, defaultSign)
                        controller.setCast(cast3dIds)
                    },
                    onWebGlError = { msg ->
                        webGlNote = msg
                        use2dMode = true
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }

            // Compact top-right 3D/2D & Reset controls (48dp touch targets)
            Row(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = Color(0xCC0F2A2E),
                    modifier = Modifier
                        .clip(RoundedCornerShape(999.dp))
                        .clickable {
                            use2dMode = !use2dMode
                            if (!use2dMode) {
                                webGlNote = null
                                stageReady = false
                            }
                        }
                        .testTag("course_stage_toggle_2d")
                ) {
                    Row(
                        modifier = Modifier
                            .height(48.dp)
                            .padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ViewInAr,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (use2dMode) "3D View" else "2D View",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White
                        )
                    }
                }
                if (!use2dMode) {
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = Color(0xCC0F2A2E)
                    ) {
                        IconButton(onClick = { controller.resetCamera() }) {
                            Icon(
                                imageVector = Icons.Rounded.RestartAlt,
                                contentDescription = "Reset 3D view",
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            // Subtle live caption bar while audio plays
            if (!activeSubtitleGerman.isNullOrBlank() && isSpeaking) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xD60F2A2E),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = "${activeSpeaker?.displayName ?: "Speaker"}: $activeSubtitleGerman",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        maxLines = 2,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            } else if (webGlNote != null && use2dMode) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = Color(0xCC0F2A2E),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 8.dp)
                ) {
                    Text(
                        text = "Switched to 2D animation mode",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun AnimatedCourse2dStage(
    cast: List<Speaker>,
    isSpeaking: Boolean,
    activeSpeaker: Speaker?,
    sceneTitle: String,
    onCharacterTapped: (Speaker) -> Unit,
    modifier: Modifier = Modifier
) {
    val brush = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
        )
    )
    Column(
        modifier = modifier
            .background(brush)
            .padding(horizontal = 14.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Surface(
            shape = RoundedCornerShape(999.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
        ) {
            Text(
                text = sceneTitle,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            cast.forEach { sp ->
                val mood = when {
                    isSpeaking && activeSpeaker == sp -> CharacterMood.SPEAKING
                    isSpeaking && activeSpeaker != null -> CharacterMood.IDLE
                    else -> CharacterMood.IDLE
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    LivingCharacterAvatar(
                        speaker = sp,
                        size = 64.dp,
                        mood = mood,
                        onClick = { onCharacterTapped(sp) }
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = sp.displayName,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
