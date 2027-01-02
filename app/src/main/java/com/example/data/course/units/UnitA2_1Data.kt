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
            subtitleRomanUrdu = "Your day, telling time, office routine, and morning prep",
            grammarFocus = "Separable Verbs • Reflexive Verbs • um/am/von...bis",
            estimatedMinutes = 35,
            isBuiltInCurrentPhase = true
        ),
        introSpeaker = Speaker.SARA,
        introMessageRomanUrdu = "Willkommen zu A2! In this unit, we learn how to describe your whole day — from waking up to going to sleep — in clear, natural German. Today Ali is trying to arrive on time at Mr. Weber's office for the first time!",
        vocab = listOf(
            VocabWord(
                id = "a2_1_aufstehen",
                german = "aufstehen",
                partOfSpeech = "Verb (trennbar)",
                romanUrduMeaning = "to wake up / get up",
                exampleGerman = "Ich stehe jeden Tag um halb sieben auf.",
                exampleRomanUrdu = "I get up every day at half past six.",
                tipRomanUrdu = "'auf-' splits off and moves to the end of the sentence."
            ),
            VocabWord(
                id = "a2_1_wecker",
                german = "Wecker",
                gender = WordGender.DER,
                plural = "die Wecker",
                partOfSpeech = "Nomen",
                romanUrduMeaning = "alarm clock",
                exampleGerman = "Mein Wecker klingelt um sechs Uhr.",
                exampleRomanUrdu = "My alarm rings at six o'clock."
            ),
            VocabWord(
                id = "a2_1_fruehstuecken",
                german = "frühstücken",
                partOfSpeech = "Verb",
                romanUrduMeaning = "to eat breakfast",
                exampleGerman = "Am Wochenende frühstücke ich mit meinen Freunden.",
                exampleRomanUrdu = "On the weekend I eat breakfast with my friends."
            ),
            VocabWord(
                id = "a2_1_duschen",
                german = "sich duschen",
                partOfSpeech = "Verb (reflexiv)",
                romanUrduMeaning = "to take a shower",
                exampleGerman = "Nach dem Aufstehen dusche ich mich kurz.",
                exampleRomanUrdu = "After getting up I take a quick shower."
            ),
            VocabWord(
                id = "a2_1_anziehen",
                german = "sich anziehen",
                partOfSpeech = "Verb (trennbar + reflexiv)",
                romanUrduMeaning = "to get dressed",
                exampleGerman = "Ali zieht sich schnell für die Arbeit an.",
                exampleRomanUrdu = "Ali quickly gets dressed for work."
            ),
            VocabWord(
                id = "a2_1_puenktlich",
                german = "pünktlich",
                partOfSpeech = "Adjektiv",
                romanUrduMeaning = "punctual / on time",
                exampleGerman = "In Deutschland ist Pünktlichkeit sehr wichtig.",
                exampleRomanUrdu = "In Germany, punctuality is very important.",
                tipRomanUrdu = "Mr. Weber really loves when people are on time!"
            ),
            VocabWord(
                id = "a2_1_besprechung",
                german = "Besprechung",
                gender = WordGender.DIE,
                plural = "die Besprechungen",
                partOfSpeech = "Nomen",
                romanUrduMeaning = "office meeting",
                exampleGerman = "Die Besprechung beginnt um neun Uhr.",
                exampleRomanUrdu = "The meeting starts at nine o'clock."
            ),
            VocabWord(
                id = "a2_1_feierabend",
                german = "Feierabend",
                gender = WordGender.DER,
                plural = "die Feierabende",
                partOfSpeech = "Nomen",
                romanUrduMeaning = "end of the workday",
                exampleGerman = "Nach dem Feierabend gehe ich ins Fitnessstudio.",
                exampleRomanUrdu = "After work ends I go to the gym."
            ),
            VocabWord(
                id = "a2_1_einkaufen",
                german = "einkaufen",
                partOfSpeech = "Verb (trennbar)",
                romanUrduMeaning = "to shop (groceries, etc.)",
                exampleGerman = "Am Abend kaufe ich im Supermarkt ein.",
                exampleRomanUrdu = "In the evening I shop at the supermarket."
            ),
            VocabWord(
                id = "a2_1_alltag",
                german = "Alltag",
                gender = WordGender.DER,
                plural = "—",
                partOfSpeech = "Nomen",
                romanUrduMeaning = "daily life / everyday routine",
                exampleGerman = "Mein Alltag in Berlin ist jetzt ganz normal.",
                exampleRomanUrdu = "My daily life in Berlin is completely normal now."
            ),
            VocabWord(
                id = "a2_1_mittagspause",
                german = "Mittagspause",
                gender = WordGender.DIE,
                plural = "die Mittagspausen",
                partOfSpeech = "Nomen",
                romanUrduMeaning = "lunch break",
                exampleGerman = "Unsere Mittagspause ist von zwölf bis halb eins.",
                exampleRomanUrdu = "Our lunch break is from twelve to twelve-thirty."
            ),
            VocabWord(
                id = "a2_1_ausruhen",
                german = "sich ausruhen",
                partOfSpeech = "Verb (trennbar + reflexiv)",
                romanUrduMeaning = "to rest / relax",
                exampleGerman = "Nach der Arbeit ruhe ich mich auf dem Sofa aus.",
                exampleRomanUrdu = "After work I relax on the sofa."
            )
        ),
        grammarCards = listOf(
            GrammarCard(
                id = "g_trennbare",
                title = "1. Separable Verbs (Trennbare Verben)",
                summaryRomanUrdu = "Some German verbs start with a short prefix (auf-, an-, ein-, aus-, mit-). In the present tense (Präsens), this prefix splits off and goes to the VERY END of the sentence!",
                ruleFormula = "Subject + Main Verb (Pos 2) + ... + Prefix (End)",
                tableRows = listOf(
                    "aufstehen (get up)" to "Ich stehe um 7 Uhr auf.",
                    "einkaufen (shop)" to "Wir kaufen heute Abend ein.",
                    "anfangen (start)" to "Der Kurs fängt um 9 Uhr an.",
                    "ausruhen (relax)" to "Er ruht sich zu Hause aus."
                ),
                examples = listOf(
                    GrammarExample(
                        german = "Ali steht jeden Morgen früh auf.",
                        highlightPart = "steht ... auf",
                        romanUrdu = "Ali gets up early every morning."
                    ),
                    GrammarExample(
                        german = "Ich rufe dich nach dem Feierabend an.",
                        highlightPart = "rufe ... an",
                        romanUrdu = "I will call you after work."
                    )
                ),
                commonMistakeRomanUrdu = "Wrong: 'Ich aufstehe um 7 Uhr.' — Right: 'Ich stehe um 7 Uhr auf.' Always send the prefix to the end.",
                teacherNoteRomanUrdu = "Sara's Tip: Remember to stress the prefix when speaking: AUF-stehen, EIN-kaufen, AN-fangen."
            ),
            GrammarCard(
                id = "g_reflexiv",
                title = "2. Reflexive Verbs (Reflexivverben)",
                summaryRomanUrdu = "When an action happens to yourself (showering, getting dressed, hurrying), German pairs the verb with a reflexive pronoun (mich/dich/sich).",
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
                        romanUrdu = "I have to hurry, the bus is coming!"
                    ),
                    GrammarExample(
                        german = "Nach der Arbeit ruhe ich mich aus.",
                        highlightPart = "mich ... aus",
                        romanUrdu = "After work I relax."
                    )
                ),
                commonMistakeRomanUrdu = "'Ich dusche' works without 'mich', but 'sich anziehen' and 'sich beeilen' MUST include mich/dich/sich.",
                teacherNoteRomanUrdu = "Sara's Tip: With a modal verb (müssen/können), 'mich' stays in position 3 and the main verb goes to the end."
            ),
            GrammarCard(
                id = "g_zeit",
                title = "3. Time Expressions (um, am, von...bis)",
                summaryRomanUrdu = "These three short prepositions are essential for dates and times. Master them once — they appear in every exam through Goethe B1!",
                ruleFormula = "um + clock time • am + day/part of day • von ... bis ...",
                tableRows = listOf(
                    "um (exact time)" to "um 8 Uhr • um halb neun",
                    "am (day / part of day)" to "am Montag • am Morgen • am Wochenende",
                    "in der (only night)" to "in der Nacht",
                    "von ... bis ..." to "von 9 bis 17 Uhr"
                ),
                examples = listOf(
                    GrammarExample(
                        german = "Am Montag fange ich um acht Uhr an.",
                        highlightPart = "Am Montag ... um acht Uhr",
                        romanUrdu = "On Monday I start at eight o'clock."
                    ),
                    GrammarExample(
                        german = "Das Büro ist von neun bis fünf geöffnet.",
                        highlightPart = "von neun bis fünf",
                        romanUrdu = "The office is open from nine to five."
                    )
                ),
                commonMistakeRomanUrdu = "Wrong: 'am 8 Uhr' or 'um Montag'. Remember: clock time = UM, calendar day = AM.",
                teacherNoteRomanUrdu = "Sara's Tip: 'halb acht' does NOT mean 8:30 — it means 7:30 (half an hour before eight)!"
            )
        ),
        dialogueTitle = "Ali's First Morning at the Office",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Guten Morgen, Sara! Ich bin heute total müde.",
                romanUrdu = "Good morning, Sara! I am totally tired today."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Guten Morgen, Ali! Warum denn? Wann stehst du normalerweise auf?",
                romanUrdu = "Good morning, Ali! Why? When do you usually wake up?"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Mein Wecker klingelt um halb sieben. Dann dusche ich mich und ziehe mich schnell an.",
                romanUrdu = "My alarm rings at half past six. Then I shower and quickly get dressed."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Und frühstückst du vor der Arbeit?",
                romanUrdu = "And do you eat breakfast before work?"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Ja, aber nur einen Kaffee und ein Brötchen. Um acht Uhr fängt meine Arbeit an.",
                romanUrdu = "Yes, but just a coffee and a bread roll. My work starts at eight o'clock."
            ),
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Guten Morgen, Herr Ali! Schön, Sie sind pünktlich. Unsere Besprechung beginnt um neun Uhr.",
                romanUrdu = "Good morning, Mr. Ali! Great, you are on time. Our meeting starts at nine o'clock."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Vielen Dank, Herr Weber! Ich bin bereit. Wann haben wir Mittagspause?",
                romanUrdu = "Thank you very much, Mr. Weber! I am ready. When is our lunch break?"
            ),
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Von zwölf bis halb eins. Und um siebzehn Uhr ist Feierabend!",
                romanUrdu = "From twelve to twelve-thirty. And at five o'clock work is done!"
            )
        ),
        hoerenQuestions = listOf(
            QuizQuestion(
                id = "h_q1",
                sectionLabel = "Hören",
                promptRomanUrdu = "What time does Ali's alarm ring in the morning?",
                options = listOf("6:00 Uhr (sechs Uhr)", "6:30 Uhr (halb sieben)", "7:30 Uhr (halb acht)", "8:00 Uhr (acht Uhr)"),
                correctIndex = 1,
                explanationRomanUrdu = "Ali said: 'Mein Wecker klingelt um halb sieben.' In German, 'halb sieben' means 6:30.",
                audioTextGerman = "Mein Wecker klingelt um halb sieben."
            ),
            QuizQuestion(
                id = "h_q2",
                sectionLabel = "Hören",
                promptRomanUrdu = "What does Ali have for breakfast?",
                options = listOf("Tee und Eier", "Nur Wasser", "Kaffee und ein Brötchen", "Saft und Käse"),
                correctIndex = 2,
                explanationRomanUrdu = "He said: 'nur einen Kaffee und ein Brötchen' — just a coffee and a bread roll.",
                audioTextGerman = "Ja, aber nur einen Kaffee und ein Brötchen."
            ),
            QuizQuestion(
                id = "h_q3",
                sectionLabel = "Hören",
                promptRomanUrdu = "When does the office meeting (Besprechung) start?",
                options = listOf("8:00 Uhr", "9:00 Uhr", "12:00 Uhr", "17:00 Uhr"),
                correctIndex = 1,
                explanationRomanUrdu = "Mr. Weber said: 'Unsere Besprechung beginnt um neun Uhr.'",
                audioTextGerman = "Unsere Besprechung beginnt um neun Uhr."
            ),
            QuizQuestion(
                id = "h_q4",
                sectionLabel = "Hören",
                promptRomanUrdu = "How long is the lunch break (Mittagspause)?",
                options = listOf("15 Minuten", "30 Minuten (12:00–12:30)", "45 Minuten", "60 Minuten (12:00–13:00)"),
                correctIndex = 1,
                explanationRomanUrdu = "'Von zwölf bis halb eins' means 12:00 to 12:30 — 30 minutes!",
                audioTextGerman = "Von zwölf bis halb eins. Und um siebzehn Uhr ist Feierabend!"
            )
        ),
        speakingPrompts = listOf(
            SpeakingPrompt(
                id = "sp_1",
                speaker = Speaker.ALI,
                targetGerman = "Ich stehe jeden Tag um halb sieben auf.",
                romanUrduMeaning = "I wake up every day at half past six.",
                pronunciationTip = "Say 'auf' clearly at the end. In 'stehe', pronounce 'st' like 'sht'."
            ),
            SpeakingPrompt(
                id = "sp_2",
                speaker = Speaker.ALI,
                targetGerman = "Nach dem Aufstehen dusche ich mich schnell.",
                romanUrduMeaning = "After waking up I take a quick shower.",
                pronunciationTip = "In 'dusche', pronounce 'sch' just like English 'sh'."
            ),
            SpeakingPrompt(
                id = "sp_3",
                speaker = Speaker.HERR_WEBER,
                targetGerman = "Die Besprechung beginnt pünktlich um neun Uhr.",
                romanUrduMeaning = "The meeting starts promptly at nine o'clock.",
                pronunciationTip = "For the 'ü' in 'pünktlich', round your lips and say 'ee'."
            ),
            SpeakingPrompt(
                id = "sp_4",
                speaker = Speaker.SARA,
                targetGerman = "Am Abend kaufe ich im Supermarkt ein.",
                romanUrduMeaning = "In the evening I shop at the supermarket.",
                pronunciationTip = "Add a brief pause before 'ein' at the end."
            ),
            SpeakingPrompt(
                id = "sp_5",
                speaker = Speaker.ALI,
                targetGerman = "Nach dem Feierabend ruhe ich mich aus.",
                romanUrduMeaning = "After work I relax.",
                pronunciationTip = "'Feierabend' = Fai-er-aa-bent. The final 'd' sounds like a soft 't'."
            )
        ),
        reading = ReadingContent(
            title = "Eine E-Mail von Ali aus Berlin",
            authorLabel = "From: Ali • To: Hamza (in Lahore)",
            paragraphsGerman = listOf(
                "Lieber Hamza,",
                "wie geht es dir? Mein Alltag in Berlin ist jetzt viel besser als am Anfang. Von Montag bis Freitag stehe ich um halb sieben auf. Zuerst dusche ich mich, dann ziehe ich mich an und trinke einen starken Kaffee.",
                "Meine Arbeit bei Herr Weber fängt um acht Uhr an. Ich fahre mit der U-Bahn ins Büro und bin immer pünktlich. Die Mittagspause ist von zwölf bis halb eins. Meistens esse ich mit einer Kollegin in der Kantine.",
                "Um siebzehn Uhr habe ich Feierabend. Am Dienstag und Donnerstag gehe ich danach ins Fitnessstudio. Am Abend kaufe ich kurz ein, koche etwas Einfaches und ruhe mich auf dem Sofa aus. Am Wochenende schlafe ich lange und lerne Deutsch mit Sara!",
                "Viele Grüße, dein Ali"
            ),
            glossary = listOf(
                "viel besser als" to "much better than",
                "mit der U-Bahn" to "by underground metro train",
                "meistens" to "mostly / usually",
                "Kollegin" to "female coworker",
                "Kantine" to "office canteen",
                "etwas Einfaches" to "something simple to eat"
            ),
            questions = listOf(
                QuizQuestion(
                    id = "l_q1",
                    sectionLabel = "Lesen",
                    promptRomanUrdu = "How does Ali commute to the office?",
                    options = listOf("Mit dem Auto", "Mit dem Fahrrad", "Mit der U-Bahn", "Zu Fuß"),
                    correctIndex = 2,
                    explanationRomanUrdu = "The email says: 'Ich fahre mit der U-Bahn ins Büro.'"
                ),
                QuizQuestion(
                    id = "l_q2",
                    sectionLabel = "Lesen",
                    promptRomanUrdu = "On which days does Ali go to the gym (Fitnessstudio)?",
                    options = listOf("Montag und Mittwoch", "Dienstag und Donnerstag", "Freitag und Samstag", "Jeden Tag"),
                    correctIndex = 1,
                    explanationRomanUrdu = "'Am Dienstag und Donnerstag gehe ich danach ins Fitnessstudio.'"
                ),
                QuizQuestion(
                    id = "l_q3",
                    sectionLabel = "Lesen",
                    promptRomanUrdu = "What does Ali do on the weekend?",
                    options = listOf("Er arbeitet im Büro.", "Er fliegt nach Lahore.", "Er schläft lange und lernt Deutsch.", "Er geht zur Besprechung."),
                    correctIndex = 2,
                    explanationRomanUrdu = "Look at the last sentence: 'Am Wochenende schlafe ich lange und lerne Deutsch mit Sara!'"
                ),
                QuizQuestion(
                    id = "l_q4",
                    sectionLabel = "Lesen",
                    promptRomanUrdu = "According to the email, which statement is TRUE?",
                    options = listOf(
                        "Ali kommt oft zu spät.",
                        "Ali kocht abends etwas Einfaches.",
                        "Ali hat samstags Arbeit.",
                        "Ali isst mittags allein zu Hause."
                    ),
                    correctIndex = 1,
                    explanationRomanUrdu = "The text says: 'Am Abend kaufe ich kurz ein, koche etwas Einfaches...'"
                )
            )
        ),
        writing = WritingTask(
            title = "Write Your Daily Routine (Short Message)",
            scenarioRomanUrdu = "Your new German friend wants to know what your typical day looks like. Write a short paragraph (at least 25 words) in German.",
            requirementsRomanUrdu = listOf(
                "Say when you wake up (separable verb: stehe ... auf)",
                "One morning activity (e.g., dusche mich / frühstücke)",
                "When work or study starts (um ... Uhr)",
                "What you do in the evening or weekend (am Abend / am Wochenende)"
            ),
            requiredKeywords = listOf("stehe", "auf", "um", "am"),
            minWords = 25,
            modelAnswerGerman = "Hallo! Von Montag bis Freitag stehe ich um sieben Uhr auf. Zuerst dusche ich mich und frühstücke einen Kaffee. Um neun Uhr fängt meine Arbeit an. Nach dem Feierabend kaufe ich im Supermarkt ein. Am Abend lerne ich Deutsch und ruhe mich auf dem Sofa aus. Am Wochenende treffe ich meine Freunde.",
            modelAnswerRomanUrdu = "Hello! From Monday to Friday I wake up at seven o'clock. First I take a shower and have a coffee for breakfast. My work starts at nine o'clock. After work I shop at the supermarket. In the evening I study German and relax on the sofa. On the weekend I meet my friends."
        ),
        unitTestQuestions = listOf(
            QuizQuestion(
                id = "t_1",
                sectionLabel = "Grammatik",
                promptRomanUrdu = "Choose the correct sentence ('aufstehen'):",
                options = listOf(
                    "Ich aufstehe um sieben Uhr.",
                    "Ich stehe um sieben Uhr auf.",
                    "Ich stehe auf um sieben Uhr.",
                    "Auf ich stehe um sieben Uhr."
                ),
                correctIndex = 1,
                explanationRomanUrdu = "With separable verbs, 'auf' splits off and goes to the end of the sentence."
            ),
            QuizQuestion(
                id = "t_2",
                sectionLabel = "Wortschatz",
                promptRomanUrdu = "What does 'Feierabend' mean?",
                options = listOf("Morning alarm", "Office lunch break", "End of the workday", "Weekend holiday"),
                correctIndex = 2,
                explanationRomanUrdu = "Der Feierabend = free time after finishing work for the day."
            ),
            QuizQuestion(
                id = "t_3",
                sectionLabel = "Grammatik",
                promptRomanUrdu = "Fill in the blank: 'Ich dusche ___ jeden Morgen.'",
                options = listOf("dich", "sich", "mich", "uns"),
                correctIndex = 2,
                explanationRomanUrdu = "With 'ich', the reflexive pronoun is always 'mich'."
            ),
            QuizQuestion(
                id = "t_4",
                sectionLabel = "Grammatik",
                promptRomanUrdu = "Fill in the blank: 'Die Besprechung beginnt ___ neun Uhr.'",
                options = listOf("am", "im", "um", "zu"),
                correctIndex = 2,
                explanationRomanUrdu = "Always use 'um' with an exact clock time."
            ),
            QuizQuestion(
                id = "t_5",
                sectionLabel = "Grammatik",
                promptRomanUrdu = "Fill in the blank: '___ Montag lerne ich Deutsch.'",
                options = listOf("Um", "Am", "Von", "Auf"),
                correctIndex = 1,
                explanationRomanUrdu = "Use 'am' with days of the week (Montag, Dienstag...)."
            ),
            QuizQuestion(
                id = "t_6",
                sectionLabel = "Wortschatz",
                promptRomanUrdu = "What time is 'halb acht'?",
                options = listOf("8:30", "7:30", "8:15", "7:45"),
                correctIndex = 1,
                explanationRomanUrdu = "In German, 'halb acht' = half an hour before eight = 7:30!"
            ),
            QuizQuestion(
                id = "t_7",
                sectionLabel = "Wortschatz",
                promptRomanUrdu = "What does 'die Besprechung' mean?",
                options = listOf("Alarm clock", "Meeting", "Supermarket", "Shower"),
                correctIndex = 1,
                explanationRomanUrdu = "Die Besprechung = office meeting."
            ),
            QuizQuestion(
                id = "t_8",
                sectionLabel = "Grammatik",
                promptRomanUrdu = "Pick the right prefix: 'Wir kaufen heute Abend ___.'",
                options = listOf("auf", "an", "ein", "aus"),
                correctIndex = 2,
                explanationRomanUrdu = "The prefix of 'einkaufen' (to shop) is 'ein'."
            ),
            QuizQuestion(
                id = "t_9",
                sectionLabel = "Grammatik",
                promptRomanUrdu = "How do you ask Mr. Weber politely (Sie) to have a seat?",
                options = listOf(
                    "Bitte setzen Sie mich!",
                    "Bitte setzen Sie dich!",
                    "Bitte setzen Sie sich!",
                    "Bitte setzen Sie uns!"
                ),
                correctIndex = 2,
                explanationRomanUrdu = "With formal 'Sie', the reflexive pronoun is 'sich'."
            ),
            QuizQuestion(
                id = "t_10",
                sectionLabel = "Hören",
                promptRomanUrdu = "Listen to the sentence and choose its meaning:",
                options = listOf(
                    "I start work early in the morning.",
                    "I relax on the sofa after work.",
                    "I sleep at the office at night.",
                    "I have breakfast with friends."
                ),
                correctIndex = 1,
                explanationRomanUrdu = "'Nach dem Feierabend ruhe ich mich auf dem Sofa aus' = after work I relax on the sofa.",
                audioTextGerman = "Nach dem Feierabend ruhe ich mich auf dem Sofa aus."
            )
        )
    )
}
