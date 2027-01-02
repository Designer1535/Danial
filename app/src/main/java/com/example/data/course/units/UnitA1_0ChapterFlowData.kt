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

object UnitA1_0ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A1_0",
        code = "A1-0",
        titleGerman = "Alphabet, Laute & Hallo!",
        subtitleRomanUrdu = "Start from zero: German sounds, greetings and numbers 1–10 (short, slow & easy)",
        nextUnitTitle = "A1-1: Grundlagen & Alltag",

        learnWords = listOf(
            LearnWordSlide(
                id = "a1_0_hallo",
                speaker = Speaker.SARA,
                german = "Hallo!",
                romanUrduMeaning = "Hello! (friendly)",
                exampleGerman = "Hallo! Ich bin Sara.",
                exampleRomanUrdu = "Hello! I am Sara.",
                characterReactionRomanUrdu = "Falco: Your very first German word — easy and friendly!",
                visualKey = WordVisualKey.BOOK_QUESTION
            ),
            LearnWordSlide(
                id = "a1_0_guten_morgen",
                speaker = Speaker.ALI,
                german = "Guten Morgen",
                romanUrduMeaning = "Good morning",
                exampleGerman = "Guten Morgen! Wie geht es dir?",
                exampleRomanUrdu = "Good morning! How are you?",
                characterReactionRomanUrdu = "Sara: Say this before 11 AM. Listen to the soft 'g' sound.",
                visualKey = WordVisualKey.ALARM_CLOCK
            ),
            LearnWordSlide(
                id = "a1_0_tschuess",
                speaker = Speaker.LENA,
                german = "Tschüss!",
                romanUrduMeaning = "Bye! (informal)",
                exampleGerman = "Danke und tschüss! Bis morgen!",
                exampleRomanUrdu = "Thanks and bye! See you tomorrow!",
                characterReactionRomanUrdu = "Sara: The 'tsch' sounds like 'ch' in 'chair', and 'ü' has rounded lips.",
                visualKey = WordVisualKey.HOME_KEY
            ),
            LearnWordSlide(
                id = "a1_0_danke_bitte",
                speaker = Speaker.SARA,
                german = "Danke / Bitte",
                romanUrduMeaning = "Thank you / Please (or You're welcome)",
                exampleGerman = "Einen Kaffee, bitte! — Danke schön!",
                exampleRomanUrdu = "One coffee, please! — Thank you very much!",
                characterReactionRomanUrdu = "Lena: Use 'Bitte' and 'Danke' everywhere in Germany!",
                visualKey = WordVisualKey.COFFEE_BREAKFAST
            ),
            LearnWordSlide(
                id = "a1_0_umlauts",
                speaker = Speaker.SARA,
                german = "ä, ö, ü & ß",
                romanUrduMeaning = "4 special German letters (umlauts + sharp S)",
                exampleGerman = "Straße (street), Tür (door), schön (nice), Äpfel (apples).",
                exampleRomanUrdu = "Street, door, nice, apples.",
                characterReactionRomanUrdu = "Falco: 'ß' is always pronounced like a sharp double 'ss'!",
                visualKey = WordVisualKey.BOOK_QUESTION
            ),
            LearnWordSlide(
                id = "a1_0_zahlen",
                speaker = Speaker.ALI,
                german = "eins, zwei, drei",
                romanUrduMeaning = "1, 2, 3 (and 4 vier, 5 fünf, 6 sechs, 7 sieben, 8 acht, 9 neun, 10 zehn)",
                exampleGerman = "Ich zähle langsam: eins, zwei, drei, vier, fünf!",
                exampleRomanUrdu = "I count slowly: one, two, three, four, five!",
                characterReactionRomanUrdu = "Sara: Practice slowly — 'z' in zwei/zehn sounds like 'ts'!",
                visualKey = WordVisualKey.PUNCTUAL_WATCH
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a1_0_tip_sounds",
            speaker = Speaker.SARA,
            title = "German Alphabet & Sound Secrets",
            oneLineIdeaRomanUrdu = "German spelling matches pronunciation! Once you learn 5 key letter combos, you can read almost any word slowly.",
            formula = "ei = 'eye'  •  ie = 'ee'  •  sch = 'sh'  •  w = 'v'  •  z = 'ts'",
            examples = listOf(
                GrammarExample("eins, zwei, drei", "ei = 'eye'", "one, two, three"),
                GrammarExample("sieben, wie", "ie = 'ee'", "seven, how"),
                GrammarExample("Schule, tschüss", "sch = 'sh'", "school, bye"),
                GrammarExample("Wasser, wir", "w = 'v'", "water, we")
            ),
            commonMistakeRomanUrdu = "Do not mix 'ei' and 'ie'! In 'zwei', the second letter is 'i' so say 'eye' (tz-vye). In 'sieben', say 'ee' (zee-ben)."
        ),

        dialogueTitle = "First Hello — Slow & Simple",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Hallo! Guten Morgen!",
                romanUrdu = "Hello! Good morning!"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Guten Morgen! Ich bin Ali.",
                romanUrdu = "Good morning! I am Ali."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Schön, Ali! Danke und bis morgen!",
                romanUrdu = "Nice, Ali! Thank you and see you tomorrow!"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Bitte! Tschüss!",
                romanUrdu = "You're welcome! Bye!"
            ),
            DialogueLine(
                speaker = Speaker.BRUNO,
                german = "Brumm! Sehr gut, Ali! Eins, zwei, drei — weiter so!",
                romanUrdu = "Grumble! Very good, Ali! One, two, three — keep going!"
            )
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a1_0_p1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.SARA,
                audioGerman = "Guten Morgen! Danke schön!",
                promptRomanUrdu = "What did Sara say?",
                options = listOf(
                    "Good morning! Thank you very much!",
                    "Good night! Bye!",
                    "One coffee, please!"
                ),
                correctIndex = 0,
                explanationRomanUrdu = "'Guten Morgen' = Good morning, and 'Danke schön' = Thank you very much."
            ),
            PracticeDrill.MatchingPairs(
                id = "a1_0_p2",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                promptRomanUrdu = "Match the German greeting or number with English",
                pairs = listOf(
                    "Hallo" to "Hello",
                    "Tschüss" to "Bye",
                    "drei" to "3 (three)",
                    "zehn" to "10 (ten)"
                ),
                explanationRomanUrdu = "Remember: 'z' in 'zehn' sounds like 'ts' (tsayn)."
            ),
            PracticeDrill.TapTheWords(
                id = "a1_0_p3",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Build: 'Hello! I am Ali.'",
                targetSentenceTokens = listOf("Hallo!", "Ich", "bin", "Ali."),
                wordBank = listOf("bin", "Hallo!", "Ali.", "Tschüss", "Ich"),
                explanationRomanUrdu = "Simple starter sentence: 'Ich bin' + your name."
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a1_0_p4",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.SARA,
                targetGerman = "Hallo! Guten Morgen! Eins, zwei, drei.",
                romanUrduMeaning = "Hello! Good morning! One, two, three.",
                tipRomanUrdu = "Speak slowly. Say 'ei' like 'eye' in eins, zwei, drei."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a1_0_ta1",
                speaker = Speaker.SARA,
                audioGerman = "Eins, zwei, drei, vier, fünf.",
                promptRomanUrdu = "Which numbers did you hear?",
                options = listOf("1, 2, 3, 4, 5", "6, 7, 8, 9, 10", "1, 3, 5, 7, 9"),
                correctIndex = 0,
                explanationRomanUrdu = "eins (1), zwei (2), drei (3), vier (4), fünf (5)."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a1_0_ta2",
                speaker = Speaker.ALI,
                targetGerman = "Hallo, ich bin Ali. Danke und tschüss!",
                romanUrduMeaning = "Hello, I am Ali. Thanks and bye!",
                pronunciationTip = "Speak calmly and clearly. 'tsch' sounds like 'ch'."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a1_0_ta3",
                speaker = Speaker.SARA,
                passageGerman = "Guten Morgen! Ich bin Lena. Einen Tee, bitte! Danke schön!",
                promptRomanUrdu = "What is Lena asking for?",
                options = listOf("A tea", "A book", "A bus ticket"),
                correctIndex = 0,
                explanationRomanUrdu = "'Einen Tee, bitte!' means 'One tea, please!'"
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a1_0_ta4",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Write a 3-word (or longer) German hello with your name.",
                hintRomanUrdu = "Example pattern: Hallo, ich bin ...",
                requiredKeywordsAnyGroup = listOf(
                    listOf("hallo", "guten"),
                    listOf("ich"),
                    listOf("bin", "heiße", "heisse")
                ),
                minWords = 3,
                sampleAnswerGerman = "Hallo, ich bin Danial.",
                explanationRomanUrdu = "Use 'Hallo' or 'Guten Morgen' + 'ich bin' / 'ich heiße'."
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a1_0_tb1",
                speaker = Speaker.LENA,
                audioGerman = "Sieben, acht, neun, zehn. Tschüss!",
                promptRomanUrdu = "Which numbers and word did Lena say?",
                options = listOf("7, 8, 9, 10 and Bye", "1, 2, 3, 4 and Hello", "5, 6, 7, 8 and Thanks"),
                correctIndex = 0,
                explanationRomanUrdu = "sieben (7), acht (8), neun (9), zehn (10), Tschüss (Bye)."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a1_0_tb2",
                speaker = Speaker.SARA,
                targetGerman = "Guten Morgen! Danke schön und bitte!",
                romanUrduMeaning = "Good morning! Thank you very much and please!",
                pronunciationTip = "Round your lips gently for the 'ö' in 'schön'."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a1_0_tb3",
                speaker = Speaker.ALI,
                passageGerman = "In German, 'ei' sounds like 'eye' (zwei = 2), and 'ie' sounds like 'ee' (sieben = 7).",
                promptRomanUrdu = "Which word has the long 'ee' sound?",
                options = listOf("sieben", "zwei", "drei"),
                correctIndex = 0,
                explanationRomanUrdu = "'ie' in 'sieben' makes the long 'ee' sound."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a1_0_tb4",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Write a polite thank-you and goodbye in German.",
                hintRomanUrdu = "Use 'Danke' and 'Tschüss' or 'Bitte'.",
                requiredKeywordsAnyGroup = listOf(
                    listOf("danke"),
                    listOf("tschüss", "tschuess", "bitte", "morgen")
                ),
                minWords = 2,
                sampleAnswerGerman = "Danke schön, tschüss!",
                explanationRomanUrdu = "Combining 'Danke' with 'Tschüss!' is polite and natural."
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                title = "Quick Refresh: First 5 Greetings & Numbers",
                explanationRomanUrdu = "Say each word slowly out loud once: Hallo (Hello), Guten Morgen (Good morning), Danke (Thanks), Bitte (Please), Tschüss (Bye).",
                newExamples = listOf(
                    GrammarExample("eins (1) • zwei (2) • drei (3)", "Count on fingers", "1, 2, 3"),
                    GrammarExample("sieben (7) • zehn (10)", "Remember: ie='ee', z='ts'", "7, 10")
                ),
                quickTipRomanUrdu = "Say 'Tschüss' to friends and 'Auf Wiedersehen' to teachers or bosses."
            ),
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Quick Refresh: German Sound Rules",
                explanationRomanUrdu = "German has simple reading rules that almost never break.",
                newExamples = listOf(
                    GrammarExample("zwei, drei", "ei = 'eye'", "two, three"),
                    GrammarExample("sieben, wie", "ie = 'ee'", "seven, how"),
                    GrammarExample("Straße", "ß = sharp 'ss'", "street")
                ),
                quickTipRomanUrdu = "Always check the second letter in 'ei' vs 'ie'!"
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.LENA,
                title = "Listening Tip: Slow Speed Button",
                explanationRomanUrdu = "Never rush! Tap the slow-audio icon to hear every syllable clearly.",
                newExamples = listOf(
                    GrammarExample("Guten Morgen!", "Morning greeting", "Good morning!"),
                    GrammarExample("vier, fünf, sechs", "f = 'f', v = 'f'", "4, 5, 6")
                ),
                quickTipRomanUrdu = "In German, 'v' in 'vier' sounds like English 'f' (feer)."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Speaking Tip: Relaxed & Slow",
                explanationRomanUrdu = "Short, clear sounds beat fast speaking. Read 'Hallo, ich bin ...' one word at a time.",
                newExamples = listOf(
                    GrammarExample("Hallo, ich bin Ali.", "Pause lightly after Hallo", "Hello, I am Ali."),
                    GrammarExample("Danke schön!", "Round lips for ö", "Thank you very much!")
                ),
                quickTipRomanUrdu = "Try whispering the word once, then saying it clearly."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Reading Tip: Spot Familiar Words",
                explanationRomanUrdu = "Look for friendly key words like Tee, Kaffee, Bitte, Danke, Hallo first.",
                newExamples = listOf(
                    GrammarExample("Einen Tee, bitte!", "Tee = tea", "One tea, please!")
                ),
                quickTipRomanUrdu = "All German nouns (like Tee, Straße, Tür) start with a CAPITAL letter!"
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Writing Tip: Simple Pattern",
                explanationRomanUrdu = "For A1-0, just follow the tiny starter pattern: Hallo, ich bin [Name].",
                newExamples = listOf(
                    GrammarExample("Hallo, ich bin Ali.", "3–4 easy words", "Hello, I am Ali."),
                    GrammarExample("Danke schön, tschüss!", "Polite closing", "Thank you very much, bye!")
                ),
                quickTipRomanUrdu = "No keyboard umlaut? You can type 'ue' for ü (tschuess) or 'ss' for ß."
            )
        )
    )
}
