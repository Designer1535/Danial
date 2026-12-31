package com.example.ui.screens.unit

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.course.GrammarCard
import com.example.data.course.Speaker
import com.example.data.course.UnitLessonContent
import com.example.data.course.VocabWord
import com.example.data.course.WordGender
import com.example.ui.components.CharacterTipCard
import com.example.ui.components.SectionStatusHeaderCard
import com.example.ui.theme.LocalSemanticColors

@Composable
fun VocabSectionContent(
    lesson: UnitLessonContent,
    isCompleted: Boolean,
    onSpeak: (text: String, slow: Boolean) -> Unit,
    onCompleteSection: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionStatusHeaderCard(
                title = "Neue Wörter (Alfaaz)",
                subtitleRomanUrdu = "${lesson.vocab.size} zaroori alfaaz • Sunne ke liye speaker icon dabayein",
                isCompleted = isCompleted
            )
        }
        item {
            CharacterTipCard(
                speaker = lesson.introSpeaker,
                messageRomanUrdu = lesson.introMessageRomanUrdu
            )
        }
        items(lesson.vocab, key = { it.id }) { word ->
            VocabWordCard(word = word, onSpeak = onSpeak)
        }
        item {
            Spacer(modifier = Modifier.height(6.dp))
            Button(
                onClick = onCompleteSection,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("complete_vocab_btn"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (isCompleted) "Vocab Dobara Mukammal (+5 XP)" else "Words Mukammal — Grammar Par Jayein (+20 XP)")
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun VocabWordCard(
    word: VocabWord,
    onSpeak: (text: String, slow: Boolean) -> Unit
) {
    val semantic = LocalSemanticColors.current
    val genderColor = when (word.gender) {
        WordGender.DER -> semantic.derBlue
        WordGender.DIE -> semantic.dieRed
        WordGender.DAS -> semantic.dasGreen
        WordGender.NONE -> MaterialTheme.colorScheme.primary
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (word.gender != WordGender.NONE) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = genderColor.copy(alpha = 0.14f)
                            ) {
                                Text(
                                    text = word.gender.article,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = genderColor,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text(
                            text = word.german,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = buildString {
                            append(word.romanUrduMeaning)
                            if (word.plural.isNotBlank() && word.plural != "—") {
                                append("  •  Pl: ${word.plural}")
                            }
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = word.partOfSpeech,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.85f)
                    )
                }

                IconButton(
                    onClick = { onSpeak(word.displayWithArticle, false) },
                    modifier = Modifier.testTag("vocab_play_${word.id}")
                ) {
                    Icon(
                        Icons.Rounded.VolumeUp,
                        contentDescription = "${word.german} sunain",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(
                    onClick = { onSpeak(word.displayWithArticle, true) },
                    modifier = Modifier.testTag("vocab_slow_${word.id}")
                ) {
                    Icon(
                        Icons.Rounded.SlowMotionVideo,
                        contentDescription = "${word.german} ahista sunain",
                        tint = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(start = 12.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = word.exampleGerman,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = word.exampleRomanUrdu,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = { onSpeak(word.exampleGerman, false) }) {
                        Icon(
                            Icons.Rounded.VolumeUp,
                            contentDescription = "Jumla sunain",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            if (word.tipRomanUrdu.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Tip: ${word.tipRomanUrdu}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}

@Composable
fun GrammarSectionContent(
    lesson: UnitLessonContent,
    isCompleted: Boolean,
    onSpeak: (text: String, slow: Boolean) -> Unit,
    onCompleteSection: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionStatusHeaderCard(
                title = "Kurzgrammatik (Asaan Grammar)",
                subtitleRomanUrdu = lesson.summary.grammarFocus,
                isCompleted = isCompleted
            )
        }
        items(lesson.grammarCards, key = { it.id }) { card ->
            GrammarDetailCard(card = card, onSpeak = onSpeak)
        }
        item {
            Spacer(modifier = Modifier.height(4.dp))
            Button(
                onClick = onCompleteSection,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("complete_grammar_btn"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (isCompleted) "Grammar Dobara Mukammal (+5 XP)" else "Grammar Samajh Aa Gayi — Hören Par Jayein (+20 XP)")
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun GrammarDetailCard(
    card: GrammarCard,
    onSpeak: (text: String, slow: Boolean) -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = card.title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = card.summaryRomanUrdu,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = card.ruleFormula,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    card.tableRows.forEachIndexed { idx, (left, right) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = left,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.weight(0.42f)
                            )
                            Text(
                                text = right,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(0.58f)
                            )
                        }
                        if (idx < card.tableRows.lastIndex) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Misaalein (Sunain):",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
            card.examples.forEach { ex ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.background,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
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
                                text = "Focus: ${ex.highlightPart} • ${ex.romanUrdu}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = { onSpeak(ex.german, false) }) {
                            Icon(
                                Icons.Rounded.VolumeUp,
                                contentDescription = "Misaal sunain",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.65f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        Icons.Rounded.WarningAmber,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = card.commonMistakeRomanUrdu,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            CharacterTipCard(
                speaker = Speaker.SARA,
                messageRomanUrdu = card.teacherNoteRomanUrdu,
                label = "Sara ki Grammar Tip"
            )
        }
    }
}
