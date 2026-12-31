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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.course.Speaker
import com.example.ui.components.CharacterAvatar
import com.example.ui.components.CharacterTipCard

private data class RolePlayScenarioPreview(
    val titleGerman: String,
    val titleRomanUrdu: String,
    val speaker: Speaker,
    val levelTag: String
)

@Composable
fun RoadmapPreviewScreen(
    onOpenA2Unit: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scenarios = listOf(
        RolePlayScenarioPreview(
            titleGerman = "Beim Arzt",
            titleRomanUrdu = "Doctor se appointment, dard aur dawai ki baat (Phase 4)",
            speaker = Speaker.SARA,
            levelTag = "A2–B1"
        ),
        RolePlayScenarioPreview(
            titleGerman = "Im Supermarkt / Geschäft",
            titleRomanUrdu = "Cheezein kharidna, price aur reklamation (Phase 4)",
            speaker = Speaker.ALI,
            levelTag = "A2–B1"
        ),
        RolePlayScenarioPreview(
            titleGerman = "Vorstellungsgespräch",
            titleRomanUrdu = "Herr Weber ke saath job interview aur naram corrections (Phase 4)",
            speaker = Speaker.HERR_WEBER,
            levelTag = "B1"
        )
    )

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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "AI Role-Play & Mock Exams",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(6.dp))
                CharacterTipCard(
                    speaker = Speaker.SARA,
                    messageRomanUrdu = "Gemini AI Logic ab setup ho chuka hai! Aapke phased plan ke mutabiq live AI role-play Phase 4 mein aur timed Goethe B1 mock tests Phase 5 mein shamil honge. Abhi Phase 1 mein aap A2-1 mukammal kar sakte hain."
                )
            }

            items(scenarios) { scenario ->
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CharacterAvatar(speaker = scenario.speaker, size = 50.dp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = scenario.titleGerman,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Surface(
                                    shape = RoundedCornerShape(999.dp),
                                    color = MaterialTheme.colorScheme.secondaryContainer
                                ) {
                                    Text(
                                        text = scenario.levelTag,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = scenario.titleRomanUrdu,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(4.dp))
                Button(
                    onClick = onOpenA2Unit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text("Abhi A2-1 Unit Karein")
                }
            }
        }
    }
}
