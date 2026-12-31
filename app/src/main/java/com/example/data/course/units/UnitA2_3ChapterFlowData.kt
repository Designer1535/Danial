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
        subtitleRomanUrdu = "Shopping, comparison (sasta/mehnga) aur dukan par reklamation",
        nextUnitTitle = "A2-4: Gesundheit & Arzt",

        learnWords = listOf(
            LearnWordSlide(
                id = "a2_3_preis",
                speaker = Speaker.SARA,
                german = "Preis",
                gender = WordGender.DER,
                plural = "die Preise",
                romanUrduMeaning = "qeemat (price)",
                exampleGerman = "Der Preis für diese Jacke ist fair.",
                exampleRomanUrdu = "Is jacket ki qeemat munasib hai.",
                characterReactionRomanUrdu = "Sara: Dukan mein hamesha poochein: 'Wie viel kostet das?'",
                visualKey = WordVisualKey.PRICE_TAG
            ),
            LearnWordSlide(
                id = "a2_3_guenstig",
                speaker = Speaker.ALI,
                german = "günstig / billig",
                romanUrduMeaning = "sasta / munasib qeemat",
                exampleGerman = "Dieses Handy ist günstiger als das andere.",
                exampleRomanUrdu = "Yeh mobile doosre se zyada sasta hai.",
                characterReactionRomanUrdu = "Sara: 'günstig' positive hai (achi deal!), 'billig' kabhi halka quality bhi lagta hai.",
                visualKey = WordVisualKey.PRICE_TAG
            ),
            LearnWordSlide(
                id = "a2_3_kasse",
                speaker = Speaker.ALI,
                german = "Kasse",
                gender = WordGender.DIE,
                plural = "die Kassen",
                romanUrduMeaning = "bill counter / checkout",
                exampleGerman = "Sie können an der Kasse mit Karte zahlen.",
                exampleRomanUrdu = "Aap counter par card se payment kar sakte hain.",
                characterReactionRomanUrdu = "Ali: Germany mein hamesha thora cash (Bargeld) bhi saath rakhein!",
                visualKey = WordVisualKey.SHOPPING_BAG
            ),
            LearnWordSlide(
                id = "a2_3_kassenzettel",
                speaker = Speaker.HERR_WEBER,
                german = "Kassenzettel",
                gender = WordGender.DER,
                plural = "die Kassenzettel",
                romanUrduMeaning = "raseed / receipt",
                exampleGerman = "Ohne Kassenzettel kann ich nichts umtauschen.",
                exampleRomanUrdu = "Raseed ke baghair main kuch exchange nahi kar sakta.",
                characterReactionRomanUrdu = "Herr Weber: Office aur personal shopping — dono mein raseed sambhal kar rakhein!",
                visualKey = WordVisualKey.PRICE_TAG
            ),
            LearnWordSlide(
                id = "a2_3_groesse",
                speaker = Speaker.SARA,
                german = "Größe",
                gender = WordGender.DIE,
                plural = "die Größen",
                romanUrduMeaning = "size (kapron/jooton ka)",
                exampleGerman = "Haben Sie diese Jacke eine Nummer größer?",
                exampleRomanUrdu = "Kya aapke paas yeh jacket ek size bari hai?",
                characterReactionRomanUrdu = "Sara: 'zu groß' = bohat bara, 'zu klein' = bohat chhota, 'passt perfekt' = fit!",
                visualKey = WordVisualKey.GET_DRESSED
            ),
            LearnWordSlide(
                id = "a2_3_umtauschen",
                speaker = Speaker.ALI,
                german = "umtauschen",
                romanUrduMeaning = "badalna / exchange karna",
                exampleGerman = "Ich möchte diese Schuhe umtauschen.",
                exampleRomanUrdu = "Main yeh jootay badalna chahta hoon.",
                characterReactionRomanUrdu = "Sara: 'umtauschen' bhi trennbares verb hai: 'Ich tausche ... um.'",
                visualKey = WordVisualKey.SHOPPING_BAG
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a2_3_tip_komparativ",
            speaker = Speaker.SARA,
            title = "Comparison (Komparativ + als / genauso...wie)",
            oneLineIdeaRomanUrdu = "Do cheezon ka muqabla karne ke liye adjective ke aakhir mein '-er' lagayein aur phir 'als' (se) bolein!",
            formula = "billig → billiger als   •   gut → besser als   •   gern → lieber als",
            examples = listOf(
                GrammarExample("Die blaue Jacke ist teurer als die rote.", "teurer als", "Neeli jacket laal wali se mehngi hai."),
                GrammarExample("Diese Schuhe sind bequemer.", "bequemer", "Yeh jootay zyada aaram-deh hain."),
                GrammarExample("Der Tee ist genauso gut wie der Kaffee.", "genauso ... wie", "Chai bilkul coffee jaisi achi hai.")
            ),
            commonMistakeRomanUrdu = "Ghalat: 'guter als' ya 'besser wie'.  •  Sahih: 'besser als' (muqablay mein hamesha ALS aata hai!)"
        ),

        dialogueTitle = "Ali Kapron Ki Dukan Mein",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Entschuldigung, haben Sie diese Jacke in Größe M?",
                romanUrdu = "Maaf kijiye, kya aapke paas yeh jacket size M mein hai?"
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Ja, hier bitte. Die schwarze Jacke ist auch günstiger als die graue.",
                romanUrdu = "Jee, yeh lijiye. Kaali jacket gray wali se sasti bhi hai."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Super, die passt besser! Kann ich mit Karte zahlen?",
                romanUrdu = "Zabardast, yeh behtar fit aati hai! Kya main card se pay kar sakta hoon?"
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Natürlich, an der Kasse. Hier ist Ihr Kassenzettel.",
                romanUrdu = "Bilkul, counter par. Yeh aapki raseed hai."
            )
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a2_3_p_l1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.SARA,
                audioGerman = "Die schwarze Jacke ist günstiger als die graue.",
                promptRomanUrdu = "Kaun si jacket sasti hai?",
                options = listOf("Kaali jacket (schwarze)", "Gray jacket (graue)", "Dono ek qeemat ki hain"),
                correctIndex = 0,
                explanationRomanUrdu = "'schwarze Jacke ist günstiger als die graue' = kaali wali zyada sasti hai."
            ),
            PracticeDrill.TapTheWords(
                id = "a2_3_p_t1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Jumla banayein: 'Yeh jacket doosri se behtar hai.'",
                targetSentenceTokens = listOf("Diese", "Jacke", "ist", "besser", "als", "die", "andere"),
                wordBank = listOf("andere", "besser", "Diese", "wie", "die", "ist", "als", "Jacke"),
                explanationRomanUrdu = "Comparison mein 'besser als' aata hai ('wie' nahi)!"
            ),
            PracticeDrill.MatchingPairs(
                id = "a2_3_p_m1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                promptRomanUrdu = "Shopping alfaaz milayein:",
                pairs = listOf(
                    "der Preis" to "qeemat",
                    "die Kasse" to "bill counter",
                    "der Kassenzettel" to "raseed",
                    "umtauschen" to "exchange karna"
                ),
                explanationRomanUrdu = "Bohat khoob! Dukan aur reklamation mein yeh chaar alfaaz sab se zaroori hain."
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a2_3_p_s1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Kann ich bitte mit Karte zahlen?",
                romanUrduMeaning = "Kya main card se payment kar sakta hoon?",
                tipRomanUrdu = "'zahlen' mein 'h' khamosh hai — sirf 'zaa-len' bolein."
            ),
            PracticeDrill.ListenAndChoose(
                id = "a2_3_p_l2",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Ohne Kassenzettel kann ich das Produkt nicht umtauschen.",
                promptRomanUrdu = "Exchange ke liye kya zaroori hai?",
                options = listOf("Raseed (Kassenzettel)", "Passport", "Driving license"),
                correctIndex = 0,
                explanationRomanUrdu = "'Ohne Kassenzettel' = raseed ke baghair."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_3_ta_h1",
                speaker = Speaker.SARA,
                audioGerman = "Diese Schuhe kosten neunzig Euro.",
                promptRomanUrdu = "Hören: Jooton ki qeemat kya hai?",
                options = listOf("19 Euro", "90 Euro", "99 Euro"),
                correctIndex = 1,
                explanationRomanUrdu = "'neunzig' = 90 Euro."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_3_ta_h2",
                speaker = Speaker.ALI,
                audioGerman = "Die Hose ist leider zu groß.",
                promptRomanUrdu = "Hören: Pant mein kya masla hai?",
                options = listOf("Bohat chhoti hai", "Bohat bari hai", "Sasti hai"),
                correctIndex = 1,
                explanationRomanUrdu = "'zu groß' = zaroorat se zyada bari!"
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_3_ta_s1",
                speaker = Speaker.ALI,
                targetGerman = "Ich möchte diese Schuhe umtauschen.",
                romanUrduMeaning = "Main yeh jootay badalna chahta hoon.",
                pronunciationTip = "'Schuhe' = Shuu-e (h halka sa)."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_3_ta_l1",
                speaker = Speaker.SARA,
                passageGerman = "Sonderangebot! Alle Winterjacken heute 30% günstiger. Umtausch nur mit Kassenzettel innerhalb von 14 Tagen.",
                promptRomanUrdu = "Lesen: Kitne din ke andar exchange ho sakta hai?",
                options = listOf("7 din", "14 din", "30 din"),
                correctIndex = 1,
                explanationRomanUrdu = "'innerhalb von 14 Tagen' = 14 din ke andar."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_3_ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Ek chhota sa jumla likhein jis mein 'besser als' ya 'günstiger als' ho.",
                hintRomanUrdu = "Shamil karein: 'ist', 'als' aur 'besser'/'günstiger' (min 5 alfaaz).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ist"),
                    listOf("besser", "günstiger", "guenstiger", "teurer"),
                    listOf("als")
                ),
                minWords = 5,
                sampleAnswerGerman = "Dieses Buch ist günstiger als das andere.",
                explanationRomanUrdu = "Comparison hamesha 'Adjektiv-er + als' ke saath banta hai."
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_3_tb_h1",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Barzahlung oder mit Karte?",
                promptRomanUrdu = "Hören: Cashier kya pooch raha hai?",
                options = listOf("Cash ya card?", "Chhota ya bara bag?", "Ghar ya office?"),
                correctIndex = 0,
                explanationRomanUrdu = "'Barzahlung' = cash, 'mit Karte' = card se!"
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_3_tb_h2",
                speaker = Speaker.SARA,
                audioGerman = "Am liebsten trinke ich grünen Tee.",
                promptRomanUrdu = "Hören: Sara ko sab se zyada kya pasand hai?",
                options = listOf("Green tea", "Black coffee", "Apple juice"),
                correctIndex = 0,
                explanationRomanUrdu = "'Am liebsten' = sab se zyada pasand."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_3_tb_s1",
                speaker = Speaker.SARA,
                targetGerman = "Haben Sie das eine Nummer kleiner?",
                romanUrduMeaning = "Kya aapke paas yeh ek size chhota hai?",
                pronunciationTip = "'kleiner' = klai-ner."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_3_tb_l1",
                speaker = Speaker.ALI,
                passageGerman = "Der Online-Shop ist oft billiger als das Geschäft in der Stadt, aber im Geschäft kann man die Kleidung sofort anprobieren.",
                promptRomanUrdu = "Lesen: Shehar ki dukan ka kya faida hai?",
                options = listOf("Kapray foran pehan kar check kar sakte hain", "Wahan har cheez muft hai", "Raseed nahi chahiye"),
                correctIndex = 0,
                explanationRomanUrdu = "'sofort anprobieren' = foran try / fit check kar sakte hain."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_3_tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Likhein ke aap card se pay karna chahte hain.",
                hintRomanUrdu = "Shamil karein: 'ich', 'karte' aur 'zahlen' (min 4 alfaaz).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ich"),
                    listOf("karte"),
                    listOf("zahlen", "bezahlen")
                ),
                minWords = 4,
                sampleAnswerGerman = "Kann ich bitte mit Karte zahlen?",
                explanationRomanUrdu = "'mit Karte zahlen' = card se payment karna!"
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Komparativ Quick Fix",
                explanationRomanUrdu = "Barabar ho to 'wie', aur farq (zyada/kam) ho to hamesha 'als'!",
                newExamples = listOf(
                    GrammarExample("Der Zug ist schneller als der Bus.", "schneller als", "Train bus se tez hai."),
                    GrammarExample("Ali ist genauso alt wie Hamza.", "genauso ... wie", "Ali bilkul Hamza jitna hai.")
                ),
                quickTipRomanUrdu = "Irregular yaad rakhein: gut → besser, viel → mehr, gern → lieber."
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                title = "Hören Quick Fix: Prices & Numbers",
                explanationRomanUrdu = "'-zig' (neunzig = 90) aur '-zehn' (neunzehn = 19) ka farq sunna bohat zaroori hai.",
                newExamples = listOf(
                    GrammarExample("Das kostet dreißig Euro.", "dreißig = 30", "Iski qeemat 30 Euro hai.")
                ),
                quickTipRomanUrdu = "Ahista audio par 'zehn' vs 'zig' dhyan se sunain."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Lesen Quick Fix: Offers & Rules",
                explanationRomanUrdu = "Rabatt / günstiger (discount), Umtausch (exchange), innerhalb von (ke andar).",
                newExamples = listOf(
                    GrammarExample("Bis Freitag gibt es 20 Prozent Rabatt.", "20% Rabatt", "Jumme tak 20% discount hai.")
                ),
                quickTipRomanUrdu = "Numbers aur 'nur / ohne' par khaas nazar rakhein."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Schreiben Quick Fix: Polite Payment",
                explanationRomanUrdu = "'Kann ich bitte mit Karte zahlen?' aur 'Ich möchte das umtauschen.' dono Golden sentences hain!",
                newExamples = listOf(
                    GrammarExample("Ich tausche das Hemd um.", "tausche ... um", "Main yeh shirt exchange kar raha hoon.")
                ),
                quickTipRomanUrdu = "Chhotay aur saaf jumlay zyada marks dilate hain."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Sprechen Quick Fix: 'z' Sound",
                explanationRomanUrdu = "German 'z' ('zahlen', 'size') ko hamesha 'ts' ki tarah bolein!",
                newExamples = listOf(
                    GrammarExample("Wie viel kostet das zusammen?", "zusammen (ts)", "Sab mila kar kitna hua?")
                ),
                quickTipRomanUrdu = "Koshish jari rakhein — mic fail ho to skip allowed hai."
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                title = "Vocabulary Quick Fix: Dukan Alfaaz",
                explanationRomanUrdu = "der Preis, die Kasse, der Kassenzettel, die Größe — sab shopping ke liye lazmi hain.",
                newExamples = listOf(
                    GrammarExample("Brauchen Sie eine Tüte?", "die Tüte", "Kya aapko shopper / bag chahiye?")
                ),
                quickTipRomanUrdu = "Revision tab mein ghalat alfaaz repeat karein."
            )
        )
    )
}
