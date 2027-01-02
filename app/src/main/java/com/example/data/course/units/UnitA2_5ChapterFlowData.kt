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
        subtitleRomanUrdu = "Office emails, past tasks, and talking with Mr. Weber",
        nextUnitTitle = "A2-6: Reisen & Verkehr",

        learnWords = listOf(
            LearnWordSlide(
                id = "a2_5_besprechung",
                speaker = Speaker.HERR_WEBER,
                german = "Besprechung",
                gender = WordGender.DIE,
                plural = "die Besprechungen",
                romanUrduMeaning = "meeting",
                exampleGerman = "Um zehn Uhr hatten wir eine wichtige Besprechung.",
                exampleRomanUrdu = "At ten o'clock we had an important meeting.",
                characterReactionRomanUrdu = "Herr Weber: In Germany you can say both 'Besprechung' and 'Meeting'.",
                visualKey = WordVisualKey.OFFICE_MEETING
            ),
            LearnWordSlide(
                id = "a2_5_kollege",
                speaker = Speaker.ALI,
                german = "Kollege",
                gender = WordGender.DER,
                plural = "die Kollegen",
                romanUrduMeaning = "colleague (coworker)",
                exampleGerman = "Mein Kollege hat mir beim Projekt geholfen.",
                exampleRomanUrdu = "My colleague helped me with the project.",
                characterReactionRomanUrdu = "Sara: For a female colleague, use 'die Kollegin'!",
                visualKey = WordVisualKey.OFFICE_MEETING
            ),
            LearnWordSlide(
                id = "a2_5_aufgabe",
                speaker = Speaker.HERR_WEBER,
                german = "Aufgabe",
                gender = WordGender.DIE,
                plural = "die Aufgaben",
                romanUrduMeaning = "task / responsibility",
                exampleGerman = "Ich habe alle Aufgaben pünktlich erledigt.",
                exampleRomanUrdu = "I finished all tasks on time.",
                characterReactionRomanUrdu = "Herr Weber: 'erledigen' is a very professional verb for office emails!",
                visualKey = WordVisualKey.WORK_EMAIL
            ),
            LearnWordSlide(
                id = "a2_5_email",
                speaker = Speaker.SARA,
                german = "E-Mail schreiben",
                romanUrduMeaning = "to write an email",
                exampleGerman = "Gestern habe ich eine E-Mail an den Kunden geschrieben.",
                exampleRomanUrdu = "Yesterday I wrote an email to the client.",
                characterReactionRomanUrdu = "Sara: Formal emails start with 'Sehr geehrter Herr Weber,' and end with 'Mit freundlichen Grüßen'!",
                visualKey = WordVisualKey.WORK_EMAIL
            ),
            LearnWordSlide(
                id = "a2_5_ueberstunden",
                speaker = Speaker.ALI,
                german = "Überstunden",
                gender = WordGender.DIE,
                plural = "Plural",
                romanUrduMeaning = "overtime (extra working hours)",
                exampleGerman = "Am Montag musste Ali zwei Überstunden machen.",
                exampleRomanUrdu = "On Monday Ali had to work two hours of overtime.",
                characterReactionRomanUrdu = "Ali: Say 'Überstunden machen' (work overtime) or 'abbauen' (take time off for it).",
                visualKey = WordVisualKey.PUNCTUAL_WATCH
            ),
            LearnWordSlide(
                id = "a2_5_urlaub",
                speaker = Speaker.SARA,
                german = "Urlaub",
                gender = WordGender.DER,
                plural = "die Urlaube",
                romanUrduMeaning = "vacation / paid leave",
                exampleGerman = "Nächsten Monat nehme ich eine Woche Urlaub.",
                exampleRomanUrdu = "Next month I am taking one week of vacation.",
                characterReactionRomanUrdu = "Sara: 'Urlaub' = longer vacation. The weekend is called 'Wochenende'.",
                visualKey = WordVisualKey.SOFA_EVENING
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a2_5_tip_perfekt",
            speaker = Speaker.SARA,
            title = "Perfekt (Spoken Past Tense) + war/hatte",
            oneLineIdeaRomanUrdu = "To talk about the past, put 'haben/sein' in position 2 and the Partizip II (ge-...-t / ge-...-en) at the end of the sentence!",
            formula = "haben + gemacht / geschrieben   •   sein + gegangen / gefahren   •   war / hatte",
            examples = listOf(
                GrammarExample("Ich habe die E-Mail schon geschickt.", "habe ... geschickt", "I have already sent the email."),
                GrammarExample("Ali ist pünktlich ins Büro gekommen.", "ist ... gekommen", "Ali arrived at the office on time."),
                GrammarExample("Gestern war ich sehr müde.", "war (sein past)", "Yesterday I was very tired.")
            ),
            commonMistakeRomanUrdu = "Wrong: 'Ich habe nach Berlin gegangen.'  •  Right: 'Ich BIN nach Berlin gegangen.' (use SEIN for movement verbs!)"
        ),

        dialogueTitle = "Ali and Mr. Weber's Morning Check-In",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Guten Morgen, Ali! Haben Sie die E-Mail an den Kunden geschickt?",
                romanUrdu = "Good morning, Ali! Did you send the email to the client?"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Ja, Herr Weber. Ich habe sie gestern Abend erledigt.",
                romanUrdu = "Yes, Mr. Weber. I finished it yesterday evening."
            ),
            DialogueLine(
                speaker = Speaker.HERR_WEBER,
                german = "Sehr gut! Die Besprechung war wirklich erfolgreich.",
                romanUrdu = "Very good! The meeting was really successful."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Danke! Mein Kollege hat mir auch sehr geholfen.",
                romanUrdu = "Thank you! My colleague also helped me a lot."
            )
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a2_5_p_l1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Ich habe alle Aufgaben schon erledigt.",
                promptRomanUrdu = "What did Mr. Weber say?",
                options = listOf("All tasks are already done", "Work has not started yet", "There is a meeting tomorrow"),
                correctIndex = 0,
                explanationRomanUrdu = "'schon erledigt' = already completed."
            ),
            PracticeDrill.TapTheWords(
                id = "a2_5_p_t1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Build the Perfekt sentence: 'I wrote an email.'",
                targetSentenceTokens = listOf("Ich", "habe", "eine", "E-Mail", "geschrieben"),
                wordBank = listOf("geschrieben", "habe", "E-Mail", "Ich", "bin", "eine"),
                explanationRomanUrdu = "The Perfekt form of 'schreiben' is 'habe ... geschrieben' (not 'bin')."
            ),
            PracticeDrill.MatchingPairs(
                id = "a2_5_p_m1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                promptRomanUrdu = "Match the office words:",
                pairs = listOf(
                    "die Besprechung" to "meeting",
                    "der Kollege" to "colleague",
                    "die Aufgabe" to "task",
                    "der Urlaub" to "vacation"
                ),
                explanationRomanUrdu = "Nice work! These words are used every day in German offices."
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a2_5_p_s1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Ich bin pünktlich ins Büro gekommen.",
                romanUrduMeaning = "I arrived at the office on time.",
                tipRomanUrdu = "Always use 'bin' with the movement verb 'kommen'!"
            ),
            PracticeDrill.ListenAndChoose(
                id = "a2_5_p_l2",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                audioGerman = "Gestern musste ich zwei Überstunden machen.",
                promptRomanUrdu = "What did Ali have to do yesterday?",
                options = listOf("2 hours of overtime", "Go to the doctor", "Take a day off"),
                correctIndex = 0,
                explanationRomanUrdu = "'zwei Überstunden machen' = work two extra hours."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_5_ta_h1",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Unser Team hatte am Dienstag ein langes Meeting.",
                promptRomanUrdu = "Listening: When was the long meeting?",
                options = listOf("Monday", "Tuesday", "Wednesday"),
                correctIndex = 1,
                explanationRomanUrdu = "'am Dienstag' = on Tuesday!"
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_5_ta_h2",
                speaker = Speaker.SARA,
                audioGerman = "Im Juli nimmt Ali zwei Wochen Urlaub.",
                promptRomanUrdu = "Listening: How many weeks of vacation is Ali taking in July?",
                options = listOf("1 week", "2 weeks", "3 weeks"),
                correctIndex = 1,
                explanationRomanUrdu = "'zwei Wochen Urlaub' = two weeks of vacation."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_5_ta_s1",
                speaker = Speaker.ALI,
                targetGerman = "Ich habe die E-Mail schon geschickt.",
                romanUrduMeaning = "I have already sent the email.",
                pronunciationTip = "'geschickt' = ge-shikt."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_5_ta_l1",
                speaker = Speaker.HERR_WEBER,
                passageGerman = "Sehr geehrte Kolleginnen und Kollegen, die Besprechung am Freitag beginnt nicht um 10 Uhr, sondern erst um 14 Uhr in Raum 3B.",
                promptRomanUrdu = "Reading: What time will Friday's meeting start now?",
                options = listOf("10 AM", "2 PM (14 Uhr)", "4 PM"),
                correctIndex = 1,
                explanationRomanUrdu = "'erst um 14 Uhr' = not until 2 PM."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_5_ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Write in Perfekt what work you did yesterday.",
                hintRomanUrdu = "Include: 'ich', 'habe'/'bin', and 'gemacht'/'geschrieben'/'gekommen' (min 4 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ich"),
                    listOf("habe", "bin"),
                    listOf("gemacht", "geschrieben", "geschickt", "gearbeitet", "gekommen", "erledigt")
                ),
                minWords = 4,
                sampleAnswerGerman = "Gestern habe ich viel gearbeitet.",
                explanationRomanUrdu = "Perfekt: haben/sein in position 2, Partizip II at the end of the sentence."
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_5_tb_h1",
                speaker = Speaker.ALI,
                audioGerman = "Mein Kollege hat mir gestern beim Projekt geholfen.",
                promptRomanUrdu = "Listening: Who helped Ali yesterday?",
                options = listOf("His colleague", "The doctor", "A shopkeeper"),
                correctIndex = 0,
                explanationRomanUrdu = "'Mein Kollege hat mir ... geholfen' = my colleague helped me."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_5_tb_h2",
                speaker = Speaker.SARA,
                audioGerman = "Letzte Woche war ich in München auf Dienstreise.",
                promptRomanUrdu = "Listening: Where was Sara last week?",
                options = listOf("Hamburg", "Munich (München)", "Berlin"),
                correctIndex = 1,
                explanationRomanUrdu = "'in München auf Dienstreise' = on a business trip in Munich."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_5_tb_s1",
                speaker = Speaker.HERR_WEBER,
                targetGerman = "Vielen Dank für Ihre schnelle Antwort.",
                romanUrduMeaning = "Thank you very much for your quick reply.",
                pronunciationTip = "This is a golden phrase for professional emails and calls!"
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_5_tb_l1",
                speaker = Speaker.ALI,
                passageGerman = "Hallo Ali, kannst du heute bitte das Protokoll schreiben? Ich bin ab 13 Uhr im Urlaub. Viele Grüße, Anna",
                promptRomanUrdu = "Reading: Where is Anna starting at 1 PM?",
                options = listOf("On vacation (Urlaub)", "In a meeting", "Moving house"),
                correctIndex = 0,
                explanationRomanUrdu = "'ab 13 Uhr im Urlaub' = on vacation from 1 PM."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_5_tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Write where you were or went yesterday (using 'war' or 'bin ... gegangen/gefahren').",
                hintRomanUrdu = "Include: 'ich' and 'war'/'bin' (min 4 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ich"),
                    listOf("war", "bin", "hatte"),
                    listOf("büro", "buero", "hause", "müde", "muede", "gegangen", "gefahren", "zeit")
                ),
                minWords = 4,
                sampleAnswerGerman = "Gestern war ich im Büro.",
                explanationRomanUrdu = "'war' = was, 'hatte' = had!"
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Perfekt Quick Fix: haben vs sein",
                explanationRomanUrdu = "Movement verbs (gehen, fahren, kommen) take SEIN! Most other verbs take HABEN!",
                newExamples = listOf(
                    GrammarExample("Ich habe Deutsch gelernt.", "habe ... gelernt", "I learned German."),
                    GrammarExample("Wir sind früh nach Hause gefahren.", "sind ... gefahren", "We drove home early.")
                ),
                quickTipRomanUrdu = "'war' (sein) and 'hatte' (haben) are used directly in simple past."
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                title = "Listening Quick Fix: Office Days",
                explanationRomanUrdu = "Montag, Dienstag (Tuesday), Mittwoch, Donnerstag (Thursday), Freitag — and 14 Uhr = 2 PM!",
                newExamples = listOf(
                    GrammarExample("Am Dienstag um 15 Uhr haben wir Pause.", "15 Uhr", "On Tuesday at 3 PM we have a break.")
                ),
                quickTipRomanUrdu = "Subtract 12 from 24-hour times (14 - 12 = 2 PM)."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Reading Quick Fix: E-Mails",
                explanationRomanUrdu = "'nicht um X, sondern erst um Y' means: not at X o'clock, but rather at Y o'clock!",
                newExamples = listOf(
                    GrammarExample("Der Kurs startet erst am Montag.", "erst", "The course does not start until Monday.")
                ),
                quickTipRomanUrdu = "Pay close attention to 'sondern', 'aber', and 'ab' in emails."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Writing Quick Fix: Email Start & End",
                explanationRomanUrdu = "Formal: 'Sehr geehrter Herr Weber,' ... 'Mit freundlichen Grüßen'.",
                newExamples = listOf(
                    GrammarExample("Ich habe die Aufgabe fertig gemacht.", "fertig gemacht", "I finished the task.")
                ),
                quickTipRomanUrdu = "Always check where the verb sits in each sentence."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Speaking Quick Fix: 'ge-' Rhythm",
                explanationRomanUrdu = "'geschickt', 'gearbeitet', 'gekommen' — keep 'ge' light and stress the main stem!",
                newExamples = listOf(
                    GrammarExample("Ich habe viel gelernt.", "gelernt", "I learned a lot.")
                ),
                quickTipRomanUrdu = "Skipping is allowed without losing points if needed."
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                title = "Vocabulary Quick Fix: Work",
                explanationRomanUrdu = "die Besprechung, der Kollege, die Aufgabe, die Überstunden, der Urlaub.",
                newExamples = listOf(
                    GrammarExample("Ich mache heute keine Überstunden.", "Überstunden", "I am not doing overtime today.")
                ),
                quickTipRomanUrdu = "Memorize nouns with their article so the gender sticks!"
            )
        )
    )
}
