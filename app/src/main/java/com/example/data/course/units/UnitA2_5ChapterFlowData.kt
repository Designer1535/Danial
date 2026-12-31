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

object UnitA2_5ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A2_5",
        code = "A2-5",
        titleGerman = "Arbeit & Beruf",
        subtitleRomanUrdu = "Office emails, pichle kaam aur Herr Weber se guftagu",
        nextUnitTitle = "A2-6: Reisen & Verkehr",

        learnWords = listOf(
            LearnWordSlide(
                id = "a2_5_besprechung",
                speaker = Speaker.HERR_WEBER,
                german = "Besprechung",
                gender = WordGender.DIE,
                plural = "die Besprechungen",
                romanUrduMeaning = "meeting / office guftagu",
                exampleGerman = "Um zehn Uhr hatten wir eine wichtige Besprechung.",
                exampleRomanUrdu = "10 baje hamari ek ahem meeting thi.",
                characterReactionRomanUrdu = "Herr Weber: Germany mein 'Besprechung' aur 'Meeting' dono bol sakte hain.",
                visualKey = WordVisualKey.OFFICE_MEETING
            ),
            LearnWordSlide(
                id = "a2_5_kollege",
                speaker = Speaker.ALI,
                german = "Kollege",
                gender = WordGender.DER,
                plural = "die Kollegen",
                romanUrduMeaning = "saathi mulazim (colleague)",
                exampleGerman = "Mein Kollege hat mir beim Projekt geholfen.",
                exampleRomanUrdu = "Mere saathi ne project mein meri madad ki.",
                characterReactionRomanUrdu = "Sara: Khatoon colleague ke liye 'die Kollegin' use karein!",
                visualKey = WordVisualKey.OFFICE_MEETING
            ),
            LearnWordSlide(
                id = "a2_5_aufgabe",
                speaker = Speaker.HERR_WEBER,
                german = "Aufgabe",
                gender = WordGender.DIE,
                plural = "die Aufgaben",
                romanUrduMeaning = "kaam / task / zimmedari",
                exampleGerman = "Ich habe alle Aufgaben pünktlich erledigt.",
                exampleRomanUrdu = "Maine saare kaam waqt par poore kar liye.",
                characterReactionRomanUrdu = "Herr Weber: 'erledigen' office email mein bohat professional verb hai!",
                visualKey = WordVisualKey.WORK_EMAIL
            ),
            LearnWordSlide(
                id = "a2_5_email",
                speaker = Speaker.SARA,
                german = "E-Mail schreiben",
                romanUrduMeaning = "email likhna",
                exampleGerman = "Gestern habe ich eine E-Mail an den Kunden geschrieben.",
                exampleRomanUrdu = "Kal maine client ko ek email likhi.",
                characterReactionRomanUrdu = "Sara: Formal email 'Sehr geehrter Herr Weber,' se shuru aur 'Mit freundlichen Grüßen' par khatam!",
                visualKey = WordVisualKey.WORK_EMAIL
            ),
            LearnWordSlide(
                id = "a2_5_ueberstunden",
                speaker = Speaker.ALI,
                german = "Überstunden",
                gender = WordGender.DIE,
                plural = "Plural",
                romanUrduMeaning = "extra working hours (overtime)",
                exampleGerman = "Am Montag musste Ali zwei Überstunden machen.",
                exampleRomanUrdu = "Peer ko Ali ko do ghantay overtime lagana para.",
                characterReactionRomanUrdu = "Ali: Overtime ke liye 'Überstunden machen' ya 'abbauen' (chhutti lena) bolte hain.",
                visualKey = WordVisualKey.PUNCTUAL_WATCH
            ),
            LearnWordSlide(
                id = "a2_5_urlaub",
                speaker = Speaker.SARA,
                german = "Urlaub",
                gender = WordGender.DER,
                plural = "die Urlaube",
                romanUrduMeaning = "chhuttiyan (vacation)",
                exampleGerman = "Nächsten Monat nehme ich eine Woche Urlaub.",
                exampleRomanUrdu = "Agle mahine main ek hafte ki chhutti le raha hoon.",
                characterReactionRomanUrdu = "Sara: 'Urlaub' = lambi chhutti (vacation). Weekend ko 'Wochenende' kehte hain.",
                visualKey = WordVisualKey.SOFA_EVENING
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a2_5_tip_perfekt",
            speaker = Speaker.SARA,
            title = "Perfekt (Past Tense bolchal) + war/hatte",
            oneLineIdeaRomanUrdu = "Guzra hua waqt batane ke liye 'haben/sein' position 2 par aur Partizip II (ge-...-t / ge-...-en) sentence ke aakhir mein!",
            formula = "haben + gemacht / geschrieben   •   sein + gegangen / gefahren   •   war / hatte",
            examples = listOf(
                GrammarExample("Ich habe die E-Mail schon geschickt.", "habe ... geschickt", "Maine email pehle hi bhej di hai."),
                GrammarExample("Ali ist pünktlich ins Büro gekommen.", "ist ... gekommen", "Ali waqt par office aaya."),
                GrammarExample("Gestern war ich sehr müde.", "war (sein past)", "Kal main bohat thaka hua tha.")
            ),
            commonMistakeRomanUrdu = "Ghalat: 'Ich habe nach Berlin gegangen.'  •  Sahih: 'Ich BIN nach Berlin gegangen.' (movement ke saath SEIN!)"
        ),

        dialogueTitle = "Ali Aur Herr Weber Ki Subah Ki Baat",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Guten Morgen, Ali! Haben Sie die E-Mail an den Kunden geschickt?",
                romanUrdu = "Subah bakhair Ali! Kya aapne client ko email bhej di?"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Ja, Herr Weber. Ich habe sie gestern Abend erledigt.",
                romanUrdu = "Jee Herr Weber. Maine woh kal shaam ko hi mukammal kar li thi."
            ),
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Sehr gut! Die Besprechung war wirklich erfolgreich.",
                romanUrdu = "Bohat acha! Meeting waqai kamyab rahi."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Danke! Mein Kollege hat mir auch sehr geholfen.",
                romanUrdu = "Shukriya! Mere colleague ne bhi meri bohat madad ki."
            )
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a2_5_p_l1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Ich habe alle Aufgaben schon erledigt.",
                promptRomanUrdu = "Herr Weber ne kya kaha?",
                options = listOf("Saare kaam ho gaye", "Abhi kaam shuru nahi hua", "Kal meeting hai"),
                correctIndex = 0,
                explanationRomanUrdu = "'schon erledigt' = pehle hi poora kar liya."
            ),
            PracticeDrill.TapTheWords(
                id = "a2_5_p_t1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Perfekt jumla banayein: 'Maine ek email likhi hai.'",
                targetSentenceTokens = listOf("Ich", "habe", "eine", "E-Mail", "geschrieben"),
                wordBank = listOf("geschrieben", "habe", "E-Mail", "Ich", "bin", "eine"),
                explanationRomanUrdu = "'schreiben' ka Perfekt 'habe ... geschrieben' hai (sein nahi!)."
            ),
            PracticeDrill.MatchingPairs(
                id = "a2_5_p_m1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                promptRomanUrdu = "Office alfaaz milayein:",
                pairs = listOf(
                    "die Besprechung" to "meeting",
                    "der Kollege" to "saathi mulazim",
                    "die Aufgabe" to "task / kaam",
                    "der Urlaub" to "chhuttiyan"
                ),
                explanationRomanUrdu = "Shabash! Yeh alfaaz German office mein roz istemal hote hain."
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a2_5_p_s1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Ich bin pünktlich ins Büro gekommen.",
                romanUrduMeaning = "Main waqt par office aaya.",
                tipRomanUrdu = "Movement verb 'kommen' ke saath hamesha 'bin' use karein!"
            ),
            PracticeDrill.ListenAndChoose(
                id = "a2_5_p_l2",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                audioGerman = "Gestern musste ich zwei Überstunden machen.",
                promptRomanUrdu = "Ali ko kal kya karna para?",
                options = listOf("2 ghantay overtime", "Doctor ke paas jaana", "Chhutti lena"),
                correctIndex = 0,
                explanationRomanUrdu = "'zwei Überstunden machen' = do ghantay extra kaam karna."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_5_ta_h1",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Unser Team hatte am Dienstag ein langes Meeting.",
                promptRomanUrdu = "Hören: Lambi meeting kab thi?",
                options = listOf("Peer ko", "Mangal ko", "Budh ko"),
                correctIndex = 1,
                explanationRomanUrdu = "'am Dienstag' = Mangal ko!"
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_5_ta_h2",
                speaker = Speaker.SARA,
                audioGerman = "Im Juli nimmt Ali zwei Wochen Urlaub.",
                promptRomanUrdu = "Hören: Ali July mein kitne hafte chhutti lega?",
                options = listOf("1 hafta", "2 hafte", "3 hafte"),
                correctIndex = 1,
                explanationRomanUrdu = "'zwei Wochen Urlaub' = do hafte ki chhutti."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_5_ta_s1",
                speaker = Speaker.ALI,
                targetGerman = "Ich habe die E-Mail schon geschickt.",
                romanUrduMeaning = "Maine email pehle hi bhej di hai.",
                pronunciationTip = "'geschickt' = ge-shikt."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_5_ta_l1",
                speaker = Speaker.HERR_WEBER,
                passageGerman = "Sehr geehrte Kolleginnen und Kollegen, die Besprechung am Freitag beginnt nicht um 10 Uhr, sondern erst um 14 Uhr in Raum 3B.",
                promptRomanUrdu = "Lesen: Jummay ki meeting ab kitne baje hogi?",
                options = listOf("Subah 10 baje", "Dopeher 2 baje (14 Uhr)", "Shaam 4 baje"),
                correctIndex = 1,
                explanationRomanUrdu = "'erst um 14 Uhr' = dopeher 2 baje."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_5_ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Perfekt mein likhein ke aapne kal kya kaam kiya.",
                hintRomanUrdu = "Shamil karein: 'ich', 'habe'/'bin' aur 'gemacht'/'geschrieben'/'gekommen' (min 4 alfaaz).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ich"),
                    listOf("habe", "bin"),
                    listOf("gemacht", "geschrieben", "geschickt", "gearbeitet", "gekommen", "erledigt")
                ),
                minWords = 4,
                sampleAnswerGerman = "Gestern habe ich viel gearbeitet.",
                explanationRomanUrdu = "Perfekt: haben/sein position 2 par, Partizip II sentence ke end mein."
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_5_tb_h1",
                speaker = Speaker.ALI,
                audioGerman = "Mein Kollege hat mir gestern beim Projekt geholfen.",
                promptRomanUrdu = "Hören: Ali ki madad kis ne ki?",
                options = listOf("Uss ke colleague ne", "Doctor ne", "Dukandar ne"),
                correctIndex = 0,
                explanationRomanUrdu = "'Mein Kollege hat mir ... geholfen' = saathi ne madad ki."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_5_tb_h2",
                speaker = Speaker.SARA,
                audioGerman = "Letzte Woche war ich in München auf Dienstreise.",
                promptRomanUrdu = "Hören: Pichle hafte Sara kahan thi?",
                options = listOf("Hamburg", "Munich (München)", "Berlin"),
                correctIndex = 1,
                explanationRomanUrdu = "'in München auf Dienstreise' = Munich business trip par."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_5_tb_s1",
                speaker = Speaker.HERR_WEBER,
                targetGerman = "Vielen Dank für Ihre schnelle Antwort.",
                romanUrduMeaning = "Aapke jaldi jawab ka bohat shukriya.",
                pronunciationTip = "Professional email aur call mein yeh golden sentence hai!"
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_5_tb_l1",
                speaker = Speaker.ALI,
                passageGerman = "Hallo Ali, kannst du heute bitte das Protokoll schreiben? Ich bin ab 13 Uhr im Urlaub. Viele Grüße, Anna",
                promptRomanUrdu = "Lesen: Anna dopeher 1 baje se kahan ja rahi hai?",
                options = listOf("Chhutti (Urlaub) par", "Meeting mein", "Ghar shift kar rahi hai"),
                correctIndex = 0,
                explanationRomanUrdu = "'ab 13 Uhr im Urlaub' = 1 baje se vacation par."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_5_tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Likhein ke aap kal kahan gaye thay ya kya kar rahe thay ('war' ya 'bin ... gegangen/gefahren').",
                hintRomanUrdu = "Shamil karein: 'ich', 'war'/'bin' (min 4 alfaaz).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ich"),
                    listOf("war", "bin", "hatte"),
                    listOf("büro", "buero", "hause", "müde", "muede", "gegangen", "gefahren", "zeit")
                ),
                minWords = 4,
                sampleAnswerGerman = "Gestern war ich im Büro.",
                explanationRomanUrdu = "'war' = tha/thi, 'hatte' = rakhta tha!"
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Perfekt Quick Fix: haben vs sein",
                explanationRomanUrdu = "Jagah badalne (gehen, fahren, kommen) wale verbs ke saath SEIN! Baaqi aksar HABEN!",
                newExamples = listOf(
                    GrammarExample("Ich habe Deutsch gelernt.", "habe ... gelernt", "Maine German seekhi."),
                    GrammarExample("Wir sind früh nach Hause gefahren.", "sind ... gefahren", "Hum jaldi ghar gaye.")
                ),
                quickTipRomanUrdu = "'war' (sein) aur 'hatte' (haben) seedhe Präteritum mein use hote hain."
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                title = "Hören Quick Fix: Office Days",
                explanationRomanUrdu = "Montag, Dienstag (Mangal), Mittwoch, Donnerstag (Jumeraat), Freitag — aur time 14 Uhr = 2 PM!",
                newExamples = listOf(
                    GrammarExample("Am Dienstag um 15 Uhr haben wir Pause.", "15 Uhr", "Mangal ko 3 baje break hai.")
                ),
                quickTipRomanUrdu = "24-hour clock mein 12 minus karein (14 - 12 = 2 PM)."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Lesen Quick Fix: E-Mails",
                explanationRomanUrdu = "'nicht um X, sondern erst um Y' ka matlab: X baje nahi, balkeh Y baje!",
                newExamples = listOf(
                    GrammarExample("Der Kurs startet erst am Montag.", "erst", "Course Peer ko hi shuru hoga.")
                ),
                quickTipRomanUrdu = "Email mein 'sondern', 'aber' aur 'ab' par ghaur karein."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Schreiben Quick Fix: Email Start & End",
                explanationRomanUrdu = "Formal: 'Sehr geehrter Herr Weber,' ... 'Mit freundlichen Grüßen'.",
                newExamples = listOf(
                    GrammarExample("Ich habe die Aufgabe fertig gemacht.", "fertig gemacht", "Maine kaam khatam kar diya.")
                ),
                quickTipRomanUrdu = "Har sentence ke baad verb ki jagah zaroor check karein."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Sprechen Quick Fix: 'ge-' Rhythm",
                explanationRomanUrdu = "'geschickt', 'gearbeitet', 'gekommen' — halka sa 'ge' bol kar main word par zor dein!",
                newExamples = listOf(
                    GrammarExample("Ich habe viel gelernt.", "gelernt", "Maine bohat seekha.")
                ),
                quickTipRomanUrdu = "Skip bina marks katwaye allowed hai."
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                title = "Vocabulary Quick Fix: Work",
                explanationRomanUrdu = "die Besprechung, der Kollege, die Aufgabe, die Überstunden, der Urlaub.",
                newExamples = listOf(
                    GrammarExample("Ich mache heute keine Überstunden.", "Überstunden", "Aaj main overtime nahi kar raha.")
                ),
                quickTipRomanUrdu = "Article ke saath yaad karein — gender pakka ho jata hai!"
            )
        )
    )
}
