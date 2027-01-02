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

object UnitA2_7ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A2_7",
        code = "A2-7",
        titleGerman = "Freizeit, Freunde & Medien",
        subtitleRomanUrdu = "Invitations, hobbies, likes, and Dativ verbs",
        nextUnitTitle = "B1-1: Zukunft & Pläne",

        learnWords = listOf(
            LearnWordSlide(
                id = "a2_7_einladung",
                speaker = Speaker.SARA,
                german = "Einladung",
                gender = WordGender.DIE,
                plural = "die Einladungen",
                romanUrduMeaning = "invitation",
                exampleGerman = "Vielen Dank für die nette Einladung!",
                exampleRomanUrdu = "Thank you very much for the nice invitation!",
                characterReactionRomanUrdu = "Sara: When accepting or declining an invite, always start with 'Vielen Dank für die Einladung'!",
                visualKey = WordVisualKey.HOBBY_MEDIA
            ),
            LearnWordSlide(
                id = "a2_7_freizeit",
                speaker = Speaker.ALI,
                german = "Freizeit",
                gender = WordGender.DIE,
                romanUrduMeaning = "free time",
                exampleGerman = "In meiner Freizeit höre ich gern Podcasts.",
                exampleRomanUrdu = "In my free time I like listening to podcasts.",
                characterReactionRomanUrdu = "Ali: Listening to German podcasts boosts listening skills and vocabulary fast!",
                visualKey = WordVisualKey.HOBBY_MEDIA
            ),
            LearnWordSlide(
                id = "a2_7_gefallen",
                speaker = Speaker.SARA,
                german = "gefallen",
                romanUrduMeaning = "to be pleasing / liked by someone",
                exampleGerman = "Die neue Serie gefällt mir sehr gut.",
                exampleRomanUrdu = "I really like the new series.",
                characterReactionRomanUrdu = "Sara: 'gefallen' always takes Dativ: mir / dir / ihm / ihr / Ihnen!",
                visualKey = WordVisualKey.HOBBY_MEDIA
            ),
            LearnWordSlide(
                id = "a2_7_helfen",
                speaker = Speaker.ALI,
                german = "helfen",
                romanUrduMeaning = "to help",
                exampleGerman = "Kannst du mir bitte beim Umzug helfen?",
                exampleRomanUrdu = "Can you please help me move apartments?",
                characterReactionRomanUrdu = "Ali: 'helfen' is also a fixed Dativ verb: Ich helfe DIR (never 'dich'!).",
                visualKey = WordVisualKey.OFFICE_MEETING
            ),
            LearnWordSlide(
                id = "a2_7_gehoeren",
                speaker = Speaker.HERR_WEBER,
                german = "gehören",
                romanUrduMeaning = "to belong to",
                exampleGerman = "Dieses Buch gehört meiner Kollegin.",
                exampleRomanUrdu = "This book belongs to my colleague.",
                characterReactionRomanUrdu = "Herr Weber: 'Wem gehört das?' = Who does this belong to?",
                visualKey = WordVisualKey.BOOK_QUESTION
            ),
            LearnWordSlide(
                id = "a2_7_verabreden",
                speaker = Speaker.ALI,
                german = "sich verabreden",
                romanUrduMeaning = "to make plans to meet",
                exampleGerman = "Wir verabreden uns am Samstag im Café.",
                exampleRomanUrdu = "We are making plans to meet on Saturday at the café.",
                characterReactionRomanUrdu = "Sara: 'sich verabreden' is a reflexive verb: Ich verabrede mich, wir verabreden uns!",
                visualKey = WordVisualKey.COFFEE_BREAKFAST
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a2_7_tip_dativ",
            speaker = Speaker.SARA,
            title = "Dativ Verbs (helfen / gefallen / gehören / danken)",
            oneLineIdeaRomanUrdu = "Some special verbs always take Dativ: mir (to me), dir (to you), ihm (to him), ihr (to her), uns (to us)!",
            formula = "helfen • gefallen • gehören • danken • schmecken  +  DATIV (mir / dir / Ihnen)",
            examples = listOf(
                GrammarExample("Der Film gefällt mir gut.", "mir (Dativ)", "I like the movie."),
                GrammarExample("Ich helfe dir morgen gern.", "dir (Dativ)", "I will gladly help you tomorrow."),
                GrammarExample("Der Kaffee schmeckt uns sehr.", "uns (Dativ)", "We really enjoy the coffee.")
            ),
            commonMistakeRomanUrdu = "Wrong: 'Ich helfe dich.' or 'Es gefällt mich.'  •  Right: 'Ich helfe DIR.' and 'Es gefällt MIR.'"
        ),

        dialogueTitle = "Weekend Plans and an Invitation",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Hallo Sara! Hast du am Samstag Zeit? Ich feiere meinen Geburtstag.",
                romanUrdu = "Hi Sara! Are you free on Saturday? I am celebrating my birthday."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Oh, wie schön! Vielen Dank für die Einladung! Ich komme sehr gern.",
                romanUrdu = "Oh, how nice! Thank you so much for the invitation! I would love to come."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Super! Soll ich dir vorher beim Kochen helfen? Nein, du bist mein Gast!",
                romanUrdu = "Awesome! 'Need help cooking beforehand?' — No, you are my guest!"
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Danke! Diese Musik gefällt mir übrigens richtig gut.",
                romanUrdu = "Thanks! By the way, I really like this music."
            )
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a2_7_p_l1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.SARA,
                audioGerman = "Die neue Musik gefällt mir wirklich sehr gut.",
                promptRomanUrdu = "How did Sara feel about the new music?",
                options = listOf("She really liked it", "She hated it", "She didn't hear it"),
                correctIndex = 0,
                explanationRomanUrdu = "'gefällt mir wirklich sehr gut' = I really like it a lot."
            ),
            PracticeDrill.TapTheWords(
                id = "a2_7_p_t1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Build the sentence: 'Can you please help me?'",
                targetSentenceTokens = listOf("Kannst", "du", "mir", "bitte", "helfen"),
                wordBank = listOf("helfen", "mir", "bitte", "Kannst", "mich", "du"),
                explanationRomanUrdu = "'helfen' always takes 'mir' (Dativ), never 'mich'!"
            ),
            PracticeDrill.MatchingPairs(
                id = "a2_7_p_m1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                promptRomanUrdu = "Match the free time & Dativ words:",
                pairs = listOf(
                    "die Einladung" to "invitation",
                    "die Freizeit" to "free time",
                    "gefallen" to "to be liked",
                    "gehören" to "to belong to"
                ),
                explanationRomanUrdu = "Well done! Your full A2 foundation is now super strong!"
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a2_7_p_s1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Vielen Dank für die nette Einladung.",
                romanUrduMeaning = "Thank you very much for the nice invitation.",
                tipRomanUrdu = "'Einladung' = Ain-laa-dung."
            ),
            PracticeDrill.ListenAndChoose(
                id = "a2_7_p_l2",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Dieses Handy gehört nicht mir, sondern meinem Kollegen.",
                promptRomanUrdu = "Who does this phone belong to?",
                options = listOf("Mr. Weber", "His colleague", "Ali"),
                correctIndex = 1,
                explanationRomanUrdu = "'sondern meinem Kollegen' = rather to my colleague."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_7_ta_h1",
                speaker = Speaker.ALI,
                audioGerman = "In meiner Freizeit spiele ich Fußball und sehe Dokumentationen.",
                promptRomanUrdu = "Listening: What does Ali do in his free time?",
                options = listOf("Plays football and watches documentaries", "Only sleeps", "Drives a car"),
                correctIndex = 0,
                explanationRomanUrdu = "'Fußball und Dokumentationen' = football and documentaries."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_7_ta_h2",
                speaker = Speaker.SARA,
                audioGerman = "Der Kuchen schmeckt uns allen wunderbar!",
                promptRomanUrdu = "Listening: How did everyone like the cake?",
                options = listOf("Delicious", "Too salty", "Too cold"),
                correctIndex = 0,
                explanationRomanUrdu = "'schmeckt uns wunderbar' = tastes wonderful to us."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_7_ta_s1",
                speaker = Speaker.SARA,
                targetGerman = "Die neue Stadt gefällt mir sehr gut.",
                romanUrduMeaning = "I really like the new city.",
                pronunciationTip = "'gefällt' = ge-felt (ä sounds like e)."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_7_ta_l1",
                speaker = Speaker.ALI,
                passageGerman = "Liebe Freunde, wir treffen uns am Sonntag um 15 Uhr im Park. Bringt bitte etwas zu trinken mit! Wenn es regnet, gehen wir ins Café.",
                promptRomanUrdu = "Reading: Where will everyone go if it rains?",
                options = listOf("Back home", "To the café", "To the cinema"),
                correctIndex = 1,
                explanationRomanUrdu = "'Wenn es regnet, gehen wir ins Café' = we'll go to the café."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_7_ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Write a sentence using 'helfen' or 'gefallen' (with Dativ: mir/dir/ihm/ihr/Ihnen).",
                hintRomanUrdu = "Include: 'mir'/'dir'/'Ihnen' and 'helfen'/'gefällt' (min 4 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("mir", "dir", "ihm", "ihr", "uns", "ihnen"),
                    listOf("gefällt", "gefaellt", "gefallen", "helfe", "hilft", "helfen", "gehört", "gehoert", "schmeckt")
                ),
                minWords = 4,
                sampleAnswerGerman = "Dieser Kurs gefällt mir sehr gut.",
                explanationRomanUrdu = "Dativ pronouns: mir, dir, ihm, ihr, uns, euch, ihnen/Ihnen!"
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_7_tb_h1",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Ich danke Ihnen herzlich für Ihre Hilfe!",
                promptRomanUrdu = "Listening: What is Mr. Weber thanking you for?",
                options = listOf("Help (Hilfe)", "A gift", "Coffee"),
                correctIndex = 0,
                explanationRomanUrdu = "'für Ihre Hilfe' = for your help."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_7_tb_h2",
                speaker = Speaker.ALI,
                audioGerman = "Wollen wir uns morgen Abend im Kino verabreden?",
                promptRomanUrdu = "Listening: Where does Ali want to meet tomorrow evening?",
                options = listOf("At the cinema", "At the station", "At the office"),
                correctIndex = 0,
                explanationRomanUrdu = "'im Kino verabreden' = make plans to meet at the cinema."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_7_tb_s1",
                speaker = Speaker.ALI,
                targetGerman = "Ich helfe dir gern beim Lernen.",
                romanUrduMeaning = "I am happy to help you study.",
                pronunciationTip = "Make sure to say 'dir' in 'helfe dir', not 'dich'!"
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_7_tb_l1",
                speaker = Speaker.SARA,
                passageGerman = "Viele Jugendliche nutzen heute Soziale Medien, um mit Freunden zu chatten. Trotzdem treffen sie sich am Wochenende am liebsten persönlich.",
                promptRomanUrdu = "Reading: What do people prefer on the weekend?",
                options = listOf("Meeting in person", "Only watching TV", "Staying alone"),
                correctIndex = 0,
                explanationRomanUrdu = "'am liebsten persönlich' = prefer meeting face to face."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_7_tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Writing: Thank a friend for an invitation ('Vielen Dank für die Einladung!').",
                hintRomanUrdu = "Include: 'danke'/'dank', 'einladung', and 'komme'/'gern' (min 4 words).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("danke", "dank"),
                    listOf("einladung"),
                    listOf("komme", "gern", "freue", "sehr")
                ),
                minWords = 4,
                sampleAnswerGerman = "Vielen Dank für die Einladung, ich komme gern!",
                explanationRomanUrdu = "This is the most important opening line for A2 and B1 email writing tasks!"
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Dativ Verbs Quick Fix",
                explanationRomanUrdu = "Lock in these 5 verbs — they always take mir/dir/Ihnen: helfen, gefallen, gehören, danken, schmecken.",
                newExamples = listOf(
                    GrammarExample("Danke dir!", "dir", "Thank you!"),
                    GrammarExample("Die Jacke gehört ihm.", "ihm", "This jacket belongs to him.")
                ),
                quickTipRomanUrdu = "Never use 'mich/dich' with these 5 verbs!"
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                title = "Listening Quick Fix: Opinions & Feelings",
                explanationRomanUrdu = "'gefällt mir' (like), 'schmeckt gut' (tastes good), 'danke für...' (thanks for).",
                newExamples = listOf(
                    GrammarExample("Das Buch gefällt mir nicht so gut.", "nicht so gut", "I did not like the book very much.")
                ),
                quickTipRomanUrdu = "Catching 'nicht' is essential — it flips the meaning!"
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Reading Quick Fix: Invitations",
                explanationRomanUrdu = "'Trotzdem' = nevertheless, 'am liebsten' = most of all, 'Wenn es regnet' = if it rains.",
                newExamples = listOf(
                    GrammarExample("Trotzdem kommen alle Freunde.", "Trotzdem", "Nevertheless, all friends are coming.")
                ),
                quickTipRomanUrdu = "Congratulations on finishing A2! Get ready for B1."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Writing Quick Fix: Reply to an Invite",
                explanationRomanUrdu = "'Vielen Dank für die Einladung! Ich komme sehr gern.' or 'Leider habe ich keine Zeit.'",
                newExamples = listOf(
                    GrammarExample("Kann ich etwas mitbringen?", "mitbringen", "Can I bring something along?")
                ),
                quickTipRomanUrdu = "Always include a reason when replying to an invitation!"
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Speaking Quick Fix: Umlaut ä",
                explanationRomanUrdu = "Pronounce 'ä' in 'gefällt' like a short 'e': ge-felt!",
                newExamples = listOf(
                    GrammarExample("Mir gefällt es hier!", "gefällt", "I like it here!")
                ),
                quickTipRomanUrdu = "Skipping is available without losing points."
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                title = "Vocabulary Quick Fix: Friends & Media",
                explanationRomanUrdu = "die Einladung, die Freizeit, gefallen, helfen, gehören, sich verabreden.",
                newExamples = listOf(
                    GrammarExample("Wann verabreden wir uns?", "verabreden", "When should we make plans to meet?")
                ),
                quickTipRomanUrdu = "All of this vocabulary is the foundation for Goethe B1!"
            )
        )
    )
}
