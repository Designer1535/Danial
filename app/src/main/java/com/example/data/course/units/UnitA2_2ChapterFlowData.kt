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
        subtitleRomanUrdu = "Ghar dhoondhna, kiraya, kamre aur raasta batana",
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
                exampleRomanUrdu = "Main Berlin mein ek sasta flat dhoondh raha hoon.",
                characterReactionRomanUrdu = "Ali: Germany mein achi Wohnung milna sab se bara mission hai!",
                visualKey = WordVisualKey.HOME_KEY
            ),
            LearnWordSlide(
                id = "a2_2_miete",
                speaker = Speaker.HERR_WEBER,
                german = "Miete",
                gender = WordGender.DIE,
                plural = "die Mieten",
                romanUrduMeaning = "kiraya (rent)",
                exampleGerman = "Die Miete kostet 600 Euro warm.",
                exampleRomanUrdu = "Kiraya bijli/heating mila kar 600 Euro hai.",
                characterReactionRomanUrdu = "Sara: 'Kaltmiete' = sirf flat, 'Warmmiete' = paani aur heating shamil!",
                visualKey = WordVisualKey.PRICE_TAG
            ),
            LearnWordSlide(
                id = "a2_2_schluessel",
                speaker = Speaker.ALI,
                german = "Schlüssel",
                gender = WordGender.DER,
                plural = "die Schlüssel",
                romanUrduMeaning = "chaabi (key)",
                exampleGerman = "Der Schlüssel liegt auf dem Tisch.",
                exampleRomanUrdu = "Chaabi mez par rakhi hai.",
                characterReactionRomanUrdu = "Sara: 'liegt auf dem Tisch' = jaga fix hai, is liye Dativ!",
                visualKey = WordVisualKey.HOME_KEY
            ),
            LearnWordSlide(
                id = "a2_2_links",
                speaker = Speaker.SARA,
                german = "links / rechts",
                romanUrduMeaning = "bayen / dayen (left / right)",
                exampleGerman = "Gehen Sie an der Ampel nach links.",
                exampleRomanUrdu = "Traffic signal par bayen murein.",
                characterReactionRomanUrdu = "Sara: 'geradeaus' = seedha! In 3 lafzon se raasta kabhi nahi bhoolte.",
                visualKey = WordVisualKey.MAP_COMPASS
            ),
            LearnWordSlide(
                id = "a2_2_bahnhof",
                speaker = Speaker.ALI,
                german = "Bahnhof",
                gender = WordGender.DER,
                plural = "die Bahnhöfe",
                romanUrduMeaning = "railway / train station",
                exampleGerman = "Die Wohnung ist nah am Bahnhof.",
                exampleRomanUrdu = "Flat station ke bilkul qareeb hai.",
                characterReactionRomanUrdu = "Herr Weber: 'nah am Bahnhof' — office aane ke liye bohat asaan!",
                visualKey = WordVisualKey.MAP_COMPASS
            ),
            LearnWordSlide(
                id = "a2_2_nachbar",
                speaker = Speaker.ALI,
                german = "Nachbar",
                gender = WordGender.DER,
                plural = "die Nachbarn",
                romanUrduMeaning = "parosi (neighbor)",
                exampleGerman = "Mein Nachbar ist sehr freundlich und ruhig.",
                exampleRomanUrdu = "Mera parosi bohat milansaar aur pur-sukoon hai.",
                characterReactionRomanUrdu = "Ali: Raat 10 ke baad Germany mein 'Ruhezeit' hoti hai — parosi khush rehte hain!",
                visualKey = WordVisualKey.HOME_KEY
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a2_2_tip_wechsel",
            speaker = Speaker.SARA,
            title = "Wechselpräpositionen (Wo? vs Wohin?)",
            oneLineIdeaRomanUrdu = "in, auf, an, unter, neben: Agar cheez WAHIN ruki hai (Wo?) to Dativ! Agar harkat/movement hai (Wohin?) to Akkusativ!",
            formula = "Wo? (sukun) → DATIV (dem/der)   •   Wohin? (harkat) → AKKUSATIV (den/die/das)",
            examples = listOf(
                GrammarExample("Der Schlüssel liegt auf dem Tisch.", "Wo? → dem Tisch", "Chaabi mez par rakhi hai."),
                GrammarExample("Ich lege den Schlüssel auf den Tisch.", "Wohin? → den Tisch", "Main chaabi mez par rakh raha hoon."),
                GrammarExample("Die Lampe hängt über dem Bett.", "Wo? → dem Bett", "Lamp bistar ke upar latka hai.")
            ),
            commonMistakeRomanUrdu = "Ghalat: 'Ich hänge das Bild an der Wand.'  •  Sahih: 'an die Wand' (kyunke aap harkat kar rahe hain — Wohin?)"
        ),

        dialogueTitle = "Ali ko Raasta Dhoondhna Hai",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Entschuldigung, Herr Weber! Wie komme ich zur neuen Wohnung?",
                romanUrdu = "Maaf kijiye Herr Weber! Main naye flat tak kaise jaun?"
            ),
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Gehen Sie hier geradeaus und an der Ampel nach links.",
                romanUrdu = "Yahan se seedha jayein aur signal par bayen mur jayein."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Ist das weit vom Bahnhof?",
                romanUrdu = "Kya woh station se door hai?"
            ),
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Nein, nur fünf Minuten zu Fuß! Der Supermarkt ist direkt neben dem Haus.",
                romanUrdu = "Nahi, sirf paanch minute paidal! Supermarket ghar ke bilkul saath hai."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Super! Und die Miete ist wirklich günstig.",
                romanUrdu = "Zabardast! Aur kiraya bhi waqai sasta hai."
            )
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a2_2_p_l1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Gehen Sie geradeaus und an der Ampel nach links.",
                promptRomanUrdu = "Herr Weber ne kya raasta bataya?",
                options = listOf("Seedha jayein aur signal par bayen", "Peeche mur jayein aur dayen", "Train se station jayein"),
                correctIndex = 0,
                explanationRomanUrdu = "'geradeaus' = seedha, 'nach links' = bayen!"
            ),
            PracticeDrill.TapTheWords(
                id = "a2_2_p_t1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Jumla banayein: 'Chaabi mez par rakhi hai.' (Wo? → Dativ)",
                targetSentenceTokens = listOf("Der", "Schlüssel", "liegt", "auf", "dem", "Tisch"),
                wordBank = listOf("Tisch", "dem", "Der", "auf", "den", "Schlüssel", "liegt"),
                explanationRomanUrdu = "Chaabi hili nahi (Wo?), is liye Dativ 'auf dem Tisch' aayega!"
            ),
            PracticeDrill.MatchingPairs(
                id = "a2_2_p_m1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Lafzon ko unke matlab se milayein:",
                pairs = listOf(
                    "die Miete" to "kiraya (rent)",
                    "der Schlüssel" to "chaabi (key)",
                    "der Nachbar" to "parosi",
                    "der Bahnhof" to "train station"
                ),
                explanationRomanUrdu = "Shabash! Ghar aur shehar ki baat cheet mein yeh sab se aham alfaaz hain."
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a2_2_p_s1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Ich suche eine Wohnung in der Nähe.",
                romanUrduMeaning = "Main qareeb hi ek flat dhoondh raha hoon.",
                tipRomanUrdu = "'Nähe' mein 'ä' = khula 'ae' (Nae-he)."
            ),
            PracticeDrill.ListenAndChoose(
                id = "a2_2_p_l2",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.SARA,
                audioGerman = "Der Supermarkt ist direkt neben dem Haus.",
                promptRomanUrdu = "Supermarket kahan hai?",
                options = listOf("Ghar ke bilkul saath", "Station ke peeche", "Shehar se bahar"),
                correctIndex = 0,
                explanationRomanUrdu = "'direkt neben dem Haus' = ghar ke bilkul barabar mein."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_2_ta_h1",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Die Warmmiete kostet sechshundert Euro.",
                promptRomanUrdu = "Hören: Warmmiete kitni hai?",
                options = listOf("500 Euro", "600 Euro", "700 Euro"),
                correctIndex = 1,
                explanationRomanUrdu = "'sechshundert' = 600 Euro."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_2_ta_h2",
                speaker = Speaker.ALI,
                audioGerman = "Gehen Sie an der Ampel nach rechts.",
                promptRomanUrdu = "Hören: Signal par kis taraf murna hai?",
                options = listOf("Bayen (links)", "Dayen (rechts)", "Seedha (geradeaus)"),
                correctIndex = 1,
                explanationRomanUrdu = "'nach rechts' = right / dayen taraf."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_2_ta_s1",
                speaker = Speaker.ALI,
                targetGerman = "Der Schlüssel liegt auf dem Tisch.",
                romanUrduMeaning = "Chaabi mez par rakhi hai.",
                pronunciationTip = "'Schlüssel' mein 'sch' aur 'ü' saaf bolein."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_2_ta_l1",
                speaker = Speaker.SARA,
                passageGerman = "Anzeige: Helle 2-Zimmer-Wohnung, 55 qm, mit Balkon. Kaltmiete: 550 €. Nur 3 Minuten vom Bahnhof entfernt.",
                promptRomanUrdu = "Lesen: Is flat mein kya maujood hai?",
                options = listOf("Sirf 1 kamra", "2 kamre aur balcony", "Garden aur pool"),
                correctIndex = 1,
                explanationRomanUrdu = "'2-Zimmer-Wohnung ... mit Balkon'."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_2_ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Batayein ke chaabi ya mobile mez par rakha hai.",
                hintRomanUrdu = "Shamil karein: 'auf', 'dem' aur 'Tisch' (min 5 alfaaz).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("auf"),
                    listOf("dem"),
                    listOf("tisch")
                ),
                minWords = 5,
                sampleAnswerGerman = "Mein Schlüssel liegt auf dem Tisch.",
                explanationRomanUrdu = "Wo? (sukun) = Dativ -> 'auf dem Tisch'."
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_2_tb_h1",
                speaker = Speaker.SARA,
                audioGerman = "Die Haltestelle ist gleich um die Ecke.",
                promptRomanUrdu = "Hören: Bus stop kahan hai?",
                options = listOf("Agle mor par hi", "2 kilometer door", "Railway station ke andar"),
                correctIndex = 0,
                explanationRomanUrdu = "'um die Ecke' = bilkul qareeb / mor ke paas."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_2_tb_h2",
                speaker = Speaker.ALI,
                audioGerman = "Ich stelle die Lampe neben das Sofa.",
                promptRomanUrdu = "Hören: Ali lamp kahan rakh raha hai?",
                options = listOf("Sofa ke paas", "Kitchen mein", "Darwaze par"),
                correctIndex = 0,
                explanationRomanUrdu = "'neben das Sofa' (Wohin? Akkusativ) = sofa ke barabar mein."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_2_tb_s1",
                speaker = Speaker.HERR_WEBER,
                targetGerman = "Gehen Sie hier geradeaus.",
                romanUrduMeaning = "Yahan se seedha jayein.",
                pronunciationTip = "'geradeaus' = ge-raa-de-aus."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_2_tb_l1",
                speaker = Speaker.ALI,
                passageGerman = "Mein neuer Nachbar heißt Thomas. Er wohnt über mir im dritten Stock und hilft mir oft mit Paketen.",
                promptRomanUrdu = "Lesen: Thomas kahan rehta hai?",
                options = listOf("Neeche ground floor par", "Upar teesri manzil par", "Doosre shehar mein"),
                correctIndex = 1,
                explanationRomanUrdu = "'über mir im dritten Stock' = mere upar 3rd floor par."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_2_tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Likhein ke aap Berlin/city mein ek sasta flat dhoondh rahe hain.",
                hintRomanUrdu = "Shamil karein: 'suche', 'eine' aur 'Wohnung' (min 5 alfaaz).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("suche"),
                    listOf("eine"),
                    listOf("wohnung")
                ),
                minWords = 5,
                sampleAnswerGerman = "Ich suche eine günstige Wohnung in Berlin.",
                explanationRomanUrdu = "'die Wohnung' = feminine, is liye 'eine Wohnung'."
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Wo? vs Wohin? Quick Fix",
                explanationRomanUrdu = "Sawaal poochein: 'Kahan ruka hai?' = Dativ (dem/der). 'Kahan le ja rahe ho?' = Akkusativ (den/die/das).",
                newExamples = listOf(
                    GrammarExample("Die Tasche steht unter dem Stuhl.", "Wo? → dem Stuhl", "Bag kursi ke neeche rakha hai."),
                    GrammarExample("Ich stelle die Tasche unter den Stuhl.", "Wohin? → den Stuhl", "Main bag kursi ke neeche rakh raha hoon.")
                ),
                quickTipRomanUrdu = "liegen/stehen = Wo? (Dativ) • legen/stellen = Wohin? (Akkusativ)."
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                title = "Hören Quick Fix: Directions",
                explanationRomanUrdu = "links (bayen), rechts (dayen), geradeaus (seedha) aur um die Ecke (mor par).",
                newExamples = listOf(
                    GrammarExample("Biegen Sie an der Post nach rechts ab.", "nach rechts", "Post office par dayen mur jayein.")
                ),
                quickTipRomanUrdu = "Pehle slow audio play karein aur direction pakrein."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Lesen Quick Fix: Flat Ads",
                explanationRomanUrdu = "Anzeige mein 'qm' = area, 'Zimmer' = kamre, 'Warmmiete' = total kiraya.",
                newExamples = listOf(
                    GrammarExample("Die Wohnung hat drei Zimmer und eine Küche.", "3 Zimmer", "Flat mein 3 kamre aur ek kitchen hai.")
                ),
                quickTipRomanUrdu = "Numbers aur 'mit / ohne' zaroor parhein."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Schreiben Quick Fix: Position Sentences",
                explanationRomanUrdu = "Cheez + liegt/steht + auf/in/neben + dem/der + jagah.",
                newExamples = listOf(
                    GrammarExample("Das Buch liegt in der Tasche.", "in der Tasche", "Kitab bag ke andar rakhi hai.")
                ),
                quickTipRomanUrdu = "Noun ko hamesha capital letter mein likhein."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.HERR_WEBER,
                title = "Sprechen Quick Fix: Directions Clarity",
                explanationRomanUrdu = "'rechts' aur 'links' saaf bolein; 'ch' halka gale se nikalta hai.",
                newExamples = listOf(
                    GrammarExample("Die Wohnung ist ruhig und hell.", "ruhig", "Flat pur-sukoon aur roshan hai.")
                ),
                quickTipRomanUrdu = "Skip karne se marks nahi kat'te agar mic na chale."
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                title = "Vocabulary Quick Fix: Ghar ke Alfaaz",
                explanationRomanUrdu = "der Schlüssel, die Miete, die Wohnung, der Nachbar — rozana bolne se pakke hote hain.",
                newExamples = listOf(
                    GrammarExample("Der Aufzug ist leider kaputt.", "der Aufzug", "Lift afsos ke saath kharab hai.")
                ),
                quickTipRomanUrdu = "Har noun ko blue/red/green gender ke saath yaad karein."
            )
        )
    )
}
