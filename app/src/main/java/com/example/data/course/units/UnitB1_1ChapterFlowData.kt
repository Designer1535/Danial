package com.example.data.course.units

import com.example.data.course.*

object UnitB1_1ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B1_1",
        code = "B1-1",
        titleGerman = "Zukunft & Pläne",
        subtitleRomanUrdu = "Mustaqbil ke goals, study aur career planning",
        nextUnitTitle = "B1-2: Medien & Umwelt",
        learnWords = listOf(
            LearnWordSlide("b1_1_ziel", Speaker.SARA, "Ziel", WordGender.DAS, "die Ziele", "maqsad / goal", "Mein größtes Ziel ist die Goethe-B1-Prüfung.", "Mera sab se bara maqsad Goethe B1 imtehan hai.", "Sara: B1 mein aap apne mustaqbil ke plans confidence se bata sakenge!", WordVisualKey.MAP_COMPASS),
            LearnWordSlide("b1_1_ausbildung", Speaker.ALI, "Ausbildung", WordGender.DIE, "die Ausbildungen", "hunarmand training / diploma", "Nächstes Jahr werde ich eine Ausbildung beginnen.", "Agle saal main ek Ausbildung shuru karunga.", "Ali: Germany mein Ausbildung ke dauran aapko mahana tankhwah bhi milti hai!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b1_1_erfahrung", Speaker.HERR_WEBER, "Erfahrung", WordGender.DIE, "die Erfahrungen", "tajurba (experience)", "Ich lerne Deutsch, um mehr Berufserfahrung zu sammeln.", "Main German seekh raha hoon taake zyada career tajurba hasil karoon.", "Herr Weber: 'Erfahrung sammeln' interview ka sab se mazboot jumla hai!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b1_1_bewerben", Speaker.SARA, "sich bewerben", WordGender.NONE, "", "apply karna (job ke liye)", "Er möchte sich bei einer Firma in Berlin bewerben.", "Woh Berlin ki ek company mein apply karna chahta hai.", "Sara: Yaad rakhein: 'sich bewerben um' (job) + 'bei' (company)!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b1_1_entscheidung", Speaker.HERR_WEBER, "Entscheidung", WordGender.DIE, "die Entscheidungen", "faisla (decision)", "Das war eine sehr kluge Entscheidung.", "Yeh bohat aqalmandana faisla tha.", "Herr Weber: 'eine Entscheidung treffen' = faisla karna.", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b1_1_vorbereiten", Speaker.ALI, "sich vorbereiten", WordGender.NONE, "", "tayari karna", "Ich bereite mich täglich auf die Prüfung vor.", "Main rozana imtehan ki tayari karta hoon.", "Sara: 'vorbereiten' trennbares verb hai: bereite mich ... vor!", WordVisualKey.PUNCTUAL_WATCH)
        ),
        grammarTip = ShortGrammarTip(
            id = "b1_1_tip_futur",
            speaker = Speaker.SARA,
            title = "Futur I (werden + Infinitiv) & um...zu",
            oneLineIdeaRomanUrdu = "Mustaqbil ka pakka plan batane ke liye 'werden' + Infinitiv (end mein), aur maqsad (taake) ke liye 'um ... zu + Infinitiv'!",
            formula = "Ich werde ... lernen.   •   ... , um eine gute Arbeit zu finden.",
            examples = listOf(
                GrammarExample("Nächstes Jahr werde ich in Köln arbeiten.", "werde ... arbeiten", "Agle saal main Köln mein kaam karunga."),
                GrammarExample("Ich lerne jeden Tag, um die Prüfung zu bestehen.", "um ... zu bestehen", "Main roz parhta hoon taake exam pass kar loon."),
                GrammarExample("Er geht schlafen, ohne sein Handy zu prüfen.", "ohne ... zu prüfen", "Woh phone check kiye baghair so jata hai.")
            ),
            commonMistakeRomanUrdu = "Ghalat: 'um zu bestehen die Prüfung'.  •  Sahih: 'um die Prüfung zu bestehen.' (zu + Infinitiv END mein!)"
        ),
        dialogueTitle = "Ali Aur Sara Ka Future Plan",
        dialogueLines = listOf(
            DialogueLine(Speaker.SARA, "Ali, was sind deine Pläne nach dem B1-Kurs?", "Ali, B1 course ke baad tumhare kya plans hain?"),
            DialogueLine(Speaker.ALI, "Ich werde mich bei einer IT-Firma bewerben, um Berufserfahrung zu sammeln.", "Main ek IT company mein apply karunga taake tajurba hasil kar sakoon."),
            DialogueLine(Speaker.SARA, "Das klingt großartig! Vergiss nicht, deine Unterlagen rechtzeitig vorzubereiten.", "Yeh bohat shandar hai! Waqt par apne documents tayar karna na bhoolna."),
            DialogueLine(Speaker.ALI, "Danke, Sara! Ich bin sicher, dass ich mein Ziel erreichen werde.", "Shukriya Sara! Mujhe yaqeen hai keh main apna maqsad zaroor pa loonga.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b1_1_p_l1", WeakSkillTag.HOEREN, Speaker.ALI, "Nächstes Jahr werde ich eine Ausbildung in Hamburg machen.", "Ali agle saal kya karega?", listOf("Ausbildung shuru karega", "Sirf safar karega", "School chhor dega"), 0, "'eine Ausbildung machen' = training shuru karega."),
            PracticeDrill.TapTheWords("b1_1_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Maqsad wala jumla banayein: 'taake main Deutsch behtar bol sakoon.'", listOf("um", "besser", "Deutsch", "zu", "sprechen"), listOf("sprechen", "zu", "um", "Deutsch", "besser", "weil"), "'um ... zu + Infinitiv' mein verb bilkul aakhir mein aata hai!"),
            PracticeDrill.MatchingPairs("b1_1_p_m1", WeakSkillTag.VOCAB, Speaker.HERR_WEBER, "Career alfaaz milayein:", listOf("das Ziel" to "maqsad", "die Erfahrung" to "tajurba", "die Entscheidung" to "faisla", "sich bewerben" to "apply karna"), "Shabash! B1 interviews mein yeh chaaron bohat ahem hain."),
            PracticeDrill.RepeatAfterCharacter("b1_1_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Ich lerne Deutsch, um in Deutschland zu arbeiten.", "Main German seekh raha hoon taake Germany mein kaam karoon.", "'arbeiten' aur 'Deutschland' dono saaf bolein."),
            PracticeDrill.ListenAndChoose("b1_1_p_l2", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Ohne gute Vorbereitung kann man den Test nicht bestehen.", "Pass hone ke liye kya zaroori hai?", listOf("Achi tayari (Vorbereitung)", "Zyada paisa", "Naya phone"), 0, "'Ohne gute Vorbereitung' = achi tayari ke baghair nahi.")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b1_1_ta_h1", speaker = Speaker.SARA, audioGerman = "In Zukunft möchte ich als Krankenpfleger in München arbeiten.", promptRomanUrdu = "Hören: Mustaqbil mein kya kaam karna hai?", options = listOf("Nurse (Krankenpfleger)", "Driver", "Chef"), correctIndex = 0, explanationRomanUrdu = "'als Krankenpfleger' = nurse ke taur par."),
            ChapterTestItem.ListeningMcq("b1_1_ta_h2", speaker = Speaker.ALI, audioGerman = "Sie spart Geld, um ein eigenes Auto zu kaufen.", promptRomanUrdu = "Hören: Paise kyun bachaye ja rahe hain?", options = listOf("Apni car khareedne ke liye", "Holiday ke liye", "Naye kapron ke liye"), correctIndex = 0, explanationRomanUrdu = "'um ein eigenes Auto zu kaufen' = car khareedne ke liye."),
            ChapterTestItem.SpeakingPromptItem("b1_1_ta_s1", speaker = Speaker.ALI, targetGerman = "Ich werde mich jeden Tag verbessern.", romanUrduMeaning = "Main rozana behtar hota jaunga.", pronunciationTip = "'verbessern' = fer-be-sern."),
            ChapterTestItem.ReadingMcq("b1_1_ta_l1", speaker = Speaker.HERR_WEBER, passageGerman = "Viele junge Menschen entscheiden sich heute für eine duale Ausbildung, weil sie Praxis im Betrieb und Theorie in der Schule verbindet.", promptRomanUrdu = "Lesen: Duale Ausbildung ka sab se bara faida kya hai?", options = listOf("Practical kaam aur school theory dono saath", "Sirf online classes", "Koi exam nahi"), correctIndex = 0, explanationRomanUrdu = "'Praxis im Betrieb und Theorie in der Schule' = dono saath!"),
            ChapterTestItem.WritingPromptItem("b1_1_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek future goal 'um ... zu' ya 'werden' ke saath likhein.", hintRomanUrdu = "Shamil karein: 'ich', 'werde'/'um' aur 'zu'/'lernen'/'arbeiten' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("ich"), listOf("werde", "um"), listOf("zu", "arbeiten", "lernen", "machen", "finden")), minWords = 5, sampleAnswerGerman = "Ich lerne Deutsch, um eine Ausbildung zu machen.", explanationRomanUrdu = "Futur I = werden + Infinitiv; Goal = um ... zu + Infinitiv.")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b1_1_tb_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Nach dem Studium will ich zuerst ein Praktikum absolvieren.", promptRomanUrdu = "Hören: Degree ke baad pehla qadam kya hai?", options = listOf("Internship (Praktikum)", "Vacation", "Shadi"), correctIndex = 0, explanationRomanUrdu = "'ein Praktikum absolvieren' = internship karna."),
            ChapterTestItem.ListeningMcq("b1_1_tb_h2", speaker = Speaker.SARA, audioGerman = "Er ist gegangen, ohne Tschüss zu sagen.", promptRomanUrdu = "Hören: Woh kya kiye baghair chala gaya?", options = listOf("Khuda hafiz (Tschüss) kahe baghair", "Bill pay kiye baghair", "Bag uthaye baghair"), correctIndex = 0, explanationRomanUrdu = "'ohne Tschüss zu sagen' = bye kahe baghair."),
            ChapterTestItem.SpeakingPromptItem("b1_1_tb_s1", speaker = Speaker.SARA, targetGerman = "Mein Ziel ist es, fließend Deutsch zu sprechen.", romanUrduMeaning = "Mera maqsad rawani se German bolna hai.", pronunciationTip = "'fließend' = flee-sent."),
            ChapterTestItem.ReadingMcq("b1_1_tb_l1", speaker = Speaker.ALI, passageGerman = "Wer eine Arbeit sucht, sollte zuerst einen klaren Lebenslauf erstellen und anschließend passende Stellenanzeigen vergleichen.", promptRomanUrdu = "Lesen: Job dhoondhne ka pehla step kya hai?", options = listOf("Saaf CV (Lebenslauf) banana", "Direct boss ko call karna", "Bank account kholna"), correctIndex = 0, explanationRomanUrdu = "'zuerst einen klaren Lebenslauf erstellen' = pehle CV banayein."),
            ChapterTestItem.WritingPromptItem("b1_1_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Likhein ke agle saal aap kya karenge ('Nächstes Jahr werde ich...').", hintRomanUrdu = "Shamil karein: 'werde', 'ich' aur ek verb (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("ich"), listOf("werde"), listOf("lernen", "arbeiten", "machen", "fahren", "wohnen", "studieren")), minWords = 5, sampleAnswerGerman = "Nächstes Jahr werde ich in Deutschland arbeiten.", explanationRomanUrdu = "Futur I mein 'werde' position 2 aur main verb end mein!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Futur I & um...zu Quick Fix", "Same subject ho to 'um ... zu + Infinitiv', aur future promise ke liye 'werden + Infinitiv'.", listOf(GrammarExample("Ich werde pünktlich kommen.", "werde ... kommen", "Main waqt par aaunga."), GrammarExample("Er spart, um zu reisen.", "um zu reisen", "Woh safar karne ke liye bachata hai.")), "Infinitiv hamesha END mein!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Hören Quick Fix: Career Plans", "'Ausbildung' = training, 'Praktikum' = internship, 'Vorbereitung' = tayari.", listOf(GrammarExample("Die Prüfung beginnt nächste Woche.", "nächste Woche", "Imtehan agle hafte shuru hai.")), "Slow speed button zaroor try karein."),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Lesen Quick Fix: Order Words", "'zuerst' (pehle), 'anschließend' (phir), 'weil' (kyunke).", listOf(GrammarExample("Zuerst lerne ich, dann arbeite ich.", "zuerst ... dann", "Pehle seekhta hoon, phir kaam karta hoon.")), "Steps ke alfaaz pakrein!"),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Schreiben Quick Fix: Goal Sentence", "Comma + um + object + zu + verb: 'Ich spare, um ein Buch zu kaufen.'", listOf(GrammarExample("Sie lernt, um erfolgreich zu sein.", "um ... zu sein", "Woh kamyab hone ke liye seekhti hai.")), "Simple aur correct grammar zyada number deta hai."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Sprechen Quick Fix: ß Sound", "'fließend' mein 'ß' ko lamba 's' bolein.", listOf(GrammarExample("Ich werde mein Bestes geben.", "Bestes", "Main apni poori koshish karunga.")), "Retry ya skip bina penalty allowed hai."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Goals", "das Ziel, die Ausbildung, die Erfahrung, die Entscheidung, sich bewerben.", listOf(GrammarExample("Eine gute Entscheidung spart Zeit.", "Entscheidung", "Acha faisla waqt bachata hai.")), "Article ke saath yaad rakhein!")
        )
    )
}
