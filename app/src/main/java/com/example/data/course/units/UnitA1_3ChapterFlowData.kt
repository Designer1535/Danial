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

object UnitA1_3ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A1_3",
        code = "A1-3",
        titleGerman = "Zahlen, Uhrzeit & Café",
        subtitleRomanUrdu = "Episode 2 (Nicos Weg style): Numbers 11–100, prices, telling time & ordering food",
        nextUnitTitle = "A1-4: Meine Familie & Wohnung",

        learnWords = listOf(
            LearnWordSlide(
                id = "a1_3_zahlen",
                speaker = Speaker.SARA,
                german = "zwanzig, fünfzig, hundert",
                romanUrduMeaning = "20, 50, 100 (German flips ones before tens: 21 = einundzwanzig)",
                exampleGerman = "Ein Kaffee kostet drei Euro fünfzig.",
                exampleRomanUrdu = "One coffee costs three euros fifty.",
                characterReactionRomanUrdu = "Sara: Say 24 as 'vier-und-zwanzig' (four and twenty)!",
                visualKey = WordVisualKey.PRICE_TAG
            ),
            LearnWordSlide(
                id = "a1_3_uhrzeit",
                speaker = Speaker.ALI,
                german = "Wie spät ist es?",
                romanUrduMeaning = "What time is it?",
                exampleGerman = "Es ist halb neun — also 8:30 Uhr.",
                exampleRomanUrdu = "It is half past eight (literally half to nine).",
                characterReactionRomanUrdu = "Ali: Tricky rule! 'halb neun' means 8:30, NOT 9:30!",
                visualKey = WordVisualKey.PUNCTUAL_WATCH
            ),
            LearnWordSlide(
                id = "a1_3_speisekarte",
                speaker = Speaker.LENA,
                german = "Speisekarte",
                gender = WordGender.DIE,
                plural = "Speisekarten",
                romanUrduMeaning = "menu",
                exampleGerman = "Hier ist die Speisekarte. Was möchten Sie bestellen?",
                exampleRomanUrdu = "Here is the menu. What would you like to order?",
                characterReactionRomanUrdu = "Lena: Today we have fresh Apfelkuchen and hot Kaffee!",
                visualKey = WordVisualKey.COFFEE_BREAKFAST
            ),
            LearnWordSlide(
                id = "a1_3_kuchen",
                speaker = Speaker.BRUNO,
                german = "Kuchen",
                gender = WordGender.DER,
                plural = "Kuchen",
                romanUrduMeaning = "cake",
                exampleGerman = "Ich möchte einen Kuchen und einen Tee, bitte.",
                exampleRomanUrdu = "I would like a cake and a tea, please.",
                characterReactionRomanUrdu = "Bruno: Brumm! Notice 'einen' because der Kuchen is masculine!",
                visualKey = WordVisualKey.COFFEE_BREAKFAST
            ),
            LearnWordSlide(
                id = "a1_3_rechnung",
                speaker = Speaker.LENA,
                german = "Rechnung",
                gender = WordGender.DIE,
                plural = "Rechnungen",
                romanUrduMeaning = "bill / check",
                exampleGerman = "Die Rechnung, bitte! Zusammen oder getrennt?",
                exampleRomanUrdu = "The bill, please! Together or separately?",
                characterReactionRomanUrdu = "Lena: In Germany waiters always ask 'Zusammen oder getrennt?'.",
                visualKey = WordVisualKey.PRICE_TAG
            ),
            LearnWordSlide(
                id = "a1_3_kosten",
                speaker = Speaker.OMAR,
                german = "Was kostet das?",
                romanUrduMeaning = "How much does that cost?",
                exampleGerman = "Was kostet ein Brötchen? — Nur achtzig Cent.",
                exampleRomanUrdu = "How much is a bread roll? — Only eighty cents.",
                characterReactionRomanUrdu = "Omar: Super cheap breakfast at the bakery!",
                visualKey = WordVisualKey.SHOPPING_BAG
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a1_3_tip_ordering",
            speaker = Speaker.SARA,
            title = "Polite Ordering & ein / eine / einen",
            oneLineIdeaRomanUrdu = "After 'möchten / haben / nehmen', masculine 'ein' changes to 'einen' (Akkusativ!).",
            formula = "Ich möchte  +  einen (der) / eine (die) / ein (das)  +  Sache, bitte.",
            examples = listOf(
                GrammarExample("Ich möchte einen Kaffee.", "der Kaffee → einen", "I'd like a coffee."),
                GrammarExample("Ich möchte eine Cola.", "die Cola → eine", "I'd like a cola."),
                GrammarExample("Ich möchte ein Wasser.", "das Wasser → ein", "I'd like a water."),
                GrammarExample("Das kostet fünf Euro.", "Singular: kostet / Plural: kosten", "That costs 5 euros.")
            ),
            commonMistakeRomanUrdu = "Only 'der' changes to 'einen' in Akkusativ! 'die' and 'das' stay 'eine' and 'ein'."
        ),

        dialogueTitle = "Episode 2: First Coffee at Café Lena",
        dialogueLines = listOf(
            DialogueLine(Speaker.LENA, "Hallo ihr zwei! Hier ist die Speisekarte. Was darf es sein?", "Hello you two! Here is the menu. What can I get you?"),
            DialogueLine(Speaker.ALI, "Guten Tag! Ich möchte bitte einen Kaffee und ein Stück Kuchen.", "Good day! I would like a coffee and a piece of cake, please."),
            DialogueLine(Speaker.SARA, "Für mich einen Tee mit Zitrone, bitte.", "For me a tea with lemon, please."),
            DialogueLine(Speaker.ALI, "Entschuldigung, wie spät ist es eigentlich?", "Excuse me, what time is it actually?"),
            DialogueLine(Speaker.SARA, "Es ist halb elf — wir haben noch dreißig Minuten Zeit.", "It is 10:30 — we still have 30 minutes."),
            DialogueLine(Speaker.ALI, "Super! Die Rechnung, bitte! Was kostet das zusammen?", "Great! The bill, please! How much is that together?"),
            DialogueLine(Speaker.LENA, "Das macht acht Euro fünfzig, bitte. Mit Karte oder bar?", "That comes to 8 euros 50, please. Card or cash?"),
            DialogueLine(Speaker.ALI, "Hier sind zehn Euro. Stimmt so!", "Here are 10 euros. Keep the change!")
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a1_3_p1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.LENA,
                audioGerman = "Das macht acht Euro fünfzig, bitte.",
                promptRomanUrdu = "What is the total price?",
                options = listOf("€8.50", "€18.05", "€5.80"),
                correctIndex = 0,
                explanationRomanUrdu = "'acht Euro fünfzig' = 8 euros 50 cents."
            ),
            PracticeDrill.MatchingPairs(
                id = "a1_3_p2",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Match the café and time phrases",
                pairs = listOf(
                    "die Speisekarte" to "menu",
                    "die Rechnung" to "bill / check",
                    "halb neun" to "8:30",
                    "Stimmt so!" to "Keep the change!"
                ),
                explanationRomanUrdu = "Always remember 'halb' counts forward to the next hour!"
            ),
            PracticeDrill.TapTheWords(
                id = "a1_3_p3",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.BRUNO,
                promptRomanUrdu = "Build: 'I would like a coffee, please.'",
                targetSentenceTokens = listOf("Ich", "möchte", "einen", "Kaffee,", "bitte."),
                wordBank = listOf("einen", "Kaffee,", "bitte.", "eine", "möchte", "Ich"),
                explanationRomanUrdu = "'der Kaffee' becomes 'einen Kaffee' after 'möchte'!"
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a1_3_p4",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Die Rechnung, bitte! Mit Karte, bitte.",
                romanUrduMeaning = "The bill, please! By card, please.",
                tipRomanUrdu = "Soft whispery 'ch' in 'Rechnung'."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a1_3_ta1",
                speaker = Speaker.SARA,
                audioGerman = "Es ist halb elf. Wir treffen uns um elf Uhr.",
                promptRomanUrdu = "What time is it right now?",
                options = listOf("10:30", "11:30", "11:00"),
                correctIndex = 0,
                explanationRomanUrdu = "'halb elf' means half way to eleven = 10:30."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a1_3_ta2",
                speaker = Speaker.LENA,
                targetGerman = "Ich hätte gern einen Tee und ein Wasser, bitte.",
                romanUrduMeaning = "I would like a tea and a water, please.",
                pronunciationTip = "'hätte' uses a short crisp 'eh' sound."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a1_3_ta3",
                speaker = Speaker.ALI,
                passageGerman = "Der Kaffee kostet drei Euro. Der Kuchen kostet vier Euro fünfzig. Ali zahlt bar mit zehn Euro.",
                promptRomanUrdu = "How much do the coffee and cake cost together?",
                options = listOf("€7.50", "€6.50", "€8.00"),
                correctIndex = 0,
                explanationRomanUrdu = "3.00 + 4.50 = 7.50 Euro."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a1_3_ta4",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Order a drink politely in German (with 'möchte' or 'hätte gern' and 'bitte').",
                hintRomanUrdu = "Pattern: Ich möchte einen Kaffee, bitte.",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ich"),
                    listOf("möchte", "moechte", "hätte", "haette"),
                    listOf("bitte")
                ),
                minWords = 4,
                sampleAnswerGerman = "Ich möchte einen Kaffee, bitte.",
                explanationRomanUrdu = "Polite requests in Germany always include 'bitte'!"
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a1_3_tb1",
                speaker = Speaker.OMAR,
                audioGerman = "Ein Brötchen kostet achtzig Cent, zwei Brötchen kosten einen Euro sechzig.",
                promptRomanUrdu = "How much does ONE bread roll cost?",
                options = listOf("80 cents", "€1.60", "60 cents"),
                correctIndex = 0,
                explanationRomanUrdu = "'achtzig Cent' = 80 cents."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a1_3_tb2",
                speaker = Speaker.ALI,
                targetGerman = "Was kostet der Kuchen? Kann ich mit Karte zahlen?",
                romanUrduMeaning = "How much is the cake? Can I pay by card?",
                pronunciationTip = "'zahlen' starts with a sharp 'ts' sound: TSAH-len."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a1_3_tb3",
                speaker = Speaker.LENA,
                passageGerman = "Lena fragt: 'Zusammen oder getrennt?' Sara sagt: 'Zusammen, ich lade Ali ein!'",
                promptRomanUrdu = "How will Sara and Ali pay?",
                options = listOf("Together (Sara pays)", "Separately", "They forgot their money"),
                correctIndex = 0,
                explanationRomanUrdu = "'zusammen' = together; 'ich lade dich ein' = my treat!"
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a1_3_tb4",
                speaker = Speaker.LENA,
                promptRomanUrdu = "Ask for the bill politely and say how much something costs.",
                hintRomanUrdu = "Example: Die Rechnung, bitte! Was kostet das?",
                requiredKeywordsAnyGroup = listOf(
                    listOf("rechnung", "kostet"),
                    listOf("bitte", "was")
                ),
                minWords = 3,
                sampleAnswerGerman = "Die Rechnung, bitte! Was kostet das?",
                explanationRomanUrdu = "Short, polite, and used in every German café."
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.LENA,
                title = "Café Phrase Cheat Sheet",
                explanationRomanUrdu = "Four magic lines cover 90% of German cafés.",
                newExamples = listOf(
                    GrammarExample("Die Speisekarte, bitte!", "Menu", "The menu, please!"),
                    GrammarExample("Die Rechnung, bitte!", "Bill", "The bill, please!"),
                    GrammarExample("Stimmt so!", "Tip", "Keep the change!")
                ),
                quickTipRomanUrdu = "Practice them in our 3D Café scene too!"
            ),
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Quick Akkusativ: ein → einen",
                explanationRomanUrdu = "Only masculine nouns (der) change their article after 'möchten / haben'.",
                newExamples = listOf(
                    GrammarExample("der Tee → einen Tee", "Masculine changes", "a tea"),
                    GrammarExample("das Wasser → ein Wasser", "Neuter stays same", "a water")
                ),
                quickTipRomanUrdu = "Check the gender of your favorite drinks!"
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.OMAR,
                title = "Hearing Prices Fast",
                explanationRomanUrdu = "Numbers before 'Euro' are euros; numbers after are cents.",
                newExamples = listOf(
                    GrammarExample("drei Euro fünfzig", "3.50 €", "Three euros fifty")
                ),
                quickTipRomanUrdu = "Tap Slow 0.7× when practicing prices."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Ordering With Confidence",
                explanationRomanUrdu = "Use 'Ich hätte gern…' for extra-polite restaurant German.",
                newExamples = listOf(
                    GrammarExample("Ich hätte gern einen Kaffee.", "Polite order", "I would like a coffee.")
                ),
                quickTipRomanUrdu = "Stress the drink name clearly."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Watch 'halb' Times",
                explanationRomanUrdu = "Always subtract 30 minutes from the stated hour for 'halb'.",
                newExamples = listOf(
                    GrammarExample("halb neun = 8:30", "Half TO nine", "Half past eight")
                ),
                quickTipRomanUrdu = "Think of it as 'half of the ninth hour'."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Write 'möchte' Without Umlaut",
                explanationRomanUrdu = "No ö key? Write 'moechte' — we accept both!",
                newExamples = listOf(
                    GrammarExample("Ich moechte einen Tee, bitte.", "Accepted spelling", "I would like a tea.")
                ),
                quickTipRomanUrdu = "Always end polite requests with 'bitte'."
            )
        )
    )
}
