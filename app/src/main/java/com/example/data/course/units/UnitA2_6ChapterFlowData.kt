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
        subtitleRomanUrdu = "Train ticket, hotel booking aur safar ki kahani",
        nextUnitTitle = "A2-7: Freizeit, Freunde & Medien",

        learnWords = listOf(
            LearnWordSlide(
                id = "a2_6_fahrkarte",
                speaker = Speaker.SARA,
                german = "Fahrkarte",
                gender = WordGender.DIE,
                plural = "die Fahrkarten",
                romanUrduMeaning = "safar ka ticket",
                exampleGerman = "Ich kaufe eine Fahrkarte nach Hamburg.",
                exampleRomanUrdu = "Main Hamburg ka ticket khareed raha hoon.",
                characterReactionRomanUrdu = "Sara: Ticket machine par 'Einfach' (one-way) aur 'Hin und zurück' (return) check karein!",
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
                exampleRomanUrdu = "Munich ki train platform 7 se nikalti hai.",
                characterReactionRomanUrdu = "Ali: Announcements mein aksar aakhri minute par Gleis badal jata hai — dhyan rakhein!",
                visualKey = WordVisualKey.TRAIN_TRAVEL
            ),
            LearnWordSlide(
                id = "a2_6_verspaetung",
                speaker = Speaker.ALI,
                german = "Verspätung",
                gender = WordGender.DIE,
                plural = "die Verspätungen",
                romanUrduMeaning = "der / late hona (delay)",
                exampleGerman = "Der ICE hat leider zwanzig Minuten Verspätung.",
                exampleRomanUrdu = "Fast train afsos bees minute late hai.",
                characterReactionRomanUrdu = "Sara: 'Verspätung haben' = late hona. German trains par yeh bohat common lafz hai!",
                visualKey = WordVisualKey.PUNCTUAL_WATCH
            ),
            LearnWordSlide(
                id = "a2_6_umsteigen",
                speaker = Speaker.HERR_WEBER,
                german = "umsteigen",
                romanUrduMeaning = "train/bus badalna (transfer)",
                exampleGerman = "Sie müssen in Frankfurt umsteigen.",
                exampleRomanUrdu = "Aapko Frankfurt mein train badalni paregi.",
                characterReactionRomanUrdu = "Herr Weber: 'einsteigen' = sawar hona, 'aussteigen' = utarna, 'umsteigen' = badalna!",
                visualKey = WordVisualKey.TRAIN_TRAVEL
            ),
            LearnWordSlide(
                id = "a2_6_unterkunft",
                speaker = Speaker.SARA,
                german = "Hotel / Unterkunft",
                gender = WordGender.DIE,
                plural = "die Unterkünfte",
                romanUrduMeaning = "rehney ki jagah (hotel)",
                exampleGerman = "Wir haben eine ruhige Unterkunft im Zentrum gebucht.",
                exampleRomanUrdu = "Humne city center mein ek sukoon wala hotel book kiya.",
                characterReactionRomanUrdu = "Sara: 'Einzelzimmer' = single room, 'Doppelzimmer' = double room!",
                visualKey = WordVisualKey.HOME_KEY
            ),
            LearnWordSlide(
                id = "a2_6_gepaeck",
                speaker = Speaker.ALI,
                german = "Gepäck",
                gender = WordGender.DAS,
                romanUrduMeaning = "safar ka samaan (luggage)",
                exampleGerman = "Mein Gepäck ist zu schwer für den Flug.",
                exampleRomanUrdu = "Mera samaan flight ke liye bohat bhaari hai.",
                characterReactionRomanUrdu = "Ali: 'das Gepäck' ka plural nahi hota — hamesha singular rakhein!",
                visualKey = WordVisualKey.SHOPPING_BAG
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a2_6_tip_nebensatz",
            speaker = Speaker.SARA,
            title = "Nebensätze: weil, dass, wenn",
            oneLineIdeaRomanUrdu = "'weil' (kyunke), 'dass' (keh), ya 'wenn' (agar/jab) ke baad conjugated verb seedha sentence ke END mein chala jata hai!",
            formula = "Hauptsatz, + weil / dass / wenn + ... + VERB (end)",
            examples = listOf(
                GrammarExample("Ich komme später, weil der Zug Verspätung hat.", "weil ... hat", "Main late aaunga kyunke train late hai."),
                GrammarExample("Ich hoffe, dass das Hotel sauber ist.", "dass ... ist", "Mujhe umeed hai keh hotel saaf hoga."),
                GrammarExample("Wenn ich Urlaub habe, fahre ich ans Meer.", "Wenn ... habe, fahre", "Jab mujhe chhutti milti hai, main samandar par jata hoon.")
            ),
            commonMistakeRomanUrdu = "Ghalat: 'weil ich habe keine Zeit'.  •  Sahih: 'weil ich keine Zeit habe.' (Verb END mein!)"
        ),

        dialogueTitle = "Station Par Safar Ka Plan",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Entschuldigung, fährt dieser Zug direkt nach Köln?",
                romanUrdu = "Maaf kijiye, kya yeh train seedhi Köln jati hai?"
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Nein, Sie müssen in Hannover umsteigen.",
                romanUrdu = "Nahi, aapko Hannover mein train badalni paregi."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Oh, danke! Ich hoffe, dass ich den Anschluss bekomme.",
                romanUrdu = "Oh shukriya! Mujhe umeed hai keh mujhe agli train mil jayegi."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Bestimmt! Aber eilen Sie sich, weil der Zug gleich abfährt.",
                romanUrdu = "Bilkul! Lekin jaldi karein kyunke train abhi nikalne wali hai."
            )
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a2_6_p_l1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.SARA,
                audioGerman = "Der Zug nach Berlin fährt auf Gleis vier ab.",
                promptRomanUrdu = "Train kis platform se chalegi?",
                options = listOf("Platform 4", "Platform 14", "Platform 7"),
                correctIndex = 0,
                explanationRomanUrdu = "'auf Gleis vier' = platform 4."
            ),
            PracticeDrill.TapTheWords(
                id = "a2_6_p_t1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Jumla banayein: 'Main bus se jata hoon kyunke train late hai.'",
                targetSentenceTokens = listOf("weil", "der", "Zug", "Verspätung", "hat"),
                wordBank = listOf("hat", "Zug", "weil", "der", "Verspätung", "ist"),
                explanationRomanUrdu = "'weil' ke baad verb ('hat') bilkul aakhir mein aata hai!"
            ),
            PracticeDrill.MatchingPairs(
                id = "a2_6_p_m1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                promptRomanUrdu = "Safar ke alfaaz milayein:",
                pairs = listOf(
                    "die Fahrkarte" to "ticket",
                    "das Gleis" to "platform",
                    "umsteigen" to "train badalna",
                    "das Gepäck" to "samaan / luggage"
                ),
                explanationRomanUrdu = "Zabardast! Station par ab aap confidently parh aur samajh sakte hain."
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a2_6_p_s1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Muss ich hier umsteigen?",
                romanUrduMeaning = "Kya mujhe yahan train badalni hai?",
                tipRomanUrdu = "'umsteigen' mein 'st' ko 'sht' bolein: um-shtai-gen."
            ),
            PracticeDrill.ListenAndChoose(
                id = "a2_6_p_l2",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Achtung, der Zug hat heute fünfzehn Minuten Verspätung.",
                promptRomanUrdu = "Train kitni late hai?",
                options = listOf("5 minute", "15 minute", "50 minute"),
                correctIndex = 1,
                explanationRomanUrdu = "'fünfzehn Minuten' = 15 minute late."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_6_ta_h1",
                speaker = Speaker.SARA,
                audioGerman = "Eine Fahrkarte hin und zurück nach Wien, bitte.",
                promptRomanUrdu = "Hören: Kaisa ticket maanga gaya?",
                options = listOf("Sirf jaane ka (one-way)", "Jaane aur aane ka (return)", "Mahine ka pass"),
                correctIndex = 1,
                explanationRomanUrdu = "'hin und zurück' = return ticket!"
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_6_ta_h2",
                speaker = Speaker.ALI,
                audioGerman = "Ich nehme den Zug, weil er schneller als das Auto ist.",
                promptRomanUrdu = "Hören: Ali train kyun le raha hai?",
                options = listOf("Kyunke woh car se tez hai", "Kyunke car kharab hai", "Kyunke dukan qareeb hai"),
                correctIndex = 0,
                explanationRomanUrdu = "'weil er schneller als das Auto ist' = kyunke car se tez hai."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_6_ta_s1",
                speaker = Speaker.ALI,
                targetGerman = "Ich habe ein Doppelzimmer mit Frühstück gebucht.",
                romanUrduMeaning = "Maine nashte ke saath double room book kiya hai.",
                pronunciationTip = "'Frühstück' = Frueh-shtuek."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_6_ta_l1",
                speaker = Speaker.SARA,
                passageGerman = "Reiseinfo: Wegen Bauarbeiten fährt der Zug RE1 heute nur bis Potsdam. Ab Potsdam nehmen Sie bitte den Ersatzbus nach Brandenburg.",
                promptRomanUrdu = "Lesen: Potsdam ke baad kaise jaana hai?",
                options = listOf("Train se", "Replacement bus (Ersatzbus) se", "Taxi se"),
                correctIndex = 1,
                explanationRomanUrdu = "'den Ersatzbus' = replacement bus se."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_6_ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Ek jumla 'weil' ya 'dass' ke saath likhein (verb END mein!).",
                hintRomanUrdu = "Shamil karein: 'weil'/'dass' aur 'ist'/'hat'/'habe'/'komme' (min 5 alfaaz).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("weil", "dass", "wenn"),
                    listOf("ich", "der", "das", "die", "wir"),
                    listOf("ist", "hat", "habe", "bin", "komme", "fahre")
                ),
                minWords = 5,
                sampleAnswerGerman = "Ich bleibe hier, weil der Zug Verspätung hat.",
                explanationRomanUrdu = "'weil/dass/wenn' ke baad comma lagayein aur verb END mein rakhein!"
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_6_tb_h1",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Sie müssen an der nächsten Haltestelle aussteigen.",
                promptRomanUrdu = "Hören: Agle stop par kya karna hai?",
                options = listOf("Train se utarna hai", "Ticket dikhana hai", "Khaana khareedna hai"),
                correctIndex = 0,
                explanationRomanUrdu = "'aussteigen' = utarna!"
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_6_tb_h2",
                speaker = Speaker.SARA,
                audioGerman = "Das Hotel liegt sehr ruhig, nur fünf Minuten vom Strand.",
                promptRomanUrdu = "Hören: Hotel ki location kaisi hai?",
                options = listOf("Shore / beach se 5 minute door", "Airport ke andar", "Bohot shor wali jagah"),
                correctIndex = 0,
                explanationRomanUrdu = "'ruhig, nur fünf Minuten vom Strand' = sukoon wala aur beach ke qareeb."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_6_tb_s1",
                speaker = Speaker.SARA,
                targetGerman = "Wann fährt der nächste Bus zum Flughafen?",
                romanUrduMeaning = "Airport ke liye agli bus kab jayegi?",
                pronunciationTip = "'Flughafen' = Fluug-haa-fen."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_6_tb_l1",
                speaker = Speaker.ALI,
                passageGerman = "Check-in im Hotel Panorama ist ab 15 Uhr möglich. Check-out bitte bis 11 Uhr. Frühstück gibt es von 7 bis 10 Uhr.",
                promptRomanUrdu = "Lesen: Room kab tak chhorna (Check-out) zaroori hai?",
                options = listOf("Subah 10 baje", "Subah 11 baje", "Dopeher 3 baje"),
                correctIndex = 1,
                explanationRomanUrdu = "'Check-out bitte bis 11 Uhr' = 11 baje tak."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_6_tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Likhein ke agar aapko chhutti ho to aap kahan jayenge ('wenn').",
                hintRomanUrdu = "Shamil karein: 'wenn', 'ich' aur 'fahre'/'fliege'/'bleibe' (min 5 alfaaz).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("wenn"),
                    listOf("ich"),
                    listOf("fahre", "fliege", "bleibe", "besuche", "reise")
                ),
                minWords = 5,
                sampleAnswerGerman = "Wenn ich Urlaub habe, fahre ich nach München.",
                explanationRomanUrdu = "'Wenn ..., verb + subject' (Verb-Verb meeting in the middle!)."
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Nebensatz Quick Fix: weil / dass / wenn",
                explanationRomanUrdu = "Comma + weil/dass/wenn lagte hi conjugated verb bhaag kar aakhir mein chala jata hai!",
                newExamples = listOf(
                    GrammarExample("Ich kaufe ein Ticket, weil ich reisen möchte.", "weil ... möchte", "Main ticket khareed raha hoon kyunke safar karna chahta hoon."),
                    GrammarExample("Er sagt, dass er morgen kommt.", "dass ... kommt", "Woh kehta hai keh kal aayega.")
                ),
                quickTipRomanUrdu = "Verb-kicker yaad rakhein: weil, dass, wenn!"
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                title = "Hören Quick Fix: Announcements",
                explanationRomanUrdu = "'Gleis' = platform, 'Verspätung' = late, 'hin und zurück' = return ticket.",
                newExamples = listOf(
                    GrammarExample("Achtung auf Gleis zwei!", "Gleis zwei", "Platform 2 par tawajjuh dein!")
                ),
                quickTipRomanUrdu = "Numbers aur 'fünfzehn' vs 'fünfzig' dhyan se sunain."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Lesen Quick Fix: Travel Rules",
                explanationRomanUrdu = "ab = se shuru, bis = tak, Ersatzbus = replacement bus, Frühstück = nashta.",
                newExamples = listOf(
                    GrammarExample("Das Frühstück kostet 12 Euro.", "Frühstück", "Nashta 12 Euro ka hai.")
                ),
                quickTipRomanUrdu = "Check-in aur Check-out times ko foran alag kar lein."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Schreiben Quick Fix: Comma + Verb",
                explanationRomanUrdu = "'Ich komme später, weil ... hat.' Comma zaroor lagayein!",
                newExamples = listOf(
                    GrammarExample("Ich hoffe, dass alles klappt.", "dass ... klappt", "Mujhe umeed hai keh sab theek ho jayega.")
                ),
                quickTipRomanUrdu = "Aakhir mein verb rakhne se B1/B2 writing bohat mazboot hoti hai."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Sprechen Quick Fix: Train Trio",
                explanationRomanUrdu = "einsteigen (sawar hona), umsteigen (badalna), aussteigen (utarna) — sab mein 'st' = 'sht'!",
                newExamples = listOf(
                    GrammarExample("Wir steigen hier aus.", "aussteigen", "Hum yahan utar rahe hain.")
                ),
                quickTipRomanUrdu = "Retry ya no-penalty skip available hai."
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                title = "Vocabulary Quick Fix: Safar",
                explanationRomanUrdu = "die Fahrkarte, das Gleis, die Verspätung, das Gepäck, die Unterkunft.",
                newExamples = listOf(
                    GrammarExample("Wo kann ich meine Fahrkarte kaufen?", "Fahrkarte", "Main apna ticket kahan se khareed sakta hoon?")
                ),
                quickTipRomanUrdu = "'das Gepäck' hamesha singular hota hai!"
            )
        )
    )
}
