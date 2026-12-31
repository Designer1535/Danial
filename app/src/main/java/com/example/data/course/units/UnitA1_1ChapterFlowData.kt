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

object UnitA1_1ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A1_1",
        code = "A1-1",
        titleGerman = "Grundlagen & Alltag",
        subtitleRomanUrdu = "A1 quick revision: der/die/das, sein/haben, Akkusativ aur sawal",
        nextUnitTitle = "A2-1: Alltag & Tagesablauf",

        learnWords = listOf(
            LearnWordSlide(
                id = "a1_vorstellen",
                speaker = Speaker.ALI,
                german = "sich vorstellen",
                romanUrduMeaning = "apna taaruf karwana",
                exampleGerman = "Darf ich mich vorstellen? Ich heiße Ali.",
                exampleRomanUrdu = "Kya main apna taaruf karwa sakta hoon? Mera naam Ali hai.",
                characterReactionRomanUrdu = "Sara: Har interview aur class mein pehla jumla — bohat zaroori!",
                visualKey = WordVisualKey.BOOK_QUESTION
            ),
            LearnWordSlide(
                id = "a1_moechte",
                speaker = Speaker.SARA,
                german = "möchten",
                romanUrduMeaning = "chahna (izzat se / polite)",
                exampleGerman = "Ich möchte bitte einen Tee trinken.",
                exampleRomanUrdu = "Main meharbani karke ek chai peena chahta hoon.",
                characterReactionRomanUrdu = "Sara: 'Ich will' se zyada polite hamesha 'Ich möchte' hai!",
                visualKey = WordVisualKey.COFFEE_BREAKFAST
            ),
            LearnWordSlide(
                id = "a1_tisch",
                speaker = Speaker.HERR_WEBER,
                german = "Tisch",
                gender = WordGender.DER,
                plural = "die Tische",
                romanUrduMeaning = "mez / table",
                exampleGerman = "Ich suche einen Tisch für zwei Personen.",
                exampleRomanUrdu = "Main do logon ke liye ek table dhoondh raha hoon.",
                characterReactionRomanUrdu = "Sara: Dekha? 'der Tisch' Akkusativ mein 'einen Tisch' ban gaya!",
                visualKey = WordVisualKey.OFFICE_MEETING
            ),
            LearnWordSlide(
                id = "a1_frage",
                speaker = Speaker.SARA,
                german = "Frage",
                gender = WordGender.DIE,
                plural = "die Fragen",
                romanUrduMeaning = "sawal",
                exampleGerman = "Ich habe eine Frage zur Grammatik.",
                exampleRomanUrdu = "Mera grammar ke mutalliq ek sawal hai.",
                characterReactionRomanUrdu = "Ali: Sharmayein mat — class mein sawal poochna bohat acha hai!",
                visualKey = WordVisualKey.BOOK_QUESTION
            ),
            LearnWordSlide(
                id = "a1_buch",
                speaker = Speaker.ALI,
                german = "Buch",
                gender = WordGender.DAS,
                plural = "die Bücher",
                romanUrduMeaning = "kitab",
                exampleGerman = "Ich lese ein Buch auf Deutsch.",
                exampleRomanUrdu = "Main German mein ek kitab parh raha hoon.",
                characterReactionRomanUrdu = "Sara: 'das Buch' Akkusativ mein bhi 'ein Buch' hi rehta hai.",
                visualKey = WordVisualKey.BOOK_QUESTION
            ),
            LearnWordSlide(
                id = "a1_verstehen",
                speaker = Speaker.ALI,
                german = "verstehen",
                romanUrduMeaning = "samajhna",
                exampleGerman = "Entschuldigung, ich verstehe das nicht.",
                exampleRomanUrdu = "Maaf kijiye, mujhe yeh samajh nahi aaya.",
                characterReactionRomanUrdu = "Herr Weber: Germany mein yeh kehna bilkul normal hai — log madad karte hain!",
                visualKey = WordVisualKey.BOOK_QUESTION
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a1_tip_akkusativ",
            speaker = Speaker.SARA,
            title = "Akkusativ Shortcut (Sirf DER badalta hai!)",
            oneLineIdeaRomanUrdu = "Jab koi cheez kaam ka object ho (ich habe / ich suche / ich kaufe), to sirf MASCULINE 'der / ein' badal kar 'den / einen' ban jata hai!",
            formula = "der → den / einen   •   die → die / eine   •   das → das / ein",
            examples = listOf(
                GrammarExample("Ich kaufe einen Apfel.", "der → einen", "Main ek seb kharid raha hoon."),
                GrammarExample("Ich habe eine Frage.", "die → eine (same)", "Mera ek sawal hai."),
                GrammarExample("Wir lesen das Buch.", "das → das (same)", "Hum kitab parh rahe hain.")
            ),
            commonMistakeRomanUrdu = "Ghalat: 'Ich habe ein Kaffee.'  •  Sahih: 'Ich habe einen Kaffee.' (kyunke Kaffee = der Kaffee)"
        ),

        dialogueTitle = "Ali aur Sara — Pehla Din Class Mein",
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Hallo! Willkommen im Kurs. Wie heißt du?",
                romanUrdu = "Hello! Course mein khush-aamdeed. Tumhara naam kya hai?"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Hallo! Ich heiße Ali und komme aus Pakistan.",
                romanUrdu = "Hello! Mera naam Ali hai aur main Pakistan se hoon."
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Schön, Ali! Hast du schon ein Buch?",
                romanUrdu = "Bohat acha Ali! Kya tumhare paas pehle se kitab hai?"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Ja, aber ich habe eine Frage. Können Sie langsamer sprechen?",
                romanUrdu = "Jee, lekin mera ek sawal hai. Kya aap thora ahista bol sakti hain?"
            ),
            DialogueLine(
                speaker = Speaker.SARA,
                german = "Natürlich! Wir lernen Schritt für Schritt.",
                romanUrdu = "Bilkul! Hum qadam ba qadam seekhenge."
            )
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a1_p_l1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.SARA,
                audioGerman = "Ich möchte bitte einen Kaffee trinken.",
                promptRomanUrdu = "Sara ne kya order kiya?",
                options = listOf("Ek coffee peena chahti hain", "Ek chai kharidna chahti hain", "Ek kitab parhna chahti hain"),
                correctIndex = 0,
                explanationRomanUrdu = "'einen Kaffee trinken' = coffee peena, 'möchte' = polite 'chahna'."
            ),
            PracticeDrill.TapTheWords(
                id = "a1_p_t1",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Jumla banayein: 'Mera ek sawal hai.'",
                targetSentenceTokens = listOf("Ich", "habe", "eine", "Frage"),
                wordBank = listOf("Frage", "einen", "Ich", "eine", "habe"),
                explanationRomanUrdu = "'die Frage' feminine hai, is liye 'eine Frage' aayega ('einen' sirf der ke liye hai)."
            ),
            PracticeDrill.MatchingPairs(
                id = "a1_p_m1",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.ALI,
                promptRomanUrdu = "Sahi joriyan milayein:",
                pairs = listOf(
                    "der Tisch" to "mez / table",
                    "die Frage" to "sawal",
                    "das Buch" to "kitab",
                    "verstehen" to "samajhna"
                ),
                explanationRomanUrdu = "Der (blue), die (red), das (green) — article ke saath yaad rakhna bohat aasan hota hai!"
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a1_p_s1",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Entschuldigung, ich verstehe das nicht.",
                romanUrduMeaning = "Maaf kijiye, mujhe yeh samajh nahi aaya.",
                tipRomanUrdu = "'Entschuldigung' ko tukron mein bolein: Ent-schul-di-gung."
            ),
            PracticeDrill.TapTheWords(
                id = "a1_p_t2",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.HERR_WEBER,
                promptRomanUrdu = "Jumla banayein: 'Main ek table dhoondh raha hoon.'",
                targetSentenceTokens = listOf("Ich", "suche", "einen", "Tisch"),
                wordBank = listOf("Tisch", "ein", "suche", "einen", "Ich"),
                explanationRomanUrdu = "'der Tisch' + Akkusativ ('suche') = 'einen Tisch'!"
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a1_ta_h1",
                speaker = Speaker.ALI,
                audioGerman = "Ich heiße Ali und komme aus Pakistan.",
                promptRomanUrdu = "Hören: Ali kahan se hai?",
                options = listOf("Deutschland", "Pakistan", "Türkei"),
                correctIndex = 1,
                explanationRomanUrdu = "'komme aus Pakistan' = main Pakistan se hoon."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a1_ta_h2",
                speaker = Speaker.SARA,
                audioGerman = "Ich habe eine Frage zum Kurs.",
                promptRomanUrdu = "Hören: Sara ko kya hai?",
                options = listOf("Ek sawal", "Ek gaari", "Ek meeting"),
                correctIndex = 0,
                explanationRomanUrdu = "'eine Frage' = ek sawal."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a1_ta_s1",
                speaker = Speaker.SARA,
                targetGerman = "Ich möchte bitte einen Tee.",
                romanUrduMeaning = "Main meharbani karke ek chai chahta hoon.",
                pronunciationTip = "'möchte' mein 'ö' gol hont bana kar bolein."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a1_ta_l1",
                speaker = Speaker.ALI,
                passageGerman = "Hallo! Ich bin Hamza. Ich wohne in München und lerne jeden Tag Deutsch. Ich habe ein Buch und einen Laptop.",
                promptRomanUrdu = "Lesen: Hamza kahan rehta hai?",
                options = listOf("Berlin", "München", "Hamburg"),
                correctIndex = 1,
                explanationRomanUrdu = "'Ich wohne in München.'"
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a1_ta_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Apna mukhtasar taaruf likhein (naam + kahan se hain).",
                hintRomanUrdu = "Shamil karein: 'ich', 'heiße' (ya 'bin') aur 'aus' (min 5 alfaaz).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ich"),
                    listOf("heiße", "heisse", "bin"),
                    listOf("aus")
                ),
                minWords = 5,
                sampleAnswerGerman = "Hallo, ich heiße Danial und komme aus Pakistan.",
                explanationRomanUrdu = "'Ich heiße ... und komme aus ...' sab se basic aur sahi German taaruf hai."
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a1_tb_h1",
                speaker = Speaker.HERR_WEBER,
                audioGerman = "Können Sie bitte langsamer sprechen?",
                promptRomanUrdu = "Hören: Speaker kya guzarish kar rahe hain?",
                options = listOf("Zor se bolein", "Ahista bolein", "Chup rahein"),
                correctIndex = 1,
                explanationRomanUrdu = "'langsamer sprechen' = thora ahista bolna."
            ),
            ChapterTestItem.ListeningMcq(
                id = "a1_tb_h2",
                speaker = Speaker.ALI,
                audioGerman = "Ich suche einen Tisch für zwei Personen.",
                promptRomanUrdu = "Hören: Kitne logon ke liye table chahiye?",
                options = listOf("1", "2", "4"),
                correctIndex = 1,
                explanationRomanUrdu = "'für zwei Personen' = do logon ke liye."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a1_tb_s1",
                speaker = Speaker.ALI,
                targetGerman = "Ich lerne jeden Tag Deutsch.",
                romanUrduMeaning = "Main rozana German seekhta hoon.",
                pronunciationTip = "'Deutsch' mein 'eu' ko 'oi' ki tarah bolein."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a1_tb_l1",
                speaker = Speaker.SARA,
                passageGerman = "Der Kurs beginnt um zehn Uhr. Bitte bringen Sie ein Buch und einen Stift mit.",
                promptRomanUrdu = "Lesen: Class mein kya lana hai?",
                options = listOf("Sirf coffee", "Ek kitab aur ek pen", "Laptop"),
                correctIndex = 1,
                explanationRomanUrdu = "'ein Buch und einen Stift' = ek kitab aur ek pen."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a1_tb_w1",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Schreiben: Polite tariqay se ek coffee ya chai order karein.",
                hintRomanUrdu = "Shamil karein: 'ich', 'möchte' aur 'bitte' (min 4 alfaaz).",
                requiredKeywordsAnyGroup = listOf(
                    listOf("ich"),
                    listOf("möchte", "moechte"),
                    listOf("bitte")
                ),
                minWords = 4,
                sampleAnswerGerman = "Ich möchte bitte einen Kaffee.",
                explanationRomanUrdu = "'Ich möchte bitte einen Kaffee / Tee.' — polite aur bilkul durust!"
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "Akkusativ Quick Fix",
                explanationRomanUrdu = "Yaad rakhein: 'haben / suchen / kaufen / brauchen' ke saath sirf DER badal kar DEN/EINEN banta hai.",
                newExamples = listOf(
                    GrammarExample("Ich brauche einen Stift.", "der → einen", "Mujhe ek pen chahiye."),
                    GrammarExample("Ich nehme eine Suppe.", "die → eine", "Main ek soup leta hoon.")
                ),
                quickTipRomanUrdu = "die aur das kabhi nahi badalte Akkusativ mein!"
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.ALI,
                title = "Hören Quick Fix: Polite Phrases",
                explanationRomanUrdu = "A1 listening mein key words pakrein: 'aus' (country), 'möchte' (want), 'langsamer' (slower).",
                newExamples = listOf(
                    GrammarExample("Ich wohne in Köln.", "in + shehar", "Main Cologne mein rehta hoon."),
                    GrammarExample("Wiederholen Sie das bitte.", "wiederholen", "Meharbani karke dobara bolein.")
                ),
                quickTipRomanUrdu = "Pehle Ahista button se sunain."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Lesen Quick Fix: Objects & Places",
                explanationRomanUrdu = "Text mein sheharon ke naam (capital letters) aur numbers foran highlight karein.",
                newExamples = listOf(
                    GrammarExample("Sie wohnt in Frankfurt.", "Frankfurt", "Woh Frankfurt mein rehti hai.")
                ),
                quickTipRomanUrdu = "Har German noun capital letter se shuru hota hai!"
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Schreiben Quick Fix: Apna Taaruf",
                explanationRomanUrdu = "Verb hamesha DOOSRI position par rakhein: 'Ich heiße...' ya 'Ich komme aus...'.",
                newExamples = listOf(
                    GrammarExample("Ich wohne in Lahore.", "wohne (Pos 2)", "Main Lahore mein rehta hoon.")
                ),
                quickTipRomanUrdu = "Noun aur 'Ich' sentence start mein capital rakhein."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Sprechen Quick Fix: Umlauts & 'ch'",
                explanationRomanUrdu = "'eu' = 'oi' (Deutsch), aur 'ö' = gol hont ke saath 'e'.",
                newExamples = listOf(
                    GrammarExample("Guten Tag, ich heiße Ali.", "heiße", "Salam, mera naam Ali hai.")
                ),
                quickTipRomanUrdu = "Speech fail ho to skip bina marks kate ho sakta hai!"
            ),
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                title = "Vocabulary Quick Fix: Articles",
                explanationRomanUrdu = "Blue = der, Red = die, Green = das — rang ke saath articles dimagh mein jaldi baithte hain.",
                newExamples = listOf(
                    GrammarExample("Das Handy liegt hier.", "das Handy", "Mobile phone yahan rakha hai.")
                ),
                quickTipRomanUrdu = "Revision tab mein words repeat karte rahein."
            )
        )
    )
}
