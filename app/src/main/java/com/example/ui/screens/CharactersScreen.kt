package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.R
import com.example.audio.GermanTtsManager
import com.example.audio.VoiceSource
import com.example.data.course.Speaker
import com.example.ui.components.CharacterMood
import com.example.ui.components.LivingCharacterAvatar
import com.example.ui.components.speakerAccentColor
import com.example.ui.theme.LocalSemanticColors

private data class CharacterBio(
    val speaker: Speaker,
    val sampleGerman: String,
    val sampleEnglish: String,
    val personality: String,
    val modelTag: String
)

private val characterBios = listOf(
    CharacterBio(
        speaker = Speaker.SARA,
        sampleGerman = "Hallo! Ich bin Sara, deine Deutschlehrerin. Lass uns zusammen lernen!",
        sampleEnglish = "Hello! I am Sara, your German teacher. Let's learn together!",
        personality = "Warm, patient teacher who guides grammar and lessons.",
        modelTag = "Human • Built-in 3D + 2D"
    ),
    CharacterBio(
        speaker = Speaker.ALI,
        sampleGerman = "Guten Morgen! Ich bin Ali und ich wohne jetzt in Berlin.",
        sampleEnglish = "Good morning! I am Ali and I live in Berlin now.",
        personality = "Friendly learner practicing daily German and Ausbildung life.",
        modelTag = "Human • Built-in 3D + 2D"
    ),
    CharacterBio(
        speaker = Speaker.HERR_WEBER,
        sampleGerman = "Willkommen im Büro! Schön, dass Sie pünktlich sind.",
        sampleEnglish = "Welcome to the office! Nice that you are on time.",
        personality = "Formal manager for work emails, interviews and polite 'Sie'.",
        modelTag = "Human • Built-in 3D + 2D"
    ),
    CharacterBio(
        speaker = Speaker.LENA,
        sampleGerman = "Hallo! Ich bin Lena. Möchtest du einen Kaffee oder ein Stück Kuchen?",
        sampleEnglish = "Hello! I am Lena. Would you like a coffee or a slice of cake?",
        personality = "Bright barista from the café scene for ordering and small talk.",
        modelTag = "Human • Built-in 3D + 2D"
    ),
    CharacterBio(
        speaker = Speaker.OMAR,
        sampleGerman = "Hey, ich bin Omar aus der Werkstatt. Lass uns das Auto zusammen prüfen!",
        sampleEnglish = "Hey, I am Omar from the workshop. Let's check the car together!",
        personality = "Calm mechanic for practical tools, directions and Ausbildung.",
        modelTag = "Human • Built-in 3D + 2D"
    ),
    CharacterBio(
        speaker = Speaker.BRUNO,
        sampleGerman = "Brumm! Ich bin Bruno. Pass gut auf der, die und das auf — aber keine Sorge, du schaffst das!",
        sampleEnglish = "Grumble! I am Bruno. Watch out for der, die, and das — don't worry, you've got this!",
        personality = "Grumpy-but-kind bear who coaches tough articles and mistakes.",
        modelTag = "Bear • Built-in 3D + 2D"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersScreen(
    ttsManager: GermanTtsManager,
    onOpen3dStage: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val activeSpeaker by ttsManager.activeSpeaker.collectAsStateWithLifecycle()
    val isSpeaking by ttsManager.isSpeaking.collectAsStateWithLifecycle()
    val voiceSource by ttsManager.voiceSource.collectAsStateWithLifecycle()
    var previewMood by remember { mutableStateOf(CharacterMood.IDLE) }

    val falcoPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.ic_falcon_mascot)
    } else null

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("characters_back_btn")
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
                            text = "Falcon Deutsch Cast",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "6 Characters + Falco • Voices & Emotions",
                            style = MaterialTheme.typography.bodySmall,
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
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 660.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Falco Mascot Card
                item(key = "falco_card") {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                        ),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            AsyncImage(
                                model = R.drawable.ic_falcon_mascot,
                                contentDescription = "Falco the falcon mascot",
                                placeholder = falcoPainter,
                                error = falcoPainter,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(CircleShape)
                            )
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Falco — Your Mascot",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Original playful cartoon falcon who cheers your streak, guides A1-0, and greets you every day.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                // Live Emotion Tester Bar
                item(key = "emotion_tester") {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Test Character Emotions & Blinking",
                            style = MaterialTheme.typography.labelLarge
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(
                                CharacterMood.IDLE to "Idle",
                                CharacterMood.SPEAKING to "Talking",
                                CharacterMood.HAPPY to "Happy",
                                CharacterMood.THINKING to "Thinking",
                                CharacterMood.SAD to "Sad",
                                CharacterMood.CELEBRATING to "Celebrating"
                            ).forEach { (mood, label) ->
                                FilterChip(
                                    selected = previewMood == mood,
                                    onClick = { previewMood = mood },
                                    label = { Text(label) },
                                    modifier = Modifier.testTag("emotion_chip_${mood.name}")
                                )
                            }
                        }
                    }
                }

                // 6 Characters list
                items(characterBios, key = { it.speaker.name }) { bio ->
                    val speakingThis = isSpeaking && activeSpeaker == bio.speaker
                    val moodToShow = when {
                        speakingThis && voiceSource == VoiceSource.LOADING_CLOUD -> CharacterMood.THINKING
                        speakingThis -> CharacterMood.SPEAKING
                        else -> previewMood
                    }
                    CharacterShowcaseCard(
                        bio = bio,
                        mood = moodToShow,
                        isSpeakingThis = speakingThis,
                        voiceSource = if (speakingThis) voiceSource else VoiceSource.IDLE,
                        onPlay = { slow ->
                            ttsManager.speak(bio.sampleGerman, speaker = bio.speaker, slow = slow)
                        },
                        onStop = { ttsManager.stop() }
                    )
                }

                // Honest VRM & 3D Scene note
                item(key = "vrm_note") {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                        ),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.Info,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "About 3D Models & VRM Support",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = "All 6 characters (including Bruno the bear) now have built-in articulated 3D models with blinking, lip-sync, breathing, and gestures inside the Android app's Three.js stage. Custom uploaded @pixiv/three-vrm files are not yet supported in this native Android build.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            OutlinedButton(
                                onClick = onOpen3dStage,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("characters_open_3d_btn"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("Preview Characters in 3D Café")
                            }
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun CharacterShowcaseCard(
    bio: CharacterBio,
    mood: CharacterMood,
    isSpeakingThis: Boolean,
    voiceSource: VoiceSource,
    onPlay: (slow: Boolean) -> Unit,
    onStop: () -> Unit
) {
    val accent = speakerAccentColor(bio.speaker)
    val semantic = LocalSemanticColors.current

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (isSpeakingThis) 2.dp else 1.dp,
            color = if (isSpeakingThis) accent else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LivingCharacterAvatar(
                    speaker = bio.speaker,
                    size = 64.dp,
                    mood = mood,
                    onClick = { if (isSpeakingThis) onStop() else onPlay(false) }
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = bio.speaker.displayName,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = accent.copy(alpha = 0.14f)
                        ) {
                            Text(
                                text = bio.speaker.geminiVoiceName,
                                style = MaterialTheme.typography.labelSmall,
                                color = accent,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Text(
                        text = "${bio.speaker.roleRomanUrdu} • ${bio.speaker.voiceProfile}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = bio.personality,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = "“${bio.sampleGerman}”",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = bio.sampleEnglish,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (isSpeakingThis) {
                    Button(
                        onClick = onStop,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("char_stop_${bio.speaker.name}"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Rounded.Stop, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            when (voiceSource) {
                                VoiceSource.LOADING_CLOUD -> "Loading HD…"
                                VoiceSource.GEMINI_LIVE -> "Stop (Gemini HD)"
                                VoiceSource.GEMINI_CACHED -> "Stop (Cached HD)"
                                VoiceSource.DEVICE_FALLBACK -> "Stop (Phone TTS)"
                                VoiceSource.IDLE -> "Stop"
                            }
                        )
                    }
                } else {
                    Button(
                        onClick = { onPlay(false) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("char_play_${bio.speaker.name}"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Listen")
                    }
                    OutlinedButton(
                        onClick = { onPlay(true) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("char_slow_${bio.speaker.name}"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Rounded.SlowMotionVideo, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Slow")
                    }
                }
            }

            Text(
                text = bio.modelTag,
                style = MaterialTheme.typography.labelSmall,
                color = semantic.success
            )
        }
    }
}
