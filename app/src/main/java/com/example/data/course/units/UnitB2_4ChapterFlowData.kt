package com.example.data.course.units

import com.example.data.course.*

object UnitB2_4ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B2_4",
        code = "B2-4",
        titleGerman = "Argumentation & Schreiben",
        subtitleRomanUrdu = "Opinions, formal complaints, and structured essays",
        nextUnitTitle = "B2-5: Goethe B2 Prüfungstraining",
        learnWords = listOf(
            LearnWordSlide("b2_4_stellungnahme", Speaker.SARA, "Stellungnahme", WordGender.DIE, "die Stellungnahmen", "opinion essay / statement", "In meiner Stellungnahme wäge ich beide Seiten sorgfältig ab.", "In my opinion essay, I weigh both sides carefully.", "Sara: Goethe B2 Writing Part 1 is a forum post / opinion essay!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b2_4_beschwerde", Speaker.HERR_WEBER, "Beschwerde", WordGender.DIE, "die Beschwerden", "complaint", "Wegen des mangelhaften Services reiche ich eine Beschwerde ein.", "Because of the poor service, I am filing a complaint.", "Herr Weber: 'eine Beschwerde einreichen' + polite tone = full marks!", WordVisualKey.PRICE_TAG),
            LearnWordSlide("b2_4_argument", Speaker.ALI, "Argument", WordGender.DAS, "die Argumente", "argument", "Ein überzeugendes Argument stützt sich auf Fakten.", "A convincing argument relies on facts.", "Ali: Winning formula: Claim + Reason + Example!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b2_4_widersprechen", Speaker.SARA, "widersprechen", WordGender.NONE, "", "to disagree / contradict", "Dieser Ansicht muss ich entschieden widersprechen.", "I must firmly disagree with this view.", "Sara: 'widersprechen' takes Dativ: Ich widerspreche DIR / dieser Ansicht!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b2_4_begruendung", Speaker.ALI, "Begründung", WordGender.DIE, "die Begründungen", "reason / justification", "Eine klare Begründung macht den Text glaubwürdig.", "A clear reason makes the text believable.", "Ali: 'aus diesem Grund' = for this reason!", WordVisualKey.MAP_COMPASS),
            LearnWordSlide("b2_4_fazit", Speaker.HERR_WEBER, "Fazit", WordGender.DAS, "", "conclusion", "Mein Fazit lautet: Kooperation bringt langfristig am meisten.", "My conclusion is: cooperation brings the most long term.", "Herr Weber: Always finish an essay with a sharp one-sentence Fazit!", WordVisualKey.PUNCTUAL_WATCH)
        ),
        grammarTip = ShortGrammarTip(
            id = "b2_4_tip_nominal",
            speaker = Speaker.SARA,
            title = "Komplexe Konnektoren & Nominalstil",
            oneLineIdeaRomanUrdu = "Turn verb clauses into crisp noun phrases (Nominalstil), and use high-level connectors like 'indem', 'sofern', and 'infolgedessen'!",
            formula = "Weil es regnet → Wegen des Regens  •  indem (by doing)  •  infolgedessen (consequently)",
            examples = listOf(
                GrammarExample("Trotz des starken Verkehrs erschien Ali pünktlich.", "Trotz + Genitiv", "Despite the heavy traffic, Ali arrived on time."),
                GrammarExample("Man lernt besser, indem man regelmäßig spricht.", "indem ... spricht", "You learn better by speaking regularly."),
                GrammarExample("Die Preise stiegen; infolgedessen sank die Nachfrage.", "infolgedessen sank", "Prices rose; consequently, demand fell.")
            ),
            commonMistakeRomanUrdu = "Remember Genitiv: wegen / trotz / während / statt + Genitiv (des/der)!"
        ),
        dialogueTitle = "B2 Essay & Complaint Review",
        dialogueLines = listOf(
            DialogueLine(Speaker.ALI, "Sara, wie kann ich meine Stellungnahme überzeugender formulieren?", "Sara, how can I phrase my opinion essay more convincingly?"),
            DialogueLine(Speaker.SARA, "Statt nur 'weil' zu nutzen, probiere 'aufgrund', 'indem' oder 'infolgedessen'.", "Instead of only using 'weil', try 'aufgrund', 'indem', or 'infolgedessen'."),
            DialogueLine(Speaker.HERR_WEBER, "Und bei einer Beschwerde gilt: sachlich bleiben, trotz des Ärgers!", "And for a complaint: stay factual and calm, despite your frustration!"),
            DialogueLine(Speaker.ALI, "Mein Fazit lautet also: Struktur plus präzise Wortwahl ergibt B2!", "So my conclusion is: structure plus precise wording equals B2!")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b2_4_p_l1", WeakSkillTag.HOEREN, Speaker.SARA, "Trotz der hohen Kosten entscheiden sich viele für Qualität.", "Despite high costs, what do many people choose?", listOf("Quality (Qualität)", "Broken goods", "Nothing"), 0, "'Trotz der hohen Kosten' = despite the high costs!"),
            PracticeDrill.TapTheWords("b2_4_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Build the nominal phrase: 'because of the heavy rain'", listOf("wegen", "des", "starken", "Regens"), listOf("Regens", "des", "wegen", "starken", "weil"), "'wegen' takes Genitiv ('des ... -s')!"),
            PracticeDrill.MatchingPairs("b2_4_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Match the essay & complaint words:", listOf("die Stellungnahme" to "opinion essay", "die Beschwerde" to "complaint", "widersprechen" to "to disagree", "das Fazit" to "conclusion"), "Awesome! This is your strongest B2 writing toolkit."),
            PracticeDrill.RepeatAfterCharacter("b2_4_p_s1", WeakSkillTag.SPRECHEN, Speaker.HERR_WEBER, "Man erreicht mehr, indem man ruhig argumentiert.", "You achieve more by arguing calmly.", "'indem' = in-deem (by doing...)."),
            PracticeDrill.ListenAndChoose("b2_4_p_l2", WeakSkillTag.HOEREN, Speaker.ALI, "Die Lieferung verzögerte sich; infolgedessen bitten wir um Entschuldigung.", "What does 'infolgedessen' mean?", listOf("Consequently / as a result", "Despite that", "Before that"), 0, "'infolgedessen' = consequently!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b2_4_ta_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Aufgrund eines technischen Defekts fällt der Kurs heute aus.", promptRomanUrdu = "Listening: Why is today's class canceled?", options = listOf("Because of a technical defect", "Because of a holiday", "The teacher is sick"), correctIndex = 0, explanationRomanUrdu = "'Aufgrund eines technischen Defekts' = due to a technical defect!"),
            ChapterTestItem.ListeningMcq("b2_4_ta_h2", speaker = Speaker.SARA, audioGerman = "Sofern alle einverstanden sind, beginnen wir um neun.", promptRomanUrdu = "Listening: When will class start at nine?", options = listOf("Provided everyone agrees", "Never", "At night"), correctIndex = 0, explanationRomanUrdu = "'Sofern' = provided that!"),
            ChapterTestItem.SpeakingPromptItem("b2_4_ta_s1", speaker = Speaker.SARA, targetGerman = "Dieser Meinung muss ich leider widersprechen.", romanUrduMeaning = "Unfortunately, I must disagree with this opinion.", pronunciationTip = "'widersprechen' = vee-der-shpre-chen."),
            ChapterTestItem.ReadingMcq("b2_4_ta_l1", speaker = Speaker.ALI, passageGerman = "Eine wirksame Beschwerde nennt den genauen Sachverhalt, verzichtet auf Beleidigungen und formuliert am Ende eine konkrete Erwartung.", promptRomanUrdu = "Reading: What should an effective complaint email avoid?", options = listOf("Insults (Beleidigungen)", "Facts (Sachverhalt)", "A clear request (Erwartung)"), correctIndex = 0, explanationRomanUrdu = "'verzichtet auf Beleidigungen' = avoids insults!"),
            ChapterTestItem.WritingPromptItem("b2_4_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Use a B2 connector ('wegen', 'trotz', 'indem', 'sofern', or 'infolgedessen').", hintRomanUrdu = "Include 'wegen/trotz/indem/sofern/infolgedessen/aufgrund' (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("wegen", "trotz", "indem", "sofern", "infolgedessen", "aufgrund")), minWords = 5, sampleAnswerGerman = "Man lernt schneller, indem man jeden Tag übt.", explanationRomanUrdu = "A variety of connectors is an instant B2 upgrade!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b2_4_tb_h1", speaker = Speaker.ALI, audioGerman = "Anstelle eines Telefonats schickte ich eine sachliche E-Mail.", promptRomanUrdu = "Listening: What did Ali do instead of calling?", options = listOf("Sent a professional email", "Went home", "Tore up a letter"), correctIndex = 0, explanationRomanUrdu = "'Anstelle' = instead of!"),
            ChapterTestItem.ListeningMcq("b2_4_tb_h2", speaker = Speaker.HERR_WEBER, audioGerman = "Ich fordere eine angemessene Erstattung bis Ende des Monats.", promptRomanUrdu = "Listening: What is the speaker requesting?", options = listOf("A fair refund", "A new car", "An extra class"), correctIndex = 0, explanationRomanUrdu = "'angemessene Erstattung' = appropriate refund!"),
            ChapterTestItem.SpeakingPromptItem("b2_4_tb_s1", speaker = Speaker.ALI, targetGerman = "Zusammenfassend lässt sich festhalten, dass Dialog zählt.", romanUrduMeaning = "In summary, it can be noted that dialogue counts.", pronunciationTip = "'festhalten' = fest-hal-ten."),
            ChapterTestItem.ReadingMcq("b2_4_tb_l1", speaker = Speaker.SARA, passageGerman = "Wer eine überzeugende Stellungnahme verfasst, verbindet jedes Argument mit einer nachvollziehbaren Begründung und einem passenden Beispiel.", promptRomanUrdu = "Reading: What is the three-part formula for a strong essay?", options = listOf("Argument + Reason + Example", "Title only", "Signature only"), correctIndex = 0, explanationRomanUrdu = "'Argument + Begründung + Beispiel'!"),
            ChapterTestItem.WritingPromptItem("b2_4_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write a polite B2 complaint line ('Beschwerde', 'Erstattung', or 'Mangel').", hintRomanUrdu = "Include 'beschwerde/erstattung/mangel/leider' (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("beschwerde", "erstattung", "mangel", "leider", "enttäuscht", "enttaeuscht"), listOf("ich", "wir", "bitte")), minWords = 5, sampleAnswerGerman = "Leider entspricht das Produkt nicht meiner Erwartung, daher bitte ich um Erstattung.", explanationRomanUrdu = "Polite + firm = German B2 complaint mastery!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Nominal Style & Genitiv Quick Fix", "weil → wegen/aufgrund + Genitiv; obwohl → trotz + Genitiv; statt dass → anstelle + Genitiv.", listOf(GrammarExample("Aufgrund des Sturms blieben alle zu Hause.", "Aufgrund des Sturms", "Because of the storm, everyone stayed home.")), "Genitiv masculine/neuter adds '-s'!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Listening Quick Fix: Logical Links", "infolgedessen (result), sofern (condition), anstelle (instead of).", listOf(GrammarExample("Trotz allem hat es geklappt.", "Trotz allem", "Despite everything, it worked.")), "Linkers show the direction of an idea!"),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Reading Quick Fix: Complaint Flow", "Facts → Problem → Solution/Deadline → Polite closing.", listOf(GrammarExample("Ich bitte um eine baldige Klärung.", "Klärung", "I ask for a prompt clarification.")), "The tone stays 'sachlich' (professional)."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Writing Quick Fix: 3-Step Argument", "1) Claim (These), 2) Reason (Begründung), 3) Example (Beispiel)!", listOf(GrammarExample("Ein Beispiel dafür ist der Nahverkehr.", "Ein Beispiel dafür", "One example of this is public transport.")), "Keep paragraphs clearly separated."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Speaking Quick Fix: Countering", "'Ich gebe Ihnen recht, allerdings ...' is a polite way to disagree!", listOf(GrammarExample("Hier möchte ich einen Punkt ergänzen.", "ergänzen", "I would like to add one point here.")), "Skip with no penalty anytime."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Writing", "die Stellungnahme, die Beschwerde, die Begründung, das Argument, das Fazit.", listOf(GrammarExample("Das Argument überzeugt mich völlig.", "überzeugt", "That argument completely convinces me.")), "Practice one short paragraph daily!")
        )
    )
}
