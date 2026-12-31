package com.example.data.course.units

import com.example.data.course.*

object UnitB2_5ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B2_5",
        code = "B2-5",
        titleGerman = "Goethe B2 Prüfungstraining",
        subtitleRomanUrdu = "Full B2 exam strategies aur final Goethe B2 mock prep",
        nextUnitTitle = "Course Complete • DeutschDanial B2 Master!",
        learnWords = listOf(
            LearnWordSlide("b2_5_vortrag", Speaker.SARA, "Kurzvortrag", WordGender.DER, "die Kurzvorträge", "4-minute presentation", "Im B2-Sprechen halten Sie einen strukturierten Kurzvortrag.", "B2 Sprechen mein aap ek structured short presentation dete hain.", "Sara: Tema, options, advantages/disadvantages, clear opinion — 4 minutes!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b2_5_diskussion", Speaker.ALI, "Diskussion", WordGender.DIE, "die Diskussionen", "do-tarfa behas", "In Teil zwei führen Sie eine lebhafte Diskussion mit Ihrem Partner.", "Hisse 2 mein aap partner ke saath zinda-dil behas karte hain.", "Ali: Sirf apna nahi bolna — partner ki baat ka jawab dein ('Wie siehst du das?')!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b2_5_forumbeitrag", Speaker.HERR_WEBER, "Forumsbeitrag", WordGender.DER, "die Forumsbeiträge", "online forum essay", "Der Forumsbeitrag verlangt rund hundertfünfzig Wörter.", "Forum essay mein taqreeban 150 alfaaz likhne hote hain.", "Herr Weber: Synonyms use karein — same word baar baar repeat na karein!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b2_5_synonym", Speaker.SARA, "Synonym", WordGender.DAS, "die Synonyme", "hum-mani lafz", "Statt immer 'gut' zu schreiben, nutzen Sie 'sinnvoll' oder 'wirksam'.", "Hamesha 'gut' ke bajaye 'sinnvoll' ya 'wirksam' use karein.", "Sara: B2 examiner vocabulary range par sab se zyada bonus marks dete hain!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b2_5_ueberblick", Speaker.HERR_WEBER, "Überblick", WordGender.DER, "", "majmooi jaiza (overview)", "Skizzieren Sie zu Beginn einen kurzen Überblick über die Optionen.", "Shuru mein tamam options ka chhota sa overview pesh karein.", "Herr Weber: Yeh line sunte hi examiner samajh jate hain — yeh B2 speaker hai!", WordVisualKey.MAP_COMPASS),
            LearnWordSlide("b2_5_meilenstein", Speaker.ALI, "Meilenstein", WordGender.DER, "die Meilensteine", "bara sang-e-meel (milestone)", "Das Goethe-B2-Zertifikat ist ein echter Meilenstein!", "Goethe B2 certificate aik asli kamyabi ka sang-e-meel hai!", "Ali: A1 se B2 tak ka safar mukammal — aap par sab ko fakhar hai!", WordVisualKey.PUNCTUAL_WATCH)
        ),
        grammarTip = ShortGrammarTip(
            id = "b2_5_tip_mastery",
            speaker = Speaker.SARA,
            title = "Goethe B2 Final Strategy (Sab 4 Modules)",
            oneLineIdeaRomanUrdu = "B2 pass karne ka raaz: diverse connectors + Nomen-Verb combos + Passiversatz + calm structured arguments!",
            formula = "Lesen (65 min) • Hören (40 min) • Schreiben (75 min) • Sprechen (15 min)",
            examples = listOf(
                GrammarExample("Zusammenfassend lässt sich festhalten, dass...", "lässt sich festhalten", "Khulasa yeh hai keh..."),
                GrammarExample("Infolgedessen empfehle ich eine klare Alternative.", "Infolgedessen", "Nateeje mein main ek saaf mutabadil tajweez karta hoon."),
                GrammarExample("Ich schätze Ihren Standpunkt, gebe jedoch zu bedenken...", "gebe zu bedenken", "Main aapki rai ki qadar karta hoon, magar ek nukta ghor talab hai...")
            ),
            commonMistakeRomanUrdu = "Ghalat: Ek hi sentence structure aur 'weil/aber' baar baar repeat karna.  •  Sahih: Mix karein (obwohl, trotzdem, indem, wegen + Genitiv)!"
        ),
        dialogueTitle = "B2 Graduation & Final Pep Talk",
        dialogueLines = listOf(
            DialogueLine(Speaker.SARA, "Ali, du hast den ganzen Weg von A1 bis Goethe B2 gemeistert!", "Ali, tumne A1 se Goethe B2 tak ka poora safar kamyabi se tay kar liya!"),
            DialogueLine(Speaker.HERR_WEBER, "Ihre Präsentationen, E-Mails und Verhandlungen klingen heute wirklich professionell.", "Aapki presentations, emails aur negotiations aaj waqai professional lagti hain."),
            DialogueLine(Speaker.ALI, "Vielen Dank euch beiden! Ohne tägliches Üben wäre das nie möglich gewesen.", "Aap dono ka bohat shukriya! Rozana practice ke baghair yeh kabhi mumkin na hota."),
            DialogueLine(Speaker.SARA, "Viel Erfolg bei der B2-Prüfung — zeig den Prüfern, wie sicher dein Deutsch ist!", "B2 exam mein bohat kamyabi — examiners ko dikhao keh tumhari German kitni mazboot hai!")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b2_5_p_l1", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Das Schreiben-Modul der Goethe-B2-Prüfung dauert fünfundsiebzig Minuten.", "Goethe B2 Schreiben kitni der ka hota hai?", listOf("75 minute", "45 minute", "30 minute"), 0, "'fünfundsiebzig' = 75 minutes!"),
            PracticeDrill.TapTheWords("b2_5_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "B2 Presentation closer banayein:", listOf("Vielen", "Dank", "für", "Ihre", "Aufmerksamkeit"), listOf("Aufmerksamkeit", "Ihre", "Dank", "für", "Vielen", "bitte"), "Strong, polite, classic B2 closing line!"),
            PracticeDrill.MatchingPairs("b2_5_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Goethe B2 synonyms milayein:", listOf("gut" to "sinnvoll / wirksam", "sagen" to "betonen / erklären", "wichtig" to "entscheidend", "machen" to "durchführen"), "Shandar! Synonyms hi B1 ko B2 se alag karte hain."),
            PracticeDrill.RepeatAfterCharacter("b2_5_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Ich möchte zunächst mehrere Alternativen vorstellen.", "Main pehle kai options/mutabadil pesh karna chahta hoon.", "'zunächst' = tsu-naechst."),
            PracticeDrill.ListenAndChoose("b2_5_p_l2", WeakSkillTag.HOEREN, Speaker.SARA, "In der Diskussion solltest du aktiv auf den Partner eingehen.", "Sprechen Teil 2 mein sab se ahem kya hai?", listOf("Partner ki baat ka active jawab dena", "Sirf akela bolna", "Notes dekh kar parhna"), 0, "'auf den Partner eingehen' = interact aur respond karna!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b2_5_ta_h1", speaker = Speaker.SARA, audioGerman = "In Teil eins des Schreibens verfassen Sie einen Forumsbeitrag mit etwa hundertfünfzig Wörtern.", promptRomanUrdu = "Hören: Forum essay ki taqreeban length kya hoti hai?", options = listOf("Taqreeban 150 alfaaz", "50 alfaaz", "500 alfaaz"), correctIndex = 0, explanationRomanUrdu = "'etwa hundertfünfzig Wörter' = ~150 words!"),
            ChapterTestItem.ListeningMcq("b2_5_ta_h2", speaker = Speaker.HERR_WEBER, audioGerman = "Nutzen Sie die letzten fünf Minuten, um Endungen und Kommas zu kontrollieren.", promptRomanUrdu = "Hören: Aakhri 5 minute mein kya check karna chahiye?", options = listOf("Endings aur commas", "Clock band karni hai", "Naya essay shuru karein"), correctIndex = 0, explanationRomanUrdu = "'Endungen und Kommas kontrollieren' = quick proofreading!"),
            ChapterTestItem.SpeakingPromptItem("b2_5_ta_s1", speaker = Speaker.ALI, targetGerman = "Ich gebe jedoch zu bedenken, dass das Zeit kostet.", romanUrduMeaning = "Main magar yeh yaad dilaun keh is mein waqt lagta hai.", pronunciationTip = "'bedenken' = be-den-ken."),
            ChapterTestItem.ReadingMcq("b2_5_ta_l1", speaker = Speaker.SARA, passageGerman = "Erfolgreiche B2-Teilnehmer überzeugen nicht durch fehlerfreie Perfektion, sondern durch flüssige Ausdrucksfähigkeit, passende Konnektoren und kluge Argumentation.", promptRomanUrdu = "Lesen: B2 examiners ko sab se zyada kya mutasir karta hai?", options = listOf("Rawani, sahi connectors aur samajhdar arguments", "Sirf fast bolna", "Chup rehna"), correctIndex = 0, explanationRomanUrdu = "'flüssige Ausdrucksfähigkeit, passende Konnektoren und kluge Argumentation'!"),
            ChapterTestItem.WritingPromptItem("b2_5_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Final B2 mastery sentence likhein (kam az kam 1 B2 connector + opinion/conclusion).", hintRomanUrdu = "Shamil karein: 'zusammenfassend'/'infolgedessen'/'trotz'/'indem'/'obwohl' (min 6 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("zusammenfassend", "infolgedessen", "trotz", "indem", "obwohl", "jedoch", "aufgrund"), listOf("ich", "wir", "es", "man", "dass", "deutsch")), minWords = 6, sampleAnswerGerman = "Zusammenfassend lässt sich sagen, dass tägliches Üben zum B2-Erfolg führt.", explanationRomanUrdu = "Shabash! Poora A1 → Goethe B2 course aapke saamne mukammal hai!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b2_5_tb_h1", speaker = Speaker.ALI, audioGerman = "Vermeiden Sie Wiederholungen, indem Sie gezielt Synonyme einsetzen.", promptRomanUrdu = "Hören: Repetition se kaise bachein?", options = listOf("Synonyms istemal karke", "Sirf chhote lafz likh kar", "Aadha text chhor kar"), correctIndex = 0, explanationRomanUrdu = "'gezielt Synonyme einsetzen'!"),
            ChapterTestItem.ListeningMcq("b2_5_tb_h2", speaker = Speaker.HERR_WEBER, audioGerman = "Nach bestandener Prüfung steht Ihnen die Tür zu Studium und Beruf offen.", promptRomanUrdu = "Hören: B2 pass karne ka kya faida hai?", options = listOf("University aur career ke darwaze khul jate hain", "Sirf library card milta hai", "Koi faida nahi"), correctIndex = 0, explanationRomanUrdu = "'Studium und Beruf offen'!"),
            ChapterTestItem.SpeakingPromptItem("b2_5_tb_s1", speaker = Speaker.SARA, targetGerman = "Wie stehen Sie zu diesem Vorschlag?", romanUrduMeaning = "Aapki is tajweez par kya rai hai?", pronunciationTip = "Partner se raaye lene ka sab se classy B2 sawal!"),
            ChapterTestItem.ReadingMcq("b2_5_tb_l1", speaker = Speaker.ALI, passageGerman = "Während des Kurzvortrags sollte man frei sprechen und lediglich Stichworte als Gedächtnisstütze nutzen, anstatt ganze Sätze abzulesen.", promptRomanUrdu = "Lesen: Vortrag mein notes kaise istemal karein?", options = listOf("Sirf bullet keywords (Stichworte) dekhein", "Poora paragraph read karein", "Koi note na dekhein"), correctIndex = 0, explanationRomanUrdu = "'lediglich Stichworte als Gedächtnisstütze'!"),
            ChapterTestItem.WritingPromptItem("b2_5_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek short B2 victory message likhein — aap German mein ab kya kar sakte hain.", hintRomanUrdu = "Shamil karein: 'ich', 'deutsch' ya 'b2' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("ich"), listOf("deutsch", "b2", "pruefung", "prüfung", "sprechen", "schreiben"), listOf("kann", "werde", "möchte", "moechte", "habe", "sicher")), minWords = 5, sampleAnswerGerman = "Ich kann jetzt sicher Deutsch auf B2-Niveau sprechen und schreiben.", explanationRomanUrdu = "Herzlichen Glückwunsch — DeutschDanial B2 Master!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "B2 Master Grammar Recap", "1) NVV combos, 2) Passiversatz (lässt sich / ist zu), 3) Konjunktiv I & II, 4) Genitiv connectors (trotz/wegen/aufgrund).", listOf(GrammarExample("Trotz hoher Anforderungen schaffte Ali die Prüfung.", "Trotz + Gen.", "Sakht shartoon ke bawajood Ali pass ho gaya.")), "Diversity of grammar = high B2 score!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Hören Quick Fix: Distractors", "B2 Hören mein speakers apni rai badal bhi sakte hain ('zuerst dachte ich..., aber dann...').", listOf(GrammarExample("Eigentlich wollte ich absagen, jedoch komme ich doch.", "doch", "Asal mein cancel karna tha, magar aa raha hoon.")), "Hamesha sentence ke END tak sunain!"),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Lesen Quick Fix: Speed Reading", "Har paragraph ki pehli aur aakhri line main idea batati hai.", listOf(GrammarExample("Im Mittelpunkt steht die Frage nach Fairness.", "Im Mittelpunkt", "Markaz mein insaf ka sawal hai.")), "Time manage karein: 12 min per Teil!"),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Schreiben Quick Fix: Proofread", "Last 5 min: 1) Verb position, 2) Capital nouns, 3) Commas before weil/dass/indem, 4) Article gender.", listOf(GrammarExample("Ohne Zweifel lohnt sich diese Mühe.", "Ohne Zweifel", "Bila shak yeh mehnat rang lati hai.")), "Synonyms = B2 gold!"),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Sprechen Quick Fix: Natural Flow", "Notes se read na karein — Stichworte dekhein aur partner ke saath eye-contact rakhein!", listOf(GrammarExample("Könnten Sie diesen Punkt kurz erläutern?", "erläutern", "Kya aap is point ki wazahat karenge?") ), "Skip bina penalty allowed."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: B2 Upgrades", "gut→sinnvoll, machen→durchführen, sagen→betonen, Problem→Herausforderung.", listOf(GrammarExample("Diese Herausforderung meistern wir gemeinsam.", "Herausforderung", "Is challenge ko hum mil kar jeetenge.") ), "Goethe B2 fatah mubarak!")
        )
    )
}
