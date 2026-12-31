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

object UnitA2_1ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A2_1",
        code = "A2-1",
        titleGerman = "Alltag & Tagesablauf",
        subtitleRomanUrdu = "Subah uthne se office aur shaam ke aaram tak",
        nextUnitTitle = "A2-2: Wohnen & Stadt",

        // 1. LEARN — 7 words & phrases (one idea per screen, no score)
        learnWords = listOf(
            LearnWordSlide(
                id = "w_aufstehen",
                speaker = Speaker.ALI,
                german = "aufstehen",
                romanUrduMeaning = "utthna / neend se jaagna",
                exampleGerman = "Ich stehe um halb sieben auf.",
                exampleRomanUrdu = "Main saarhay chhe baje uthta hoon.",
                characterReactionRomanUrdu = "Sara: Yaad rakhein — 'auf' alag ho kar jumle ke aakhir mein jata hai!",
                visualKey = WordVisualKey.ALARM_CLOCK
            ),
            LearnWordSlide(
                id = "w_wecker",
                speaker = Speaker.ALI,
                german = "Wecker",
                gender = WordGender.DER,
                plural = "die Wecker",
                romanUrduMeaning = "alarm clock",
                exampleGerman = "Mein Wecker klingelt um sechs Uhr.",
                exampleRomanUrdu = "Mera alarm chhe baje bajta hai.",
                characterReactionRomanUrdu = "Ali: Subah ka sab se mushkil dushman — mera Wecker!",
                visualKey = WordVisualKey.ALARM_CLOCK
            ),
            LearnWordSlide(
                id = "w_fruehstuecken",
                speaker = Speaker.SARA,
                german = "frühstücken",
                romanUrduMeaning = "nashta karna",
                exampleGerman = "Ich frühstücke Kaffee und ein Brötchen.",
                exampleRomanUrdu = "Main nashte mein coffee aur bread roll leta hoon.",
                characterReactionRomanUrdu = "Sara: 'ü' ke liye hont gol karke 'i' ki awaz nikalein.",
                visualKey = WordVisualKey.COFFEE_BREAKFAST
            ),
            LearnWordSlide(
                id = "w_duschen",
                speaker = Speaker.ALI,
                german = "sich duschen",
                romanUrduMeaning = "naha lena / shower lena",
                exampleGerman = "Nach dem Aufstehen dusche ich mich.",
                exampleRomanUrdu = "Uthne ke baad main shower leta hoon.",
                characterReactionRomanUrdu = "Sara: 'ich' ke saath 'mich' bolna bohat natural lagta hai.",
                visualKey = WordVisualKey.SHOWER
            ),
            LearnWordSlide(
                id = "w_puenktlich",
                speaker = Speaker.HERR_WEBER,
                german = "pünktlich",
                romanUrduMeaning = "waqt ka paband / exact time par",
                exampleGerman = "Seien Sie bitte pünktlich um neun Uhr da.",
                exampleRomanUrdu = "Meharbani karke exact nau baje maujood rahein.",
                characterReactionRomanUrdu = "Herr Weber: Germany ke office mein pünktlich hona sab se zaroori hai!",
                visualKey = WordVisualKey.PUNCTUAL_WATCH
            ),
            LearnWordSlide(
                id = "w_besprechung",
                speaker = Speaker.HERR_WEBER,
                german = "Besprechung",
                gender = WordGender.DIE,
                plural = "die Besprechungen",
                romanUrduMeaning = "office meeting / guftagu",
                exampleGerman = "Die Besprechung beginnt um neun Uhr.",
                exampleRomanUrdu = "Meeting nau baje shuru hoti hai.",
                characterReactionRomanUrdu = "Ali: Jab Boss 'Besprechung' kahein, to notebook tayar rakhein!",
                visualKey = WordVisualKey.OFFICE_MEETING
            ),
            LearnWordSlide(
                id = "w_feierabend",
                speaker = Speaker.ALI,
                german = "Feierabend",
                gender = WordGender.DER,
                romanUrduMeaning = "duty / kaam khatam hone ka waqt",
                exampleGerman = "Nach dem Feierabend ruhe ich mich aus.",
                exampleRomanUrdu = "Duty ke baad main aaram karta hoon.",
                characterReactionRomanUrdu = "Ali: Mera pasandeeda German lafz — Feierabend!",
                visualKey = WordVisualKey.SOFA_EVENING
            )
        ),

        // 1 Short Grammar Tip
        grammarTip = ShortGrammarTip(
            id = "tip_trennbare",
            speaker = Speaker.SARA,
            title = "Tootnay wale Verbs (Trennbare Verben)",
            oneLineIdeaRomanUrdu = "Chhota prefix (auf-, an-, ein-, aus-) alag ho kar jumle ke BILKUL AAKHIR mein chala jata hai!",
            formula = "Ich  +  stehe  +  um 7 Uhr  +  auf.",
            examples = listOf(
                GrammarExample(
                    german = "Ich stehe jeden Tag früh auf.",
                    highlightPart = "stehe ... auf",
                    romanUrdu = "Main har roz jaldi uthta hoon."
                ),
                GrammarExample(
                    german = "Die Arbeit fängt um acht Uhr an.",
                    highlightPart = "fängt ... an",
                    romanUrdu = "Kaam aath baje shuru hota hai."
                ),
                GrammarExample(
                    german = "Am Abend kaufe ich im Supermarkt ein.",
                    highlightPart = "kaufe ... ein",
                    romanUrdu = "Shaam ko main supermarket se samaan leta hoon."
                )
            ),
            commonMistakeRomanUrdu = "Ghalat: 'Ich aufstehe um 7 Uhr.'  •  Sahih: 'Ich stehe um 7 Uhr auf.'  (Ghari ka waqt = um, Din = am)"
        ),

        // Real-life Dialogue
        dialogueTitle = "Ali ka Pehla Office Din",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Guten Morgen, Sara! Ich bin heute echt müde.",
                romanUrdu = "Good morning Sara! Main aaj waqai thaka hua hoon."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Warum? Wann stehst du denn auf?",
                romanUrdu = "Kyun? Tum phir kab uthte ho?"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Mein Wecker klingelt um halb sieben. Dann dusche ich mich und frühstücke kurz.",
                romanUrdu = "Mera alarm saarhay chhe baje bajta hai. Phir main nahata hoon aur jaldi nashta karta hoon."
            ),
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Guten Morgen, Herr Ali! Schön, Sie sind pünktlich.",
                romanUrdu = "Good morning Ali sahab! Bohat acha, aap waqt par hain."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Guten Morgen, Herr Weber! Wann beginnt unsere Besprechung?",
                romanUrdu = "Good morning Herr Weber! Hamari meeting kab shuru hoti hai?"
            ),
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Um neun Uhr. Und um siebzehn Uhr ist Feierabend!",
                romanUrdu = "Nau baje. Aur paanch baje chhutti!"
            )
        ),

        // 2. PRACTICE — 7 interactive drills covering all 4 types
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "p_listen_1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                audioGerman = "Mein Wecker klingelt um halb sieben.",
                promptRomanUrdu = "Sun kar sahih matlab chunein:",
                options = listOf(
                    "Mera alarm 6:30 baje bajta hai.",
                    "Main 7:30 baje nashta karta hoon.",
                    "Meri meeting 6:00 baje hai."
                ),
                correctIndex = 0,
                explanationRomanUrdu = "'Wecker klingelt' = alarm bajta hai, aur 'halb sieben' ka matlab 6:30 hota hai (7:30 nahi!)."
            ),
            PracticeDrill.TapTheWords(
                id = "p_tap_1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Lafz dabaa kar jumla banayein: 'Main saat baje uthta hoon.'",
                targetSentenceTokens = listOf("Ich", "stehe", "um", "sieben", "Uhr", "auf"),
                wordBank = listOf("auf", "Uhr", "Ich", "sieben", "um", "stehe", "am"),
                explanationRomanUrdu = "Trennbare verb rule: 'stehe' doosri jagah aur 'auf' aakhir mein! Waqt ke saath 'um' aata hai."
            ),
            PracticeDrill.MatchingPairs(
                id = "p_match_1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Har German lafz ko uske Roman Urdu matlab se milayein:",
                pairs = listOf(
                    "der Wecker" to "alarm clock",
                    "pünktlich" to "waqt ka paband",
                    "die Besprechung" to "office meeting",
                    "der Feierabend" to "duty off waqt"
                ),
                explanationRomanUrdu = "Bohat acha! Yeh chaar alfaaz Germany ke office aur daily routine mein har roz kaam aate hain."
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "p_speak_1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Ich stehe um halb sieben auf.",
                romanUrduMeaning = "Main saarhay chhe baje uthta hoon.",
                tipRomanUrdu = "'st' ko 'sht' aur 'auf' ko saaf aur thora zor de kar bolein."
            ),
            PracticeDrill.ListenAndChoose(
                id = "p_listen_2",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Die Besprechung beginnt um neun Uhr.",
                promptRomanUrdu = "Herr Weber ne kya kaha?",
                options = listOf(
                    "Aaj chhutti hai.",
                    "Meeting nau baje shuru hoti hai.",
                    "Nashta nau baje milega."
                ),
                correctIndex = 1,
                explanationRomanUrdu = "'Die Besprechung beginnt' = meeting shuru hoti hai. 'um neun Uhr' = nau baje."
            ),
            PracticeDrill.TapTheWords(
                id = "p_tap_2",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Jumla banayein: 'Shaam ko main samaan kharidta hoon.'",
                targetSentenceTokens = listOf("Am", "Abend", "kaufe", "ich", "ein"),
                wordBank = listOf("ein", "ich", "Abend", "Am", "kaufe", "um"),
                explanationRomanUrdu = "'Am Abend' (shaam ko) shuru mein hai, is liye verb 'kaufe' doosri jagah, aur prefix 'ein' aakhir mein!"
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "p_speak_2",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.HERR_WEBER,
                targetGerman = "Schön, Sie sind pünktlich.",
                romanUrduMeaning = "Bohat acha, aap waqt par hain.",
                tipRomanUrdu = "'pünktlich' mein 'ü' ke liye hont gol rakhein."
            )
        ),

        // 3. TEST SET A (First attempt — Hören, Sprechen, Lesen, Schreiben)
        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "ta_h1",
                speaker = Speaker.ALI,
                audioGerman = "Nach dem Aufstehen dusche ich mich und frühstücke kurz.",
                promptRomanUrdu = "Hören: Ali uthne ke baad kya karta hai?",
                options = listOf(
                    "Sota hai aur TV dekhta hai",
                    "Shower leta hai aur jaldi nashta karta hai",
                    "Office se chhutti leta hai"
                ),
                correctIndex = 1,
                explanationRomanUrdu = "'dusche ich mich' = shower leta hoon, 'frühstücke kurz' = jaldi nashta karta hoon."
            ),
            ChapterTestItem.ListeningMcq(
                id = "ta_h2",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Um siebzehn Uhr ist Feierabend.",
                promptRomanUrdu = "Hören: Chhutti (Feierabend) kitne baje hoti hai?",
                options = listOf("15:00 Uhr", "17:00 Uhr (5 PM)", "19:00 Uhr"),
                correctIndex = 1,
                explanationRomanUrdu = "'siebzehn Uhr' ka matlab 17:00 yaani shaam 5 baje!"
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "ta_s1",
                speaker = Speaker.ALI,
                targetGerman = "Die Besprechung beginnt um neun Uhr.",
                romanUrduMeaning = "Meeting nau baje shuru hoti hai.",
                pronunciationTip = "Agar mic ya speech recognition fail ho to aap Retry ya bina marks khoey Skip kar sakte hain."
            ),
            ChapterTestItem.ReadingMcq(
                id = "ta_l1",
                speaker = Speaker.SARA,
                passageGerman = "Hallo Hamza! Von Montag bis Freitag stehe ich um halb sieben auf. Ich fahre mit der U-Bahn ins Büro. Am Abend kaufe ich im Supermarkt ein und ruhe mich aus.",
                promptRomanUrdu = "Lesen: Ali office kaise jata hai?",
                options = listOf("Mit dem Auto", "Mit der U-Bahn", "Zu Fuß"),
                correctIndex = 1,
                explanationRomanUrdu = "Text mein likha hai: 'Ich fahre mit der U-Bahn ins Büro.'"
            ),
            ChapterTestItem.ReadingMcq(
                id = "ta_l2",
                speaker = Speaker.SARA,
                passageGerman = "Unsere Mittagspause ist von zwölf bis halb eins. Danach arbeiten wir bis siebzehn Uhr.",
                promptRomanUrdu = "Lesen: Lunch break kitne minute ka hai?",
                options = listOf("30 Minuten", "60 Minuten", "15 Minuten"),
                correctIndex = 0,
                explanationRomanUrdu = "12:00 se 12:30 ('halb eins') tak = 30 minute."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Apne dost ko 1–2 jumlon mein batayein ke aap kab uthte hain.",
                hintRomanUrdu = "Shamil karein: 'stehe ... auf' aur 'um' (kam az kam 6 alfaaz).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("stehe"),
                    listOf("auf"),
                    listOf("um")
                ),
                minWords = 6,
                sampleAnswerGerman = "Ich stehe jeden Tag um sieben Uhr auf.",
                explanationRomanUrdu = "Trennbare verb 'stehe ... auf' aur ghari ke waqt ke saath 'um' zaroor istemal karein."
            )
        ),

        // 4. TEST SET B (Retake — completely DIFFERENT questions!)
        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "tb_h1",
                speaker = Speaker.SARA,
                audioGerman = "Am Montag fängt der Deutschkurs um halb neun an.",
                promptRomanUrdu = "Hören: German class kab shuru hoti hai?",
                options = listOf("8:00 Uhr", "8:30 Uhr", "9:30 Uhr"),
                correctIndex = 1,
                explanationRomanUrdu = "'halb neun' ka matlab 8:30 (nau bajne mein aadha ghanta baqi) hota hai."
            ),
            ChapterTestItem.ListeningMcq(
                id = "tb_h2",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Am Dienstag kaufe ich nach der Arbeit Brot und Milch ein.",
                promptRomanUrdu = "Hören: Herr Weber kaam ke baad kya kharidte hain?",
                options = listOf("Coffee aur chai", "Bread aur doodh", "Phal aur sabzi"),
                correctIndex = 1,
                explanationRomanUrdu = "'Brot und Milch' = bread aur doodh!"
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "tb_s1",
                speaker = Speaker.SARA,
                targetGerman = "Am Abend ruhe ich mich aus.",
                romanUrduMeaning = "Shaam ko main aaram karta hoon.",
                pronunciationTip = "'aus' ko aakhir mein saaf bolein."
            ),
            ChapterTestItem.ReadingMcq(
                id = "tb_l1",
                speaker = Speaker.ALI,
                passageGerman = "Mein Wecker klingelt am Wochenende nicht. Ich schlafe bis neun Uhr und frühstücke dann zusammen mit meinen Freunden.",
                promptRomanUrdu = "Lesen: Weekend par kya hota hai?",
                options = listOf(
                    "Alarm nahi bajta aur wo 9 baje tak sota hai.",
                    "Wo 6 baje office jata hai.",
                    "Wo akela nashta karta hai."
                ),
                correctIndex = 0,
                explanationRomanUrdu = "'Mein Wecker klingelt am Wochenende nicht. Ich schlafe bis neun Uhr.'"
            ),
            ChapterTestItem.ReadingMcq(
                id = "tb_l2",
                speaker = Speaker.HERR_WEBER,
                passageGerman = "Wichtige Nachricht: Die Besprechung beginnt heute nicht um neun, sondern erst um zehn Uhr im Raum vier.",
                promptRomanUrdu = "Lesen: Aaj meeting kis waqt shuru hogi?",
                options = listOf("9:00 Uhr", "10:00 Uhr", "4:00 Uhr"),
                correctIndex = 1,
                explanationRomanUrdu = "'nicht um neun, sondern erst um zehn Uhr' = 9 nahi balki 10 baje!"
            ),
            ChapterTestItem.WritingPromptItem(
                id = "tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Likhein ke aap shaam ko ya weekend par kya kharidte hain.",
                hintRomanUrdu = "Shamil karein: 'am', 'kaufe' aur 'ein' (kam az kam 6 alfaaz).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("am"),
                    listOf("kaufe"),
                    listOf("ein")
                ),
                minWords = 6,
                sampleAnswerGerman = "Am Abend kaufe ich im Supermarkt ein.",
                explanationRomanUrdu = "'einkaufen' ka prefix 'ein' aakhir mein jata hai aur 'Abend' ke saath 'am' aata hai."
            )
        ),

        // Targeted Re-Lessons (NEW examples ONLY for failed weak points!)
        reLessonsByTag = mapOf(
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                title = "Hören Quick Fix: Waqt aur Numbers",
                explanationRomanUrdu = "German mein ghari ka waqt sunte waqt 'halb' par dhyaan dein: 'halb acht' = 7:30, 'halb neun' = 8:30. Aur 'siebzehn' = 17 (5 PM).",
                newExamples = listOf(
                    GrammarExample("Der Bus fährt um halb zehn ab.", "halb zehn = 9:30", "Bus saarhay nau baje chalti hai."),
                    GrammarExample("Mein Termin ist um sechzehn Uhr.", "sechzehn = 4 PM", "Meri appointment chaar baje hai.")
                ),
                quickTipRomanUrdu = "Audio ko pehle 'Ahista' button se sunain, phir keywords pakrein."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Lesen Quick Fix: Key Signals Dhoondhna",
                explanationRomanUrdu = "Poora text ratna zaroori nahi! Sirf 'nicht...sondern' (yeh nahi balki yeh), 'von...bis' aur traffic words (U-Bahn, Bus) dhoondhein.",
                newExamples = listOf(
                    GrammarExample("Ich komme nicht heute, sondern morgen.", "sondern = balki", "Main aaj nahi balki kal aaunga."),
                    GrammarExample("Das Geschäft öffnet erst um zehn.", "erst um = sirf tab", "Dukan das baje hi khulti hai.")
                ),
                quickTipRomanUrdu = "Sawal pehle parhein, phir text mein us number ya lafz ko scan karein."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Schreiben Quick Fix: Chhota Sahih Jumla",
                explanationRomanUrdu = "Lamba mushkil jumla likhne ki zaroorat nahi! Bas yeh formula yaad rakhein: Time (Am/Um) + Verb (Pos 2) + Subject + Prefix (Ende).",
                newExamples = listOf(
                    GrammarExample("Ich rufe dich um acht Uhr an.", "rufe ... an", "Main tumhein aath baje call karta hoon."),
                    GrammarExample("Am Samstag kaufe ich Obst ein.", "Am Samstag ... ein", "Haftay ko main phal kharidta hoon.")
                ),
                quickTipRomanUrdu = "Hamesha check karein: kya 'auf / ein / an' aakhir mein hai?"
            ),
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Grammar Quick Fix: Trennbare Verben + um/am",
                explanationRomanUrdu = "Prefix hamesha aakhir mein! Aur ghari ka waqt = 'um', din / din ka hissa = 'am'.",
                newExamples = listOf(
                    GrammarExample("Der Film fängt um zwanzig Uhr an.", "fängt ... an", "Film raat 8 baje shuru hoti hai."),
                    GrammarExample("Am Freitag mache ich früher Feierabend.", "Am Freitag", "Jumme ko main jaldi duty off karta hoon.")
                ),
                quickTipRomanUrdu = "Ek shortcut: Ghari = UM, Calendar = AM."
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                title = "Vocabulary Quick Fix: Naye Alfaaz",
                explanationRomanUrdu = "Rozana routine ke lafz ek kahani ki tarah yaad rakhein — subah se shaam!",
                newExamples = listOf(
                    GrammarExample("Der Termin beginnt pünktlich.", "pünktlich", "Appointment exact time par shuru hoti hai."),
                    GrammarExample("Nach dem Feierabend bin ich frei.", "Feierabend", "Duty khatam hone ke baad main free hoon.")
                ),
                quickTipRomanUrdu = "Har noun uske article (der/die/das) ke saath yaad karein."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.HERR_WEBER,
                title = "Sprechen Quick Fix: Saaf Awaz & Rhythm",
                explanationRomanUrdu = "Jaldi bolne ki zaroorat nahi! Har lafz ko aahista aur saaf bolein, khaas kar umlauts (ü, ö, ä) aur aakhri prefix.",
                newExamples = listOf(
                    GrammarExample("Ich mache um acht Uhr Frühstück.", "Frühstück (ü)", "Main aath baje nashta karta hoon."),
                    GrammarExample("Wir sehen uns pünktlich im Büro.", "pünktlich (ü)", "Hum exact time par office mein milte hain.")
                ),
                quickTipRomanUrdu = "Pehle 'Ahista Sunain' dabayein aur phir usi rhythm mein dohrayein."
            )
        )
    )
}
