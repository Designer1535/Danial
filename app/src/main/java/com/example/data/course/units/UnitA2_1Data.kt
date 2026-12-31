package com.example.data.course.units

import com.example.data.course.CefrLevel
import com.example.data.course.DialogueLine
import com.example.data.course.GrammarCard
import com.example.data.course.GrammarExample
import com.example.data.course.QuizQuestion
import com.example.data.course.ReadingContent
import com.example.data.course.Speaker
import com.example.data.course.SpeakingPrompt
import com.example.data.course.UnitLessonContent
import com.example.data.course.UnitSummary
import com.example.data.course.VocabWord
import com.example.data.course.WordGender
import com.example.data.course.WritingTask

object UnitA2_1Data {
    val content: UnitLessonContent = UnitLessonContent(
        summary = UnitSummary(
            id = "A2_1",
            code = "A2-1",
            level = CefrLevel.A2,
            titleGerman = "Alltag & Tagesablauf",
            subtitleRomanUrdu = "Apna din, waqt, office ki routine aur subah ki tayari",
            grammarFocus = "Trennbare Verben • Reflexivverben • um/am/von...bis",
            estimatedMinutes = 35,
            isBuiltInCurrentPhase = true
        ),
        introSpeaker = Speaker.SARA,
        introMessageRomanUrdu = "Willkommen zu A2! Is unit mein hum seekhenge ke apna poora din — subah uthne se lekar raat ko sone tak — saaf aur natural German mein kaise batate hain. Ali aaj pehli baar Herr Weber ke office mein time par pahunchne ki koshish kar raha hai!",
        vocab = listOf(
            VocabWord(
                id = "a2_1_aufstehen",
                german = "aufstehen",
                partOfSpeech = "Verb (trennbar)",
                romanUrduMeaning = "utthna / neend se jaagna",
                exampleGerman = "Ich stehe jeden Tag um halb sieben auf.",
                exampleRomanUrdu = "Main rozana saarhay chhe baje uthta hoon.",
                tipRomanUrdu = "'auf-' alag ho kar jumle ke aakhir mein chala jata hai."
            ),
            VocabWord(
                id = "a2_1_wecker",
                german = "Wecker",
                gender = WordGender.DER,
                plural = "die Wecker",
                partOfSpeech = "Nomen",
                romanUrduMeaning = "alarm clock",
                exampleGerman = "Mein Wecker klingelt um sechs Uhr.",
                exampleRomanUrdu = "Mera alarm chhe baje bajta hai."
            ),
            VocabWord(
                id = "a2_1_fruehstuecken",
                german = "frühstücken",
                partOfSpeech = "Verb",
                romanUrduMeaning = "nashta karna",
                exampleGerman = "Am Wochenende frühstücke ich mit meinen Freunden.",
                exampleRomanUrdu = "Weekend par main doston ke saath nashta karta hoon."
            ),
            VocabWord(
                id = "a2_1_duschen",
                german = "sich duschen",
                partOfSpeech = "Verb (reflexiv)",
                romanUrduMeaning = "naha lena / shower lena",
                exampleGerman = "Nach dem Aufstehen dusche ich mich kurz.",
                exampleRomanUrdu = "Uthne ke baad main jaldi se shower leta hoon."
            ),
            VocabWord(
                id = "a2_1_anziehen",
                german = "sich anziehen",
                partOfSpeech = "Verb (trennbar + reflexiv)",
                romanUrduMeaning = "kapray pehnna",
                exampleGerman = "Ali zieht sich schnell für die Arbeit an.",
                exampleRomanUrdu = "Ali kaam ke liye jaldi kapray pehnta hai."
            ),
            VocabWord(
                id = "a2_1_puenktlich",
                german = "pünktlich",
                partOfSpeech = "Adjektiv",
                romanUrduMeaning = "waqt ka paband / exact time par",
                exampleGerman = "In Deutschland ist Pünktlichkeit sehr wichtig.",
                exampleRomanUrdu = "Germany mein waqt ki pabandi bohat zaroori hai.",
                tipRomanUrdu = "Herr Weber ko 'pünktlich sein' bohat pasand hai!"
            ),
            VocabWord(
                id = "a2_1_besprechung",
                german = "Besprechung",
                gender = WordGender.DIE,
                plural = "die Besprechungen",
                partOfSpeech = "Nomen",
                romanUrduMeaning = "office meeting / guftagu",
                exampleGerman = "Die Besprechung beginnt um neun Uhr.",
                exampleRomanUrdu = "Meeting nau baje shuru hoti hai."
            ),
            VocabWord(
                id = "a2_1_feierabend",
                german = "Feierabend",
                gender = WordGender.DER,
                plural = "die Feierabende",
                partOfSpeech = "Nomen",
                romanUrduMeaning = "duty khatam hone ka waqt",
                exampleGerman = "Nach dem Feierabend gehe ich ins Fitnessstudio.",
                exampleRomanUrdu = "Office khatam hone ke baad main gym jata hoon."
            ),
            VocabWord(
                id = "a2_1_einkaufen",
                german = "einkaufen",
                partOfSpeech = "Verb (trennbar)",
                romanUrduMeaning = "kharidari karna (grocery waghera)",
                exampleGerman = "Am Abend kaufe ich im Supermarkt ein.",
                exampleRomanUrdu = "Shaam ko main supermarket se samaan kharidta hoon."
            ),
            VocabWord(
                id = "a2_1_alltag",
                german = "Alltag",
                gender = WordGender.DER,
                plural = "—",
                partOfSpeech = "Nomen",
                romanUrduMeaning = "rozmarra ki zindagi / daily life",
                exampleGerman = "Mein Alltag in Berlin ist jetzt ganz normal.",
                exampleRomanUrdu = "Berlin mein meri rozmarra zindagi ab normal hai."
            ),
            VocabWord(
                id = "a2_1_mittagspause",
                german = "Mittagspause",
                gender = WordGender.DIE,
                plural = "die Mittagspausen",
                partOfSpeech = "Nomen",
                romanUrduMeaning = "dopehar ka lunch break",
                exampleGerman = "Unsere Mittagspause ist von zwölf bis halb eins.",
                exampleRomanUrdu = "Hamara lunch break barah se saarhay barah baje tak hai."
            ),
            VocabWord(
                id = "a2_1_ausruhen",
                german = "sich ausruhen",
                partOfSpeech = "Verb (trennbar + reflexiv)",
                romanUrduMeaning = "aaram karna",
                exampleGerman = "Nach der Arbeit ruhe ich mich auf dem Sofa aus.",
                exampleRomanUrdu = "Kaam ke baad main sofa par aaram karta hoon."
            )
        ),
        grammarCards = listOf(
            GrammarCard(
                id = "g_trennbare",
                title = "1. Trennbare Verben (Tootnay wale Verbs)",
                summaryRomanUrdu = "Kuch German verbs ke shuru mein ek chhota prefix (auf-, an-, ein-, aus-, mit-) hota hai. Present tense (Präsens) mein yeh prefix alag ho kar jumle ke BILKUL AAKHIR mein jata hai!",
                ruleFormula = "Subjekt + Hauptverb (Pos 2) + ... + Prefix (Ende)",
                tableRows = listOf(
                    "aufstehen (utthna)" to "Ich stehe um 7 Uhr auf.",
                    "einkaufen (kharidari)" to "Wir kaufen heute Abend ein.",
                    "anfangen (shuru karna)" to "Der Kurs fängt um 9 Uhr an.",
                    "ausruhen (aaram karna)" to "Er ruht sich zu Hause aus."
                ),
                examples = listOf(
                    GrammarExample(
                        german = "Ali steht jeden Morgen früh auf.",
                        highlightPart = "steht ... auf",
                        romanUrdu = "Ali har subah jaldi uthta hai."
                    ),
                    GrammarExample(
                        german = "Ich rufe dich nach dem Feierabend an.",
                        highlightPart = "rufe ... an",
                        romanUrdu = "Main tumhein office khatam hone ke baad call karta hoon."
                    )
                ),
                commonMistakeRomanUrdu = "Ghalat: 'Ich aufstehe um 7 Uhr.' — Sahih: 'Ich stehe um 7 Uhr auf.' Hamesha prefix ko aakhir mein bhejna hai.",
                teacherNoteRomanUrdu = "Sara ki Tip: Yaad rakhein ke bolte waqt prefix par thora zor (stress) aata hai: AUF-stehen, EIN-kaufen, AN-fangen."
            ),
            GrammarCard(
                id = "g_reflexiv",
                title = "2. Reflexivverben (Apne aap par kaam)",
                summaryRomanUrdu = "Jab kaam khud apne upar ho (jaise nahaana, kapray pehnna, tayar hona), to German mein verb ke saath reflexiv pronoun (mich/dich/sich) lagana zaroori hai.",
                ruleFormula = "ich → mich • du → dich • er/sie/es/Sie → sich • wir → uns",
                tableRows = listOf(
                    "ich" to "Ich dusche mich jeden Morgen.",
                    "du" to "Du ziehst dich schnell an.",
                    "er / sie / es" to "Er beeilt sich sehr.",
                    "wir / ihr" to "Wir treffen uns um 18 Uhr.",
                    "sie / Sie" to "Sie setzen sich bitte hin."
                ),
                examples = listOf(
                    GrammarExample(
                        german = "Ich muss mich beeilen, der Bus kommt!",
                        highlightPart = "mich beeilen",
                        romanUrdu = "Mujhe jaldi karni chahiye, bus aa rahi hai!"
                    ),
                    GrammarExample(
                        german = "Nach der Arbeit ruhe ich mich aus.",
                        highlightPart = "mich ... aus",
                        romanUrdu = "Kaam ke baad main aaram karta hoon."
                    )
                ),
                commonMistakeRomanUrdu = "Urdu mein hum 'main nahata hoon' bolte hain, lekin German mein sirf 'Ich dusche' bhi chalta hai, jabke 'sich anziehen' aur 'sich beeilen' ke saath mich/dich/sich lagana MUST hai.",
                teacherNoteRomanUrdu = "Sara ki Tip: Modalverb (müssen/können) ho to 'mich' Pos 3 par rehta hai aur verb aakhir mein chala jata hai."
            ),
            GrammarCard(
                id = "g_zeit",
                title = "3. Zeitangaben (um, am, von...bis)",
                summaryRomanUrdu = "Waqt aur din batane ke liye teen chhotay prepositions hamesha kaam aate hain. Ek baar pakka yaad kar lein — Goethe B1 tak har exam mein aate hain!",
                ruleFormula = "um + Uhrzeit • am + Tag/Tageszeit • von ... bis ...",
                tableRows = listOf(
                    "um (exact waqt)" to "um 8 Uhr • um halb neun",
                    "am (din / hissa)" to "am Montag • am Morgen • am Wochenende",
                    "in der (sirf raat)" to "in der Nacht",
                    "von ... bis ..." to "von 9 bis 17 Uhr"
                ),
                examples = listOf(
                    GrammarExample(
                        german = "Am Montag fange ich um acht Uhr an.",
                        highlightPart = "Am Montag ... um acht Uhr",
                        romanUrdu = "Peer ko main aath baje shuru karta hoon."
                    ),
                    GrammarExample(
                        german = "Das Büro ist von neun bis fünf geöffnet.",
                        highlightPart = "von neun bis fünf",
                        romanUrdu = "Office nau se paanch baje tak khula hai."
                    )
                ),
                commonMistakeRomanUrdu = "Ghalat: 'am 8 Uhr' ya 'um Montag'. Yaad rakhein: ghari ka waqt = UM, calendar ka din = AM.",
                teacherNoteRomanUrdu = "Sara ki Tip: 'halb acht' ka matlab 8:30 NAHI hota — iska matlab 7:30 (aath bajne mein aadha ghanta baqi) hota hai!"
            )
        ),
        dialogueTitle = "Ali ka Pehla Subah ka Office Din",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Guten Morgen, Sara! Ich bin heute total müde.",
                romanUrdu = "Good morning Sara! Main aaj bohat thaka hua hoon."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Guten Morgen, Ali! Warum denn? Wann stehst du normalerweise auf?",
                romanUrdu = "Good morning Ali! Kyun? Tum aam taur par kab uthte ho?"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Mein Wecker klingelt um halb sieben. Dann dusche ich mich und ziehe mich schnell an.",
                romanUrdu = "Mera alarm saarhay chhe baje bajta hai. Phir main nahata hoon aur jaldi kapray pehnta hoon."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Und frühstückst du vor der Arbeit?",
                romanUrdu = "Aur kya tum kaam se pehle nashta karte ho?"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Ja, aber nur einen Kaffee und ein Brötchen. Um acht Uhr fängt meine Arbeit an.",
                romanUrdu = "Haan, lekin sirf ek coffee aur bread roll. Aath baje mera kaam shuru hota hai."
            ),
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Guten Morgen, Herr Ali! Schön, Sie sind pünktlich. Unsere Besprechung beginnt um neun Uhr.",
                romanUrdu = "Good morning Ali sahab! Bohat acha, aap waqt par hain. Hamari meeting nau baje shuru hoti hai."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Vielen Dank, Herr Weber! Ich bin bereit. Wann haben wir Mittagspause?",
                romanUrdu = "Bohat shukriya Herr Weber! Main tayar hoon. Hamara lunch break kab hai?"
            ),
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Von zwölf bis halb eins. Und um siebzehn Uhr ist Feierabend!",
                romanUrdu = "Barah se saarhay barah baje tak. Aur paanch baje chhutti!"
            )
        ),
        hoerenQuestions = listOf(
            QuizQuestion(
                id = "h_q1",
                sectionLabel = "Hören",
                promptRomanUrdu = "Ali ka alarm subah kitne baje bajta hai?",
                options = listOf("6:00 Uhr (sechs Uhr)", "6:30 Uhr (halb sieben)", "7:30 Uhr (halb acht)", "8:00 Uhr (acht Uhr)"),
                correctIndex = 1,
                explanationRomanUrdu = "Ali ne kaha: 'Mein Wecker klingelt um halb sieben.' German mein 'halb sieben' ka matlab 6:30 hota hai.",
                audioTextGerman = "Mein Wecker klingelt um halb sieben."
            ),
            QuizQuestion(
                id = "h_q2",
                sectionLabel = "Hören",
                promptRomanUrdu = "Ali nashte mein kya leta hai?",
                options = listOf("Tee und Eier", "Nur Wasser", "Kaffee und ein Brötchen", "Saft und Käse"),
                correctIndex = 2,
                explanationRomanUrdu = "Usne kaha: 'nur einen Kaffee und ein Brötchen' — sirf ek coffee aur ek bread roll.",
                audioTextGerman = "Ja, aber nur einen Kaffee und ein Brötchen."
            ),
            QuizQuestion(
                id = "h_q3",
                sectionLabel = "Hören",
                promptRomanUrdu = "Office ki meeting (Besprechung) kab shuru hoti hai?",
                options = listOf("8:00 Uhr", "9:00 Uhr", "12:00 Uhr", "17:00 Uhr"),
                correctIndex = 1,
                explanationRomanUrdu = "Herr Weber ne bataya: 'Unsere Besprechung beginnt um neun Uhr.'",
                audioTextGerman = "Unsere Besprechung beginnt um neun Uhr."
            ),
            QuizQuestion(
                id = "h_q4",
                sectionLabel = "Hören",
                promptRomanUrdu = "Mittagspause (lunch break) kitni der ka hai?",
                options = listOf("15 Minuten", "30 Minuten (12:00–12:30)", "45 Minuten", "60 Minuten (12:00–13:00)"),
                correctIndex = 1,
                explanationRomanUrdu = "'Von zwölf bis halb eins' ka matlab 12:00 se 12:30 tak — yani 30 minute!",
                audioTextGerman = "Von zwölf bis halb eins. Und um siebzehn Uhr ist Feierabend!"
            )
        ),
        speakingPrompts = listOf(
            SpeakingPrompt(
                id = "sp_1",
                speaker = Speaker.ALI,
                targetGerman = "Ich stehe jeden Tag um halb sieben auf.",
                romanUrduMeaning = "Main rozana saarhay chhe baje uthta hoon.",
                pronunciationTip = "'auf' ko saaf aur thora uncha bolein. 'stehe' mein 'st' ko 'sht' ki tarah bolein."
            ),
            SpeakingPrompt(
                id = "sp_2",
                speaker = Speaker.ALI,
                targetGerman = "Nach dem Aufstehen dusche ich mich schnell.",
                romanUrduMeaning = "Uthne ke baad main jaldi se shower leta hoon.",
                pronunciationTip = "'dusche' mein 'sch' bilkul 'sh' jaisa bola jata hai."
            ),
            SpeakingPrompt(
                id = "sp_3",
                speaker = Speaker.HERR_WEBER,
                targetGerman = "Die Besprechung beginnt pünktlich um neun Uhr.",
                romanUrduMeaning = "Meeting exact nau baje shuru hoti hai.",
                pronunciationTip = "'pünktlich' mein 'ü' ke liye hont gol (round) karke 'i' bolein."
            ),
            SpeakingPrompt(
                id = "sp_4",
                speaker = Speaker.SARA,
                targetGerman = "Am Abend kaufe ich im Supermarkt ein.",
                romanUrduMeaning = "Shaam ko main supermarket se samaan kharidta hoon.",
                pronunciationTip = "'ein' ko aakhir mein halka pause de kar bolein."
            ),
            SpeakingPrompt(
                id = "sp_5",
                speaker = Speaker.ALI,
                targetGerman = "Nach dem Feierabend ruhe ich mich aus.",
                romanUrduMeaning = "Office khatam hone ke baad main aaram karta hoon.",
                pronunciationTip = "'Feierabend' = Fai-er-aa-bent. Aakhir ka 'd' halka 't' lagta hai."
            )
        ),
        reading = ReadingContent(
            title = "Eine E-Mail von Ali aus Berlin",
            authorLabel = "Von: Ali • An: Hamza (in Lahore)",
            paragraphsGerman = listOf(
                "Lieber Hamza,",
                "wie geht es dir? Mein Alltag in Berlin ist jetzt viel besser als am Anfang. Von Montag bis Freitag stehe ich um halb sieben auf. Zuerst dusche ich mich, dann ziehe ich mich an und trinke einen starken Kaffee.",
                "Meine Arbeit bei Herr Weber fängt um acht Uhr an. Ich fahre mit der U-Bahn ins Büro und bin immer pünktlich. Die Mittagspause ist von zwölf bis halb eins. Meistens esse ich mit einer Kollegin in der Kantine.",
                "Um siebzehn Uhr habe ich Feierabend. Am Dienstag und Donnerstag gehe ich danach ins Fitnessstudio. Am Abend kaufe ich kurz ein, koche etwas Einfaches und ruhe mich auf dem Sofa aus. Am Wochenende schlafe ich lange und lerne Deutsch mit Sara!",
                "Viele Grüße, dein Ali"
            ),
            glossary = listOf(
                "viel besser als" to "se bohat behtar",
                "mit der U-Bahn" to "underground metro train se",
                "meistens" to "zyada tar",
                "Kollegin" to "female coworker",
                "Kantine" to "office canteen",
                "etwas Einfaches" to "kuch aasan sa khana"
            ),
            questions = listOf(
                QuizQuestion(
                    id = "l_q1",
                    sectionLabel = "Lesen",
                    promptRomanUrdu = "Ali office kaise jata hai?",
                    options = listOf("Mit dem Auto", "Mit dem Fahrrad", "Mit der U-Bahn", "Zu Fuß"),
                    correctIndex = 2,
                    explanationRomanUrdu = "Email mein likha hai: 'Ich fahre mit der U-Bahn ins Büro.'"
                ),
                QuizQuestion(
                    id = "l_q2",
                    sectionLabel = "Lesen",
                    promptRomanUrdu = "Ali gym (Fitnessstudio) kin dinon mein jata hai?",
                    options = listOf("Montag und Mittwoch", "Dienstag und Donnerstag", "Freitag und Samstag", "Jeden Tag"),
                    correctIndex = 1,
                    explanationRomanUrdu = "'Am Dienstag und Donnerstag gehe ich danach ins Fitnessstudio.'"
                ),
                QuizQuestion(
                    id = "l_q3",
                    sectionLabel = "Lesen",
                    promptRomanUrdu = "Ali weekend par kya karta hai?",
                    options = listOf("Er arbeitet im Büro.", "Er fliegt nach Lahore.", "Er schläft lange und lernt Deutsch.", "Er geht zur Besprechung."),
                    correctIndex = 2,
                    explanationRomanUrdu = "Aakhri jumla dekhein: 'Am Wochenende schlafe ich lange und lerne Deutsch mit Sara!'"
                ),
                QuizQuestion(
                    id = "l_q4",
                    sectionLabel = "Lesen",
                    promptRomanUrdu = "Is email ke mutabiq kya baat SAHIH hai?",
                    options = listOf(
                        "Ali kommt oft zu spät.",
                        "Ali kocht abends etwas Einfaches.",
                        "Ali hat samstags Arbeit.",
                        "Ali isst mittags allein zu Hause."
                    ),
                    correctIndex = 1,
                    explanationRomanUrdu = "Text mein hai: 'Am Abend kaufe ich kurz ein, koche etwas Einfaches...'"
                )
            )
        ),
        writing = WritingTask(
            title = "Apna Tagesablauf Likhein (Short Message)",
            scenarioRomanUrdu = "Aapke naye German dost ko janna hai ke aapka aam din kaisa guzarta hai. Ek chhota sa paragraph (kam az kam 25 alfaaz) German mein likhein.",
            requirementsRomanUrdu = listOf(
                "Batayein aap kab uthte hain (trennbares Verb: stehe ... auf)",
                "Subah ka ek kaam (e.g., dusche mich / frühstücke)",
                "Kaam ya study kab shuru hota hai (um ... Uhr)",
                "Shaam ya weekend ko kya karte hain (am Abend / am Wochenende)"
            ),
            requiredKeywords = listOf("stehe", "auf", "um", "am"),
            minWords = 25,
            modelAnswerGerman = "Hallo! Von Montag bis Freitag stehe ich um sieben Uhr auf. Zuerst dusche ich mich und frühstücke einen Kaffee. Um neun Uhr fängt meine Arbeit an. Nach dem Feierabend kaufe ich im Supermarkt ein. Am Abend lerne ich Deutsch und ruhe mich auf dem Sofa aus. Am Wochenende treffe ich meine Freunde.",
            modelAnswerRomanUrdu = "Hello! Peer se jumma tak main saat baje uthta hoon. Pehle main shower leta hoon aur ek coffee ke saath nashta karta hoon. Nau baje mera kaam shuru hota hai. Duty ke baad main supermarket se samaan leta hoon. Shaam ko main German seekhta hoon aur sofa par aaram karta hoon. Weekend par main doston se milta hoon."
        ),
        unitTestQuestions = listOf(
            QuizQuestion(
                id = "t_1",
                sectionLabel = "Grammatik",
                promptRomanUrdu = "Sahih jumla chunein ('aufstehen'):",
                options = listOf(
                    "Ich aufstehe um sieben Uhr.",
                    "Ich stehe um sieben Uhr auf.",
                    "Ich stehe auf um sieben Uhr.",
                    "Auf ich stehe um sieben Uhr."
                ),
                correctIndex = 1,
                explanationRomanUrdu = "Trennbare verb mein 'auf' alag ho kar jumle ke aakhir mein jata hai."
            ),
            QuizQuestion(
                id = "t_2",
                sectionLabel = "Wortschatz",
                promptRomanUrdu = "'Feierabend' ka kya matlab hai?",
                options = listOf("Subah ka alarm", "Office lunch break", "Duty / kaam khatam hone ka waqt", "Weekend chhutti"),
                correctIndex = 2,
                explanationRomanUrdu = "Der Feierabend = kaam ke baad aaram ka waqt / duty off time."
            ),
            QuizQuestion(
                id = "t_3",
                sectionLabel = "Grammatik",
                promptRomanUrdu = "Khali jagah bharain: 'Ich dusche ___ jeden Morgen.'",
                options = listOf("dich", "sich", "mich", "uns"),
                correctIndex = 2,
                explanationRomanUrdu = "'ich' ke saath reflexiv pronoun hamesha 'mich' aata hai."
            ),
            QuizQuestion(
                id = "t_4",
                sectionLabel = "Grammatik",
                promptRomanUrdu = "Khali jagah bharain: 'Die Besprechung beginnt ___ neun Uhr.'",
                options = listOf("am", "im", "um", "zu"),
                correctIndex = 2,
                explanationRomanUrdu = "Exact ghari ke waqt ke saath hamesha 'um' lagta hai."
            ),
            QuizQuestion(
                id = "t_5",
                sectionLabel = "Grammatik",
                promptRomanUrdu = "Khali jagah bharain: '___ Montag lerne ich Deutsch.'",
                options = listOf("Um", "Am", "Von", "Auf"),
                correctIndex = 1,
                explanationRomanUrdu = "Haftay ke dinon (Montag, Dienstag...) ke saath 'am' aata hai."
            ),
            QuizQuestion(
                id = "t_6",
                sectionLabel = "Wortschatz",
                promptRomanUrdu = "'halb acht' ka kya sahi waqt hai?",
                options = listOf("8:30", "7:30", "8:15", "7:45"),
                correctIndex = 1,
                explanationRomanUrdu = "German mein 'halb acht' = aath bajne mein aadha ghanta baqi = 7:30!"
            ),
            QuizQuestion(
                id = "t_7",
                sectionLabel = "Wortschatz",
                promptRomanUrdu = "'die Besprechung' ka sahi Urdu/Roman Urdu matlab?",
                options = listOf("Alarm clock", "Meeting", "Supermarket", "Shower"),
                correctIndex = 1,
                explanationRomanUrdu = "Die Besprechung = office meeting / guftagu."
            ),
            QuizQuestion(
                id = "t_8",
                sectionLabel = "Grammatik",
                promptRomanUrdu = "Sahih form lagayein: 'Wir kaufen heute Abend ___.'",
                options = listOf("auf", "an", "ein", "aus"),
                correctIndex = 2,
                explanationRomanUrdu = "'einkaufen' (kharidari karna) ka prefix 'ein' hai."
            ),
            QuizQuestion(
                id = "t_9",
                sectionLabel = "Grammatik",
                promptRomanUrdu = "Herr Weber ko izzat se (Sie) kya kahenge?",
                options = listOf(
                    "Bitte setzen Sie mich!",
                    "Bitte setzen Sie dich!",
                    "Bitte setzen Sie sich!",
                    "Bitte setzen Sie uns!"
                ),
                correctIndex = 2,
                explanationRomanUrdu = "Formal 'Sie' ke saath reflexiv pronoun 'sich' lagta hai."
            ),
            QuizQuestion(
                id = "t_10",
                sectionLabel = "Hören",
                promptRomanUrdu = "Yeh jumla sun kar matlab batayein:",
                options = listOf(
                    "Main subah jaldi kaam shuru karta hoon.",
                    "Main duty ke baad sofa par aaram karta hoon.",
                    "Main raat ko office mein sota hoon.",
                    "Main doston ke saath nashta karta hoon."
                ),
                correctIndex = 1,
                explanationRomanUrdu = "'Nach dem Feierabend ruhe ich mich auf dem Sofa aus' = kaam ke baad main sofa par aaram karta hoon.",
                audioTextGerman = "Nach dem Feierabend ruhe ich mich auf dem Sofa aus."
            )
        )
    )
}
