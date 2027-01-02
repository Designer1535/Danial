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

object UnitA1_2ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A1_2",
        code = "A1-2",
        titleGerman = "Ankunft in Berlin",
        subtitleRomanUrdu = "Episode 1 (Nicos Weg style): Airport, taxi, introducing yourself & W-Fragen",
        nextUnitTitle = "A1-3: Zahlen, Uhrzeit & Café",

        learnWords = listOf(
            LearnWordSlide(
                id = "a1_2_flughafen",
                speaker = Speaker.ALI,
                german = "Flughafen",
                gender = WordGender.DER,
                plural = "Flughäfen",
                romanUrduMeaning = "airport",
                exampleGerman = "Ich bin am Flughafen in Berlin.",
                exampleRomanUrdu = "I am at the airport in Berlin.",
                characterReactionRomanUrdu = "Ali: My very first step in Germany — so exciting!",
                visualKey = WordVisualKey.TRAIN_TRAVEL
            ),
            LearnWordSlide(
                id = "a1_2_reisepass",
                speaker = Speaker.LENA,
                german = "Reisepass",
                gender = WordGender.DER,
                plural = "Reisepässe",
                romanUrduMeaning = "passport",
                exampleGerman = "Hier ist mein Reisepass, bitte.",
                exampleRomanUrdu = "Here is my passport, please.",
                characterReactionRomanUrdu = "Lena: Always keep your Reisepass safe in your hand bag.",
                visualKey = WordVisualKey.BOOK_QUESTION
            ),
            LearnWordSlide(
                id = "a1_2_koffer",
                speaker = Speaker.ALI,
                german = "Koffer",
                gender = WordGender.DER,
                plural = "Koffer",
                romanUrduMeaning = "suitcase",
                exampleGerman = "Mein Koffer ist sehr groß und schwer.",
                exampleRomanUrdu = "My suitcase is very big and heavy.",
                characterReactionRomanUrdu = "Bruno: Brumm! Pack fewer shoes next time, Ali!",
                visualKey = WordVisualKey.SHOPPING_BAG
            ),
            LearnWordSlide(
                id = "a1_2_taxi",
                speaker = Speaker.OMAR,
                german = "Taxi",
                gender = WordGender.DAS,
                plural = "Taxis",
                romanUrduMeaning = "taxi / cab",
                exampleGerman = "Wo finde ich ein Taxi ins Zentrum?",
                exampleRomanUrdu = "Where do I find a taxi to the city center?",
                characterReactionRomanUrdu = "Omar: Look for the cream-colored taxis outside Terminal 1!",
                visualKey = WordVisualKey.MAP_COMPASS
            ),
            LearnWordSlide(
                id = "a1_2_kommen_aus",
                speaker = Speaker.SARA,
                german = "kommen aus / wohnen in",
                romanUrduMeaning = "to come from / to live in",
                exampleGerman = "Ich komme aus Pakistan und wohne jetzt in Berlin.",
                exampleRomanUrdu = "I come from Pakistan and now live in Berlin.",
                characterReactionRomanUrdu = "Sara: Remember — 'aus' for your home country, 'in' for your city.",
                visualKey = WordVisualKey.HOME_KEY
            ),
            LearnWordSlide(
                id = "a1_2_sie_vs_du",
                speaker = Speaker.HERR_WEBER,
                german = "Wie heißen Sie? / Wie heißt du?",
                romanUrduMeaning = "What is your name? (formal / informal)",
                exampleGerman = "Guten Tag, wie heißen Sie? — Ich heiße Ali.",
                exampleRomanUrdu = "Good day, what is your name? — My name is Ali.",
                characterReactionRomanUrdu = "Herr Weber: Use 'Sie' with strangers and officers, 'du' with friends!",
                visualKey = WordVisualKey.OFFICE_MEETING
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a1_2_tip_wfragen",
            speaker = Speaker.SARA,
            title = "W-Fragen & Verbs (ich / du / Sie)",
            oneLineIdeaRomanUrdu = "In W-questions, the question word comes FIRST and the verb ALWAYS comes SECOND.",
            formula = "W-Wort  +  Verb (Pos 2)  +  Person (ich / du / Sie) ...?",
            examples = listOf(
                GrammarExample("Woher kommen Sie?", "kommen + Sie (formal)", "Where are you from?"),
                GrammarExample("Woher kommst du?", "komm + -st + du (informal)", "Where are you from?"),
                GrammarExample("Ich komme aus Lahore.", "ich + komm + -e", "I come from Lahore."),
                GrammarExample("Wo wohnen Sie?", "in Berlin / in München", "Where do you live?")
            ),
            commonMistakeRomanUrdu = "Do not forget the verb in Position 2! Say 'Wo wohnst du?' — never 'Wo du wohnst?'."
        ),

        dialogueTitle = "Episode 1: Ali Arrives at Berlin Airport",
        dialogueLines = listOf(
            DialogueLine(Speaker.LENA, "Guten Tag! Willkommen in Berlin. Ihren Reisepass, bitte.", "Good day! Welcome to Berlin. Your passport, please."),
            DialogueLine(Speaker.ALI, "Guten Tag! Hier ist mein Reisepass.", "Good day! Here is my passport."),
            DialogueLine(Speaker.LENA, "Danke! Wie heißen Sie und woher kommen Sie?", "Thanks! What is your name and where are you from?"),
            DialogueLine(Speaker.ALI, "Ich heiße Ali. Ich komme aus Pakistan und wohne jetzt in Berlin.", "My name is Ali. I come from Pakistan and now live in Berlin."),
            DialogueLine(Speaker.LENA, "Sehr schön! Haben Sie einen Koffer?", "Very nice! Do you have a suitcase?"),
            DialogueLine(Speaker.ALI, "Ja, einen großen Koffer. Wo ist ein Taxi ins Zentrum?", "Yes, one big suitcase. Where is a taxi to the city center?"),
            DialogueLine(Speaker.OMAR, "Direkt draußen links! Ich fahre dich gern, Ali!", "Right outside on the left! I'll gladly drive you, Ali!"),
            DialogueLine(Speaker.BRUNO, "Brumm! Nicht den Koffer vergessen!", "Grumble! Don't forget the suitcase!")
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a1_2_p1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.LENA,
                audioGerman = "Guten Tag! Woher kommen Sie und wo wohnen Sie jetzt?",
                promptRomanUrdu = "What two things did Lena ask?",
                options = listOf(
                    "Where you come from and where you live now",
                    "Your phone number and age",
                    "What you want to eat and drink"
                ),
                correctIndex = 0,
                explanationRomanUrdu = "'Woher kommen Sie?' = origin; 'Wo wohnen Sie?' = current city."
            ),
            PracticeDrill.MatchingPairs(
                id = "a1_2_p2",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                promptRomanUrdu = "Match the airport arrival words",
                pairs = listOf(
                    "der Flughafen" to "airport",
                    "der Reisepass" to "passport",
                    "der Koffer" to "suitcase",
                    "das Taxi" to "taxi"
                ),
                explanationRomanUrdu = "Notice the articles: der Flughafen, der Reisepass, der Koffer, das Taxi."
            ),
            PracticeDrill.TapTheWords(
                id = "a1_2_p3",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Build: 'I come from Pakistan.'",
                targetSentenceTokens = listOf("Ich", "komme", "aus", "Pakistan."),
                wordBank = listOf("aus", "komme", "in", "Pakistan.", "Ich"),
                explanationRomanUrdu = "Use 'aus' with your home country and verb ending '-e' with 'ich'."
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a1_2_p4",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Guten Tag! Hier ist mein Reisepass.",
                romanUrduMeaning = "Good day! Here is my passport.",
                tipRomanUrdu = "Say 'Reisepass' smoothly: RYE-zuh-pass."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a1_2_ta1",
                speaker = Speaker.ALI,
                audioGerman = "Ich komme aus Pakistan und wohne jetzt in Berlin.",
                promptRomanUrdu = "Where does Ali live now?",
                options = listOf("In Berlin", "In Hamburg", "In Munich"),
                correctIndex = 0,
                explanationRomanUrdu = "'wohne jetzt in Berlin' = lives in Berlin now."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a1_2_ta2",
                speaker = Speaker.SARA,
                targetGerman = "Hallo, ich heiße Ali und komme aus Pakistan.",
                romanUrduMeaning = "Hello, my name is Ali and I come from Pakistan.",
                pronunciationTip = "'ei' in 'heiße' sounds like 'eye'; 'ß' is sharp 'ss'."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a1_2_ta3",
                speaker = Speaker.LENA,
                passageGerman = "Ali ist am Flughafen. Er zeigt seinen Reisepass. Sein Koffer ist schwer, aber Omar hilft ihm.",
                promptRomanUrdu = "Who helps Ali with his heavy suitcase?",
                options = listOf("Omar", "Herr Weber", "Sara"),
                correctIndex = 0,
                explanationRomanUrdu = "'aber Omar hilft ihm' = but Omar helps him."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a1_2_ta4",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Write 1 short sentence saying where you come from and where you live.",
                hintRomanUrdu = "Pattern: Ich komme aus ... und wohne in ...",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ich"),
                    listOf("komme", "wohne"),
                    listOf("aus", "in")
                ),
                minWords = 4,
                sampleAnswerGerman = "Ich komme aus Pakistan und wohne in Berlin.",
                explanationRomanUrdu = "Remember: 'aus' + country, 'in' + city."
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a1_2_tb1",
                speaker = Speaker.OMAR,
                audioGerman = "Das Taxi steht direkt draußen links neben dem Flughafen.",
                promptRomanUrdu = "Where is the taxi?",
                options = listOf("Right outside on the left", "Inside next to the café", "Behind the train"),
                correctIndex = 0,
                explanationRomanUrdu = "'direkt draußen links' = right outside on the left."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a1_2_tb2",
                speaker = Speaker.HERR_WEBER,
                targetGerman = "Entschuldigung, wo finde ich ein Taxi?",
                romanUrduMeaning = "Excuse me, where can I find a taxi?",
                pronunciationTip = "Break 'Entschuldigung' slowly: ent-SHOOL-dee-goong."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a1_2_tb3",
                speaker = Speaker.SARA,
                passageGerman = "Frau Meier ist neu im Büro. Sie fragen höflich: 'Wie heißen Sie?'",
                promptRomanUrdu = "Why do we use 'Sie' with Frau Meier?",
                options = listOf("It is formal and polite", "Because she is a child", "It is plural only"),
                correctIndex = 0,
                explanationRomanUrdu = "Always use 'Sie' with strangers, officials, and coworkers until invited to say 'du'."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a1_2_tb4",
                speaker = Speaker.LENA,
                promptRomanUrdu = "Ask politely where someone comes from in German.",
                hintRomanUrdu = "Use 'Woher kommen Sie?' or 'Woher kommst du?'",
                requiredKeywordsAnyGroup = listOf(
                    listOf("woher"),
                    listOf("kommen", "kommst")
                ),
                minWords = 3,
                sampleAnswerGerman = "Woher kommen Sie?",
                explanationRomanUrdu = "In W-questions the verb sits in position 2."
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                title = "Airport Essentials Refresh",
                explanationRomanUrdu = "Group arrival nouns with their color-coded articles.",
                newExamples = listOf(
                    GrammarExample("der Flughafen • der Reisepass • der Koffer", "All masculine (der)", "airport, passport, suitcase"),
                    GrammarExample("das Taxi", "Neuter (das)", "taxi")
                ),
                quickTipRomanUrdu = "Say the article together with every new noun!"
            ),
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "W-Fragen & aus vs. in",
                explanationRomanUrdu = "Woher = where from (use aus). Wo = where now (use in).",
                newExamples = listOf(
                    GrammarExample("Woher kommst du? → aus Pakistan", "Origin", "Where are you from?"),
                    GrammarExample("Wo wohnst du? → in Berlin", "Current place", "Where do you live?")
                ),
                quickTipRomanUrdu = "The conjugated verb always sits in slot 2!"
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.LENA,
                title = "Catch the Question Word",
                explanationRomanUrdu = "Listen to the very first word: Wer (who), Wie (how/what), Wo (where), Woher (where from).",
                newExamples = listOf(
                    GrammarExample("Woher kommen Sie?", "Starts with Woher", "Where are you from?")
                ),
                quickTipRomanUrdu = "The first syllable tells you what answer is needed."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.OMAR,
                title = "Introducing Yourself Smoothly",
                explanationRomanUrdu = "Practice one clean rhythm: 'Ich heiße … / Ich komme aus … / Ich wohne in …'",
                newExamples = listOf(
                    GrammarExample("Ich komme aus Pakistan.", "Clear pause after aus", "I come from Pakistan.")
                ),
                quickTipRomanUrdu = "Use the Speaking Studio Airport scenario to drill out loud!"
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Scan Capitalized Nouns",
                explanationRomanUrdu = "Every German noun is capitalized, so names, cities, and objects jump out fast.",
                newExamples = listOf(
                    GrammarExample("Flughafen, Reisepass, Koffer", "Capital letter = Noun", "Key objects")
                ),
                quickTipRomanUrdu = "Find the verb second to grasp the whole sentence meaning."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "3-Part Intro Formula",
                explanationRomanUrdu = "Always link: Ich + Verb + aus/in + Place.",
                newExamples = listOf(
                    GrammarExample("Ich wohne in Berlin.", "Capital I & B", "I live in Berlin.")
                ),
                quickTipRomanUrdu = "Never skip the verb 'bin', 'heiße', 'komme', or 'wohne'."
            )
        )
    )
}
