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

object UnitA1_1ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A1_1",
        code = "A1-1",
        titleGerman = "Grundlagen & Alltag",
        subtitleRomanUrdu = "A1 quick revision: der/die/das, sein/haben, Akkusativ and questions",
        nextUnitTitle = "A1-2: Ankunft in Berlin",

        learnWords = listOf(
            LearnWordSlide(
                id = "a1_vorstellen",
                speaker = Speaker.ALI,
                german = "sich vorstellen",
                romanUrduMeaning = "to introduce yourself",
                exampleGerman = "Darf ich mich vorstellen? Ich heiße Ali.",
                exampleRomanUrdu = "May I introduce myself? My name is Ali.",
                characterReactionRomanUrdu = "Sara: Your first sentence in every interview and class — super important!",
                visualKey = WordVisualKey.BOOK_QUESTION
            ),
            LearnWordSlide(
                id = "a1_moechte",
                speaker = Speaker.SARA,
                german = "möchten",
                romanUrduMeaning = "would like (polite)",
                exampleGerman = "Ich möchte bitte einen Tee trinken.",
                exampleRomanUrdu = "I would like to drink a tea, please.",
                characterReactionRomanUrdu = "Sara: 'Ich möchte' is always much more polite than 'Ich will'!",
                visualKey = WordVisualKey.COFFEE_BREAKFAST
            ),
            LearnWordSlide(
                id = "a1_tisch",
                speaker = Speaker.HERR_WEBER,
                german = "Tisch",
                gender = WordGender.DER,
                plural = "die Tische",
                romanUrduMeaning = "table",
                exampleGerman = "Ich suche einen Tisch für zwei Personen.",
                exampleRomanUrdu = "I am looking for a table for two people.",
                characterReactionRomanUrdu = "Sara: See that? 'der Tisch' changes to 'einen Tisch' in Akkusativ!",
                visualKey = WordVisualKey.OFFICE_MEETING
            ),
            LearnWordSlide(
                id = "a1_frage",
                speaker = Speaker.SARA,
                german = "Frage",
                gender = WordGender.DIE,
                plural = "die Fragen",
                romanUrduMeaning = "question",
                exampleGerman = "Ich habe eine Frage zur Grammatik.",
                exampleRomanUrdu = "I have a question about the grammar.",
                characterReactionRomanUrdu = "Ali: Do not be shy — asking questions in class is great!",
                visualKey = WordVisualKey.BOOK_QUESTION
            ),
            LearnWordSlide(
                id = "a1_buch",
                speaker = Speaker.ALI,
                german = "Buch",
                gender = WordGender.DAS,
                plural = "die Bücher",
                romanUrduMeaning = "book",
                exampleGerman = "Ich lese ein Buch auf Deutsch.",
                exampleRomanUrdu = "I am reading a book in German.",
                characterReactionRomanUrdu = "Sara: 'das Buch' stays 'ein Buch' in Akkusativ too.",
                visualKey = WordVisualKey.BOOK_QUESTION
            ),
            LearnWordSlide(
                id = "a1_verstehen",
                speaker = Speaker.ALI,
                german = "verstehen",
                romanUrduMeaning = "to understand",
                exampleGerman = "Entschuldigung, ich verstehe das nicht.",
                exampleRomanUrdu = "Excuse me, I do not understand that.",
                characterReactionRomanUrdu = "Herr Weber: Saying this in Germany is completely normal — people will help you!",
                visualKey = WordVisualKey.BOOK_QUESTION
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a1_tip_akkusativ",
            speaker = Speaker.SARA,
            title = "Akkusativ Shortcut (Only DER changes!)",
            oneLineIdeaRomanUrdu = "When something is the direct object of a verb (ich habe / ich suche / ich kaufe), only masculine 'der / ein' changes to 'den / einen'!",
            formula = "der → den / einen   •   die → die / eine   •   das → das / ein",
            examples = listOf(
                GrammarExample("Ich kaufe einen Apfel.", "der → einen", "I am buying an apple."),
                GrammarExample("Ich habe eine Frage.", "die → eine (same)", "I have a question."),
                GrammarExample("Wir lesen das Buch.", "das → das (same)", "We are reading the book.")
            ),
            commonMistakeRomanUrdu = "Wrong: 'Ich habe ein Kaffee.'  •  Right: 'Ich habe einen Kaffee.' (because Kaffee = der Kaffee)"
        ),

        dialogueTitle = "Ali and Sara — First Day in Class",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Hallo! Willkommen im Kurs. Wie heißt du?",
                romanUrdu = "Hello! Welcome to the course. What is your name?"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Hallo! Ich heiße Ali und komme aus Pakistan.",
                romanUrdu = "Hello! My name is Ali and I come from Pakistan."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Schön, Ali! Hast du schon ein Buch?",
                romanUrdu = "Nice, Ali! Do you already have a book?"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Ja, aber ich habe eine Frage. Können Sie langsamer sprechen?",
                romanUrdu = "Yes, but I have a question. Could you speak more slowly?"
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Natürlich! Wir lernen Schritt für Schritt.",
                romanUrdu = "Of course! We learn step by step."
            )
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a1_p_l1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.SARA,
                audioGerman = "Ich möchte bitte einen Kaffee trinken.",
                promptRomanUrdu = "What did Sara order?",
                options = listOf("She would like to drink a coffee", "She wants to buy a tea", "She wants to read a book"),
                correctIndex = 0,
                explanationRomanUrdu = "'einen Kaffee trinken' = drink a coffee, 'möchte' = polite 'would like'."
            ),
            PracticeDrill.TapTheWords(
                id = "a1_p_t1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Build the sentence: 'I have a question.'",
                targetSentenceTokens = listOf("Ich", "habe", "eine", "Frage"),
                wordBank = listOf("Frage", "einen", "Ich", "eine", "habe"),
                explanationRomanUrdu = "'die Frage' is feminine, so use 'eine Frage' ('einen' is only for der)."
            ),
            PracticeDrill.MatchingPairs(
                id = "a1_p_m1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                promptRomanUrdu = "Match the right pairs:",
                pairs = listOf(
                    "der Tisch" to "table",
                    "die Frage" to "question",
                    "das Buch" to "book",
                    "verstehen" to "to understand"
                ),
                explanationRomanUrdu = "Der (blue), die (red), das (green) — learning with the article makes memory much easier!"
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a1_p_s1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Entschuldigung, ich verstehe das nicht.",
                romanUrduMeaning = "Excuse me, I do not understand that.",
                tipRomanUrdu = "Break 'Entschuldigung' into parts: Ent-schul-di-gung."
            ),
            PracticeDrill.TapTheWords(
                id = "a1_p_t2",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.HERR_WEBER,
                promptRomanUrdu = "Build the sentence: 'I am looking for a table.'",
                targetSentenceTokens = listOf("Ich", "suche", "einen", "Tisch"),
                wordBank = listOf("Tisch", "ein", "suche", "einen", "Ich"),
                explanationRomanUrdu = "'der Tisch' + Akkusativ ('suche') = 'einen Tisch'!"
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a1_ta_h1",
                speaker = Speaker.ALI,
                audioGerman = "Ich heiße Ali und komme aus Pakistan.",
                promptRomanUrdu = "Listening: Where is Ali from?",
                options = listOf("Germany", "Pakistan", "Turkey"),
                correctIndex = 1,
                explanationRomanUrdu = "'komme aus Pakistan' = I come from Pakistan."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a1_ta_h2",
                speaker = Speaker.SARA,
                audioGerman = "Ich habe eine Frage zum Kurs.",
                promptRomanUrdu = "Listening: What does Sara have?",
                options = listOf("A question", "A car", "A meeting"),
                correctIndex = 0,
                explanationRomanUrdu = "'eine Frage' = a question."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a1_ta_s1",
                speaker = Speaker.SARA,
                targetGerman = "Ich möchte bitte einen Tee.",
                romanUrduMeaning = "I would like a tea, please.",
                pronunciationTip = "Round your lips for the 'ö' in 'möchte'."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a1_ta_l1",
                speaker = Speaker.ALI,
                passageGerman = "Hallo! Ich bin Hamza. Ich wohne in München und lerne jeden Tag Deutsch. Ich habe ein Buch und einen Laptop.",
                promptRomanUrdu = "Reading: Where does Hamza live?",
                options = listOf("Berlin", "Munich", "Hamburg"),
                correctIndex = 1,
                explanationRomanUrdu = "'Ich wohne in München.'"
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a1_ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Write a short self-introduction (name + where you are from).",
                hintRomanUrdu = "Include: 'ich', 'heiße' (or 'bin'), and 'aus' (min 5 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ich"),
                    listOf("heiße", "heisse", "bin"),
                    listOf("aus")
                ),
                minWords = 5,
                sampleAnswerGerman = "Hallo, ich heiße Danial und komme aus Pakistan.",
                explanationRomanUrdu = "'Ich heiße ... und komme aus ...' is the clearest basic German introduction."
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a1_tb_h1",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Können Sie bitte langsamer sprechen?",
                promptRomanUrdu = "Listening: What is the speaker asking for?",
                options = listOf("Speak louder", "Speak slower", "Stay quiet"),
                correctIndex = 1,
                explanationRomanUrdu = "'langsamer sprechen' = speak more slowly."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a1_tb_h2",
                speaker = Speaker.ALI,
                audioGerman = "Ich suche einen Tisch für zwei Personen.",
                promptRomanUrdu = "Listening: How many people is the table for?",
                options = listOf("1", "2", "4"),
                correctIndex = 1,
                explanationRomanUrdu = "'für zwei Personen' = for two people."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a1_tb_s1",
                speaker = Speaker.ALI,
                targetGerman = "Ich lerne jeden Tag Deutsch.",
                romanUrduMeaning = "I learn German every day.",
                pronunciationTip = "Pronounce 'eu' in 'Deutsch' like 'oi'."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a1_tb_l1",
                speaker = Speaker.SARA,
                passageGerman = "Der Kurs beginnt um zehn Uhr. Bitte bringen Sie ein Buch und einen Stift mit.",
                promptRomanUrdu = "Reading: What should you bring to class?",
                options = listOf("Only coffee", "A book and a pen", "A laptop"),
                correctIndex = 1,
                explanationRomanUrdu = "'ein Buch und einen Stift' = a book and a pen."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a1_tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Order a coffee or tea politely.",
                hintRomanUrdu = "Include: 'ich', 'möchte', and 'bitte' (min 4 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ich"),
                    listOf("möchte", "moechte"),
                    listOf("bitte")
                ),
                minWords = 4,
                sampleAnswerGerman = "Ich möchte bitte einen Kaffee.",
                explanationRomanUrdu = "'Ich möchte bitte einen Kaffee / Tee.' — polite and completely right!"
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Akkusativ Quick Fix",
                explanationRomanUrdu = "Remember: with 'haben / suchen / kaufen / brauchen', only DER changes to DEN/EINEN.",
                newExamples = listOf(
                    GrammarExample("Ich brauche einen Stift.", "der → einen", "I need a pen."),
                    GrammarExample("Ich nehme eine Suppe.", "die → eine", "I will take a soup.")
                ),
                quickTipRomanUrdu = "die and das never change in Akkusativ!"
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                title = "Listening Quick Fix: Polite Phrases",
                explanationRomanUrdu = "In A1 listening, catch the key words: 'aus' (country), 'möchte' (would like), 'langsamer' (slower).",
                newExamples = listOf(
                    GrammarExample("Ich wohne in Köln.", "in + city", "I live in Cologne."),
                    GrammarExample("Wiederholen Sie das bitte.", "wiederholen", "Please repeat that.")
                ),
                quickTipRomanUrdu = "Try listening with the Slow button first."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Reading Quick Fix: Objects & Places",
                explanationRomanUrdu = "Spot city names (capital letters) and numbers right away in the text.",
                newExamples = listOf(
                    GrammarExample("Sie wohnt in Frankfurt.", "Frankfurt", "She lives in Frankfurt.")
                ),
                quickTipRomanUrdu = "Every German noun starts with a capital letter!"
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Writing Quick Fix: Introduce Yourself",
                explanationRomanUrdu = "Always put the verb in POSITION 2: 'Ich heiße...' or 'Ich komme aus...'.",
                newExamples = listOf(
                    GrammarExample("Ich wohne in Lahore.", "wohne (Pos 2)", "I live in Lahore.")
                ),
                quickTipRomanUrdu = "Keep nouns and the first word capitalized."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Speaking Quick Fix: Umlauts & 'ch'",
                explanationRomanUrdu = "'eu' = 'oi' (Deutsch), and 'ö' = say 'e' with rounded lips.",
                newExamples = listOf(
                    GrammarExample("Guten Tag, ich heiße Ali.", "heiße", "Hello, my name is Ali.")
                ),
                quickTipRomanUrdu = "If the mic fails, you can skip without losing points!"
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                title = "Vocabulary Quick Fix: Articles",
                explanationRomanUrdu = "Blue = der, Red = die, Green = das — pairing colors with articles makes them stick faster.",
                newExamples = listOf(
                    GrammarExample("Das Handy liegt hier.", "das Handy", "The mobile phone is here.")
                ),
                quickTipRomanUrdu = "Keep repeating words in the Review tab."
            )
        )
    )
}
