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

object UnitA2_1ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A2_1",
        code = "A2-1",
        titleGerman = "Alltag & Tagesablauf",
        subtitleRomanUrdu = "From waking up to office life and evening rest",
        nextUnitTitle = "A2-2: Wohnen & Stadt",

        // 1. LEARN — 7 words & phrases (one idea per screen, no score)
        learnWords = listOf(
            LearnWordSlide(
                id = "w_aufstehen",
                speaker = Speaker.ALI,
                german = "aufstehen",
                romanUrduMeaning = "to get up / wake up",
                exampleGerman = "Ich stehe um halb sieben auf.",
                exampleRomanUrdu = "I get up at half past six (6:30).",
                characterReactionRomanUrdu = "Sara: Remember — 'auf' splits off and moves to the very end of the sentence!",
                visualKey = WordVisualKey.ALARM_CLOCK
            ),
            LearnWordSlide(
                id = "w_wecker",
                speaker = Speaker.ALI,
                german = "Wecker",
                gender = WordGender.DER,
                plural = "die Wecker",
                romanUrduMeaning = "alarm clock",
                exampleGerman = "Mein Wecker klingelt um sechs Uhr.",
                exampleRomanUrdu = "My alarm clock rings at six o'clock.",
                characterReactionRomanUrdu = "Ali: My toughest enemy every morning — my Wecker!",
                visualKey = WordVisualKey.ALARM_CLOCK
            ),
            LearnWordSlide(
                id = "w_fruehstuecken",
                speaker = Speaker.SARA,
                german = "frühstücken",
                romanUrduMeaning = "to eat breakfast",
                exampleGerman = "Ich frühstücke Kaffee und ein Brötchen.",
                exampleRomanUrdu = "I have coffee and a bread roll for breakfast.",
                characterReactionRomanUrdu = "Sara: For 'ü', round your lips like 'oo' and say 'ee'.",
                visualKey = WordVisualKey.COFFEE_BREAKFAST
            ),
            LearnWordSlide(
                id = "w_duschen",
                speaker = Speaker.ALI,
                german = "sich duschen",
                romanUrduMeaning = "to take a shower",
                exampleGerman = "Nach dem Aufstehen dusche ich mich.",
                exampleRomanUrdu = "After getting up, I take a shower.",
                characterReactionRomanUrdu = "Sara: Pairing 'ich' with 'mich' sounds natural and fluent.",
                visualKey = WordVisualKey.SHOWER
            ),
            LearnWordSlide(
                id = "w_puenktlich",
                speaker = Speaker.HERR_WEBER,
                german = "pünktlich",
                romanUrduMeaning = "on time / punctual",
                exampleGerman = "Seien Sie bitte pünktlich um neun Uhr da.",
                exampleRomanUrdu = "Please be here on time at nine o'clock.",
                characterReactionRomanUrdu = "Herr Weber: Being on time is very important in a German office!",
                visualKey = WordVisualKey.PUNCTUAL_WATCH
            ),
            LearnWordSlide(
                id = "w_besprechung",
                speaker = Speaker.HERR_WEBER,
                german = "Besprechung",
                gender = WordGender.DIE,
                plural = "die Besprechungen",
                romanUrduMeaning = "office meeting / discussion",
                exampleGerman = "Die Besprechung beginnt um neun Uhr.",
                exampleRomanUrdu = "The meeting starts at nine o'clock.",
                characterReactionRomanUrdu = "Ali: When the boss says 'Besprechung', grab your notebook!",
                visualKey = WordVisualKey.OFFICE_MEETING
            ),
            LearnWordSlide(
                id = "w_feierabend",
                speaker = Speaker.ALI,
                german = "Feierabend",
                gender = WordGender.DER,
                romanUrduMeaning = "end of the workday / quitting time",
                exampleGerman = "Nach dem Feierabend ruhe ich mich aus.",
                exampleRomanUrdu = "After work, I relax.",
                characterReactionRomanUrdu = "Ali: My favorite German word — Feierabend!",
                visualKey = WordVisualKey.SOFA_EVENING
            )
        ),

        // 1 Short Grammar Tip
        grammarTip = ShortGrammarTip(
            id = "tip_trennbare",
            speaker = Speaker.SARA,
            title = "Separable Verbs (Trennbare Verben)",
            oneLineIdeaRomanUrdu = "The small prefix (auf-, an-, ein-, aus-) splits off and jumps to the VERY END of the sentence!",
            formula = "Ich  +  stehe  +  um 7 Uhr  +  auf.",
            examples = listOf(
                GrammarExample(
                    german = "Ich stehe jeden Tag früh auf.",
                    highlightPart = "stehe ... auf",
                    romanUrdu = "I get up early every day."
                ),
                GrammarExample(
                    german = "Die Arbeit fängt um acht Uhr an.",
                    highlightPart = "fängt ... an",
                    romanUrdu = "Work starts at eight o'clock."
                ),
                GrammarExample(
                    german = "Am Abend kaufe ich im Supermarkt ein.",
                    highlightPart = "kaufe ... ein",
                    romanUrdu = "In the evening I shop at the supermarket."
                )
            ),
            commonMistakeRomanUrdu = "Wrong: 'Ich aufstehe um 7 Uhr.'  •  Right: 'Ich stehe um 7 Uhr auf.'  (Clock time = um, Days/parts of day = am)"
        ),

        // Real-life Dialogue
        dialogueTitle = "Ali's First Day at the Office",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Guten Morgen, Sara! Ich bin heute echt müde.",
                romanUrdu = "Good morning, Sara! I am really tired today."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Warum? Wann stehst du denn auf?",
                romanUrdu = "Why? What time do you get up?"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Mein Wecker klingelt um halb sieben. Dann dusche ich mich und frühstücke kurz.",
                romanUrdu = "My alarm rings at 6:30. Then I take a shower and eat a quick breakfast."
            ),
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Guten Morgen, Herr Ali! Schön, Sie sind pünktlich.",
                romanUrdu = "Good morning, Mr. Ali! Great, you are right on time."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Guten Morgen, Herr Weber! Wann beginnt unsere Besprechung?",
                romanUrdu = "Good morning, Herr Weber! When does our meeting start?"
            ),
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Um neun Uhr. Und um siebzehn Uhr ist Feierabend!",
                romanUrdu = "At nine o'clock. And at 5 PM the workday ends!"
            )
        ),

        // 2. PRACTICE — 7 interactive drills covering all 4 types
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "p_listen_1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                audioGerman = "Mein Wecker klingelt um halb sieben.",
                promptRomanUrdu = "Listen and choose the correct meaning:",
                options = listOf(
                    "My alarm rings at 6:30.",
                    "I eat breakfast at 7:30.",
                    "My meeting is at 6:00."
                ),
                correctIndex = 0,
                explanationRomanUrdu = "'Wecker klingelt' means alarm rings, and 'halb sieben' means 6:30 (halfway to seven, NOT 7:30!)."
            ),
            PracticeDrill.TapTheWords(
                id = "p_tap_1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Tap the words to say: 'I get up at seven o'clock.'",
                targetSentenceTokens = listOf("Ich", "stehe", "um", "sieben", "Uhr", "auf"),
                wordBank = listOf("auf", "Uhr", "Ich", "sieben", "um", "stehe", "am"),
                explanationRomanUrdu = "Separable verb rule: 'stehe' stays in position 2 and 'auf' moves to the end! Use 'um' with clock times."
            ),
            PracticeDrill.MatchingPairs(
                id = "p_match_1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Match each German word with its English meaning:",
                pairs = listOf(
                    "der Wecker" to "alarm clock",
                    "pünktlich" to "on time",
                    "die Besprechung" to "office meeting",
                    "der Feierabend" to "end of workday"
                ),
                explanationRomanUrdu = "Well done! You will hear these four words every day in German workplaces and routines."
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "p_speak_1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Ich stehe um halb sieben auf.",
                romanUrduMeaning = "I get up at 6:30.",
                tipRomanUrdu = "Say 'st' like 'sht' and pronounce 'auf' clearly at the end."
            ),
            PracticeDrill.ListenAndChoose(
                id = "p_listen_2",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Die Besprechung beginnt um neun Uhr.",
                promptRomanUrdu = "What did Herr Weber say?",
                options = listOf(
                    "Today is a holiday.",
                    "The meeting starts at nine o'clock.",
                    "Breakfast is served at nine."
                ),
                correctIndex = 1,
                explanationRomanUrdu = "'Die Besprechung beginnt' = the meeting starts. 'um neun Uhr' = at nine o'clock."
            ),
            PracticeDrill.TapTheWords(
                id = "p_tap_2",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Build the sentence: 'In the evening I go shopping.'",
                targetSentenceTokens = listOf("Am", "Abend", "kaufe", "ich", "ein"),
                wordBank = listOf("ein", "ich", "Abend", "Am", "kaufe", "um"),
                explanationRomanUrdu = "'Am Abend' (in the evening) is first, so the verb 'kaufe' stays in position 2 and 'ein' goes to the end!"
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "p_speak_2",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.HERR_WEBER,
                targetGerman = "Schön, Sie sind pünktlich.",
                romanUrduMeaning = "Great, you are on time.",
                tipRomanUrdu = "Round your lips gently for the 'ü' sound in 'pünktlich'."
            )
        ),

        // 3. TEST SET A (First attempt — Listening, Speaking, Reading, Writing)
        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "ta_h1",
                speaker = Speaker.ALI,
                audioGerman = "Nach dem Aufstehen dusche ich mich und frühstücke kurz.",
                promptRomanUrdu = "Listening: What does Ali do after waking up?",
                options = listOf(
                    "Sleeps more and watches TV",
                    "Takes a shower and eats a quick breakfast",
                    "Takes the day off work"
                ),
                correctIndex = 1,
                explanationRomanUrdu = "'dusche ich mich' = I take a shower, 'frühstücke kurz' = I eat a quick breakfast."
            ),
            ChapterTestItem.ListeningMcq(
                id = "ta_h2",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Um siebzehn Uhr ist Feierabend.",
                promptRomanUrdu = "Listening: What time does the workday end (Feierabend)?",
                options = listOf("15:00 (3 PM)", "17:00 (5 PM)", "19:00 (7 PM)"),
                correctIndex = 1,
                explanationRomanUrdu = "'siebzehn Uhr' means 17:00, which is 5 PM!"
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "ta_s1",
                speaker = Speaker.ALI,
                targetGerman = "Die Besprechung beginnt um neun Uhr.",
                romanUrduMeaning = "The meeting starts at nine o'clock.",
                pronunciationTip = "If your mic or speech recognition fails, you can retry or skip with no penalty."
            ),
            ChapterTestItem.ReadingMcq(
                id = "ta_l1",
                speaker = Speaker.SARA,
                passageGerman = "Hallo Hamza! Von Montag bis Freitag stehe ich um halb sieben auf. Ich fahre mit der U-Bahn ins Büro. Am Abend kaufe ich im Supermarkt ein und ruhe mich aus.",
                promptRomanUrdu = "Reading: How does Ali travel to the office?",
                options = listOf("By car (Auto)", "By subway (U-Bahn)", "On foot (zu Fuß)"),
                correctIndex = 1,
                explanationRomanUrdu = "The text says: 'Ich fahre mit der U-Bahn ins Büro.'"
            ),
            ChapterTestItem.ReadingMcq(
                id = "ta_l2",
                speaker = Speaker.SARA,
                passageGerman = "Unsere Mittagspause ist von zwölf bis halb eins. Danach arbeiten wir bis siebzehn Uhr.",
                promptRomanUrdu = "Reading: How long is the lunch break?",
                options = listOf("30 minutes", "60 minutes", "15 minutes"),
                correctIndex = 0,
                explanationRomanUrdu = "From 12:00 to 12:30 ('halb eins') is 30 minutes."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Tell a friend in 1–2 sentences what time you wake up.",
                hintRomanUrdu = "Include 'stehe ... auf' and 'um' (at least 6 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("stehe"),
                    listOf("auf"),
                    listOf("um")
                ),
                minWords = 6,
                sampleAnswerGerman = "Ich stehe jeden Tag um sieben Uhr auf.",
                explanationRomanUrdu = "Remember to split 'stehe ... auf' and use 'um' before a clock time."
            )
        ),

        // 4. TEST SET B (Retake — completely DIFFERENT questions!)
        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "tb_h1",
                speaker = Speaker.SARA,
                audioGerman = "Am Montag fängt der Deutschkurs um halb neun an.",
                promptRomanUrdu = "Listening: When does the German class start?",
                options = listOf("8:00", "8:30", "9:30"),
                correctIndex = 1,
                explanationRomanUrdu = "'halb neun' means 8:30 (halfway to nine)."
            ),
            ChapterTestItem.ListeningMcq(
                id = "tb_h2",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Am Dienstag kaufe ich nach der Arbeit Brot und Milch ein.",
                promptRomanUrdu = "Listening: What does Herr Weber buy after work?",
                options = listOf("Coffee and tea", "Bread and milk", "Fruit and vegetables"),
                correctIndex = 1,
                explanationRomanUrdu = "'Brot und Milch' means bread and milk!"
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "tb_s1",
                speaker = Speaker.SARA,
                targetGerman = "Am Abend ruhe ich mich aus.",
                romanUrduMeaning = "In the evening I relax.",
                pronunciationTip = "Pronounce 'aus' clearly at the end of the sentence."
            ),
            ChapterTestItem.ReadingMcq(
                id = "tb_l1",
                speaker = Speaker.ALI,
                passageGerman = "Mein Wecker klingelt am Wochenende nicht. Ich schlafe bis neun Uhr und frühstücke dann zusammen mit meinen Freunden.",
                promptRomanUrdu = "Reading: What happens on the weekend?",
                options = listOf(
                    "The alarm does not ring and he sleeps until 9.",
                    "He goes to the office at 6.",
                    "He eats breakfast alone."
                ),
                correctIndex = 0,
                explanationRomanUrdu = "'Mein Wecker klingelt am Wochenende nicht. Ich schlafe bis neun Uhr.'"
            ),
            ChapterTestItem.ReadingMcq(
                id = "tb_l2",
                speaker = Speaker.HERR_WEBER,
                passageGerman = "Wichtige Nachricht: Die Besprechung beginnt heute nicht um neun, sondern erst um zehn Uhr im Raum vier.",
                promptRomanUrdu = "Reading: What time does today's meeting start?",
                options = listOf("9:00", "10:00", "4:00"),
                correctIndex = 1,
                explanationRomanUrdu = "'nicht um neun, sondern erst um zehn Uhr' = not at 9, but at 10!"
            ),
            ChapterTestItem.WritingPromptItem(
                id = "tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Write one sentence about what you buy in the evening or on the weekend.",
                hintRomanUrdu = "Include 'am', 'kaufe', and 'ein' (at least 6 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("am"),
                    listOf("kaufe"),
                    listOf("ein")
                ),
                minWords = 6,
                sampleAnswerGerman = "Am Abend kaufe ich im Supermarkt ein.",
                explanationRomanUrdu = "The prefix 'ein' from 'einkaufen' moves to the end, and 'Abend' takes 'am'."
            )
        ),

        // Targeted Re-Lessons (NEW examples ONLY for failed weak points!)
        reLessonsByTag = mapOf(
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                title = "Listening Quick Fix: Time & Numbers",
                explanationRomanUrdu = "Watch out for 'halb' in German times: 'halb acht' = 7:30, 'halb neun' = 8:30. And 'siebzehn' = 17 (5 PM).",
                newExamples = listOf(
                    GrammarExample("Der Bus fährt um halb zehn ab.", "halb zehn = 9:30", "The bus leaves at 9:30."),
                    GrammarExample("Mein Termin ist um sechzehn Uhr.", "sechzehn = 4 PM", "My appointment is at 4 PM.")
                ),
                quickTipRomanUrdu = "Play the audio with the Slow button first, then listen for numbers and verbs."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Reading Quick Fix: Find Signal Words",
                explanationRomanUrdu = "You don't need to translate every word! Look for 'nicht...sondern' (not X, but Y), 'von...bis' (from...to), and transport words.",
                newExamples = listOf(
                    GrammarExample("Ich komme nicht heute, sondern morgen.", "sondern = instead/but", "I'm not coming today, I'm coming tomorrow."),
                    GrammarExample("Das Geschäft öffnet erst um zehn.", "erst um = not until", "The shop doesn't open until ten.")
                ),
                quickTipRomanUrdu = "Read the question first, then scan the text for that exact time or keyword."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Writing Quick Fix: Short & Clear Sentences",
                explanationRomanUrdu = "Keep it simple! Follow this reliable pattern: Time (Am/Um) + Verb (pos 2) + Subject + Prefix (end).",
                newExamples = listOf(
                    GrammarExample("Ich rufe dich um acht Uhr an.", "rufe ... an", "I will call you at eight o'clock."),
                    GrammarExample("Am Samstag kaufe ich Obst ein.", "Am Samstag ... ein", "On Saturday I buy fruit.")
                ),
                quickTipRomanUrdu = "Always check the end of your sentence: did you put 'auf / ein / an' there?"
            ),
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Grammar Quick Fix: Separable Verbs + um/am",
                explanationRomanUrdu = "The prefix always moves to the end! Use 'um' for clock times and 'am' for days or parts of the day.",
                newExamples = listOf(
                    GrammarExample("Der Film fängt um zwanzig Uhr an.", "fängt ... an", "The movie starts at 8 PM."),
                    GrammarExample("Am Freitag mache ich früher Feierabend.", "Am Freitag", "On Friday I finish work early.")
                ),
                quickTipRomanUrdu = "Easy shortcut: Clock = UM, Calendar = AM."
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                title = "Vocabulary Quick Fix: Daily Routine Words",
                explanationRomanUrdu = "Picture your whole day as a story from morning alarm to evening rest to lock in the words.",
                newExamples = listOf(
                    GrammarExample("Der Termin beginnt pünktlich.", "pünktlich", "The appointment starts on time."),
                    GrammarExample("Nach dem Feierabend bin ich frei.", "Feierabend", "After work I am free.")
                ),
                quickTipRomanUrdu = "Always learn nouns together with their article (der / die / das)."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.HERR_WEBER,
                title = "Speaking Quick Fix: Clear Rhythm",
                explanationRomanUrdu = "Don't rush! Speak each word steadily, focusing on umlauts (ü, ö, ä) and the final prefix.",
                newExamples = listOf(
                    GrammarExample("Ich mache um acht Uhr Frühstück.", "Frühstück (ü)", "I make breakfast at eight o'clock."),
                    GrammarExample("Wir sehen uns pünktlich im Büro.", "pünktlich (ü)", "See you on time at the office.")
                ),
                quickTipRomanUrdu = "Tap Slow Listen first, then repeat using the same calm rhythm."
            )
        )
    )
}
