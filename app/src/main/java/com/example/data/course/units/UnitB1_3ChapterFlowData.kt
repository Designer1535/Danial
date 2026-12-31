package com.example.data.course.units

import com.example.data.course.*

object UnitB1_3ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B1_3",
        code = "B1-3",
        titleGerman = "Gesellschaft & Beziehungen",
        subtitleRomanUrdu = "Mashwaray, polite requests aur rishton par baat",
        nextUnitTitle = "B1-4: Bewerbung & Interview",
        learnWords = listOf(
            LearnWordSlide("b1_3_freundschaft", Speaker.ALI, "Freundschaft", WordGender.DIE, "die Freundschaften", "dosti", "Echte Freundschaft bedeutet Vertrauen.", "Asli dosti ka matlab bharosa hai.", "Ali: '-schaft' par khatam hone wale saare nouns 'DIE' hote hain!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b1_3_vertrauen", Speaker.SARA, "Vertrauen", WordGender.DAS, "", "bharosa (trust)", "In einer Beziehung ist Vertrauen am wichtigsten.", "Rishte mein bharosa sab se ahem hai.", "Sara: 'jemandem vertrauen' = kisi par bharosa karna (Dativ!).", WordVisualKey.HOME_KEY),
            LearnWordSlide("b1_3_nachbar", Speaker.HERR_WEBER, "Nachbar", WordGender.DER, "die Nachbarn", "padosi (neighbor)", "Der Nachbar, der oben wohnt, ist sehr hilfsbereit.", "Padosi jo upar rehta hai, bohat madadgar hai.", "Herr Weber: 'der, die, das' Relativpronomen noun ko dobara jorta hai!", WordVisualKey.HOME_KEY),
            LearnWordSlide("b1_3_hoeflich", Speaker.SARA, "höflich", WordGender.NONE, "", "shaista / tameezdar (polite)", "Mit 'Könnten Sie bitte...' klingt jede Bitte höflich.", "Könnten Sie bitte... ke saath har request shaista lagti hai.", "Sara: Konjunktiv II (würde / könnte / hätte) hamesha narmi dikhata hai!", WordVisualKey.COFFEE_BREAKFAST),
            LearnWordSlide("b1_3_streit", Speaker.ALI, "Streit", WordGender.DER, "", "jhagra / larai", "Nach einem Streit sollte man ruhig darüber sprechen.", "Jhagre ke baad sukoon se baat karni chahiye.", "Ali: 'sich versöhnen' = sulah karna!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b1_3_unterstuetzen", Speaker.HERR_WEBER, "unterstützen", WordGender.NONE, "", "himayat / madad karna", "Gute Freunde unterstützen einander in schweren Zeiten.", "Ache dost mushkil waqt mein ek doosre ka saath dete hain.", "Herr Weber: 'unterstützen' Akkusativ leta hai (ich unterstütze DICH).", WordVisualKey.OFFICE_MEETING)
        ),
        grammarTip = ShortGrammarTip(
            id = "b1_3_tip_relativ",
            speaker = Speaker.SARA,
            title = "Relativsätze (der/die/das) & Konjunktiv II",
            oneLineIdeaRomanUrdu = "Insan ya cheez ki mazeed detail dene ke liye 'der/die/das' + verb END mein! Polite request/wish ke liye 'könnte / würde / hätte / wäre'.",
            formula = "Der Kollege, der mir hilft, ...   •   Könnten Sie bitte ... ?   •   Ich würde gern ...",
            examples = listOf(
                GrammarExample("Die Frau, die dort sitzt, ist meine Lehrerin.", "die ... sitzt", "Jo khatoon wahan baithi hai woh meri teacher hai."),
                GrammarExample("Könnten Sie das bitte wiederholen?", "Könnten ... wiederholen", "Kya aap meherbani karke yeh dobara keh sakte hain?"),
                GrammarExample("Ich hätte gern mehr Freizeit.", "hätte gern", "Kaash mujhe zyada farigh waqt milta.")
            ),
            commonMistakeRomanUrdu = "Relativsatz mein bhi comma zaroori hai aur verb bilkul END mein!"
        ),
        dialogueTitle = "Ali Aur Sara Ki Polite Request",
        dialogueLines = listOf(
            DialogueLine(Speaker.ALI, "Entschuldigung, Sara! Hättest du heute Abend kurz Zeit für mich?", "Maaf karna Sara! Kya aaj shaam tumhein mere liye thora waqt hoga?"),
            DialogueLine(Speaker.SARA, "Ja klar! Was ist denn los?", "Haan bilkul! Kya baat hai?"),
            DialogueLine(Speaker.ALI, "Der Nachbar, der neben mir wohnt, hat mich zu einer Party eingeladen.", "Jo padosi mere barabar mein rehta hai usne mujhe party par bulaya hai."),
            DialogueLine(Speaker.SARA, "Wie schön! Wenn ich du wäre, würde ich etwas Kleines mitbringen.", "Kitna acha! Agar main tumhari jagah hoti to koi chhoti cheez saath le jati.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b1_3_p_l1", WeakSkillTag.HOEREN, Speaker.SARA, "Könnten Sie bitte etwas langsamer sprechen?", "Is jumle ka andaz kaisa hai?", listOf("Bohat shaista (höflich)", "Ghusse wala", "Mazaq wala"), 0, "'Könnten Sie bitte...' = bohat polite guzarish!"),
            PracticeDrill.TapTheWords("b1_3_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Polite jumla banayein: 'Agar main tumhari jagah hota...'", listOf("Wenn", "ich", "du", "wäre"), listOf("wäre", "ich", "Wenn", "du", "bin"), "Irreal wish ke liye 'wäre' (Konjunktiv II) aata hai!"),
            PracticeDrill.MatchingPairs("b1_3_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Rishton ke alfaaz milayein:", listOf("das Vertrauen" to "bharosa", "der Nachbar" to "padosi", "höflich" to "shaista", "unterstützen" to "saath dena"), "Shabash! Yeh alfaaz B1 dialogues mein jaan daal dete hain."),
            PracticeDrill.RepeatAfterCharacter("b1_3_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Würdest du mir bitte das Salz geben?", "Kya tum mujhe namak de sakte ho?", "'Würdest' mein 'ü' saaf bolein!"),
            PracticeDrill.ListenAndChoose("b1_3_p_l2", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Das ist der Kollege, der das Projekt geleitet hat.", "Yeh jumla kis ke baare mein hai?", listOf("Colleague jis ne project lead kiya", "Naya customer", "Boss ka beta"), 0, "'der das Projekt geleitet hat' = Relativsatz!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b1_3_ta_h1", speaker = Speaker.SARA, audioGerman = "Wenn ich mehr Zeit hätte, würde ich ein Instrument lernen.", promptRomanUrdu = "Hören: Agar zyada waqt hota to Sara kya karti?", options = listOf("Koi musical instrument seekhti", "Zyada soti", "Bazaar jati"), correctIndex = 0, explanationRomanUrdu = "'ein Instrument lernen' = saaz seekhna."),
            ChapterTestItem.ListeningMcq("b1_3_ta_h2", speaker = Speaker.ALI, audioGerman = "Meine Nachbarin, die aus Spanien kommt, kocht wunderbar.", promptRomanUrdu = "Hören: Ali ki padosan kahan se hai?", options = listOf("Spain se", "Italy se", "France se"), correctIndex = 0, explanationRomanUrdu = "'die aus Spanien kommt' = Spain se!"),
            ChapterTestItem.SpeakingPromptItem("b1_3_ta_s1", speaker = Speaker.SARA, targetGerman = "Könnten wir uns morgen treffen?", romanUrduMeaning = "Kya hum kal mil sakte hain?", pronunciationTip = "'Könnten' = Koen-ten."),
            ChapterTestItem.ReadingMcq("b1_3_ta_l1", speaker = Speaker.HERR_WEBER, passageGerman = "In einer guten Nachbarschaft hilft man einander, respektiert die Ruhezeiten und klärt Probleme ruhig im Gespräch.", promptRomanUrdu = "Lesen: Masla ho to achi neighborhood mein kya kiya jata hai?", options = listOf("Sukoon se baat kar ke suljhaya jata hai", "Foran lara jata hai", "Ghar chhor diya jata hai"), correctIndex = 0, explanationRomanUrdu = "'klärt Probleme ruhig im Gespräch' = sukoon se guftagu!"),
            ChapterTestItem.WritingPromptItem("b1_3_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek polite request ya wish 'könnte / würde / hätte' ke saath likhein.", hintRomanUrdu = "Shamil karein: 'könnte'/'könnten'/'würde'/'hätte'/'wäre' (min 4 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("könnte", "koennte", "könnten", "koennten", "würde", "wuerde", "hätte", "haette", "wäre", "waere"), listOf("ich", "sie", "du", "wir")), minWords = 4, sampleAnswerGerman = "Könnten Sie mir bitte helfen?", explanationRomanUrdu = "Konjunktiv II = sab se shaista tareeqa!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b1_3_tb_h1", speaker = Speaker.HERR_WEBER, audioGerman = "An Ihrer Stelle würde ich erst ruhig nachfragen.", promptRomanUrdu = "Hören: Herr Weber ne kya mashwara diya?", options = listOf("Pehle sukoon se poochhna chahiye", "Foran email delete karein", "Chhutti le lein"), correctIndex = 0, explanationRomanUrdu = "'An Ihrer Stelle' = aapki jagah hota to."),
            ChapterTestItem.ListeningMcq("b1_3_tb_h2", speaker = Speaker.SARA, audioGerman = "Das Buch, das du mir empfohlen hast, ist spannend.", promptRomanUrdu = "Hören: Kitab kaisi hai?", options = listOf("Dilchasp (spannend)", "Boring", "Bohat lambi"), correctIndex = 0, explanationRomanUrdu = "'spannend' = exciting / dilchasp!"),
            ChapterTestItem.SpeakingPromptItem("b1_3_tb_s1", speaker = Speaker.ALI, targetGerman = "Ich hätte gern einen ruhigen Platz.", romanUrduMeaning = "Mujhe ek sukoon wali jagah chahiye.", pronunciationTip = "'hätte' = hae-te."),
            ChapterTestItem.ReadingMcq("b1_3_tb_l1", speaker = Speaker.ALI, passageGerman = "Freundschaften ändern sich oft mit dem Alter. Doch Freunde, die ehrlich zueinander sind, bleiben meist ein Leben lang.", promptRomanUrdu = "Lesen: Kaun se dost zindagi bhar saath rehte hain?", options = listOf("Jo ek doosre se sachay (ehrlich) hon", "Jo sirf ameer hon", "Jo ek hi gali mein rahein"), correctIndex = 0, explanationRomanUrdu = "'ehrlich zueinander sind' = sachay aur mukhlis!"),
            ChapterTestItem.WritingPromptItem("b1_3_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek mashwara likhein ('Wenn ich du wäre, würde ich...').", hintRomanUrdu = "Shamil karein: 'wenn', 'wäre'/'waere' ya 'würde'/'wuerde' ya 'sollte' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("würde", "wuerde", "sollte", "solltest"), listOf("ich", "du", "sie")), minWords = 5, sampleAnswerGerman = "An deiner Stelle würde ich ruhig sprechen.", explanationRomanUrdu = "Konjunktiv II se mashwara narm aur professional lagta hai!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Relativsatz & Konjunktiv II Quick Fix", "der/die/das ka gender pehle wale noun se match hota hai, aur verb END mein! Polite: könnte/würde/hätte.", listOf(GrammarExample("Der Mann, der lacht, ist nett.", "der ... lacht", "Jo aadmi hans raha hai woh acha hai.")), "Comma zaroor lagayein!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Hören Quick Fix: Polite Phrases", "'An Ihrer Stelle' = aapki jagah, 'spannend' = dilchasp, 'ehrlich' = sacha.", listOf(GrammarExample("Wären Sie so freundlich?", "Wären Sie", "Kya aap meherbani karenge?") ), "Umlaut sound par tawajjuh dein."),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Lesen Quick Fix: Neighbor Terms", "'Ruhezeiten' = khamoshi ke auqat, 'hilfsbereit' = madadgar, 'vertrauen' = bharosa.", listOf(GrammarExample("Sonntags gelten Ruhezeiten.", "Ruhezeiten", "Itwar ko shor mana hota hai.")), "Sentence ka second clause dhyaan se parhein."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Schreiben Quick Fix: Advice", "'Ich würde dir raten, ... zu + verb.'", listOf(GrammarExample("Könnten Sie mich zurückrufen?", "zurückrufen", "Kya aap mujhe call back kar sakte hain?") ), "Polite requests interview mein plus points hain."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Sprechen Quick Fix: Umlauts", "hätte, wäre, würde, könnte — sab mein narmi aur sahi vowel rakhein!", listOf(GrammarExample("Das wäre super!", "wäre", "Yeh bohat acha hoga!") ), "Retry ya no-penalty skip available."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Relationships", "die Freundschaft, das Vertrauen, der Nachbar, der Streit, unterstützen.", listOf(GrammarExample("Wir unterstützen uns immer.", "unterstützen", "Hum hamesha ek doosre ka saath dete hain.") ), "'-schaft' nouns hamesha DIE hote hain!")
        )
    )
}
