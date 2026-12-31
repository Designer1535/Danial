package com.example.data.course.units

import com.example.data.course.*

object UnitB1_2ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B1_2",
        code = "B1-2",
        titleGerman = "Medien & Umwelt",
        subtitleRomanUrdu = "News, social media aur environment par behas",
        nextUnitTitle = "B1-3: Gesellschaft & Beziehungen",
        learnWords = listOf(
            LearnWordSlide("b1_2_umwelt", Speaker.SARA, "Umwelt", WordGender.DIE, "", "mahaul (environment)", "Wir müssen unsere Umwelt besser schützen.", "Hamein apne mahaul ki behtar hifazat karni chahiye.", "Sara: 'die Umwelt schützen' Goethe B1 ka favourite topic hai!", WordVisualKey.MAP_COMPASS),
            LearnWordSlide("b1_2_nachrichten", Speaker.ALI, "Nachrichten", WordGender.DIE, "Plural", "khabrain (news)", "Morgens lese ich die Nachrichten auf dem Handy.", "Subah main mobile par khabrain parhta hoon.", "Ali: 'Nachrichten' aksar plural mein use hota hai!", WordVisualKey.HOBBY_MEDIA),
            LearnWordSlide("b1_2_muell", Speaker.HERR_WEBER, "Müll trennen", WordGender.NONE, "", "kachra alag alag karna", "In Deutschland wird der Müll sorgfältig getrennt.", "Germany mein kachra ehtiyat se alag kiya jata hai.", "Herr Weber: Papier, Plastik, Biomüll, Restmüll — sab ka alag dabba!", WordVisualKey.SHOPPING_BAG),
            LearnWordSlide("b1_2_energie", Speaker.SARA, "Energie sparen", WordGender.NONE, "", "bijli/tawanai bachana", "Durch LED-Lampen kann viel Energie gespart werden.", "LED bulbs se bohat bijli bachayi ja sakti hai.", "Sara: 'sparen' paise aur bijli dono ke liye use hota hai.", WordVisualKey.HOME_KEY),
            LearnWordSlide("b1_2_meinung", Speaker.ALI, "Meinung", WordGender.DIE, "die Meinungen", "rai (opinion)", "Meiner Meinung nach sind soziale Medien nützlich, aber riskant.", "Meri rai mein social media mufeed hain lekin khatarnak bhi.", "Ali: B1 Sprechen Teil 2 mein 'Meiner Meinung nach...' zaroor bolein!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b1_2_klimawandel", Speaker.HERR_WEBER, "Klimawandel", WordGender.DER, "", "aabo-hawa ki tabdeeli", "Der Klimawandel wird heute weltweit diskutiert.", "Climate change par aaj duniya bhar mein behas ho rahi hai.", "Herr Weber: Yeh word sunne aur likhne dono ke liye lazmi yaad rakhein.", WordVisualKey.MAP_COMPASS)
        ),
        grammarTip = ShortGrammarTip(
            id = "b1_2_tip_passiv",
            speaker = Speaker.SARA,
            title = "Passiv (werden + Partizip II) & obwohl / trotzdem",
            oneLineIdeaRomanUrdu = "Jab kaam karne wala nahi balkeh KAAM zyada ahem ho to Passiv: 'werden + Partizip II'! Aur contrast ke liye 'obwohl' (agarcha) / 'trotzdem' (phir bhi).",
            formula = "Das Papier wird recycelt.   •   obwohl ... (verb end)  vs  trotzdem + verb",
            examples = listOf(
                GrammarExample("Hier wird jeden Tag Deutsch gesprochen.", "wird ... gesprochen", "Yahan roz German boli jati hai."),
                GrammarExample("Obwohl es regnet, fährt Ali mit dem Fahrrad.", "Obwohl ... regnet", "Agarcha baarish ho rahi hai, Ali cycle par jata hai."),
                GrammarExample("Es regnet. Trotzdem fährt Ali mit dem Fahrrad.", "Trotzdem fährt", "Baarish hai. Phir bhi Ali cycle par jata hai.")
            ),
            commonMistakeRomanUrdu = "Yaad rakhein: 'obwohl' = verb END mein. 'trotzdem' = verb FORAN baad (Position 2)!"
        ),
        dialogueTitle = "Environment Aur Social Media Par Guftagu",
        dialogueLines = listOf(
            DialogueLine(Speaker.ALI, "Hast du gehört? In unserer Stadt wird jetzt mehr Fahrrad gefahren.", "Kya tumne suna? Hamare shehar mein ab zyada cycling ki jati hai."),
            DialogueLine(Speaker.SARA, "Ja, obwohl der Winter kalt ist, nutzen viele Leute das Rad.", "Haan, agarcha sardi tez hai, bohat log cycle istemal karte hain."),
            DialogueLine(Speaker.ALI, "Social Media hilft dabei. Es werden viele gute Tipps geteilt.", "Social media is mein madad karta hai. Bohat ache tips share kiye jate hain."),
            DialogueLine(Speaker.SARA, "Stimmt! Trotzdem sollte man Nachrichten immer kritisch prüfen.", "Bilkul! Phir bhi khabron ko hamesha soch samajh kar check karna chahiye.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b1_2_p_l1", WeakSkillTag.HOEREN, Speaker.SARA, "In diesem Büro wird viel Papier gespart.", "Is office mein kya kiya jata hai?", listOf("Kaghaz bachaya jata hai", "TV dekha jata hai", "Music bajaya jata hai"), 0, "'wird viel Papier gespart' = kaghaz bachaya jata hai."),
            PracticeDrill.TapTheWords("b1_2_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Passiv jumla banayein: 'Kachra alag kiya jata hai.'", listOf("Der", "Müll", "wird", "getrennt"), listOf("getrennt", "Der", "wird", "Müll", "hat"), "Passiv = werden (wird) + Partizip II (getrennt)!"),
            PracticeDrill.MatchingPairs("b1_2_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Medien & Umwelt alfaaz milayein:", listOf("die Umwelt" to "mahaul", "die Nachrichten" to "khabrain", "die Meinung" to "rai", "der Klimawandel" to "climate change"), "Bohot khoob! B1 essay mein yeh alfaaz chaar chand lagayenge."),
            PracticeDrill.RepeatAfterCharacter("b1_2_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Meiner Meinung nach müssen wir die Umwelt schützen.", "Meri rai mein hamein mahaul ki hifazat karni chahiye.", "'schützen' mein 'ü' halka gol honthon se bolein."),
            PracticeDrill.ListenAndChoose("b1_2_p_l2", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Das Auto ist bequem, trotzdem nehme ich oft die Bahn.", "Speaker aksar kya istemal karta hai?", listOf("Train (Bahn)", "Car", "Airplane"), 0, "'trotzdem nehme ich oft die Bahn' = phir bhi aksar train leta hoon.")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b1_2_ta_h1", speaker = Speaker.SARA, audioGerman = "In Deutschland werden leere Flaschen im Supermarkt zurückgegeben.", promptRomanUrdu = "Hören: Khali bottles ka kya hota hai?", options = listOf("Supermarket mein wapas (Pfand) di jati hain", "Sarak par phenki jati hain", "Jala di jati hain"), correctIndex = 0, explanationRomanUrdu = "'im Supermarkt zurückgegeben' = wapas ki jati hain."),
            ChapterTestItem.ListeningMcq("b1_2_ta_h2", speaker = Speaker.ALI, audioGerman = "Obwohl soziale Medien praktisch sind, kosten sie viel Zeit.", promptRomanUrdu = "Hören: Social media ka nuqsan kya bataya gaya?", options = listOf("Bohat waqt zaya hota hai", "Bohat saste hain", "Internet band ho jata hai"), correctIndex = 0, explanationRomanUrdu = "'kosten sie viel Zeit' = bohat waqt lagta hai."),
            ChapterTestItem.SpeakingPromptItem("b1_2_ta_s1", speaker = Speaker.HERR_WEBER, targetGerman = "Hier wird regelmäßig Energie gespart.", romanUrduMeaning = "Yahan baqaidgi se bijli bachayi jati hai.", pronunciationTip = "'regelmäßig' = re-gel-mae-sich."),
            ChapterTestItem.ReadingMcq("b1_2_ta_l1", speaker = Speaker.SARA, passageGerman = "Eine neue Studie zeigt: Fast 70 Prozent der Jugendlichen informieren sich über Online-Nachrichten. Gedruckte Zeitungen werden hingegen seltener gelesen.", promptRomanUrdu = "Lesen: Kya kam parha ja raha hai?", options = listOf("Print akhbaar (Gedruckte Zeitungen)", "Mobile news", "Podcasts"), correctIndex = 0, explanationRomanUrdu = "'seltener gelesen' = kam parhe jate hain."),
            ChapterTestItem.WritingPromptItem("b1_2_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek jumla 'obwohl' ya 'trotzdem' ya 'deshalb' ke saath likhein.", hintRomanUrdu = "Shamil karein: 'obwohl'/'trotzdem'/'deshalb' aur verb (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("obwohl", "trotzdem", "deshalb"), listOf("ich", "es", "man", "wir", "die")), minWords = 5, sampleAnswerGerman = "Obwohl es kalt ist, fahre ich mit dem Fahrrad.", explanationRomanUrdu = "obwohl = verb end mein; trotzdem/deshalb = verb position 2 par!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b1_2_tb_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Plastikmüll sollte reduziert werden, weil er die Meere verschmutzt.", promptRomanUrdu = "Hören: Plastic kachra kyun kam karna chahiye?", options = listOf("Kyunke woh samandar ganda karta hai", "Kyunke woh halka hai", "Kyunke woh mehnga hai"), correctIndex = 0, explanationRomanUrdu = "'die Meere verschmutzt' = samandaron ko alooda karta hai."),
            ChapterTestItem.ListeningMcq("b1_2_tb_h2", speaker = Speaker.ALI, audioGerman = "Es gibt viele Falschmeldungen, deshalb prüfe ich die Quelle.", promptRomanUrdu = "Hören: Ali khabar ka source kyun check karta hai?", options = listOf("Fake news ki wajeh se", "Time pass ke liye", "Homework ke liye"), correctIndex = 0, explanationRomanUrdu = "'Falschmeldungen' = jhooti khabrain!"),
            ChapterTestItem.SpeakingPromptItem("b1_2_tb_s1", speaker = Speaker.SARA, targetGerman = "Obwohl das schwierig ist, gebe ich nicht auf.", romanUrduMeaning = "Agarcha yeh mushkil hai, main haar nahi manta.", pronunciationTip = "'schwierig' = shvee-rich."),
            ChapterTestItem.ReadingMcq("b1_2_tb_l1", speaker = Speaker.ALI, passageGerman = "Um Strom zu sparen, werden in vielen Städten alte Straßenlampen durch moderne LED-Technik ersetzt.", promptRomanUrdu = "Lesen: Purani street lights kyun badli ja rahi hain?", options = listOf("Bijli bachane ke liye", "Zyada garmi ke liye", "Shor kam karne ke liye"), correctIndex = 0, explanationRomanUrdu = "'Um Strom zu sparen' = bijli bachane ke liye."),
            ChapterTestItem.WritingPromptItem("b1_2_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Apni rai likhein ('Meiner Meinung nach...').", hintRomanUrdu = "Shamil karein: 'meinung' aur 'umwelt'/'medien'/'gut'/'wichtig' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("meinung"), listOf("umwelt", "medien", "handy", "wichtig", "gut", "schützen", "schuetzen")), minWords = 5, sampleAnswerGerman = "Meiner Meinung nach ist der Umweltschutz sehr wichtig.", explanationRomanUrdu = "'Meiner Meinung nach + VERB' (verb position 2 par!).")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Passiv & Connectors Quick Fix", "Passiv = werden + Partizip II. Contrast = obwohl (verb end) vs trotzdem (verb pos 2).", listOf(GrammarExample("Die E-Mail wird heute gesendet.", "wird ... gesendet", "Email aaj bheji jati hai."), GrammarExample("Deshalb lerne ich fleißig.", "Deshalb lerne", "Isliye main mehnat se parhta hoon.")), "obwohl, weil, dass → verb END mein!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Hören Quick Fix: Environmental Words", "Pfand (bottle return), verschmutzen (ganda karna), Falschmeldungen (fake news).", listOf(GrammarExample("Der Strom wird teurer.", "Strom", "Bijli mehngi ho rahi hai.")), "Main nouns par focus rakhein."),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Lesen Quick Fix: Contrasts", "'hingegen' = doosri taraf, 'seltener' = kam baar, 'Studie' = research.", listOf(GrammarExample("Viele lesen online, wenige auf Papier.", "online / Papier", "Zyada online parhte hain, kam kaghaz par.")), "Tazad (contrast) words foran pakrein."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Schreiben Quick Fix: Opinion Start", "'Meiner Meinung nach ist ... wichtig.' — B1 forum post ke liye perfect!", listOf(GrammarExample("Ich finde, dass wir weniger Plastik nutzen sollten.", "dass ... sollten", "Mera khayal hai keh plastic kam use karna chahiye.")), "Hamesha 2 reasons dein."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Sprechen Quick Fix: '-ig' Ending", "'schwierig', 'regelmäßig' mein '-ig' ko halka 'ich' sound dein.", listOf(GrammarExample("Umweltschutz ist mir wichtig.", "wichtig", "Mahaul ki hifazat mere liye ahem hai.")), "Skip bina penalty allowed hai."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Media", "die Umwelt, die Nachrichten, der Klimawandel, die Meinung, Müll trennen.", listOf(GrammarExample("Hast du die Nachrichten gesehen?", "Nachrichten", "Kya tumne news dekhi?") ), "Plural verbs ke saath use karein!")
        )
    )
}
