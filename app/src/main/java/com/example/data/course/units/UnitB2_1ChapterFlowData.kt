package com.example.data.course.units

import com.example.data.course.*

object UnitB2_1ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B2_1",
        code = "B2-1",
        titleGerman = "Beruf & Verhandlungen",
        subtitleRomanUrdu = "Office negotiations, meetings aur professional emails",
        nextUnitTitle = "B2-2: Wissenschaft & Technik",
        learnWords = listOf(
            LearnWordSlide("b2_1_verhandlung", Speaker.HERR_WEBER, "Verhandlung", WordGender.DIE, "die Verhandlungen", "muzakiraat / negotiation", "Die Verhandlung über den neuen Vertrag verlief erfolgreich.", "Naye contract par negotiation kamyab rahi.", "Herr Weber: B2 business German mein 'Verhandlungen führen' bohat use hota hai!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b2_1_kompromiss", Speaker.SARA, "Kompromiss", WordGender.DER, "die Kompromisse", "samjhota / darmiyani hal", "Beide Seiten sollten einen fairen Kompromiss eingehen.", "Dono fareeqon ko ek munasib samjhota karna chahiye.", "Sara: 'einen Kompromiss eingehen / schließen' — yeh B2 Nomen-Verb-Verbindung hai!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b2_1_zur_verfuegung", Speaker.HERR_WEBER, "zur Verfügung stehen", WordGender.NONE, "", "dastyab hona (available)", "Für Rückfragen stehe ich Ihnen jederzeit zur Verfügung.", "Kisi bhi sawal ke liye main har waqt hazir/available hoon.", "Herr Weber: Formal B2 email ki sab se classy line!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b2_1_entscheidung_treffen", Speaker.ALI, "eine Entscheidung treffen", WordGender.NONE, "", "faisla karna", "Wir müssen bis Freitag eine endgültige Entscheidung treffen.", "Hamein Jumme tak aakhri faisla karna hi hoga.", "Ali: 'machen' ke bajaye 'treffen' bolein — foran B2 level lagta hai!", WordVisualKey.PUNCTUAL_WATCH),
            LearnWordSlide("b2_1_verantwortung", Speaker.SARA, "Verantwortung übernehmen", WordGender.NONE, "", "zimmedari qubool karna", "Sie hat die Verantwortung für das gesamte Team übernommen.", "Usne poori team ki zimmedari sambhali.", "Sara: Verb + Noun combo yaad rakhein: Verantwortung ÜBERNEHMEN!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b2_1_frist", Speaker.HERR_WEBER, "Frist", WordGender.DIE, "die Fristen", "aakhri tareekh (deadline)", "Die Frist für das Angebot läuft am Montag ab.", "Offer ki deadline Peer ko khatam ho rahi hai.", "Herr Weber: 'eine Frist einhalten' = deadline poori karna!", WordVisualKey.PUNCTUAL_WATCH)
        ),
        grammarTip = ShortGrammarTip(
            id = "b2_1_tip_nvv",
            speaker = Speaker.SARA,
            title = "Nomen-Verb-Verbindungen & Konjunktiv II Vergangenheit",
            oneLineIdeaRomanUrdu = "B2 mein simple verbs ki jagah professional Noun+Verb combos aur afsos/past-wish ke liye 'hätte/wäre + Partizip II'!",
            formula = "eine Entscheidung treffen  •  in Betracht ziehen  •  Ich hätte das früher gesagt.",
            examples = listOf(
                GrammarExample("Wir sollten dieses Angebot in Betracht ziehen.", "in Betracht ziehen", "Hamein is offer par ghor karna chahiye."),
                GrammarExample("Hätte ich mehr Zeit gehabt, hätte ich es geprüft.", "Hätte ... gehabt", "Agar mujhe zyada waqt hota to main check kar leta."),
                GrammarExample("Ohne Ihre Hilfe wäre der Termin gescheitert.", "wäre ... gescheitert", "Aapki madad ke baghair deadline fail ho jati.")
            ),
            commonMistakeRomanUrdu = "Ghalat: 'eine Entscheidung machen'.  •  Sahih: 'eine Entscheidung TREFFEN'!"
        ),
        dialogueTitle = "B2 Contract Negotiation",
        dialogueLines = listOf(
            DialogueLine(Speaker.HERR_WEBER, "Vielen Dank, Ali. Könnten wir die Lieferfrist um eine Woche verlängern?", "Shukriya Ali. Kya hum delivery deadline ek hafta barha sakte hain?"),
            DialogueLine(Speaker.ALI, "Ich würde gern einen Kompromiss eingehen: drei zusätzliche Tage statt sieben.", "Main ek samjhota karna chahunga: saat ke bajaye teen extra din."),
            DialogueLine(Speaker.HERR_WEBER, "Das ziehen wir gern in Betracht. Hätten wir früher gesprochen, wäre es einfacher gewesen.", "Hum is par zaroor ghor karenge. Agar pehle baat hoti to aur aasan hota."),
            DialogueLine(Speaker.ALI, "Einverstanden! Für weitere Rückfragen stehe ich Ihnen selbstverständlich zur Verfügung.", "Manzoor! Mazeed sawalon ke liye main bilkul dastyab hoon.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b2_1_p_l1", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Wir müssen die Frist unbedingt einhalten.", "Herr Weber kis baat par zor de rahe hain?", listOf("Deadline lazmi poori karni hai", "Meeting cancel karni hai", "Chhutti leni hai"), 0, "'die Frist einhalten' = deadline poori karna!"),
            PracticeDrill.TapTheWords("b2_1_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "B2 Nomen-Verb combo banayein: 'faisla karna'", listOf("eine", "Entscheidung", "treffen"), listOf("treffen", "eine", "Entscheidung", "machen"), "Hamesha 'eine Entscheidung TREFFEN' — 'machen' nahi!"),
            PracticeDrill.MatchingPairs("b2_1_p_m1", WeakSkillTag.VOCAB, Speaker.HERR_WEBER, "B2 Business combos milayein:", listOf("Verhandlungen führen" to "negotiation karna", "einen Kompromiss eingehen" to "samjhota karna", "die Frist einhalten" to "deadline poori karna", "zur Verfügung stehen" to "available hona"), "Shandar! Yeh combos aapki B2 writing ko level-up karte hain."),
            PracticeDrill.RepeatAfterCharacter("b2_1_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Für Rückfragen stehe ich Ihnen jederzeit zur Verfügung.", "Kisi bhi sawal ke liye main har waqt hazir hoon.", "'Verfügung' = Fer-fue-gung."),
            PracticeDrill.ListenAndChoose("b2_1_p_l2", WeakSkillTag.HOEREN, Speaker.SARA, "Hätte er sich besser vorbereitet, wäre das Gespräch gelungen.", "Yeh jumla kya zahir karta hai?", listOf("Guzre waqt ka regret/unreal past", "Future ka plan", "Daily routine"), 0, "'Hätte ... vorbereitet, wäre ... gelungen' = Konjunktiv II Vergangenheit!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b2_1_ta_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Die Abteilung hat sich entschieden, das Projekt in Angriff zu nehmen.", promptRomanUrdu = "Hören: Department ne kya faisla kiya?", options = listOf("Project shuru karna (in Angriff nehmen)", "Project band karna", "Office shift karna"), correctIndex = 0, explanationRomanUrdu = "'in Angriff nehmen' = kisi kaam ko practically shuru karna!"),
            ChapterTestItem.ListeningMcq("b2_1_ta_h2", speaker = Speaker.SARA, audioGerman = "Wäre der Zug pünktlich gewesen, hätte ich das Meeting erreicht.", promptRomanUrdu = "Hören: Kya Sara waqt par meeting pahunchi?", options = listOf("Nahi, train late thi", "Haan, 10 minute pehle", "Meeting hui hi nahi"), correctIndex = 0, explanationRomanUrdu = "Unreal past (Konjunktiv II): train late thi isliye nahi pahunch saki."),
            ChapterTestItem.SpeakingPromptItem("b2_1_ta_s1", speaker = Speaker.HERR_WEBER, targetGerman = "Wir sollten einen fairen Kompromiss finden.", romanUrduMeaning = "Hamein ek munasib samjhota dhoondhna chahiye.", pronunciationTip = "'Kompromiss' = Kom-pro-miss."),
            ChapterTestItem.ReadingMcq("b2_1_ta_l1", speaker = Speaker.ALI, passageGerman = "Erfolgreiche Verhandlungen basieren nicht auf Druck, sondern auf gegenseitigem Respekt, klarer Vorbereitung und der Bereitschaft, Kompromisse einzugehen.", promptRomanUrdu = "Lesen: Kamyab negotiation ki bunyad kya hai?", options = listOf("Bahmi ehtram, tayari aur samjhote ki aamadgi", "Sirf zor lagana", "Chup rehna"), correctIndex = 0, explanationRomanUrdu = "'gegenseitigem Respekt, klarer Vorbereitung und Bereitschaft zu Kompromissen'."),
            ChapterTestItem.WritingPromptItem("b2_1_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek B2 Nomen-Verb sentence likhein ('Entscheidung treffen', 'zur Verfügung stehen', ya 'Kompromiss eingehen').", hintRomanUrdu = "Shamil karein: 'entscheidung'+'treffen' YA 'verfügung'+'stehen' YA 'kompromiss' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("entscheidung", "verfügung", "verfuegung", "kompromiss", "verantwortung"), listOf("treffen", "stehen", "stehe", "eingehen", "übernehmen", "uebernehmen", "gefunden")), minWords = 5, sampleAnswerGerman = "Wir müssen heute eine klare Entscheidung treffen.", explanationRomanUrdu = "Nomen-Verb-Verbindungen B2 exam ka sab se strong marker hai!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b2_1_tb_h1", speaker = Speaker.ALI, audioGerman = "Diese Lösung kommt für unser Budget leider nicht in Frage.", promptRomanUrdu = "Hören: Budget ke liye yeh hal kaisa hai?", options = listOf("Bilkul mumkin nahi (nicht in Frage)", "Behtareen hai", "Muft hai"), correctIndex = 0, explanationRomanUrdu = "'kommt nicht in Frage' = sawaal hi paida nahi hota / mumkin nahi."),
            ChapterTestItem.ListeningMcq("b2_1_tb_h2", speaker = Speaker.HERR_WEBER, audioGerman = "Ich hätte den Vertrag sorgfältiger lesen sollen.", promptRomanUrdu = "Hören: Herr Weber ko kis baat ka afsos hai?", options = listOf("Contract zyada ghaur se parhna chahiye tha", "Chai thandi thi", "Phone charge nahi tha"), correctIndex = 0, explanationRomanUrdu = "'hätte ... lesen sollen' = past regret / salah jo na ki gayi!"),
            ChapterTestItem.SpeakingPromptItem("b2_1_tb_s1", speaker = Speaker.ALI, targetGerman = "Ich übernehme gern die Verantwortung für diese Aufgabe.", romanUrduMeaning = "Main khushi se is kaam ki zimmedari leta hoon.", pronunciationTip = "'Verantwortung' = Fer-ant-vor-tung."),
            ChapterTestItem.ReadingMcq("b2_1_tb_l1", speaker = Speaker.SARA, passageGerman = "Sollte die Frist nicht eingehalten werden können, bitten wir um eine rechtzeitige schriftliche Benachrichtigung.", promptRomanUrdu = "Lesen: Deadline miss hone ka khatra ho to kya karna chahiye?", options = listOf("Waqt par likh kar inform karna chahiye", "Kuch na batayein", "Phone band kar dein"), correctIndex = 0, explanationRomanUrdu = "'rechtzeitige schriftliche Benachrichtigung' = waqt par tahreeri ittila."),
            ChapterTestItem.WritingPromptItem("b2_1_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek unreal past sentence ('hätte/wäre + Partizip II') likhein.", hintRomanUrdu = "Shamil karein: 'hätte'/'haette'/'wäre'/'waere' aur 'ich'/'wir' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("hätte", "haette", "wäre", "waere"), listOf("ich", "wir", "es", "er", "sie")), minWords = 5, sampleAnswerGerman = "Ich hätte früher mit dem Lernen beginnen sollen.", explanationRomanUrdu = "Konjunktiv II Vergangenheit = hätte/wäre + Partizip II!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "NVV & Past Konjunktiv Quick Fix", "Entscheidung TREFFEN, Verantwortung ÜBERNEHMEN, zur Verfügung STEHEN. Past wish: hätte + Partizip II!", listOf(GrammarExample("Wir ziehen den Vorschlag in Betracht.", "in Betracht ziehen", "Hum tajweez par ghor kar rahe hain.")), "NVV combos dil se yaad kar lein!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Hören Quick Fix: Idiomatic Business", "'in Angriff nehmen' = start, 'kommt nicht in Frage' = impossible.", listOf(GrammarExample("Das steht außer Frage.", "außer Frage", "Is mein koi shak nahi.")), "Key phrase ka poora matlab sunain."),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Lesen Quick Fix: Formal Notices", "'Sollte ...' sentence start mein 'Wenn ...' ka formal version hota hai!", listOf(GrammarExample("Sollten Fragen auftreten, melden Sie sich.", "Sollten = Wenn", "Agar sawal hon to rabta karein.")), "B2 contracts mein yeh bohat aata hai."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Schreiben Quick Fix: Email Tone", "Business emails mein direct imperative ke bajaye 'Könnten wir...' ya 'Ich bitte um...' use karein.", listOf(GrammarExample("Ich bitte um eine kurze Rückmeldung.", "Rückmeldung", "Main chhotay jawab ki guzarish karta hoon.")), "Tone formal aur solution-focused rakhein."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Sprechen Quick Fix: Negotiation Flow", "'Ich verstehe Ihren Punkt, jedoch ...' = polite counter-argument!", listOf(GrammarExample("Wäre ein Treffen am Donnerstag möglich?", "Wäre ... möglich?", "Kya Jumeraat ko meeting mumkin hogi?") ), "Skip bina penalty allowed hai."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Business B2", "die Verhandlung, der Kompromiss, die Frist, die Verantwortung, zur Verfügung stehen.", listOf(GrammarExample("Die Frist wurde verlängert.", "verlängert", "Deadline barha di gayi.")), "Roz 2 formal emails practice karein!")
        )
    )
}
