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

object UnitA2_2ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A2_2",
        code = "A2-2",
        titleGerman = "Wohnen & Stadt",
        subtitleRomanUrdu = "Finding an apartment, rent, rooms, and giving directions",
        nextUnitTitle = "A2-3: Einkaufen & Geld",

        learnWords = listOf(
            LearnWordSlide(
                id = "a2_2_wohnung",
                speaker = Speaker.ALI,
                german = "Wohnung",
                gender = WordGender.DIE,
                plural = "die Wohnungen",
                romanUrduMeaning = "flat / apartment",
                exampleGerman = "Ich suche eine günstige Wohnung in Berlin.",
                exampleRomanUrdu = "I am looking for an affordable apartment in Berlin.",
                characterReactionRomanUrdu = "Ali: Finding a good Wohnung in Germany is the biggest mission!",
                visualKey = WordVisualKey.HOME_KEY
            ),
            LearnWordSlide(
                id = "a2_2_miete",
                speaker = Speaker.HERR_WEBER,
                german = "Miete",
                gender = WordGender.DIE,
                plural = "die Mieten",
                romanUrduMeaning = "rent",
                exampleGerman = "Die Miete kostet 600 Euro warm.",
                exampleRomanUrdu = "The rent is 600 euros including heating and utilities.",
                characterReactionRomanUrdu = "Sara: 'Kaltmiete' = base rent only, 'Warmmiete' = water and heating included!",
                visualKey = WordVisualKey.PRICE_TAG
            ),
            LearnWordSlide(
                id = "a2_2_schluessel",
                speaker = Speaker.ALI,
                german = "Schlüssel",
                gender = WordGender.DER,
                plural = "die Schlüssel",
                romanUrduMeaning = "key",
                exampleGerman = "Der Schlüssel liegt auf dem Tisch.",
                exampleRomanUrdu = "The key is lying on the table.",
                characterReactionRomanUrdu = "Sara: 'liegt auf dem Tisch' = fixed position, so use Dativ!",
                visualKey = WordVisualKey.HOME_KEY
            ),
            LearnWordSlide(
                id = "a2_2_links",
                speaker = Speaker.SARA,
                german = "links / rechts",
                romanUrduMeaning = "left / right",
                exampleGerman = "Gehen Sie an der Ampel nach links.",
                exampleRomanUrdu = "Turn left at the traffic light.",
                characterReactionRomanUrdu = "Sara: 'geradeaus' = straight ahead! With these 3 words you never get lost.",
                visualKey = WordVisualKey.MAP_COMPASS
            ),
            LearnWordSlide(
                id = "a2_2_bahnhof",
                speaker = Speaker.ALI,
                german = "Bahnhof",
                gender = WordGender.DER,
                plural = "die Bahnhöfe",
                romanUrduMeaning = "train station",
                exampleGerman = "Die Wohnung ist nah am Bahnhof.",
                exampleRomanUrdu = "The apartment is close to the train station.",
                characterReactionRomanUrdu = "Herr Weber: 'nah am Bahnhof' — super easy for getting to the office!",
                visualKey = WordVisualKey.MAP_COMPASS
            ),
            LearnWordSlide(
                id = "a2_2_nachbar",
                speaker = Speaker.ALI,
                german = "Nachbar",
                gender = WordGender.DER,
                plural = "die Nachbarn",
                romanUrduMeaning = "neighbor",
                exampleGerman = "Mein Nachbar ist sehr freundlich und ruhig.",
                exampleRomanUrdu = "My neighbor is very friendly and quiet.",
                characterReactionRomanUrdu = "Ali: After 10 PM in Germany is 'Ruhezeit' (quiet hours) — keeps neighbors happy!",
                visualKey = WordVisualKey.HOME_KEY
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a2_2_tip_wechsel",
            speaker = Speaker.SARA,
            title = "Two-Way Prepositions (Wo? vs Wohin?)",
            oneLineIdeaRomanUrdu = "With in, auf, an, unter, neben: if something stays in ONE place (Wo?), use Dativ! If there is movement to a place (Wohin?), use Akkusativ!",
            formula = "Wo? (location) → DATIV (dem/der)   •   Wohin? (movement) → AKKUSATIV (den/die/das)",
            examples = listOf(
                GrammarExample("Der Schlüssel liegt auf dem Tisch.", "Wo? → dem Tisch", "The key is lying on the table."),
                GrammarExample("Ich lege den Schlüssel auf den Tisch.", "Wohin? → den Tisch", "I am putting the key onto the table."),
                GrammarExample("Die Lampe hängt über dem Bett.", "Wo? → dem Bett", "The lamp hangs above the bed.")
            ),
            commonMistakeRomanUrdu = "Wrong: 'Ich hänge das Bild an der Wand.'  •  Right: 'an die Wand' (because you are moving it — Wohin?)"
        ),

        dialogueTitle = "Ali Asks for Directions",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Entschuldigung, Herr Weber! Wie komme ich zur neuen Wohnung?",
                romanUrdu = "Excuse me, Mr. Weber! How do I get to the new apartment?"
            ),
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Gehen Sie hier geradeaus und an der Ampel nach links.",
                romanUrdu = "Go straight ahead here and turn left at the traffic light."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Ist das weit vom Bahnhof?",
                romanUrdu = "Is it far from the train station?"
            ),
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Nein, nur fünf Minuten zu Fuß! Der Supermarkt ist direkt neben dem Haus.",
                romanUrdu = "No, only five minutes on foot! The supermarket is right next to the building."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Super! Und die Miete ist wirklich günstig.",
                romanUrdu = "Great! And the rent is really affordable."
            )
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a2_2_p_l1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Gehen Sie geradeaus und an der Ampel nach links.",
                promptRomanUrdu = "What directions did Mr. Weber give?",
                options = listOf("Go straight and turn left at the light", "Turn around and go right", "Take the train to the station"),
                correctIndex = 0,
                explanationRomanUrdu = "'geradeaus' = straight ahead, 'nach links' = to the left!"
            ),
            PracticeDrill.TapTheWords(
                id = "a2_2_p_t1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Build the sentence: 'The key is on the table.' (Wo? → Dativ)",
                targetSentenceTokens = listOf("Der", "Schlüssel", "liegt", "auf", "dem", "Tisch"),
                wordBank = listOf("Tisch", "dem", "Der", "auf", "den", "Schlüssel", "liegt"),
                explanationRomanUrdu = "The key is not moving (Wo?), so use Dativ 'auf dem Tisch'!"
            ),
            PracticeDrill.MatchingPairs(
                id = "a2_2_p_m1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Match the words with their meanings:",
                pairs = listOf(
                    "die Miete" to "rent",
                    "der Schlüssel" to "key",
                    "der Nachbar" to "neighbor",
                    "der Bahnhof" to "train station"
                ),
                explanationRomanUrdu = "Nice work! These are key words for talking about home and the city."
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a2_2_p_s1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Ich suche eine Wohnung in der Nähe.",
                romanUrduMeaning = "I am looking for an apartment nearby.",
                tipRomanUrdu = "In 'Nähe', pronounce 'ä' as an open 'ae' (Nae-he)."
            ),
            PracticeDrill.ListenAndChoose(
                id = "a2_2_p_l2",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.SARA,
                audioGerman = "Der Supermarkt ist direkt neben dem Haus.",
                promptRomanUrdu = "Where is the supermarket?",
                options = listOf("Right next to the building", "Behind the station", "Outside the city"),
                correctIndex = 0,
                explanationRomanUrdu = "'direkt neben dem Haus' = right next to the house/building."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_2_ta_h1",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Die Warmmiete kostet sechshundert Euro.",
                promptRomanUrdu = "Listening: How much is the warm rent?",
                options = listOf("500 Euro", "600 Euro", "700 Euro"),
                correctIndex = 1,
                explanationRomanUrdu = "'sechshundert' = 600 euros."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_2_ta_h2",
                speaker = Speaker.ALI,
                audioGerman = "Gehen Sie an der Ampel nach rechts.",
                promptRomanUrdu = "Listening: Which way should you turn at the light?",
                options = listOf("Left (links)", "Right (rechts)", "Straight (geradeaus)"),
                correctIndex = 1,
                explanationRomanUrdu = "'nach rechts' = to the right."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_2_ta_s1",
                speaker = Speaker.ALI,
                targetGerman = "Der Schlüssel liegt auf dem Tisch.",
                romanUrduMeaning = "The key is lying on the table.",
                pronunciationTip = "Say 'sch' and 'ü' clearly in 'Schlüssel'."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_2_ta_l1",
                speaker = Speaker.SARA,
                passageGerman = "Anzeige: Helle 2-Zimmer-Wohnung, 55 qm, mit Balkon. Kaltmiete: 550 €. Nur 3 Minuten vom Bahnhof entfernt.",
                promptRomanUrdu = "Reading: What does this apartment have?",
                options = listOf("Only 1 room", "2 rooms and a balcony", "A garden and pool"),
                correctIndex = 1,
                explanationRomanUrdu = "'2-Zimmer-Wohnung ... mit Balkon'."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_2_ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Say that the key or phone is lying on the table.",
                hintRomanUrdu = "Include: 'auf', 'dem', and 'Tisch' (min 5 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("auf"),
                    listOf("dem"),
                    listOf("tisch")
                ),
                minWords = 5,
                sampleAnswerGerman = "Mein Schlüssel liegt auf dem Tisch.",
                explanationRomanUrdu = "Wo? (location) = Dativ → 'auf dem Tisch'."
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_2_tb_h1",
                speaker = Speaker.SARA,
                audioGerman = "Die Haltestelle ist gleich um die Ecke.",
                promptRomanUrdu = "Listening: Where is the bus stop?",
                options = listOf("Right around the corner", "2 kilometers away", "Inside the train station"),
                correctIndex = 0,
                explanationRomanUrdu = "'um die Ecke' = just around the corner."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_2_tb_h2",
                speaker = Speaker.ALI,
                audioGerman = "Ich stelle die Lampe neben das Sofa.",
                promptRomanUrdu = "Listening: Where is Ali putting the lamp?",
                options = listOf("Next to the sofa", "In the kitchen", "By the door"),
                correctIndex = 0,
                explanationRomanUrdu = "'neben das Sofa' (Wohin? Akkusativ) = next to the sofa."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_2_tb_s1",
                speaker = Speaker.HERR_WEBER,
                targetGerman = "Gehen Sie hier geradeaus.",
                romanUrduMeaning = "Go straight ahead here.",
                pronunciationTip = "'geradeaus' = ge-raa-de-aus."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_2_tb_l1",
                speaker = Speaker.ALI,
                passageGerman = "Mein neuer Nachbar heißt Thomas. Er wohnt über mir im dritten Stock und hilft mir oft mit Paketen.",
                promptRomanUrdu = "Reading: Where does Thomas live?",
                options = listOf("Below on the ground floor", "Above on the third floor", "In another city"),
                correctIndex = 1,
                explanationRomanUrdu = "'über mir im dritten Stock' = above me on the 3rd floor."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_2_tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Say that you are looking for an affordable apartment in Berlin or your city.",
                hintRomanUrdu = "Include: 'suche', 'eine', and 'Wohnung' (min 5 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("suche"),
                    listOf("eine"),
                    listOf("wohnung")
                ),
                minWords = 5,
                sampleAnswerGerman = "Ich suche eine günstige Wohnung in Berlin.",
                explanationRomanUrdu = "'die Wohnung' is feminine, so use 'eine Wohnung'."
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Wo? vs Wohin? Quick Fix",
                explanationRomanUrdu = "Ask yourself: 'Where is it staying?' = Dativ (dem/der). 'Where is it moving to?' = Akkusativ (den/die/das).",
                newExamples = listOf(
                    GrammarExample("Die Tasche steht unter dem Stuhl.", "Wo? → dem Stuhl", "The bag is under the chair."),
                    GrammarExample("Ich stelle die Tasche unter den Stuhl.", "Wohin? → den Stuhl", "I am putting the bag under the chair.")
                ),
                quickTipRomanUrdu = "liegen/stehen = Wo? (Dativ) • legen/stellen = Wohin? (Akkusativ)."
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                title = "Listening Quick Fix: Directions",
                explanationRomanUrdu = "links (left), rechts (right), geradeaus (straight ahead), and um die Ecke (around the corner).",
                newExamples = listOf(
                    GrammarExample("Biegen Sie an der Post nach rechts ab.", "nach rechts", "Turn right at the post office.")
                ),
                quickTipRomanUrdu = "Play slow audio first to catch the direction."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Reading Quick Fix: Flat Ads",
                explanationRomanUrdu = "In ads: 'qm' = square meters, 'Zimmer' = rooms, 'Warmmiete' = total rent with utilities.",
                newExamples = listOf(
                    GrammarExample("Die Wohnung hat drei Zimmer und eine Küche.", "3 Zimmer", "The flat has 3 rooms and a kitchen.")
                ),
                quickTipRomanUrdu = "Always check numbers and 'mit / ohne' (with / without)."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Writing Quick Fix: Position Sentences",
                explanationRomanUrdu = "Pattern: Thing + liegt/steht + auf/in/neben + dem/der + place.",
                newExamples = listOf(
                    GrammarExample("Das Buch liegt in der Tasche.", "in der Tasche", "The book is in the bag.")
                ),
                quickTipRomanUrdu = "Always capitalize every German noun."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.HERR_WEBER,
                title = "Speaking Quick Fix: Clear Directions",
                explanationRomanUrdu = "Say 'rechts' and 'links' clearly; the 'ch' sound is soft from the back of the throat.",
                newExamples = listOf(
                    GrammarExample("Die Wohnung ist ruhig und hell.", "ruhig", "The apartment is quiet and bright.")
                ),
                quickTipRomanUrdu = "You can skip without penalty if the microphone does not work."
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                title = "Vocabulary Quick Fix: Home Words",
                explanationRomanUrdu = "der Schlüssel, die Miete, die Wohnung, der Nachbar — using them daily makes them stick.",
                newExamples = listOf(
                    GrammarExample("Der Aufzug ist leider kaputt.", "der Aufzug", "Unfortunately, the elevator is broken.")
                ),
                quickTipRomanUrdu = "Learn each noun with its blue/red/green gender color."
            )
        )
    )
}
