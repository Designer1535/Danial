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

object UnitA2_3ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A2_3",
        code = "A2-3",
        titleGerman = "Einkaufen & Geld",
        subtitleRomanUrdu = "Shopping, comparing prices (cheaper/pricier), and returning items",
        nextUnitTitle = "A2-4: Gesundheit & Arzt",

        learnWords = listOf(
            LearnWordSlide(
                id = "a2_3_preis",
                speaker = Speaker.SARA,
                german = "Preis",
                gender = WordGender.DER,
                plural = "die Preise",
                romanUrduMeaning = "price",
                exampleGerman = "Der Preis für diese Jacke ist fair.",
                exampleRomanUrdu = "The price for this jacket is fair.",
                characterReactionRomanUrdu = "Sara: In a shop, always ask: 'Wie viel kostet das?'",
                visualKey = WordVisualKey.PRICE_TAG
            ),
            LearnWordSlide(
                id = "a2_3_guenstig",
                speaker = Speaker.ALI,
                german = "günstig / billig",
                romanUrduMeaning = "affordable / cheap",
                exampleGerman = "Dieses Handy ist günstiger als das andere.",
                exampleRomanUrdu = "This phone is more affordable than the other one.",
                characterReactionRomanUrdu = "Sara: 'günstig' sounds positive (a good deal!), while 'billig' can sound low quality.",
                visualKey = WordVisualKey.PRICE_TAG
            ),
            LearnWordSlide(
                id = "a2_3_kasse",
                speaker = Speaker.ALI,
                german = "Kasse",
                gender = WordGender.DIE,
                plural = "die Kassen",
                romanUrduMeaning = "checkout / cash register",
                exampleGerman = "Sie können an der Kasse mit Karte zahlen.",
                exampleRomanUrdu = "You can pay by card at the checkout.",
                characterReactionRomanUrdu = "Ali: Always keep a little cash (Bargeld) with you in Germany too!",
                visualKey = WordVisualKey.SHOPPING_BAG
            ),
            LearnWordSlide(
                id = "a2_3_kassenzettel",
                speaker = Speaker.HERR_WEBER,
                german = "Kassenzettel",
                gender = WordGender.DER,
                plural = "die Kassenzettel",
                romanUrduMeaning = "receipt",
                exampleGerman = "Ohne Kassenzettel kann ich nichts umtauschen.",
                exampleRomanUrdu = "Without a receipt I cannot exchange anything.",
                characterReactionRomanUrdu = "Herr Weber: For both work and personal shopping — always save your receipt!",
                visualKey = WordVisualKey.PRICE_TAG
            ),
            LearnWordSlide(
                id = "a2_3_groesse",
                speaker = Speaker.SARA,
                german = "Größe",
                gender = WordGender.DIE,
                plural = "die Größen",
                romanUrduMeaning = "size (clothes/shoes)",
                exampleGerman = "Haben Sie diese Jacke eine Nummer größer?",
                exampleRomanUrdu = "Do you have this jacket one size larger?",
                characterReactionRomanUrdu = "Sara: 'zu groß' = too big, 'zu klein' = too small, 'passt perfekt' = fits perfectly!",
                visualKey = WordVisualKey.GET_DRESSED
            ),
            LearnWordSlide(
                id = "a2_3_umtauschen",
                speaker = Speaker.ALI,
                german = "umtauschen",
                romanUrduMeaning = "to exchange / return",
                exampleGerman = "Ich möchte diese Schuhe umtauschen.",
                exampleRomanUrdu = "I would like to exchange these shoes.",
                characterReactionRomanUrdu = "Sara: 'umtauschen' is a separable verb too: 'Ich tausche ... um.'",
                visualKey = WordVisualKey.SHOPPING_BAG
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a2_3_tip_komparativ",
            speaker = Speaker.SARA,
            title = "Comparisons (Komparativ + als / genauso...wie)",
            oneLineIdeaRomanUrdu = "To compare two things, add '-er' to the adjective and follow it with 'als' (than)!",
            formula = "billig → billiger als   •   gut → besser als   •   gern → lieber als",
            examples = listOf(
                GrammarExample("Die blaue Jacke ist teurer als die rote.", "teurer als", "The blue jacket is more expensive than the red one."),
                GrammarExample("Diese Schuhe sind bequemer.", "bequemer", "These shoes are more comfortable."),
                GrammarExample("Der Tee ist genauso gut wie der Kaffee.", "genauso ... wie", "The tea is just as good as the coffee.")
            ),
            commonMistakeRomanUrdu = "Wrong: 'guter als' or 'besser wie'.  •  Right: 'besser als' (always use ALS when comparing differences!)"
        ),

        dialogueTitle = "Ali in a Clothing Store",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Entschuldigung, haben Sie diese Jacke in Größe M?",
                romanUrdu = "Excuse me, do you have this jacket in size M?"
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Ja, hier bitte. Die schwarze Jacke ist auch günstiger als die graue.",
                romanUrdu = "Yes, here you go. The black jacket is also cheaper than the gray one."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Super, die passt besser! Kann ich mit Karte zahlen?",
                romanUrdu = "Great, this fits better! Can I pay by card?"
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Natürlich, an der Kasse. Hier ist Ihr Kassenzettel.",
                romanUrdu = "Of course, at the checkout. Here is your receipt."
            )
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a2_3_p_l1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.SARA,
                audioGerman = "Die schwarze Jacke ist günstiger als die graue.",
                promptRomanUrdu = "Which jacket is cheaper?",
                options = listOf("Black jacket (schwarze)", "Gray jacket (graue)", "Both cost the same"),
                correctIndex = 0,
                explanationRomanUrdu = "'schwarze Jacke ist günstiger als die graue' = the black one is cheaper."
            ),
            PracticeDrill.TapTheWords(
                id = "a2_3_p_t1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Build the sentence: 'This jacket is better than the other one.'",
                targetSentenceTokens = listOf("Diese", "Jacke", "ist", "besser", "als", "die", "andere"),
                wordBank = listOf("andere", "besser", "Diese", "wie", "die", "ist", "als", "Jacke"),
                explanationRomanUrdu = "Use 'besser als' for comparisons (not 'wie')!"
            ),
            PracticeDrill.MatchingPairs(
                id = "a2_3_p_m1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                promptRomanUrdu = "Match the shopping words:",
                pairs = listOf(
                    "der Preis" to "price",
                    "die Kasse" to "checkout",
                    "der Kassenzettel" to "receipt",
                    "umtauschen" to "to exchange"
                ),
                explanationRomanUrdu = "Great job! These four words are essential for shopping and returns."
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a2_3_p_s1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Kann ich bitte mit Karte zahlen?",
                romanUrduMeaning = "Can I please pay by card?",
                tipRomanUrdu = "The 'h' in 'zahlen' is silent — say 'zaa-len'."
            ),
            PracticeDrill.ListenAndChoose(
                id = "a2_3_p_l2",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Ohne Kassenzettel kann ich das Produkt nicht umtauschen.",
                promptRomanUrdu = "What is needed for an exchange?",
                options = listOf("Receipt (Kassenzettel)", "Passport", "Driver's license"),
                correctIndex = 0,
                explanationRomanUrdu = "'Ohne Kassenzettel' = without a receipt."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_3_ta_h1",
                speaker = Speaker.SARA,
                audioGerman = "Diese Schuhe kosten neunzig Euro.",
                promptRomanUrdu = "Listening: How much do the shoes cost?",
                options = listOf("19 Euro", "90 Euro", "99 Euro"),
                correctIndex = 1,
                explanationRomanUrdu = "'neunzig' = 90 euros."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_3_ta_h2",
                speaker = Speaker.ALI,
                audioGerman = "Die Hose ist leider zu groß.",
                promptRomanUrdu = "Listening: What is wrong with the pants?",
                options = listOf("Too small", "Too big", "Too cheap"),
                correctIndex = 1,
                explanationRomanUrdu = "'zu groß' = too big!"
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_3_ta_s1",
                speaker = Speaker.ALI,
                targetGerman = "Ich möchte diese Schuhe umtauschen.",
                romanUrduMeaning = "I would like to exchange these shoes.",
                pronunciationTip = "'Schuhe' = Shuu-e (soft h)."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_3_ta_l1",
                speaker = Speaker.SARA,
                passageGerman = "Sonderangebot! Alle Winterjacken heute 30% günstiger. Umtausch nur mit Kassenzettel innerhalb von 14 Tagen.",
                promptRomanUrdu = "Reading: Within how many days can you exchange an item?",
                options = listOf("7 days", "14 days", "30 days"),
                correctIndex = 1,
                explanationRomanUrdu = "'innerhalb von 14 Tagen' = within 14 days."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_3_ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Write a short sentence using 'besser als' or 'günstiger als'.",
                hintRomanUrdu = "Include: 'ist', 'als', and 'besser'/'günstiger' (min 5 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ist"),
                    listOf("besser", "günstiger", "guenstiger", "teurer"),
                    listOf("als")
                ),
                minWords = 5,
                sampleAnswerGerman = "Dieses Buch ist günstiger als das andere.",
                explanationRomanUrdu = "Comparisons always follow 'adjective-er + als'."
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_3_tb_h1",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Barzahlung oder mit Karte?",
                promptRomanUrdu = "Listening: What is the cashier asking?",
                options = listOf("Cash or card?", "Small or big bag?", "Home or office?"),
                correctIndex = 0,
                explanationRomanUrdu = "'Barzahlung' = cash, 'mit Karte' = by card!"
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_3_tb_h2",
                speaker = Speaker.SARA,
                audioGerman = "Am liebsten trinke ich grünen Tee.",
                promptRomanUrdu = "Listening: What does Sara like drinking most?",
                options = listOf("Green tea", "Black coffee", "Apple juice"),
                correctIndex = 0,
                explanationRomanUrdu = "'Am liebsten' = most of all."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_3_tb_s1",
                speaker = Speaker.SARA,
                targetGerman = "Haben Sie das eine Nummer kleiner?",
                romanUrduMeaning = "Do you have this one size smaller?",
                pronunciationTip = "'kleiner' = klai-ner."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_3_tb_l1",
                speaker = Speaker.ALI,
                passageGerman = "Der Online-Shop ist oft billiger als das Geschäft in der Stadt, aber im Geschäft kann man die Kleidung sofort anprobieren.",
                promptRomanUrdu = "Reading: What is the advantage of the city store?",
                options = listOf("You can try clothes on right away", "Everything is free there", "No receipt is needed"),
                correctIndex = 0,
                explanationRomanUrdu = "'sofort anprobieren' = try on immediately."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_3_tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Say that you want to pay by card.",
                hintRomanUrdu = "Include: 'ich', 'karte', and 'zahlen' (min 4 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ich"),
                    listOf("karte"),
                    listOf("zahlen", "bezahlen")
                ),
                minWords = 4,
                sampleAnswerGerman = "Kann ich bitte mit Karte zahlen?",
                explanationRomanUrdu = "'mit Karte zahlen' = pay by card!"
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Komparativ Quick Fix",
                explanationRomanUrdu = "Use 'wie' when two things are equal, and always use 'als' when there is a difference!",
                newExamples = listOf(
                    GrammarExample("Der Zug ist schneller als der Bus.", "schneller als", "The train is faster than the bus."),
                    GrammarExample("Ali ist genauso alt wie Hamza.", "genauso ... wie", "Ali is the same age as Hamza.")
                ),
                quickTipRomanUrdu = "Remember the irregular forms: gut → besser, viel → mehr, gern → lieber."
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                title = "Listening Quick Fix: Prices & Numbers",
                explanationRomanUrdu = "Listening for the difference between '-zig' (neunzig = 90) and '-zehn' (neunzehn = 19) is very important.",
                newExamples = listOf(
                    GrammarExample("Das kostet dreißig Euro.", "dreißig = 30", "That costs 30 euros.")
                ),
                quickTipRomanUrdu = "Use slow audio to listen closely for 'zehn' vs 'zig'."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Reading Quick Fix: Offers & Rules",
                explanationRomanUrdu = "Rabatt / günstiger (discount), Umtausch (exchange), innerhalb von (within).",
                newExamples = listOf(
                    GrammarExample("Bis Freitag gibt es 20 Prozent Rabatt.", "20% Rabatt", "There is a 20% discount until Friday.")
                ),
                quickTipRomanUrdu = "Watch closely for numbers and words like 'nur / ohne'."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Writing Quick Fix: Polite Payment",
                explanationRomanUrdu = "'Kann ich bitte mit Karte zahlen?' and 'Ich möchte das umtauschen.' are both golden sentences!",
                newExamples = listOf(
                    GrammarExample("Ich tausche das Hemd um.", "tausche ... um", "I am exchanging this shirt.")
                ),
                quickTipRomanUrdu = "Short, clear sentences score higher points."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Speaking Quick Fix: 'z' Sound",
                explanationRomanUrdu = "Always pronounce German 'z' ('zahlen', 'size') like 'ts'!",
                newExamples = listOf(
                    GrammarExample("Wie viel kostet das zusammen?", "zusammen (ts)", "How much is that all together?")
                ),
                quickTipRomanUrdu = "Keep practicing — skipping is allowed if the mic fails."
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                title = "Vocabulary Quick Fix: Store Words",
                explanationRomanUrdu = "der Preis, die Kasse, der Kassenzettel, die Größe — all must-know shopping words.",
                newExamples = listOf(
                    GrammarExample("Brauchen Sie eine Tüte?", "die Tüte", "Do you need a shopping bag?")
                ),
                quickTipRomanUrdu = "Repeat missed words in the Review tab."
            )
        )
    )
}
