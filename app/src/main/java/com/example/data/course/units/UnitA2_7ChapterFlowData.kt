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
        subtitleRomanUrdu = "Dawat dena, hobbies aur pasand-napasand",
        nextUnitTitle = "B1-1: Zukunft & Pläne",

        learnWords = listOf(
            LearnWordSlide(
                id = "a2_7_einladung",
                speaker = Speaker.SARA,
                german = "Einladung",
                gender = WordGender.DIE,
                plural = "die Einladungen",
                romanUrduMeaning = "dawat (invitation)",
                exampleGerman = "Vielen Dank für die nette Einladung!",
                exampleRomanUrdu = "Achi dawat ka bohat shukriya!",
                characterReactionRomanUrdu = "Sara: Dawat qubool karne ya inkaar karne par hamesha 'Vielen Dank für die Einladung' se shuru karein!",
                visualKey = WordVisualKey.HOBBY_MEDIA
            ),
            LearnWordSlide(
                id = "a2_7_freizeit",
                speaker = Speaker.ALI,
                german = "Freizeit",
                gender = WordGender.DIE,
                romanUrduMeaning = "farigh waqt (free time)",
                exampleGerman = "In meiner Freizeit höre ich gern Podcasts.",
                exampleRomanUrdu = "Apne farigh waqt mein mujhe podcasts sunna pasand hai.",
                characterReactionRomanUrdu = "Ali: German podcasts sunne se Hören aur naye alfaaz tez improve hote hain!",
                visualKey = WordVisualKey.HOBBY_MEDIA
            ),
            LearnWordSlide(
                id = "a2_7_gefallen",
                speaker = Speaker.SARA,
                german = "gefallen",
                romanUrduMeaning = "pasand aana (kisi ko)",
                exampleGerman = "Die neue Serie gefällt mir sehr gut.",
                exampleRomanUrdu = "Nayi series mujhe bohat pasand aayi.",
                characterReactionRomanUrdu = "Sara: 'gefallen' ke saath hamesha Dativ aata hai: mir / dir / ihm / ihr / Ihnen!",
                visualKey = WordVisualKey.HOBBY_MEDIA
            ),
            LearnWordSlide(
                id = "a2_7_helfen",
                speaker = Speaker.ALI,
                german = "helfen",
                romanUrduMeaning = "madad karna",
                exampleGerman = "Kannst du mir bitte beim Umzug helfen?",
                exampleRomanUrdu = "Kya tum meri ghar shift karne mein madad kar sakte ho?",
                characterReactionRomanUrdu = "Ali: 'helfen' bhi pakka Dativ verb hai: Ich helfe DIR (dich nahi!).",
                visualKey = WordVisualKey.OFFICE_MEETING
            ),
            LearnWordSlide(
                id = "a2_7_gehoeren",
                speaker = Speaker.HERR_WEBER,
                german = "gehören",
                romanUrduMeaning = "milkiyat hona (belong to)",
                exampleGerman = "Dieses Buch gehört meiner Kollegin.",
                exampleRomanUrdu = "Yeh kitab meri colleague ki hai.",
                characterReactionRomanUrdu = "Herr Weber: 'Wem gehört das?' = Yeh kis ki cheez hai?",
                visualKey = WordVisualKey.BOOK_QUESTION
            ),
            LearnWordSlide(
                id = "a2_7_verabreden",
                speaker = Speaker.ALI,
                german = "sich verabreden",
                romanUrduMeaning = "milne ka program banana",
                exampleGerman = "Wir verabreden uns am Samstag im Café.",
                exampleRomanUrdu = "Hum hafte ko café mein milne ka program bana rahe hain.",
                characterReactionRomanUrdu = "Sara: 'sich verabreden' reflexive verb hai: Ich verabrede mich, wir verabreden uns!",
                visualKey = WordVisualKey.COFFEE_BREAKFAST
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a2_7_tip_dativ",
            speaker = Speaker.SARA,
            title = "Dativ-Verben (helfen / gefallen / gehören / danken)",
            oneLineIdeaRomanUrdu = "Kuch khaas verbs hamesha Dativ lete hain: mir (mujhe), dir (tumhein), ihm (usse mard), ihr (usse aurat), uns (hamein)!",
            formula = "helfen • gefallen • gehören • danken • schmecken  +  DATIV (mir / dir / Ihnen)",
            examples = listOf(
                GrammarExample("Der Film gefällt mir gut.", "mir (Dativ)", "Mujhe film achi lagi."),
                GrammarExample("Ich helfe dir morgen gern.", "dir (Dativ)", "Main kal khushi se tumhari madad karunga."),
                GrammarExample("Der Kaffee schmeckt uns sehr.", "uns (Dativ)", "Hamein coffee bohat mazay ki lagi.")
            ),
            commonMistakeRomanUrdu = "Ghalat: 'Ich helfe dich.' ya 'Es gefällt mich.'  •  Sahih: 'Ich helfe DIR.' aur 'Es gefällt MIR.'"
        ),

        dialogueTitle = "Weekend Ka Plan Aur Dawat",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Hallo Sara! Hast du am Samstag Zeit? Ich feiere meinen Geburtstag.",
                romanUrdu = "Salam Sara! Kya tumhein hafte ko waqt hai? Main apni salgirah mana raha hoon."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Oh, wie schön! Vielen Dank für die Einladung! Ich komme sehr gern.",
                romanUrdu = "Oh kitna acha! Dawat ka bohat shukriya! Main zaroor aaungi."
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Super! Soll ich dir vorher beim Kochen helfen? Nein, du bist mein Gast!",
                romanUrdu = "Zabardast! 'Khana banane mein madad chahiye?' — Nahi, tum meri mehman ho!"
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Danke! Diese Musik gefällt mir übrigens richtig gut.",
                romanUrdu = "Shukriya! Waise yeh music mujhe waqai bohat pasand aa raha hai."
            )
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a2_7_p_l1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.SARA,
                audioGerman = "Die neue Musik gefällt mir wirklich sehr gut.",
                promptRomanUrdu = "Sara ko naya music kaisa laga?",
                options = listOf("Bohat pasand aaya", "Bilkul bura laga", "Usne suna nahi"),
                correctIndex = 0,
                explanationRomanUrdu = "'gefällt mir wirklich sehr gut' = mujhe waqai bohat pasand aaya."
            ),
            PracticeDrill.TapTheWords(
                id = "a2_7_p_t1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Jumla banayein: 'Kya tum meri madad kar sakte ho?'",
                targetSentenceTokens = listOf("Kannst", "du", "mir", "bitte", "helfen"),
                wordBank = listOf("helfen", "mir", "bitte", "Kannst", "mich", "du"),
                explanationRomanUrdu = "'helfen' ke saath hamesha 'mir' (Dativ) aata hai, 'mich' nahi!"
            ),
            PracticeDrill.MatchingPairs(
                id = "a2_7_p_m1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                promptRomanUrdu = "Freizeit & Dativ alfaaz milayein:",
                pairs = listOf(
                    "die Einladung" to "dawat",
                    "die Freizeit" to "farigh waqt",
                    "gefallen" to "pasand aana",
                    "gehören" to "milkiyat hona"
                ),
                explanationRomanUrdu = "Bohat khoob! Ab aapka poora A2 level base mazboot ho gaya hai!"
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a2_7_p_s1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Vielen Dank für die nette Einladung.",
                romanUrduMeaning = "Achi dawat ka bohat shukriya.",
                tipRomanUrdu = "'Einladung' = Ain-laa-dung."
            ),
            PracticeDrill.ListenAndChoose(
                id = "a2_7_p_l2",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Dieses Handy gehört nicht mir, sondern meinem Kollegen.",
                promptRomanUrdu = "Yeh mobile kis ka hai?",
                options = listOf("Herr Weber ka", "Un ke colleague ka", "Ali ka"),
                correctIndex = 1,
                explanationRomanUrdu = "'sondern meinem Kollegen' = balkeh mere saathi ka."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a2_7_ta_h1",
                speaker = Speaker.ALI,
                audioGerman = "In meiner Freizeit spiele ich Fußball und sehe Dokumentationen.",
                promptRomanUrdu = "Hören: Ali farigh waqt mein kya karta hai?",
                options = listOf("Football khelta aur documentaries dekhta hai", "Sirf sota hai", "Car chalata hai"),
                correctIndex = 0,
                explanationRomanUrdu = "'Fußball und Dokumentationen' = football aur documentaries."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_7_ta_h2",
                speaker = Speaker.SARA,
                audioGerman = "Der Kuchen schmeckt uns allen wunderbar!",
                promptRomanUrdu = "Hören: Cake sab ko kaisa laga?",
                options = listOf("Bohat mazay ka", "Bohot namkeen", "Thanda"),
                correctIndex = 0,
                explanationRomanUrdu = "'schmeckt uns wunderbar' = hamein bohat mazay ka laga."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_7_ta_s1",
                speaker = Speaker.SARA,
                targetGerman = "Die neue Stadt gefällt mir sehr gut.",
                romanUrduMeaning = "Mujhe naya shehar bohat pasand aaya.",
                pronunciationTip = "'gefällt' = ge-felt (ä = e)."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_7_ta_l1",
                speaker = Speaker.ALI,
                passageGerman = "Liebe Freunde, wir treffen uns am Sonntag um 15 Uhr im Park. Bringt bitte etwas zu trinken mit! Wenn es regnet, gehen wir ins Café.",
                promptRomanUrdu = "Lesen: Agar baarish hui to sab kahan jayenge?",
                options = listOf("Ghar wapas", "Café mein", "Cinema mein"),
                correctIndex = 1,
                explanationRomanUrdu = "'Wenn es regnet, gehen wir ins Café' = café jayenge."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_7_ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Ek jumla 'helfen' ya 'gefallen' (Dativ: mir/dir/ihm/ihr/Ihnen) ke saath likhein.",
                hintRomanUrdu = "Shamil karein: 'mir'/'dir'/'Ihnen' aur 'helfen'/'gefällt' (min 4 alfaaz).",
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
                promptRomanUrdu = "Hören: Herr Weber kis baat ka shukriya ada kar rahe hain?",
                options = listOf("Madad (Hilfe) ka", "Gift ka", "Coffee ka"),
                correctIndex = 0,
                explanationRomanUrdu = "'für Ihre Hilfe' = aapki madad ka."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a2_7_tb_h2",
                speaker = Speaker.ALI,
                audioGerman = "Wollen wir uns morgen Abend im Kino verabreden?",
                promptRomanUrdu = "Hören: Ali kal shaam kahan milna chahta hai?",
                options = listOf("Cinema mein", "Station par", "Office mein"),
                correctIndex = 0,
                explanationRomanUrdu = "'im Kino verabreden' = cinema mein milne ka plan."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a2_7_tb_s1",
                speaker = Speaker.ALI,
                targetGerman = "Ich helfe dir gern beim Lernen.",
                romanUrduMeaning = "Main parhne mein khushi se tumhari madad karta hoon.",
                pronunciationTip = "'helfe dir' mein pakka 'dir' bolein, 'dich' nahi!"
            ),
            ChapterTestItem.ReadingMcq(
                id = "a2_7_tb_l1",
                speaker = Speaker.SARA,
                passageGerman = "Viele Jugendliche nutzen heute Soziale Medien, um mit Freunden zu chatten. Trotzdem treffen sie sich am Wochenende am liebsten persönlich.",
                promptRomanUrdu = "Lesen: Weekend par log zyada kya pasand karte hain?",
                options = listOf("Asal mein / personally milna", "Sirf TV dekhna", "Akele rehna"),
                correctIndex = 0,
                explanationRomanUrdu = "'am liebsten persönlich' = sab se zyada rubaru milna."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a2_7_tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Ek dost ki dawat ka shukriya likhein ('Vielen Dank für die Einladung!').",
                hintRomanUrdu = "Shamil karein: 'danke'/'dank', 'einladung' aur 'komme'/'gern' (min 4 alfaaz).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("danke", "dank"),
                    listOf("einladung"),
                    listOf("komme", "gern", "freue", "sehr")
                ),
                minWords = 4,
                sampleAnswerGerman = "Vielen Dank für die Einladung, ich komme gern!",
                explanationRomanUrdu = "Yeh A2 aur B1 dono exams ke Schreiben email ka sab se important start hai!"
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Dativ-Verben Quick Fix",
                explanationRomanUrdu = "In 5 verbs ko pakka yaad rakhein — inke saath hamesha mir/dir/Ihnen aata hai: helfen, gefallen, gehören, danken, schmecken.",
                newExamples = listOf(
                    GrammarExample("Danke dir!", "dir", "Tumhara shukriya!"),
                    GrammarExample("Die Jacke gehört ihm.", "ihm", "Yeh jacket uski hai.")
                ),
                quickTipRomanUrdu = "'mich/dich' ko in 5 verbs ke saath kabhi na lagayein!"
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                title = "Hören Quick Fix: Opinions & Feelings",
                explanationRomanUrdu = "'gefällt mir' (pasand), 'schmeckt gut' (mazaydar), 'danke für...' (shukriya).",
                newExamples = listOf(
                    GrammarExample("Das Buch gefällt mir nicht so gut.", "nicht so gut", "Mujhe kitab kuch khaas pasand nahi aayi.")
                ),
                quickTipRomanUrdu = "'nicht' sunna bohat zaroori hai — meaning ulta ho jata hai!"
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Lesen Quick Fix: Invitations",
                explanationRomanUrdu = "'Trotzdem' = phir bhi, 'am liebsten' = sab se zyada, 'Wenn es regnet' = agar baarish ho.",
                newExamples = listOf(
                    GrammarExample("Trotzdem kommen alle Freunde.", "Trotzdem", "Phir bhi saare dost aate hain.")
                ),
                quickTipRomanUrdu = "A2 khatam karne par mubarak! Ab B1 ke liye tayar ho jayein."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Schreiben Quick Fix: Reply to Invite",
                explanationRomanUrdu = "'Vielen Dank für die Einladung! Ich komme sehr gern.' ya 'Leider habe ich keine Zeit.'",
                newExamples = listOf(
                    GrammarExample("Kann ich etwas mitbringen?", "mitbringen", "Kya main kuch saath la sakta hoon?")
                ),
                quickTipRomanUrdu = "Dawat ke jawab mein zaroor wajeh likhein!"
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Sprechen Quick Fix: Umlaut ä",
                explanationRomanUrdu = "'gefällt' mein 'ä' ko 'e' ki tarah bolein: ge-felt!",
                newExamples = listOf(
                    GrammarExample("Mir gefällt es hier!", "gefällt", "Mujhe yahan acha lagta hai!")
                ),
                quickTipRomanUrdu = "Skip bina number katwaye available hai."
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                title = "Vocabulary Quick Fix: Dosti & Media",
                explanationRomanUrdu = "die Einladung, die Freizeit, gefallen, helfen, gehören, sich verabreden.",
                newExamples = listOf(
                    GrammarExample("Wann verabreden wir uns?", "verabreden", "Hum kab milne ka plan banayein?")
                ),
                quickTipRomanUrdu = "Goethe B1 ke liye yeh saari vocabulary bunyad hai!"
            )
        )
    )
}
