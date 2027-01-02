package com.example.data.course.units

import com.example.data.course.*

object UnitB1_2ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B1_2",
        code = "B1-2",
        titleGerman = "Medien & Umwelt",
        subtitleRomanUrdu = "News, social media, and talking about the environment",
        nextUnitTitle = "B1-3: Gesellschaft & Beziehungen",
        learnWords = listOf(
            LearnWordSlide("b1_2_umwelt", Speaker.SARA, "Umwelt", WordGender.DIE, "", "environment", "Wir müssen unsere Umwelt besser schützen.", "We must protect our environment better.", "Sara: 'die Umwelt schützen' is a favorite Goethe B1 topic!", WordVisualKey.MAP_COMPASS),
            LearnWordSlide("b1_2_nachrichten", Speaker.ALI, "Nachrichten", WordGender.DIE, "Plural", "news", "Morgens lese ich die Nachrichten auf dem Handy.", "In the morning I read the news on my phone.", "Ali: 'Nachrichten' is usually used in the plural!", WordVisualKey.HOBBY_MEDIA),
            LearnWordSlide("b1_2_muell", Speaker.HERR_WEBER, "Müll trennen", WordGender.NONE, "", "to sort/recycle trash", "In Deutschland wird der Müll sorgfältig getrennt.", "In Germany, trash is carefully sorted.", "Herr Weber: Paper, plastic, organic, residual — each has its own bin!", WordVisualKey.SHOPPING_BAG),
            LearnWordSlide("b1_2_energie", Speaker.SARA, "Energie sparen", WordGender.NONE, "", "to save energy", "Durch LED-Lampen kann viel Energie gespart werden.", "LED bulbs can save a lot of energy.", "Sara: 'sparen' works for both money and energy.", WordVisualKey.HOME_KEY),
            LearnWordSlide("b1_2_meinung", Speaker.ALI, "Meinung", WordGender.DIE, "die Meinungen", "opinion", "Meiner Meinung nach sind soziale Medien nützlich, aber riskant.", "In my opinion, social media is useful, but risky.", "Ali: Be sure to use 'Meiner Meinung nach...' in B1 Speaking Part 2!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b1_2_klimawandel", Speaker.HERR_WEBER, "Klimawandel", WordGender.DER, "", "climate change", "Der Klimawandel wird heute weltweit diskutiert.", "Climate change is discussed worldwide today.", "Herr Weber: Remember this word for both listening and writing.", WordVisualKey.MAP_COMPASS)
        ),
        grammarTip = ShortGrammarTip(
            id = "b1_2_tip_passiv",
            speaker = Speaker.SARA,
            title = "Passiv (werden + Partizip II) & obwohl / trotzdem",
            oneLineIdeaRomanUrdu = "When the action matters more than who did it, use Passiv: 'werden + Partizip II'. For contrast, use 'obwohl' (although) or 'trotzdem' (nevertheless).",
            formula = "Das Papier wird recycelt.   •   obwohl ... (verb end)  vs  trotzdem + verb",
            examples = listOf(
                GrammarExample("Hier wird jeden Tag Deutsch gesprochen.", "wird ... gesprochen", "German is spoken here every day."),
                GrammarExample("Obwohl es regnet, fährt Ali mit dem Fahrrad.", "Obwohl ... regnet", "Although it is raining, Ali rides his bike."),
                GrammarExample("Es regnet. Trotzdem fährt Ali mit dem Fahrrad.", "Trotzdem fährt", "It is raining. Nevertheless, Ali rides his bike.")
            ),
            commonMistakeRomanUrdu = "Remember: 'obwohl' sends the verb to the END. 'trotzdem' puts the verb right after it (Position 2)!"
        ),
        dialogueTitle = "Talking About Environment & Social Media",
        dialogueLines = listOf(
            DialogueLine(Speaker.ALI, "Hast du gehört? In unserer Stadt wird jetzt mehr Fahrrad gefahren.", "Did you hear? More people are cycling in our city now."),
            DialogueLine(Speaker.SARA, "Ja, obwohl der Winter kalt ist, nutzen viele Leute das Rad.", "Yes, even though winter is cold, many people use their bikes."),
            DialogueLine(Speaker.ALI, "Social Media hilft dabei. Es werden viele gute Tipps geteilt.", "Social media helps with that. Many good tips are shared."),
            DialogueLine(Speaker.SARA, "Stimmt! Trotzdem sollte man Nachrichten immer kritisch prüfen.", "True! Still, you should always check news critically.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b1_2_p_l1", WeakSkillTag.HOEREN, Speaker.SARA, "In diesem Büro wird viel Papier gespart.", "What is done in this office?", listOf("Paper is saved", "TV is watched", "Music is played"), 0, "'wird viel Papier gespart' = a lot of paper is saved."),
            PracticeDrill.TapTheWords("b1_2_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Build the passive sentence: 'The trash is sorted.'", listOf("Der", "Müll", "wird", "getrennt"), listOf("getrennt", "Der", "wird", "Müll", "hat"), "Passive = werden (wird) + Partizip II (getrennt)!"),
            PracticeDrill.MatchingPairs("b1_2_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Match the media & environment words:", listOf("die Umwelt" to "environment", "die Nachrichten" to "news", "die Meinung" to "opinion", "der Klimawandel" to "climate change"), "Well done! These words make any B1 essay much stronger."),
            PracticeDrill.RepeatAfterCharacter("b1_2_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Meiner Meinung nach müssen wir die Umwelt schützen.", "In my opinion, we must protect the environment.", "Round your lips gently for the 'ü' in 'schützen'."),
            PracticeDrill.ListenAndChoose("b1_2_p_l2", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Das Auto ist bequem, trotzdem nehme ich oft die Bahn.", "What does the speaker often use?", listOf("The train (Bahn)", "The car", "An airplane"), 0, "'trotzdem nehme ich oft die Bahn' = still, I often take the train.")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b1_2_ta_h1", speaker = Speaker.SARA, audioGerman = "In Deutschland werden leere Flaschen im Supermarkt zurückgegeben.", promptRomanUrdu = "Listening: What happens to empty bottles in Germany?", options = listOf("They are returned at the supermarket (Pfand)", "They are thrown on the street", "They are burned"), correctIndex = 0, explanationRomanUrdu = "'im Supermarkt zurückgegeben' = returned at the supermarket."),
            ChapterTestItem.ListeningMcq("b1_2_ta_h2", speaker = Speaker.ALI, audioGerman = "Obwohl soziale Medien praktisch sind, kosten sie viel Zeit.", promptRomanUrdu = "Listening: What drawback of social media is mentioned?", options = listOf("They take a lot of time", "They are too cheap", "The internet turns off"), correctIndex = 0, explanationRomanUrdu = "'kosten sie viel Zeit' = they cost a lot of time."),
            ChapterTestItem.SpeakingPromptItem("b1_2_ta_s1", speaker = Speaker.HERR_WEBER, targetGerman = "Hier wird regelmäßig Energie gespart.", romanUrduMeaning = "Energy is regularly saved here.", pronunciationTip = "'regelmäßig' = re-gel-mae-sich."),
            ChapterTestItem.ReadingMcq("b1_2_ta_l1", speaker = Speaker.SARA, passageGerman = "Eine neue Studie zeigt: Fast 70 Prozent der Jugendlichen informieren sich über Online-Nachrichten. Gedruckte Zeitungen werden hingegen seltener gelesen.", promptRomanUrdu = "Reading: What is being read less often?", options = listOf("Printed newspapers (Gedruckte Zeitungen)", "Mobile news", "Podcasts"), correctIndex = 0, explanationRomanUrdu = "'seltener gelesen' = read less often."),
            ChapterTestItem.WritingPromptItem("b1_2_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write one sentence using 'obwohl', 'trotzdem', or 'deshalb'.", hintRomanUrdu = "Include 'obwohl', 'trotzdem', or 'deshalb' plus a subject and verb (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("obwohl", "trotzdem", "deshalb"), listOf("ich", "es", "man", "wir", "die")), minWords = 5, sampleAnswerGerman = "Obwohl es kalt ist, fahre ich mit dem Fahrrad.", explanationRomanUrdu = "obwohl = verb at the end; trotzdem/deshalb = verb in position 2!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b1_2_tb_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Plastikmüll sollte reduziert werden, weil er die Meere verschmutzt.", promptRomanUrdu = "Listening: Why should plastic waste be reduced?", options = listOf("Because it pollutes the oceans", "Because it is light", "Because it is expensive"), correctIndex = 0, explanationRomanUrdu = "'die Meere verschmutzt' = pollutes the oceans."),
            ChapterTestItem.ListeningMcq("b1_2_tb_h2", speaker = Speaker.ALI, audioGerman = "Es gibt viele Falschmeldungen, deshalb prüfe ich die Quelle.", promptRomanUrdu = "Listening: Why does Ali check the source of the news?", options = listOf("Because of fake news", "To pass time", "For homework"), correctIndex = 0, explanationRomanUrdu = "'Falschmeldungen' = fake news!"),
            ChapterTestItem.SpeakingPromptItem("b1_2_tb_s1", speaker = Speaker.SARA, targetGerman = "Obwohl das schwierig ist, gebe ich nicht auf.", romanUrduMeaning = "Although it is difficult, I won't give up.", pronunciationTip = "'schwierig' = shvee-rich."),
            ChapterTestItem.ReadingMcq("b1_2_tb_l1", speaker = Speaker.ALI, passageGerman = "Um Strom zu sparen, werden in vielen Städten alte Straßenlampen durch moderne LED-Technik ersetzt.", promptRomanUrdu = "Reading: Why are old streetlights being replaced?", options = listOf("To save electricity", "For more heat", "To reduce noise"), correctIndex = 0, explanationRomanUrdu = "'Um Strom zu sparen' = in order to save electricity."),
            ChapterTestItem.WritingPromptItem("b1_2_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Share your opinion starting with 'Meiner Meinung nach...'.", hintRomanUrdu = "Include 'meinung' and a topic word like 'umwelt', 'medien', 'gut', or 'wichtig' (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("meinung"), listOf("umwelt", "medien", "handy", "wichtig", "gut", "schützen", "schuetzen")), minWords = 5, sampleAnswerGerman = "Meiner Meinung nach ist der Umweltschutz sehr wichtig.", explanationRomanUrdu = "Put the verb right after 'Meiner Meinung nach' (position 2!).")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Passiv & Connectors Quick Fix", "Passiv = werden + Partizip II. Contrast = obwohl (verb end) vs trotzdem (verb pos 2).", listOf(GrammarExample("Die E-Mail wird heute gesendet.", "wird ... gesendet", "The email is sent today."), GrammarExample("Deshalb lerne ich fleißig.", "Deshalb lerne", "Therefore I study hard.")), "obwohl, weil, dass → verb at the END!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Listening Quick Fix: Environment Words", "Pfand (bottle deposit), verschmutzen (pollute), Falschmeldungen (fake news).", listOf(GrammarExample("Der Strom wird teurer.", "Strom", "Electricity is getting more expensive.")), "Focus on the main nouns."),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Reading Quick Fix: Contrast Words", "'hingegen' = on the other hand, 'seltener' = less often, 'Studie' = study/research.", listOf(GrammarExample("Viele lesen online, wenige auf Papier.", "online / Papier", "Many read online, few on paper.")), "Spot contrast words quickly."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Writing Quick Fix: Opinion Starter", "'Meiner Meinung nach ist ... wichtig.' — perfect for a B1 forum post!", listOf(GrammarExample("Ich finde, dass wir weniger Plastik nutzen sollten.", "dass ... sollten", "I think we should use less plastic.")), "Always give 2 short reasons."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Speaking Quick Fix: '-ig' Ending", "Give '-ig' in 'schwierig' and 'regelmäßig' a soft 'ich' sound.", listOf(GrammarExample("Umweltschutz ist mir wichtig.", "wichtig", "Protecting the environment is important to me.")), "Skip without penalty anytime."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Media", "die Umwelt, die Nachrichten, der Klimawandel, die Meinung, Müll trennen.", listOf(GrammarExample("Hast du die Nachrichten gesehen?", "Nachrichten", "Did you see the news?")), "Use plural verbs with 'Nachrichten'!")
        )
    )
}
