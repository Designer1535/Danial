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

object UnitA2_6ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A2_6",
        code = "A2-6",
        titleGerman = "Reisen & Verkehr",
        subtitleRomanUrdu = "Train tickets, hotel bookings, and travel stories",
        nextUnitTitle = "A2-7: Freizeit, Freunde & Medien",

        learnWords = listOf(
            LearnWordSlide(
                id = "a2_6_fahrkarte",
                speaker = Speaker.SARA,
                german = "Fahrkarte",
                gender = WordGender.DIE,
                plural = "die Fahrkarten",
                romanUrduMeaning = "travel ticket",
                exampleGerman = "Ich kaufe eine Fahrkarte nach Hamburg.",
                exampleRomanUrdu = "I am buying a ticket to Hamburg.",
                characterReactionRomanUrdu = "Sara: On ticket machines, check 'Einfach' (one-way) vs 'Hin und zurück' (round trip)!",
                visualKey = WordVisualKey.TRAIN_TRAVEL
            ),
            LearnWordSlide(
                id = "a2_6_gleis",
                speaker = Speaker.ALI,
                german = "Gleis",
                gender = WordGender.DAS,
                plural = "die Gleise",
                romanUrduMeaning = "train platform",
                exampleGerman = "Der Zug nach München fährt auf Gleis 7 ab.",
                exampleRomanUrdu = "The train to Munich departs from platform 7.",
                characterReactionRomanUrdu = "Ali: Announcements sometimes change the Gleis at the last minute — listen closely!",
                visualKey = WordVisualKey.TRAIN_TRAVEL
            ),
            LearnWordSlide(
                id = "a2_6_verspaetung",
                speaker = Speaker.ALI,
                german = "Verspätung",
                gender = WordGender.DIE,
                plural = "die Verspätungen",
                romanUrduMeaning = "delay (being late)",
                exampleGerman = "Der ICE hat leider zwanzig Minuten Verspätung.",
                exampleRomanUrdu = "Unfortunately, the ICE fast train is delayed by twenty minutes.",
                characterReactionRomanUrdu = "Sara: 'Verspätung haben' = to be delayed. Very common on German trains!",
                visualKey = WordVisualKey.PUNCTUAL_WATCH
            ),
            LearnWordSlide(
                id = "a2_6_umsteigen",
                speaker = Speaker.HERR_WEBER,
                german = "umsteigen",
                romanUrduMeaning = "to transfer (change train/bus)",
                exampleGerman = "Sie müssen in Frankfurt umsteigen.",
                exampleRomanUrdu = "You have to change trains in Frankfurt.",
                characterReactionRomanUrdu = "Herr Weber: 'einsteigen' = get on, 'aussteigen' = get off, 'umsteigen' = transfer!",
                visualKey = WordVisualKey.TRAIN_TRAVEL
            ),
            LearnWordSlide(
                id = "a2_6_unterkunft",
                speaker = Speaker.SARA,
                german = "Hotel / Unterkunft",
                gender = WordGender.DIE,
                plural = "die Unterkünfte",
                romanUrduMeaning = "accommodation / hotel",
                exampleGerman = "Wir haben eine ruhige Unterkunft im Zentrum gebucht.",
                exampleRomanUrdu = "We booked a quiet hotel in the city center.",
                characterReactionRomanUrdu = "Sara: 'Einzelzimmer' = single room, 'Doppelzimmer' = double room!",
                visualKey = WordVisualKey.HOME_KEY
            ),
            LearnWordSlide(
                id = "a2_6_gepaeck",
                speaker = Speaker.ALI,
                german = "Gepäck",
                gender = WordGender.DAS,
                romanUrduMeaning = "luggage",
                exampleGerman = "Mein Gepäck ist zu schwer für den Flug.",
                exampleRomanUrdu = "My luggage is too heavy for the flight.",
                characterReactionRomanUrdu = "Ali: 'das Gepäck' has no plural form — always keep it singular!",
                visualKey = WordVisualKey.SHOPPING_BAG
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a2_6_tip_nebensatz",
            speaker = Speaker.SARA,
            title = "Subordinate Clauses: weil, dass, wenn",
            oneLineIdeaRomanUrdu = "After 'weil' (because), 'dass' (that), or 'wenn' (if/when), the conjugated verb moves straight to the END of the clause!",
            formula = "Hauptsatz, + weil / dass / wenn + ... + VERB (end)",
            examples = listOf(
                GrammarExample("Ich komme später, weil der Zug Verspätung hat.", "weil ... hat", "I will arrive later because the train is delayed."),
                GrammarExample("Ich hoffe, dass das Hotel sauber ist.", "dass ... ist", "I hope that the hotel is clean."),
                GrammarExample("Wenn ich Urlaub habe, fahre ich ans Meer.", "Wenn ... habe, fahre", "When I have vacation, I go to the sea.")
            ),
            commonMistakeRomanUrdu = "Wrong: 'weil ich habe keine Zeit'.  •  Right: 'weil ich keine Zeit habe.' (verb at the END!)"
        ),

        dialogueTitle = "Travel Plans at the Station",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Entschuldigung, fährt dieser Zug direkt nach Köln?",
                romanUrdu = "Excuse me, does this train go directly to Cologne?"
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Nein, Sie müssen in Hannover umsteigen.",
                romanUrdu = "No, you have to change trains in Hanover."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Oh, danke! Ich hoffe, dass ich den Anschluss bekomme.",
                romanUrdu = "Oh, thank you! I hope I catch the connecting train."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Bestimmt! Aber eilen Sie sich, weil der Zug gleich abfährt.",
                romanUrdu = "Definitely! But hurry, because the train is about to depart."
            )
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a2_6_p_l1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.SARA,
                audioGerman = "Der Zug nach Berlin fährt auf Gleis vier ab.",
                promptRomanUrdu = "Which platform does the train depart from?",
                options = listOf("Platform 4", "Platform 14", "Platform 7"),
                correctIndex = 0,
                explanationRomanUrdu = "'auf Gleis vier' = on platform 4."
            ),
            PracticeDrill.TapTheWords(
                id = "a2_6_p_t1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Build the clause: 'because the train is delayed'",
                targetSentenceTokens = listOf("weil", "der", "Zug", "Verspätung", "hat"),
                wordBank = listOf("hat", "Zug", "weil", "der", "Verspätung", "ist"),
                explanationRomanUrdu = "After 'weil', the verb ('hat') goes at the very end!"
            ),
            PracticeDrill.MatchingPairs(
                id = "a2_6_p_m1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                promptRomanUrdu = "Match the travel words:",
                pairs = listOf(
                    "die Fahrkarte" to "ticket",
                    "das Gleis" to "platform",
                    "umsteigen" to "to transfer",
                    "das Gepäck" to "luggage"
                ),
                explanationRomanUrdu = "Awesome! Now you can read and understand station signs confidently."
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a2_6_p_s1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Muss ich hier umsteigen?",
                romanUrduMeaning = "Do I have to change trains here?",
                tipRomanUrdu = "Pronounce 'st' in 'umsteigen' like 'sht': um-shtai-gen."
            ),
            PracticeDrill.ListenAndChoose(
                id = "a2_6_p_l2",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Achtung, der Zug hat heute fünfzehn Minuten Verspätung.",
                promptRomanUrdu = "How late is the train?",
                options = listOf("5 minutes", "15 minutes", "50 minutes"),
                correctIndex = 1,
                explanationRomanUrdu = "'fünfzehn Minuten' = 15 minutes late."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_6_ta_h1",
                speaker = Speaker.SARA,
                audioGerman = "Eine Fahrkarte hin und zurück nach Wien, bitte.",
                promptRomanUrdu = "Listening: What kind of ticket was asked for?",
                options = listOf("One-way", "Round trip (return)", "Monthly pass"),
                correctIndex = 1,
                explanationRomanUrdu = "'hin und zurück' = round-trip / return ticket!"
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_6_ta_h2",
                speaker = Speaker.ALI,
                audioGerman = "Ich nehme den Zug, weil er schneller als das Auto ist.",
                promptRomanUrdu = "Listening: Why is Ali taking the train?",
                options = listOf("Because it is faster than the car", "Because the car is broken", "Because the shop is close"),
                correctIndex = 0,
                explanationRomanUrdu = "'weil er schneller als das Auto ist' = because it is faster than the car."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_6_ta_s1",
                speaker = Speaker.ALI,
                targetGerman = "Ich habe ein Doppelzimmer mit Frühstück gebucht.",
                romanUrduMeaning = "I booked a double room with breakfast.",
                pronunciationTip = "'Frühstück' = Frueh-shtuek."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_6_ta_l1",
                speaker = Speaker.SARA,
                passageGerman = "Reiseinfo: Wegen Bauarbeiten fährt der Zug RE1 heute nur bis Potsdam. Ab Potsdam nehmen Sie bitte den Ersatzbus nach Brandenburg.",
                promptRomanUrdu = "Reading: How do you travel after Potsdam?",
                options = listOf("By train", "By replacement bus (Ersatzbus)", "By taxi"),
                correctIndex = 1,
                explanationRomanUrdu = "'den Ersatzbus' = replacement bus."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_6_ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Write a sentence using 'weil' or 'dass' (verb at the END!).",
                hintRomanUrdu = "Include: 'weil'/'dass' and 'ist'/'hat'/'habe'/'komme' (min 5 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("weil", "dass", "wenn"),
                    listOf("ich", "der", "das", "die", "wir"),
                    listOf("ist", "hat", "habe", "bin", "komme", "fahre")
                ),
                minWords = 5,
                sampleAnswerGerman = "Ich bleibe hier, weil der Zug Verspätung hat.",
                explanationRomanUrdu = "Put a comma before 'weil/dass/wenn' and send the verb to the END!"
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_6_tb_h1",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Sie müssen an der nächsten Haltestelle aussteigen.",
                promptRomanUrdu = "Listening: What should you do at the next stop?",
                options = listOf("Get off the train", "Show your ticket", "Buy food"),
                correctIndex = 0,
                explanationRomanUrdu = "'aussteigen' = get off!"
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_6_tb_h2",
                speaker = Speaker.SARA,
                audioGerman = "Das Hotel liegt sehr ruhig, nur fünf Minuten vom Strand.",
                promptRomanUrdu = "Listening: How is the hotel's location?",
                options = listOf("5 minutes from the beach", "Inside the airport", "In a very noisy place"),
                correctIndex = 0,
                explanationRomanUrdu = "'ruhig, nur fünf Minuten vom Strand' = quiet and close to the beach."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_6_tb_s1",
                speaker = Speaker.SARA,
                targetGerman = "Wann fährt der nächste Bus zum Flughafen?",
                romanUrduMeaning = "When does the next bus to the airport leave?",
                pronunciationTip = "'Flughafen' = Fluug-haa-fen."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_6_tb_l1",
                speaker = Speaker.ALI,
                passageGerman = "Check-in im Hotel Panorama ist ab 15 Uhr möglich. Check-out bitte bis 11 Uhr. Frühstück gibt es von 7 bis 10 Uhr.",
                promptRomanUrdu = "Reading: By what time must you check out?",
                options = listOf("10 AM", "11 AM", "3 PM"),
                correctIndex = 1,
                explanationRomanUrdu = "'Check-out bitte bis 11 Uhr' = by 11 AM."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_6_tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Write where you will go if you have vacation ('wenn').",
                hintRomanUrdu = "Include: 'wenn', 'ich', and 'fahre'/'fliege'/'bleibe' (min 5 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("wenn"),
                    listOf("ich"),
                    listOf("fahre", "fliege", "bleibe", "besuche", "reise")
                ),
                minWords = 5,
                sampleAnswerGerman = "Wenn ich Urlaub habe, fahre ich nach München.",
                explanationRomanUrdu = "'Wenn ..., verb + subject' (Verb-Verb right across the comma!)."
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Subordinate Clause Quick Fix: weil / dass / wenn",
                explanationRomanUrdu = "As soon as you add comma + weil/dass/wenn, the conjugated verb jumps straight to the end!",
                newExamples = listOf(
                    GrammarExample("Ich kaufe ein Ticket, weil ich reisen möchte.", "weil ... möchte", "I am buying a ticket because I want to travel."),
                    GrammarExample("Er sagt, dass er morgen kommt.", "dass ... kommt", "He says that he is coming tomorrow.")
                ),
                quickTipRomanUrdu = "Remember the verb-kickers: weil, dass, wenn!"
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                title = "Listening Quick Fix: Announcements",
                explanationRomanUrdu = "'Gleis' = platform, 'Verspätung' = delay, 'hin und zurück' = round trip.",
                newExamples = listOf(
                    GrammarExample("Achtung auf Gleis zwei!", "Gleis zwei", "Attention on platform 2!")
                ),
                quickTipRomanUrdu = "Listen closely for numbers like 'fünfzehn' (15) vs 'fünfzig' (50)."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Reading Quick Fix: Travel Rules",
                explanationRomanUrdu = "ab = starting from, bis = until, Ersatzbus = replacement bus, Frühstück = breakfast.",
                newExamples = listOf(
                    GrammarExample("Das Frühstück kostet 12 Euro.", "Frühstück", "Breakfast costs 12 euros.")
                ),
                quickTipRomanUrdu = "Quickly separate check-in and check-out times."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Writing Quick Fix: Comma + Verb",
                explanationRomanUrdu = "'Ich komme später, weil ... hat.' Always include the comma!",
                newExamples = listOf(
                    GrammarExample("Ich hoffe, dass alles klappt.", "dass ... klappt", "I hope that everything works out.")
                ),
                quickTipRomanUrdu = "Putting the verb at the end makes your B1/B2 writing much stronger."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Speaking Quick Fix: Train Trio",
                explanationRomanUrdu = "einsteigen (get on), umsteigen (transfer), aussteigen (get off) — 'st' = 'sht' in all three!",
                newExamples = listOf(
                    GrammarExample("Wir steigen hier aus.", "aussteigen", "We are getting off here.")
                ),
                quickTipRomanUrdu = "Retry or no-penalty skip is available."
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                title = "Vocabulary Quick Fix: Travel",
                explanationRomanUrdu = "die Fahrkarte, das Gleis, die Verspätung, das Gepäck, die Unterkunft.",
                newExamples = listOf(
                    GrammarExample("Wo kann ich meine Fahrkarte kaufen?", "Fahrkarte", "Where can I buy my ticket?")
                ),
                quickTipRomanUrdu = "'das Gepäck' is always singular!"
            )
        )
    )
}
