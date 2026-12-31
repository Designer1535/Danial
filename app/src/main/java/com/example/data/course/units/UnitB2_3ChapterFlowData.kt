package com.example.data.course.units

import com.example.data.course.*

object UnitB2_3ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B2_3",
        code = "B2-3",
        titleGerman = "Gesellschaft & Kultur",
        subtitleRomanUrdu = "Media reports, news summary aur cultural debates",
        nextUnitTitle = "B2-4: Argumentation & Schreiben",
        learnWords = listOf(
            LearnWordSlide("b2_3_bericht", Speaker.SARA, "Bericht", WordGender.DER, "die Berichte", "report / khabar", "Laut einem Bericht der Zeitung steigen die Mieten weiter.", "Akhbaar ki report ke mutabiq kiraye mazeed barh rahe hain.", "Sara: 'Laut einem Bericht...' = report ke mutabiq (Genitiv/Dativ B2 opener)!", WordVisualKey.HOBBY_MEDIA),
            LearnWordSlide("b2_3_integration", Speaker.ALI, "Integration", WordGender.DIE, "", "shamuliyat / ghul mil jaana", "Sprachkurse spielen eine zentrale Rolle bei der Integration.", "Zabaan ke courses integration mein markazi kirdar ada karte hain.", "Ali: 'eine Rolle spielen' = kirdar ada karna!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b2_3_vielfalt", Speaker.SARA, "Vielfalt", WordGender.DIE, "", "tanawwo / diversity", "Kulturelle Vielfalt bereichert jede moderne Gesellschaft.", "Saqafati diversity har jadeed muashre ko malamaal karti hai.", "Sara: 'vielfältig' = diverse / rang-ba-rang!", WordVisualKey.MAP_COMPASS),
            LearnWordSlide("b2_3_angeblich", Speaker.HERR_WEBER, "angeblich", WordGender.NONE, "", "mubayyana taur par (allegedly)", "Er soll angeblich bereits eine neue Stelle gefunden haben.", "Suna hai keh usay pehle hi nayi job mil chuki hai.", "Herr Weber: 'sollen' yahan duty nahi, 'log kehte hain' (rumor/report) hai!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b2_3_erkenntnis", Speaker.SARA, "Erkenntnis", WordGender.DIE, "die Erkenntnisse", "natija / nayi samajh (insight)", "Die Studie kam zu überraschenden Erkenntnissen.", "Study hairan-kun nataij par pahunchi.", "Sara: B2 Lesen aur Schreiben mein yeh Word gold hai!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b2_3_vorurteil", Speaker.ALI, "Vorurteil", WordGender.DAS, "die Vorurteile", "ta'assub (prejudice)", "Durch persönlichen Kontakt lassen sich Vorurteile abbauen.", "Zati mulakat se ta'assubat khatam kiye ja sakte hain.", "Ali: 'Vorurteile abbauen' = prejudices khatam karna!", WordVisualKey.HOME_KEY)
        ),
        grammarTip = ShortGrammarTip(
            id = "b2_3_tip_konj1",
            speaker = Speaker.SARA,
            title = "Indirekte Rede (Konjunktiv I) & Subjektive Modalverben",
            oneLineIdeaRomanUrdu = "News/doosre ki baat neutral tareeqay se batane ke liye Konjunktiv I (sei / habe / komme), aur rumor/guess ke liye subjective 'sollen / müssen'!",
            formula = "Der Minister sagte, die Lage sei stabil.   •   Er soll reich sein (= rumor).",
            examples = listOf(
                GrammarExample("Die Forscherin erklärte, der Plan habe Erfolg.", "habe (Konj. I)", "Researcher ne bataya keh plan kamyab hai."),
                GrammarExample("Sie sagt, sie komme morgen nach Berlin.", "komme (Konj. I)", "Woh kehti hai keh kal Berlin aayegi."),
                GrammarExample("Es muss geregnet haben, die Straße ist nass.", "muss ... haben", "Yaqeenan baarish hui hogi, sarak geeli hai.")
            ),
            commonMistakeRomanUrdu = "Jab Konjunktiv I normal form jaisa lage (e.g. 'sie haben'), tab Konjunktiv II ('sie hätten') use karein!"
        ),
        dialogueTitle = "Media Report Aur News Discussion",
        dialogueLines = listOf(
            DialogueLine(Speaker.SARA, "Hast du gelesen? Der Sprecher betonte, das Kulturfestival sei ein voller Erfolg.", "Kya tumne parha? Spokesperson ne zor diya keh cultural festival poori tarah kamyab raha."),
            DialogueLine(Speaker.ALI, "Ja, es sollen über zehntausend Besucher gekommen sein!", "Haan, suna hai das hazar se zyada log aaye thay!"),
            DialogueLine(Speaker.HERR_WEBER, "Das zeigt erneut, wie sehr kulturelle Vielfalt unsere Städte prägt.", "Yeh dobara zahir karta hai keh saqafati diversity hamare shehron ko kitna mutasir karti hai."),
            DialogueLine(Speaker.SARA, "Und durch gemeinsame Projekte lassen sich Vorurteile spürbar abbauen.", "Aur mushtarka projects ke zariye ta'assubat wazeh taur par kam kiye ja sakte hain.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b2_3_p_l1", WeakSkillTag.HOEREN, Speaker.SARA, "Die Zeitung berichtet, der Eintritt sei am Sonntag frei.", "News ke mutabiq Itwar ko ticket kya hai?", listOf("Muft (frei)", "Double qeemat", "Sirf members"), 0, "'sei frei' = Konjunktiv I indirect speech!"),
            PracticeDrill.TapTheWords("b2_3_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Indirect speech banayein: 'Usne kaha keh uske paas waqt hai.'", listOf("Er", "sagte,", "er", "habe", "Zeit"), listOf("Zeit", "habe", "er", "Er", "sagte,", "hat"), "Neutral reported speech mein 'er habe' (Konjunktiv I) aata hai!"),
            PracticeDrill.MatchingPairs("b2_3_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Culture & Society alfaaz milayein:", listOf("der Bericht" to "report", "die Vielfalt" to "diversity", "das Vorurteil" to "ta'assub", "die Erkenntnis" to "insight"), "Zabardast! Media news samajhna ab bohot aasan ho jayega."),
            PracticeDrill.RepeatAfterCharacter("b2_3_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Kulturelle Vielfalt bereichert unsere Gesellschaft.", "Saqafati tanawwo hamare muashre ko malamaal karta hai.", "'Gesellschaft' = Ge-zel-shaft."),
            PracticeDrill.ListenAndChoose("b2_3_p_l2", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Er muss den Termin vergessen haben, sonst wäre er hier.", "Speaker ka kya andaza hai?", listOf("Yaqeenan appointment bhool gaya hoga", "Woh holiday par hai", "Uska phone naya hai"), 0, "'muss ... vergessen haben' = 90% strong assumption!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b2_3_ta_h1", speaker = Speaker.SARA, audioGerman = "Die Ärztin betonte, ausreichend Schlaf sei für die Gesundheit zentral.", promptRomanUrdu = "Hören: Doctor ne kis cheez ko ahem kaha?", options = listOf("Kafi neend (ausreichend Schlaf)", "Sirf dawai", "Khaana chhorna"), correctIndex = 0, explanationRomanUrdu = "'sei ... zentral' = Konjunktiv I reporting!"),
            ChapterTestItem.ListeningMcq("b2_3_ta_h2", speaker = Speaker.ALI, audioGerman = "Das neue Museum soll eines der modernsten Europas sein.", promptRomanUrdu = "Hören: 'soll ... sein' ka yahan kya matlab hai?", options = listOf("Suna/report hua hai keh bohat modern hai", "Museum band hai", "Wahan duty karni hai"), correctIndex = 0, explanationRomanUrdu = "Subjective 'sollen' = doosron se suni hui report!"),
            ChapterTestItem.SpeakingPromptItem("b2_3_ta_s1", speaker = Speaker.SARA, targetGerman = "Laut einem Bericht wächst das Interesse an Kunst.", romanUrduMeaning = "Ek report ke mutabiq art mein dilchaspi barh rahi hai.", pronunciationTip = "'Laut' = Laut (according to)."),
            ChapterTestItem.ReadingMcq("b2_3_ta_l1", speaker = Speaker.HERR_WEBER, passageGerman = "In Großstädten treffen Menschen unterschiedlicher Herkunft aufeinander. Studien belegen, dass offener Austausch Vorurteile wirksam verringert.", promptRomanUrdu = "Lesen: Khuli baat-cheet ka kya nateeja nikalta hai?", options = listOf("Ta'assubat (Vorurteile) kam hote hain", "Jhagray barhte hain", "Sab log village jate hain"), correctIndex = 0, explanationRomanUrdu = "'Vorurteile wirksam verringert' = prejudices kam!"),
            ChapterTestItem.WritingPromptItem("b2_3_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek indirect speech line likhein ('er sagte, er sei/habe...' ya 'Laut einem Bericht...').", hintRomanUrdu = "Shamil karein: 'sei'/'habe'/'laut' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("sei", "habe", "komme", "laut", "soll"), listOf("bericht", "sagte", "erklärte", "erklaerte", "zeitung", "er", "sie")), minWords = 5, sampleAnswerGerman = "Er sagte, die Stadt sei sehr vielfältig.", explanationRomanUrdu = "Konjunktiv I = objective B2 journalism tone!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b2_3_tb_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Der Autor behauptet, Lesen fördere die Kreativität enorm.", promptRomanUrdu = "Hören: Writer ka dawa kya hai?", options = listOf("Parhne se creativity barhti hai", "Parhna bekar hai", "Sirf movies achi hain"), correctIndex = 0, explanationRomanUrdu = "'fördere' = Konjunktiv I of fördern (barhawa dena)!"),
            ChapterTestItem.ListeningMcq("b2_3_tb_h2", speaker = Speaker.SARA, audioGerman = "Sie dürfte bereits angekommen sein.", promptRomanUrdu = "Hören: 'dürfte ... sein' se kya matlab hai?", options = listOf("Ghaliban / shayad woh pahunch chuki hogi", "Usay aana mana hai", "Woh kal aayegi"), correctIndex = 0, explanationRomanUrdu = "Subjective 'dürfte' = polite/probable guess (~75%)!"),
            ChapterTestItem.SpeakingPromptItem("b2_3_tb_s1", speaker = Speaker.ALI, targetGerman = "Vorurteile lassen sich durch Dialog abbauen.", romanUrduMeaning = "Guftagu ke zariye ta'assubat khatam kiye ja sakte hain.", pronunciationTip = "'Vorurteile' = For-ur-tai-le."),
            ChapterTestItem.ReadingMcq("b2_3_tb_l1", speaker = Speaker.ALI, passageGerman = "Kulturprogramme sollten nicht nur ein kleines Publikum ansprechen, sondern für Menschen aller Generationen zugänglich bleiben.", promptRomanUrdu = "Lesen: Cultural programs kiske liye hone chahiye?", options = listOf("Har umar ke logon (aller Generationen) ke liye", "Sirf bachon", "Sirf ameer logon"), correctIndex = 0, explanationRomanUrdu = "'für Menschen aller Generationen zugänglich'."),
            ChapterTestItem.WritingPromptItem("b2_3_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek sentence likhein jis mein 'Vielfalt', 'Integration', ya 'Vorurteil' shamil ho.", hintRomanUrdu = "Shamil karein: 'vielfalt'/'integration'/'vorurteil'/'vorurteile' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("vielfalt", "integration", "vorurteil", "vorurteile", "gesellschaft"), listOf("ist", "spielt", "sind", "abbauen", "wichtig", "bereichert")), minWords = 5, sampleAnswerGerman = "Kulturelle Vielfalt spielt eine große Rolle in unserer Gesellschaft.", explanationRomanUrdu = "Academic vocabulary + clear verb = strong B2!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Konjunktiv I Quick Fix", "sein → sei, haben → habe, kommen → komme. Subjective: muss (~95% sure), dürfte (~75%), soll (rumor/report).", listOf(GrammarExample("Sie sagt, sie habe keine Zeit.", "habe", "Woh kehti hai keh waqt nahi.")), "News summaries mein Konj. I golden rule hai!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Hören Quick Fix: Certainty Scale", "muss (pakka andaza) > dürfte (shayad) > könnte (ho sakta hai) > soll (suni hui baat).", listOf(GrammarExample("Er könnte krank sein.", "könnte", "Shayad woh bemar ho.")), "Modal verb hi speaker ka confidence batata hai!"),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Lesen Quick Fix: Attribution", "'laut', 'zufolge', 'betonte', 'behauptet' = kisi aur ka bayan report ho raha hai!", listOf(GrammarExample("Dem Bericht zufolge steigt die Zahl.", "zufolge", "Report ke mutabiq taadad barh rahi hai.")), "Yeh dekhein ke baat author ki hai ya kisi expert ki."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Schreiben Quick Fix: Culture Debate", "'Eine zentrale Rolle spielen' aur 'Vorurteile abbauen' — dono essay stars!", listOf(GrammarExample("Sprache erleichtert die Integration.", "erleichtert", "Zabaan integration aasan banati hai.")), "Neutral aur balanced tone rakhein."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Sprechen Quick Fix: Reporting", "'Der Artikel hebt hervor, dass ...' = article is baat par zor deta hai keh...", listOf(GrammarExample("Das klingt nach einer guten Idee.", "klingt nach", "Yeh achi tajweez lagti hai.")), "Skip bina penalty allowed."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Culture", "der Bericht, die Integration, die Vielfalt, die Erkenntnis, das Vorurteil.", listOf(GrammarExample("Neue Erkenntnisse prägen die Debatte.", "Erkenntnisse", "Naye nataij behas ko shakal dete hain.")), "Gender articles pakke karein.")
        )
    )
}
