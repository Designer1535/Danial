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

object UnitA2_4ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A2_4",
        code = "A2-4",
        titleGerman = "Gesundheit & Arzt",
        subtitleRomanUrdu = "Doctor appointment, bimari aur mashwara dena",
        nextUnitTitle = "A2-5: Arbeit & Beruf",

        learnWords = listOf(
            LearnWordSlide(
                id = "a2_4_termin",
                speaker = Speaker.SARA,
                german = "Termin",
                gender = WordGender.DER,
                plural = "die Termine",
                romanUrduMeaning = "appointment / waqt",
                exampleGerman = "Ich habe morgen einen Termin beim Arzt.",
                exampleRomanUrdu = "Mera kal doctor ke paas appointment hai.",
                characterReactionRomanUrdu = "Sara: Germany mein doctor ke paas jaane se pehle hamesha Termin book karein!",
                visualKey = WordVisualKey.PUNCTUAL_WATCH
            ),
            LearnWordSlide(
                id = "a2_4_fieber",
                speaker = Speaker.ALI,
                german = "Fieber",
                gender = WordGender.DAS,
                romanUrduMeaning = "bukhar",
                exampleGerman = "Ali hat hohes Fieber und bleibt zu Hause.",
                exampleRomanUrdu = "Ali ko tez bukhar hai aur woh ghar par ruk raha hai.",
                characterReactionRomanUrdu = "Ali: Bukhar ho to 'Ich habe Fieber' bolein — 'Ich bin Fieber' nahi!",
                visualKey = WordVisualKey.MEDICAL_CROSS
            ),
            LearnWordSlide(
                id = "a2_4_kopfschmerzen",
                speaker = Speaker.ALI,
                german = "Kopfschmerzen",
                gender = WordGender.DIE,
                plural = "Plural",
                romanUrduMeaning = "sar dard",
                exampleGerman = "Seit gestern habe ich starke Kopfschmerzen.",
                exampleRomanUrdu = "Kal se mujhe shadeed sar dard hai.",
                characterReactionRomanUrdu = "Sara: Kisi bhi jism ke hissay ke saath '-schmerzen' laga dein: Bauchschmerzen, Rückenschmerzen!",
                visualKey = WordVisualKey.MEDICAL_CROSS
            ),
            LearnWordSlide(
                id = "a2_4_rezept",
                speaker = Speaker.SARA,
                german = "Rezept",
                gender = WordGender.DAS,
                plural = "die Rezepte",
                romanUrduMeaning = "dawai ki parchi (prescription)",
                exampleGerman = "Für dieses Medikament brauchen Sie ein Rezept.",
                exampleRomanUrdu = "Is dawai ke liye aapko doctor ki parchi chahiye.",
                characterReactionRomanUrdu = "Sara: 'das Rezept' khane ki recipe ke liye bhi use hota hai — context dekhain!",
                visualKey = WordVisualKey.MEDICAL_CROSS
            ),
            LearnWordSlide(
                id = "a2_4_apotheke",
                speaker = Speaker.HERR_WEBER,
                german = "Apotheke",
                gender = WordGender.DIE,
                plural = "die Apotheken",
                romanUrduMeaning = "medical store / pharmacy",
                exampleGerman = "Die Medikamente bekommen Sie in der Apotheke.",
                exampleRomanUrdu = "Dawaiyan aapko medical store se milengi.",
                characterReactionRomanUrdu = "Herr Weber: Germany mein dawai supermarket mein nahi, Apotheke (laal 'A') se milti hai.",
                visualKey = WordVisualKey.MEDICAL_CROSS
            ),
            LearnWordSlide(
                id = "a2_4_krankmeldung",
                speaker = Speaker.HERR_WEBER,
                german = "Krankmeldung",
                gender = WordGender.DIE,
                plural = "die Krankmeldungen",
                romanUrduMeaning = "bemari ki chhutti ka notice",
                exampleGerman = "Bitte schicken Sie die Krankmeldung ans Büro.",
                exampleRomanUrdu = "Baraye meherbani sick note office bhej dein.",
                characterReactionRomanUrdu = "Herr Weber: Subah sab se pehle boss ko call ya email zaroor karein!",
                visualKey = WordVisualKey.WORK_EMAIL
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a2_4_tip_modal",
            speaker = Speaker.SARA,
            title = "Modalverben (sollen / dürfen / müssen)",
            oneLineIdeaRomanUrdu = "Doctor ki hidayat ya rule batane ke liye Modal verb position 2 par aur asal verb aakhir (Infinitiv) mein rakhein!",
            formula = "sollen (mashwara/hidayat)  •  müssen (lazmi)  •  nicht dürfen (mana hai)",
            examples = listOf(
                GrammarExample("Sie sollen viel Wasser trinken.", "sollen ... trinken", "Aapko zyada paani peena chahiye (doctor ki hidayat)."),
                GrammarExample("Ich muss heute im Bett bleiben.", "muss ... bleiben", "Mujhe aaj bistar mein rehna hi hoga."),
                GrammarExample("Hier dürfen Sie nicht rauchen.", "dürfen nicht ... rauchen", "Yahan cigarette peena mana hai.")
            ),
            commonMistakeRomanUrdu = "Ghalat: 'Du musst nicht rauchen' (= zaroori nahi).  •  Sahih: 'Du darfst nicht rauchen' (= bilkul mana hai!)"
        ),

        dialogueTitle = "Ali Doctor Ke Paas",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Guten Tag, Ali! Was fehlt Ihnen denn?",
                romanUrdu = "Salam Ali! Aapko kya takleef hai?"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Ich habe seit zwei Tagen Fieber und starke Kopfschmerzen.",
                romanUrdu = "Mujhe do din se bukhar aur tez sar dard hai."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Sie sollen drei Tage im Bett bleiben und viel Tee trinken.",
                romanUrdu = "Aap teen din bistar mein rahein aur khoob chai piyen."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Danke! Brauche ich eine Krankmeldung für meinen Chef?",
                romanUrdu = "Shukriya! Kya mujhe apne boss ke liye sick note chahiye?"
            )
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a2_4_p_l1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.SARA,
                audioGerman = "Sie sollen viel Tee trinken und im Bett bleiben.",
                promptRomanUrdu = "Doctor ne kya mashwara diya?",
                options = listOf("Chai piyen aur aaram karein", "Office jayein", "Exercise karein"),
                correctIndex = 0,
                explanationRomanUrdu = "'viel Tee trinken' = zyada chai piyen, 'im Bett bleiben' = bistar mein aaram karein."
            ),
            PracticeDrill.TapTheWords(
                id = "a2_4_p_t1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Jumla banayein: 'Mujhe aaj ghar par rehna hai.'",
                targetSentenceTokens = listOf("Ich", "muss", "heute", "zu", "Hause", "bleiben"),
                wordBank = listOf("bleiben", "zu", "muss", "Ich", "Hause", "heute", "darf"),
                explanationRomanUrdu = "'muss' position 2 par aur 'bleiben' (Infinitiv) aakhir mein!"
            ),
            PracticeDrill.MatchingPairs(
                id = "a2_4_p_m1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                promptRomanUrdu = "Sehat ke alfaaz milayein:",
                pairs = listOf(
                    "das Fieber" to "bukhar",
                    "das Rezept" to "dawai ki parchi",
                    "die Apotheke" to "medical store",
                    "der Termin" to "appointment"
                ),
                explanationRomanUrdu = "Bohat khoob! Doctor visit mein yeh chaar alfaaz har waqt kaam aate hain."
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a2_4_p_s1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Ich brauche bitte einen Termin beim Arzt.",
                romanUrduMeaning = "Mujhe doctor ke paas appointment chahiye.",
                tipRomanUrdu = "'Arzt' mein 'z' ko 'ts' bolein: Aarts-t."
            ),
            PracticeDrill.ListenAndChoose(
                id = "a2_4_p_l2",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Hier im Krankenhaus darf man nicht rauchen.",
                promptRomanUrdu = "Hospital mein kya mana hai?",
                options = listOf("Paani peena", "Cigarette peena (rauchen)", "Baithna"),
                correctIndex = 1,
                explanationRomanUrdu = "'darf man nicht rauchen' = cigarette peena mana hai."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_4_ta_h1",
                speaker = Speaker.SARA,
                audioGerman = "Mein Termin beim Arzt ist am Donnerstag um zehn Uhr.",
                promptRomanUrdu = "Hören: Appointment kab hai?",
                options = listOf("Budh 9 baje", "Jumeraat 10 baje", "Jummah 10 baje"),
                correctIndex = 1,
                explanationRomanUrdu = "'Donnerstag um zehn Uhr' = Jumeraat 10 baje."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_4_ta_h2",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Gute Besserung, Ali! Bleiben Sie bis Freitag zu Hause.",
                promptRomanUrdu = "Hören: Herr Weber ne Ali ko kya kaha?",
                options = listOf("Aaj foran office aayein", "Jummay tak ghar rahein", "Meeting tayar karein"),
                correctIndex = 1,
                explanationRomanUrdu = "'bis Freitag zu Hause' = Jummay tak ghar par aaram karein."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_4_ta_s1",
                speaker = Speaker.ALI,
                targetGerman = "Ich habe Kopfschmerzen und Fieber.",
                romanUrduMeaning = "Mujhe sar dard aur bukhar hai.",
                pronunciationTip = "'Kopfschmerzen' = Kopf-shmer-tsen."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_4_ta_l1",
                speaker = Speaker.SARA,
                passageGerman = "Praxis Dr. Klein: Öffnungszeiten Montag bis Freitag von 8 bis 16 Uhr. Am Mittwoch nachmittag geschlossen. Notfall: 112.",
                promptRomanUrdu = "Lesen: Clinic kab band hoti hai?",
                options = listOf("Peer ki subah", "Budh ki dopeher", "Jummay ki subah"),
                correctIndex = 1,
                explanationRomanUrdu = "'Am Mittwoch nachmittag geschlossen' = Budh dopeher band."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_4_ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Likhein ke aapko doctor ki parchi chahiye ya aap ghar par rahenge.",
                hintRomanUrdu = "Shamil karein: 'ich', 'muss' ya 'soll', aur 'bleiben'/'rezept' (min 4 alfaaz).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ich"),
                    listOf("muss", "soll", "brauche"),
                    listOf("bleiben", "rezept", "arzt", "hause")
                ),
                minWords = 4,
                sampleAnswerGerman = "Ich muss heute zu Hause bleiben.",
                explanationRomanUrdu = "Modal verb position 2 par aur asal verb aakhir mein rakhna na bhoolen."
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_4_tb_h1",
                speaker = Speaker.ALI,
                audioGerman = "Die Apotheke ist gleich neben dem Bahnhof.",
                promptRomanUrdu = "Hören: Medical store kahan hai?",
                options = listOf("Train station ke bilkul paas", "School ke peeche", "Park ke andar"),
                correctIndex = 0,
                explanationRomanUrdu = "'neben dem Bahnhof' = railway station ke paas."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_4_tb_h2",
                speaker = Speaker.SARA,
                audioGerman = "Sie müssen diese Tabletten morgens und abends nehmen.",
                promptRomanUrdu = "Hören: Dawai kab leni hai?",
                options = listOf("Sirf raat ko", "Subah aur shaam", "Hafte mein ek baar"),
                correctIndex = 1,
                explanationRomanUrdu = "'morgens und abends' = subah aur shaam."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_4_tb_s1",
                speaker = Speaker.SARA,
                targetGerman = "Nehmen Sie die Medizin nach dem Essen.",
                romanUrduMeaning = "Dawai khane ke baad lein.",
                pronunciationTip = "'Medizin' = Me-di-tseen."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_4_tb_l1",
                speaker = Speaker.HERR_WEBER,
                passageGerman = "Liebe Mitarbeiter, wenn Sie krank sind, informieren Sie uns bitte bis 9 Uhr per E-Mail und senden die Krankmeldung ab dem dritten Tag.",
                promptRomanUrdu = "Lesen: Kab tak office ko inform karna lazmi hai?",
                options = listOf("Subah 9 baje tak", "Dopeher 2 baje tak", "Agle din tak"),
                correctIndex = 0,
                explanationRomanUrdu = "'bis 9 Uhr per E-Mail' = subah 9 baje tak email se batayein."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_4_tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Ek mashwara likhein jis mein 'sollen' ya 'dürfen nicht' ho.",
                hintRomanUrdu = "Shamil karein: 'sie'/'du', 'sollen'/'sollst'/'darfst'/'dürfen' aur verb (min 4 alfaaz).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("sie", "du"),
                    listOf("sollen", "sollst", "dürfen", "duerfen", "darfst", "nicht"),
                    listOf("trinken", "bleiben", "rauchen", "schlafen")
                ),
                minWords = 4,
                sampleAnswerGerman = "Sie sollen viel Wasser trinken.",
                explanationRomanUrdu = "Mashwaray ke liye 'sollen' sab se behtar hai!"
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Modalverben Quick Fix",
                explanationRomanUrdu = "Position 2 = Modalverb (soll/muss/darf). Sentence ke end mein = normal Infinitiv verb!",
                newExamples = listOf(
                    GrammarExample("Du sollst früh schlafen.", "sollst ... schlafen", "Tumhein jaldi sona chahiye."),
                    GrammarExample("Hier darf man nicht telefonieren.", "darf nicht ... telefonieren", "Yahan phone karna mana hai.")
                ),
                quickTipRomanUrdu = "'nicht dürfen' = mana hai. 'nicht müssen' = zaroori nahi."
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                title = "Hören Quick Fix: Doctor Times",
                explanationRomanUrdu = "Din aur waqt par dhyan dein: morgens (subah), abends (shaam), Donnerstag (Jumeraat).",
                newExamples = listOf(
                    GrammarExample("Am Freitag bin ich wieder gesund.", "Freitag", "Jumme ko main wapas theek ho jaunga.")
                ),
                quickTipRomanUrdu = "Slow button zaroor istemal karein!"
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Lesen Quick Fix: Notices",
                explanationRomanUrdu = "'geschlossen' = band, 'geöffnet' = khula, 'Notfall' = emergency (112).",
                newExamples = listOf(
                    GrammarExample("Die Apotheke hat bis 19 Uhr geöffnet.", "geöffnet", "Pharmacy shaam 7 baje tak khuli hai.")
                ),
                quickTipRomanUrdu = "Waqt aur din ko underline kar ke sochain."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Schreiben Quick Fix: Sick Note",
                explanationRomanUrdu = "Saaf chhota jumla: 'Ich bin heute krank und bleibe zu Hause.'",
                newExamples = listOf(
                    GrammarExample("Ich schicke die Krankmeldung morgen.", "Krankmeldung", "Main kal sick note bhej dunga.")
                ),
                quickTipRomanUrdu = "Pehle Subject, phir Modal verb, aakhir mein action verb."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Sprechen Quick Fix: 'sch' & 'z'",
                explanationRomanUrdu = "'Schmerzen' = shmer-tsen, 'Arzt' = aarts-t. Ahista aur saaf bolein!",
                newExamples = listOf(
                    GrammarExample("Gute Besserung!", "Besserung", "Jaldi sehat-yaab hon!")
                ),
                quickTipRomanUrdu = "Agar mic fail ho to Retry ya Skip bina number katwaye kar sakte hain."
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                title = "Vocabulary Quick Fix: Sehat",
                explanationRomanUrdu = "das Fieber, die Apotheke, das Rezept, der Termin, die Krankmeldung.",
                newExamples = listOf(
                    GrammarExample("Ich hole die Tabletten in der Apotheke.", "Tabletten", "Main medical store se goliyan la raha hoon.")
                ),
                quickTipRomanUrdu = "Revision tab mein yeh alfaaz roz dekhein."
            )
        )
    )
}
