package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.course.Speaker
import com.example.data.local.ReviewItemEntity
import com.example.ui.MainUiState
import com.example.ui.components.CharacterTipCard
import com.example.ui.theme.LocalSemanticColors

@Composable
fun ReviewScreen(
    uiState: MainUiState,
    onGradeItem: (itemKey: String, remembered: Boolean) -> Unit,
    onOpenA2Unit: () -> Unit,
    modifier: Modifier = Modifier
) {
    val dueItems = uiState.dueReviewItems
    val totalQueued = uiState.reviewItems.size
    var revealAnswer by remember(dueItems.firstOrNull()?.itemKey) { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(
                    text = "Spaced Repetition Revision",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Jo sawal ghalat hote hain woh yahan khud aa jate hain. Box 1 → 2 → 3 → Yaad!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    SummaryMiniCard(
                        label = "Abhi Dohrayein",
                        value = "${dueItems.size}",
                        highlight = dueItems.isNotEmpty(),
                        modifier = Modifier.weight(1f)
                    )
                    SummaryMiniCard(
                        label = "Total Queue",
                        value = "$totalQueued",
                        highlight = false,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            if (dueItems.isEmpty()) {
                item {
                    CharacterTipCard(
                        speaker = Speaker.SARA,
                        messageRomanUrdu = if (totalQueued == 0) {
                            "Shabash! Abhi koi ghalat sawal queue mein nahi hai. A2-1 ka Hören, Lesen ya Unit Test karein — ghalat jawabaat yahan khud review ke liye aa jayenge."
                        } else {
                            "Bohat khoob! Aaj ke sab due cards mukammal ho chuke hain. Baqi sawal agle interval par wapas aayenge."
                        }
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = onOpenA2Unit,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("review_open_unit_btn")
                    ) {
                        Text("A2-1 Practice Kholen")
                    }
                }
            } else {
                val activeCard = dueItems.first()
                item(key = activeCard.itemKey) {
                    ReviewFlashcard(
                        item = activeCard,
                        revealed = revealAnswer,
                        onReveal = { revealAnswer = true },
                        onRemembered = {
                            revealAnswer = false
                            onGradeItem(activeCard.itemKey, true)
                        },
                        onRetryAgain = {
                            revealAnswer = false
                            onGradeItem(activeCard.itemKey, false)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun SummaryMiniCard(
    label: String,
    value: String,
    highlight: Boolean,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = if (highlight) {
            MaterialTheme.colorScheme.secondaryContainer
        } else {
            MaterialTheme.colorScheme.surface
        },
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = if (highlight) {
                    MaterialTheme.colorScheme.onSecondaryContainer
                } else {
                    MaterialTheme.colorScheme.onSurface
                }
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ReviewFlashcard(
    item: ReviewItemEntity,
    revealed: Boolean,
    onReveal: () -> Unit,
    onRemembered: () -> Unit,
    onRetryAgain: () -> Unit
) {
    val semantic = LocalSemanticColors.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("review_flashcard"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "${item.unitId.replace("_", "-")} • ${item.category}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = "Box ${item.box}/3 • ${item.wrongCount}x ghalat",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = item.prompt,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (item.hintRomanUrdu.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = item.hintRomanUrdu,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(18.dp))
            if (!revealed) {
                Button(
                    onClick = onReveal,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("review_reveal_btn")
                ) {
                    Icon(Icons.Rounded.Visibility, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Jawab Dekhein")
                }
            } else {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = semantic.successContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "Sahih Jawab:",
                            style = MaterialTheme.typography.labelSmall,
                            color = semantic.success
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = item.correctAnswer,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = item.explanationRomanUrdu,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onRetryAgain,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("review_again_btn")
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Dobara")
                    }
                    Button(
                        onClick = onRemembered,
                        colors = ButtonDefaults.buttonColors(containerColor = semantic.success),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("review_remembered_btn")
                    ) {
                        Icon(Icons.Rounded.Check, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Yaad Raha")
                    }
                }
            }
        }
    }
}
