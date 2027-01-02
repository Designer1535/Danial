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

object UnitA2_4ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A2_4",
        code = "A2-4",
        titleGerman = "Gesundheit & Arzt",
        subtitleRomanUrdu = "Doctor appointments, feeling sick, and giving advice",
        nextUnitTitle = "A2-5: Arbeit & Beruf",

        learnWords = listOf(
            LearnWordSlide(
                id = "a2_4_termin",
                speaker = Speaker.SARA,
                german = "Termin",
                gender = WordGender.DER,
                plural = "die Termine",
                romanUrduMeaning = "appointment",
                exampleGerman = "Ich habe morgen einen Termin beim Arzt.",
                exampleRomanUrdu = "I have a doctor's appointment tomorrow.",
                characterReactionRomanUrdu = "Sara: In Germany, always book a Termin before visiting a doctor!",
                visualKey = WordVisualKey.PUNCTUAL_WATCH
            ),
            LearnWordSlide(
                id = "a2_4_fieber",
                speaker = Speaker.ALI,
                german = "Fieber",
                gender = WordGender.DAS,
                romanUrduMeaning = "fever",
                exampleGerman = "Ali hat hohes Fieber und bleibt zu Hause.",
                exampleRomanUrdu = "Ali has a high fever and is staying home.",
                characterReactionRomanUrdu = "Ali: Say 'Ich habe Fieber' — never 'Ich bin Fieber'!",
                visualKey = WordVisualKey.MEDICAL_CROSS
            ),
            LearnWordSlide(
                id = "a2_4_kopfschmerzen",
                speaker = Speaker.ALI,
                german = "Kopfschmerzen",
                gender = WordGender.DIE,
                plural = "Plural",
                romanUrduMeaning = "headache",
                exampleGerman = "Seit gestern habe ich starke Kopfschmerzen.",
                exampleRomanUrdu = "I have had a bad headache since yesterday.",
                characterReactionRomanUrdu = "Sara: Add '-schmerzen' to any body part: Bauchschmerzen (stomach), Rückenschmerzen (back)!",
                visualKey = WordVisualKey.MEDICAL_CROSS
            ),
            LearnWordSlide(
                id = "a2_4_rezept",
                speaker = Speaker.SARA,
                german = "Rezept",
                gender = WordGender.DAS,
                plural = "die Rezepte",
                romanUrduMeaning = "prescription (or cooking recipe)",
                exampleGerman = "Für dieses Medikament brauchen Sie ein Rezept.",
                exampleRomanUrdu = "You need a prescription for this medicine.",
                characterReactionRomanUrdu = "Sara: 'das Rezept' can also mean a food recipe — check the context!",
                visualKey = WordVisualKey.MEDICAL_CROSS
            ),
            LearnWordSlide(
                id = "a2_4_apotheke",
                speaker = Speaker.HERR_WEBER,
                german = "Apotheke",
                gender = WordGender.DIE,
                plural = "die Apotheken",
                romanUrduMeaning = "pharmacy",
                exampleGerman = "Die Medikamente bekommen Sie in der Apotheke.",
                exampleRomanUrdu = "You get medicines at the pharmacy.",
                characterReactionRomanUrdu = "Herr Weber: In Germany, medicine comes from the Apotheke (red 'A' sign), not the supermarket.",
                visualKey = WordVisualKey.MEDICAL_CROSS
            ),
            LearnWordSlide(
                id = "a2_4_krankmeldung",
                speaker = Speaker.HERR_WEBER,
                german = "Krankmeldung",
                gender = WordGender.DIE,
                plural = "die Krankmeldungen",
                romanUrduMeaning = "sick note",
                exampleGerman = "Bitte schicken Sie die Krankmeldung ans Büro.",
                exampleRomanUrdu = "Please send the sick note to the office.",
                characterReactionRomanUrdu = "Herr Weber: Always call or email your boss first thing in the morning!",
                visualKey = WordVisualKey.WORK_EMAIL
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a2_4_tip_modal",
            speaker = Speaker.SARA,
            title = "Modal Verbs (sollen / dürfen / müssen)",
            oneLineIdeaRomanUrdu = "To give doctor's advice or state rules, put the modal verb in position 2 and the main verb at the end (Infinitiv)!",
            formula = "sollen (advice/should)  •  müssen (must)  •  nicht dürfen (not allowed)",
            examples = listOf(
                GrammarExample("Sie sollen viel Wasser trinken.", "sollen ... trinken", "You should drink plenty of water (doctor's advice)."),
                GrammarExample("Ich muss heute im Bett bleiben.", "muss ... bleiben", "I have to stay in bed today."),
                GrammarExample("Hier dürfen Sie nicht rauchen.", "dürfen nicht ... rauchen", "You are not allowed to smoke here.")
            ),
            commonMistakeRomanUrdu = "Wrong: 'Du musst nicht rauchen' (= you don't have to).  •  Right: 'Du darfst nicht rauchen' (= you must not / it's forbidden!)"
        ),

        dialogueTitle = "Ali Visits the Doctor",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Guten Tag, Ali! Was fehlt Ihnen denn?",
                romanUrdu = "Hello, Ali! What seems to be the matter?"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Ich habe seit zwei Tagen Fieber und starke Kopfschmerzen.",
                romanUrdu = "I have had a fever and a bad headache for two days."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Sie sollen drei Tage im Bett bleiben und viel Tee trinken.",
                romanUrdu = "You should stay in bed for three days and drink lots of tea."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Danke! Brauche ich eine Krankmeldung für meinen Chef?",
                romanUrdu = "Thank you! Do I need a sick note for my boss?"
            )
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a2_4_p_l1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.SARA,
                audioGerman = "Sie sollen viel Tee trinken und im Bett bleiben.",
                promptRomanUrdu = "What advice did the doctor give?",
                options = listOf("Drink tea and rest in bed", "Go to the office", "Do exercise"),
                correctIndex = 0,
                explanationRomanUrdu = "'viel Tee trinken' = drink lots of tea, 'im Bett bleiben' = stay in bed."
            ),
            PracticeDrill.TapTheWords(
                id = "a2_4_p_t1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Build the sentence: 'I have to stay home today.'",
                targetSentenceTokens = listOf("Ich", "muss", "heute", "zu", "Hause", "bleiben"),
                wordBank = listOf("bleiben", "zu", "muss", "Ich", "Hause", "heute", "darf"),
                explanationRomanUrdu = "'muss' goes in position 2 and 'bleiben' (Infinitiv) goes at the end!"
            ),
            PracticeDrill.MatchingPairs(
                id = "a2_4_p_m1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                promptRomanUrdu = "Match the health words:",
                pairs = listOf(
                    "das Fieber" to "fever",
                    "das Rezept" to "prescription",
                    "die Apotheke" to "pharmacy",
                    "der Termin" to "appointment"
                ),
                explanationRomanUrdu = "Great work! These four words come up at every doctor visit."
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a2_4_p_s1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Ich brauche bitte einen Termin beim Arzt.",
                romanUrduMeaning = "I need an appointment with the doctor, please.",
                tipRomanUrdu = "Pronounce 'z' in 'Arzt' like 'ts': Aarts-t."
            ),
            PracticeDrill.ListenAndChoose(
                id = "a2_4_p_l2",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Hier im Krankenhaus darf man nicht rauchen.",
                promptRomanUrdu = "What is not allowed in the hospital?",
                options = listOf("Drinking water", "Smoking (rauchen)", "Sitting down"),
                correctIndex = 1,
                explanationRomanUrdu = "'darf man nicht rauchen' = smoking is not allowed."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_4_ta_h1",
                speaker = Speaker.SARA,
                audioGerman = "Mein Termin beim Arzt ist am Donnerstag um zehn Uhr.",
                promptRomanUrdu = "Listening: When is the appointment?",
                options = listOf("Wednesday at 9", "Thursday at 10", "Friday at 10"),
                correctIndex = 1,
                explanationRomanUrdu = "'Donnerstag um zehn Uhr' = Thursday at 10 o'clock."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_4_ta_h2",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Gute Besserung, Ali! Bleiben Sie bis Freitag zu Hause.",
                promptRomanUrdu = "Listening: What did Mr. Weber tell Ali?",
                options = listOf("Come to the office right away", "Stay home until Friday", "Prepare the meeting"),
                correctIndex = 1,
                explanationRomanUrdu = "'bis Freitag zu Hause' = rest at home until Friday."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_4_ta_s1",
                speaker = Speaker.ALI,
                targetGerman = "Ich habe Kopfschmerzen und Fieber.",
                romanUrduMeaning = "I have a headache and a fever.",
                pronunciationTip = "'Kopfschmerzen' = Kopf-shmer-tsen."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_4_ta_l1",
                speaker = Speaker.SARA,
                passageGerman = "Praxis Dr. Klein: Öffnungszeiten Montag bis Freitag von 8 bis 16 Uhr. Am Mittwoch nachmittag geschlossen. Notfall: 112.",
                promptRomanUrdu = "Reading: When is the clinic closed?",
                options = listOf("Monday morning", "Wednesday afternoon", "Friday morning"),
                correctIndex = 1,
                explanationRomanUrdu = "'Am Mittwoch nachmittag geschlossen' = closed Wednesday afternoon."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_4_ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Say that you need a prescription or that you have to stay home.",
                hintRomanUrdu = "Include: 'ich', 'muss' or 'soll', and 'bleiben'/'rezept' (min 4 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ich"),
                    listOf("muss", "soll", "brauche"),
                    listOf("bleiben", "rezept", "arzt", "hause")
                ),
                minWords = 4,
                sampleAnswerGerman = "Ich muss heute zu Hause bleiben.",
                explanationRomanUrdu = "Remember: modal verb in position 2 and main verb at the end."
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_4_tb_h1",
                speaker = Speaker.ALI,
                audioGerman = "Die Apotheke ist gleich neben dem Bahnhof.",
                promptRomanUrdu = "Listening: Where is the pharmacy?",
                options = listOf("Right next to the train station", "Behind the school", "Inside the park"),
                correctIndex = 0,
                explanationRomanUrdu = "'neben dem Bahnhof' = next to the train station."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_4_tb_h2",
                speaker = Speaker.SARA,
                audioGerman = "Sie müssen diese Tabletten morgens und abends nehmen.",
                promptRomanUrdu = "Listening: When should the medicine be taken?",
                options = listOf("Only at night", "Morning and evening", "Once a week"),
                correctIndex = 1,
                explanationRomanUrdu = "'morgens und abends' = morning and evening."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_4_tb_s1",
                speaker = Speaker.SARA,
                targetGerman = "Nehmen Sie die Medizin nach dem Essen.",
                romanUrduMeaning = "Take the medicine after eating.",
                pronunciationTip = "'Medizin' = Me-di-tseen."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_4_tb_l1",
                speaker = Speaker.HERR_WEBER,
                passageGerman = "Liebe Mitarbeiter, wenn Sie krank sind, informieren Sie uns bitte bis 9 Uhr per E-Mail und senden die Krankmeldung ab dem dritten Tag.",
                promptRomanUrdu = "Reading: By what time must you inform the office?",
                options = listOf("By 9 AM", "By 2 PM", "The next day"),
                correctIndex = 0,
                explanationRomanUrdu = "'bis 9 Uhr per E-Mail' = email us by 9 AM."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_4_tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Write a piece of advice using 'sollen' or 'dürfen nicht'.",
                hintRomanUrdu = "Include: 'sie'/'du', 'sollen'/'sollst'/'darfst'/'dürfen', and a verb (min 4 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("sie", "du"),
                    listOf("sollen", "sollst", "dürfen", "duerfen", "darfst", "nicht"),
                    listOf("trinken", "bleiben", "rauchen", "schlafen")
                ),
                minWords = 4,
                sampleAnswerGerman = "Sie sollen viel Wasser trinken.",
                explanationRomanUrdu = "'sollen' is the best verb for giving advice!"
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Modal Verbs Quick Fix",
                explanationRomanUrdu = "Position 2 = modal verb (soll/muss/darf). End of sentence = normal Infinitiv verb!",
                newExamples = listOf(
                    GrammarExample("Du sollst früh schlafen.", "sollst ... schlafen", "You should sleep early."),
                    GrammarExample("Hier darf man nicht telefonieren.", "darf nicht ... telefonieren", "Phone calls are not allowed here.")
                ),
                quickTipRomanUrdu = "'nicht dürfen' = forbidden. 'nicht müssen' = not necessary."
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                title = "Listening Quick Fix: Doctor Times",
                explanationRomanUrdu = "Listen for days and times: morgens (morning), abends (evening), Donnerstag (Thursday).",
                newExamples = listOf(
                    GrammarExample("Am Freitag bin ich wieder gesund.", "Freitag", "I will be healthy again on Friday.")
                ),
                quickTipRomanUrdu = "Use the Slow button whenever needed!"
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Reading Quick Fix: Clinic Notices",
                explanationRomanUrdu = "'geschlossen' = closed, 'geöffnet' = open, 'Notfall' = emergency (112).",
                newExamples = listOf(
                    GrammarExample("Die Apotheke hat bis 19 Uhr geöffnet.", "geöffnet", "The pharmacy is open until 7 PM.")
                ),
                quickTipRomanUrdu = "Focus on times and days first."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Writing Quick Fix: Sick Note",
                explanationRomanUrdu = "Clear, simple sentence: 'Ich bin heute krank und bleibe zu Hause.'",
                newExamples = listOf(
                    GrammarExample("Ich schicke die Krankmeldung morgen.", "Krankmeldung", "I will send the sick note tomorrow.")
                ),
                quickTipRomanUrdu = "Subject first, modal verb second, action verb at the end."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Speaking Quick Fix: 'sch' & 'z'",
                explanationRomanUrdu = "'Schmerzen' = shmer-tsen, 'Arzt' = aarts-t. Speak slowly and clearly!",
                newExamples = listOf(
                    GrammarExample("Gute Besserung!", "Besserung", "Get well soon!")
                ),
                quickTipRomanUrdu = "If the mic fails, you can retry or skip without losing points."
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                title = "Vocabulary Quick Fix: Health",
                explanationRomanUrdu = "das Fieber, die Apotheke, das Rezept, der Termin, die Krankmeldung.",
                newExamples = listOf(
                    GrammarExample("Ich hole die Tabletten in der Apotheke.", "Tabletten", "I am picking up the tablets at the pharmacy.")
                ),
                quickTipRomanUrdu = "Practice these words daily in the Review tab."
            )
        )
    )
}
