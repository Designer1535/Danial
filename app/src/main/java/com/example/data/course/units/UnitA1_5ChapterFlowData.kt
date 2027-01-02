package com.example.data.course.units

import com.example.data.course.ChapterFlowContent
import com.example.data.course.ChapterTestItem
import com.example.data.course.DialogueLine
import com.example.data.course.GrammarExample
import com.example.data.course.LearnWordSlide
import com.example.data.course.PracticeDrill
import com.example.data.course.ReLessonCard
import com.example.data.course.ShortGrammarTip
import com.example.data.course.Speaker
import com.example.data.course.WeakSkillTag
import com.example.data.course.WordGender
import com.example.data.course.WordVisualKey

object UnitA1_5ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A1_5",
        code = "A1-5",
        titleGerman = "Unterwegs in der Stadt",
        subtitleRomanUrdu = "Episode 4 (Nicos Weg style): Directions, U-Bahn/bus, days of the week & können",
        nextUnitTitle = "A2-1: Alltag & Tagesablauf",

        learnWords = listOf(
            LearnWordSlide(
                id = "a1_5_bahnhof",
                speaker = Speaker.OMAR,
                german = "Bahnhof",
                gender = WordGender.DER,
                plural = "Bahnhöfe",
                romanUrduMeaning = "train station",
                exampleGerman = "Entschuldigung, wie komme ich zum Bahnhof?",
                exampleRomanUrdu = "Excuse me, how do I get to the train station?",
                characterReactionRomanUrdu = "Omar: 'zum Bahnhof' is short for 'zu dem Bahnhof'!",
                visualKey = WordVisualKey.TRAIN_TRAVEL
            ),
            LearnWordSlide(
                id = "a1_5_haltestelle",
                speaker = Speaker.LENA,
                german = "Haltestelle",
                gender = WordGender.DIE,
                plural = "Haltestellen",
                romanUrduMeaning = "bus / tram stop",
                exampleGerman = "Die nächste Haltestelle ist gleich dort vorne.",
                exampleRomanUrdu = "The next bus stop is right up ahead.",
                characterReactionRomanUrdu = "Lena: Always press the 'Stop' button before your stop!",
                visualKey = WordVisualKey.MAP_COMPASS
            ),
            LearnWordSlide(
                id = "a1_5_richtungen",
                speaker = Speaker.SARA,
                german = "links / rechts / geradeaus",
                romanUrduMeaning = "left / right / straight ahead",
                exampleGerman = "Gehen Sie geradeaus und dann links.",
                exampleRomanUrdu = "Go straight ahead and then left.",
                characterReactionRomanUrdu = "Sara: 3 tiny words that save you in every German city!",
                visualKey = WordVisualKey.MAP_COMPASS
            ),
            LearnWordSlide(
                id = "a1_5_fahrkarte",
                speaker = Speaker.ALI,
                german = "Fahrkarte",
                gender = WordGender.DIE,
                plural = "Fahrkarten",
                romanUrduMeaning = "transit ticket",
                exampleGerman = "Wo kann ich eine Fahrkarte für die U-Bahn kaufen?",
                exampleRomanUrdu = "Where can I buy a subway ticket?",
                characterReactionRomanUrdu = "Ali: Remember to validate ('entwerten') paper tickets before boarding!",
                visualKey = WordVisualKey.TRAIN_TRAVEL
            ),
            LearnWordSlide(
                id = "a1_5_wochentage",
                speaker = Speaker.SARA,
                german = "Montag bis Sonntag",
                romanUrduMeaning = "days of the week (use 'am' before days: am Freitag)",
                exampleGerman = "Am Samstag fahren wir zusammen ins Zentrum.",
                exampleRomanUrdu = "On Saturday we are riding to the city center together.",
                characterReactionRomanUrdu = "Sara: Use 'am' for days, 'um' for clock times!",
                visualKey = WordVisualKey.ALARM_CLOCK
            ),
            LearnWordSlide(
                id = "a1_5_koennen",
                speaker = Speaker.BRUNO,
                german = "können",
                romanUrduMeaning = "can / to be able to (modal verb)",
                exampleGerman = "Können Sie mir bitte den Weg erklären?",
                exampleRomanUrdu = "Can you please explain the way to me?",
                characterReactionRomanUrdu = "Bruno: Brumm! Modal verb goes pos 2, second verb jumps to the END!",
                visualKey = WordVisualKey.BOOK_QUESTION
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a1_5_tip_koennen",
            speaker = Speaker.SARA,
            title = "Modal Verb 'können' & Directions",
            oneLineIdeaRomanUrdu = "With 'können', put 'kann / können' in Position 2 and send the main action verb to the very END!",
            formula = "Subjekt  +  kann / kannst / können (Pos 2)  +  ...  +  Infinitiv (END)",
            examples = listOf(
                GrammarExample("Ich kann Deutsch sprechen.", "kann (Pos 2) ... sprechen (END)", "I can speak German."),
                GrammarExample("Können Sie mir helfen?", "Polite question", "Can you help me?"),
                GrammarExample("Am Montag fahre ich Bus.", "am + day of week", "On Monday I take the bus."),
                GrammarExample("Gehen Sie geradeaus.", "Formal direction", "Go straight ahead.")
            ),
            commonMistakeRomanUrdu = "Never put two verbs together! Say 'Ich kann eine Fahrkarte kaufen' — NOT 'Ich kann kaufen eine Fahrkarte'."
        ),

        dialogueTitle = "Episode 4: Finding the Way to the City Center",
        dialogueLines = listOf(
            DialogueLine(Speaker.ALI, "Entschuldigung, können Sie mir helfen? Wo ist der Bahnhof?", "Excuse me, can you help me? Where is the train station?"),
            DialogueLine(Speaker.HERR_WEBER, "Sehr gern! Gehen Sie hier geradeaus und an der Ecke rechts.", "Gladly! Go straight ahead here and right at the corner."),
            DialogueLine(Speaker.ALI, "Ist es weit zu Fuß? Oder kann ich den Bus nehmen?", "Is it far on foot? Or can I take the bus?"),
            DialogueLine(Speaker.HERR_WEBER, "Sie können die U-Bahn nehmen. Die Haltestelle ist links.", "You can take the subway. The stop is on the left."),
            DialogueLine(Speaker.ALI, "Super! Wo kann ich eine Fahrkarte kaufen?", "Great! Where can I buy a ticket?"),
            DialogueLine(Speaker.LENA, "Am Automaten dort vorne! Am Wochenende gilt das Tagesticket.", "At the machine right ahead! On weekends the day ticket is great."),
            DialogueLine(Speaker.ALI, "Vielen Dank! Am Samstag komme ich wieder ins Zentrum.", "Many thanks! On Saturday I'm coming back to the center."),
            DialogueLine(Speaker.BRUNO, "Brumm! Und vergiss nicht, dein Ticket zu stempeln!", "Grumble! And don't forget to validate your ticket!")
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a1_5_p1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Gehen Sie hier geradeaus und dann an der Ecke rechts.",
                promptRomanUrdu = "Which directions did Herr Weber give?",
                options = listOf(
                    "Straight ahead, then right at the corner",
                    "Turn left immediately",
                    "Go back behind the station"
                ),
                correctIndex = 0,
                explanationRomanUrdu = "'geradeaus' = straight ahead; 'rechts' = right."
            ),
            PracticeDrill.MatchingPairs(
                id = "a1_5_p2",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.OMAR,
                promptRomanUrdu = "Match the city & transit words",
                pairs = listOf(
                    "der Bahnhof" to "train station",
                    "die Haltestelle" to "bus/tram stop",
                    "die Fahrkarte" to "ticket",
                    "geradeaus" to "straight ahead"
                ),
                explanationRomanUrdu = "Learn these four and you can navigate any German city!"
            ),
            PracticeDrill.TapTheWords(
                id = "a1_5_p3",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.BRUNO,
                promptRomanUrdu = "Build: 'I can buy a ticket.'",
                targetSentenceTokens = listOf("Ich", "kann", "eine", "Fahrkarte", "kaufen."),
                wordBank = listOf("kaufen.", "kann", "Fahrkarte", "Ich", "eine"),
                explanationRomanUrdu = "'kann' stays in Position 2 and 'kaufen' goes right to the END!"
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a1_5_p4",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Entschuldigung, können Sie mir bitte helfen?",
                romanUrduMeaning = "Excuse me, can you please help me?",
                tipRomanUrdu = "Round lips for 'ö' in 'können'."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a1_5_ta1",
                speaker = Speaker.LENA,
                audioGerman = "Am Samstag fahren wir mit der U-Bahn zum Bahnhof.",
                promptRomanUrdu = "When and how are they going to the station?",
                options = listOf("Saturday by subway", "Sunday by taxi", "Monday by bike"),
                correctIndex = 0,
                explanationRomanUrdu = "'Am Samstag' = on Saturday; 'mit der U-Bahn' = by subway."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a1_5_ta2",
                speaker = Speaker.OMAR,
                targetGerman = "Wie komme ich zum Bahnhof? Gehe ich links oder rechts?",
                romanUrduMeaning = "How do I get to the station? Do I go left or right?",
                pronunciationTip = "In 'rechts', 'ch' is soft because it follows 'e'."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a1_5_ta3",
                speaker = Speaker.SARA,
                passageGerman = "Der Bus kommt um 8:15 Uhr an der Haltestelle an. Du kannst die Fahrkarte direkt am Automaten kaufen.",
                promptRomanUrdu = "Where can you buy the ticket?",
                options = listOf("At the ticket machine", "Only from a friend", "At the hospital"),
                correctIndex = 0,
                explanationRomanUrdu = "'direkt am Automaten' = right at the machine."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a1_5_ta4",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Write 1 sentence using 'kann' or 'können' to ask for help or directions.",
                hintRomanUrdu = "Example: Können Sie mir helfen? / Ich kann den Bus nehmen.",
                requiredKeywordsAnyGroup = listOf(
                    listOf("kann", "können", "koennen"),
                    listOf("helfen", "nehmen", "kaufen", "fahren", "gehen", "sprechen")
                ),
                minWords = 4,
                sampleAnswerGerman = "Können Sie mir bitte helfen?",
                explanationRomanUrdu = "Keep the second verb at the very end of the sentence!"
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a1_5_tb1",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Die Haltestelle ist nicht weit — nur fünf Minuten geradeaus.",
                promptRomanUrdu = "How long does it take to walk to the stop?",
                options = listOf("5 minutes straight ahead", "20 minutes left", "1 hour by train"),
                correctIndex = 0,
                explanationRomanUrdu = "'nur fünf Minuten geradeaus' = only 5 minutes straight ahead."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a1_5_tb2",
                speaker = Speaker.ALI,
                targetGerman = "Ich kann eine Fahrkarte am Automaten kaufen.",
                romanUrduMeaning = "I can buy a ticket at the machine.",
                pronunciationTip = "Put 'kaufen' calmly at the end."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a1_5_tb3",
                speaker = Speaker.LENA,
                passageGerman = "Am Montag arbeitet Ali im Büro. Am Sonntag trifft er Freunde im Café.",
                promptRomanUrdu = "Which preposition is used before days of the week?",
                options = listOf("am", "um", "aus"),
                correctIndex = 0,
                explanationRomanUrdu = "Rule: 'am' + day (am Montag), 'um' + clock time (um acht Uhr)."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a1_5_tb4",
                speaker = Speaker.OMAR,
                promptRomanUrdu = "Write a short sentence with a day of the week ('am ...').",
                hintRomanUrdu = "Example: Am Samstag fahre ich ins Zentrum.",
                requiredKeywordsAnyGroup = listOf(
                    listOf("am"),
                    listOf("montag", "dienstag", "mittwoch", "donnerstag", "freitag", "samstag", "sonntag")
                ),
                minWords = 3,
                sampleAnswerGerman = "Am Samstag fahre ich nach Berlin.",
                explanationRomanUrdu = "All days of the week are capitalized and take 'am'."
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.OMAR,
                title = "City Directions Trio",
                explanationRomanUrdu = "Say them with hand gestures: links (left), rechts (right), geradeaus (straight).",
                newExamples = listOf(
                    GrammarExample("geradeaus → dann rechts", "Direction combo", "Straight ahead, then right")
                ),
                quickTipRomanUrdu = "Repeat them once while walking to lock them in!"
            ),
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Sentence Bracket With 'können'",
                explanationRomanUrdu = "Think of 'können' and the ending verb like opening and closing brackets.",
                newExamples = listOf(
                    GrammarExample("Ich [kann] heute den Bus [nehmen].", "Verb bracket", "I can take the bus today.")
                ),
                quickTipRomanUrdu = "Everything else fits neatly inside the bracket!"
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.LENA,
                title = "Catch 'am' vs 'um'",
                explanationRomanUrdu = "'am' introduces a day (am Montag); 'um' introduces a clock time (um acht Uhr).",
                newExamples = listOf(
                    GrammarExample("Am Freitag um neun Uhr.", "Day + time", "On Friday at 9:00.")
                ),
                quickTipRomanUrdu = "Listen for the very last word of a 'können' sentence too!"
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Polite Street Opener",
                explanationRomanUrdu = "Always start with 'Entschuldigung!' before asking a stranger for help.",
                newExamples = listOf(
                    GrammarExample("Entschuldigung, wo ist der Bahnhof?", "Polite street question", "Excuse me, where is the station?")
                ),
                quickTipRomanUrdu = "Practice Train Station in Speaking Studio next!"
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Read Signs Quickly",
                explanationRomanUrdu = "Look for: Ausgang (exit), Gleis (platform), Abfahrt (departure), Fahrkarten (tickets).",
                newExamples = listOf(
                    GrammarExample("Gleis 4 — Abfahrt 10:15", "Real train sign", "Platform 4 — Departure 10:15")
                ),
                quickTipRomanUrdu = "You are now ready to move up to A2!"
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Use 'koennen' Without Umlaut",
                explanationRomanUrdu = "Always capitalize nouns (Bahnhof, Fahrkarte, Samstag) and keep the verb at the end.",
                newExamples = listOf(
                    GrammarExample("Koennen Sie mir helfen?", "Accepted spelling", "Can you help me?")
                ),
                quickTipRomanUrdu = "Congratulations — completing A1-5 unlocks your full A2 journey!"
            )
        )
    )
}
