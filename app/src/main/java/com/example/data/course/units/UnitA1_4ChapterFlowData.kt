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

object UnitA1_4ChapterFlowData {
    val content: ChapterFlowContent = ChapterFlowContent(
        unitId = "A1_4",
        code = "A1-4",
        titleGerman = "Meine Familie & Wohnung",
        subtitleRomanUrdu = "Episode 3 (Nicos Weg style): Family, roommates, rooms & furniture with mein/dein/kein",
        nextUnitTitle = "A1-5: Unterwegs in der Stadt",

        learnWords = listOf(
            LearnWordSlide(
                id = "a1_4_familie",
                speaker = Speaker.ALI,
                german = "Familie",
                gender = WordGender.DIE,
                plural = "Familien",
                romanUrduMeaning = "family (Eltern = parents, Bruder = brother, Schwester = sister)",
                exampleGerman = "Meine Familie wohnt in Lahore, aber mein Bruder lebt hier.",
                exampleRomanUrdu = "My family lives in Lahore, but my brother lives here.",
                characterReactionRomanUrdu = "Ali: I call my parents every Sunday evening!",
                visualKey = WordVisualKey.SOFA_EVENING
            ),
            LearnWordSlide(
                id = "a1_4_wohnung",
                speaker = Speaker.OMAR,
                german = "Wohnung",
                gender = WordGender.DIE,
                plural = "Wohnungen",
                romanUrduMeaning = "apartment / flat",
                exampleGerman = "Unsere Wohnung ist klein, aber sehr hell und ruhig.",
                exampleRomanUrdu = "Our apartment is small, but very bright and quiet.",
                characterReactionRomanUrdu = "Omar: Big windows make a German winter feel way brighter!",
                visualKey = WordVisualKey.HOME_KEY
            ),
            LearnWordSlide(
                id = "a1_4_zimmer",
                speaker = Speaker.SARA,
                german = "Zimmer",
                gender = WordGender.DAS,
                plural = "Zimmer",
                romanUrduMeaning = "room (Wohnzimmer, Schlafzimmer, Badezimmer)",
                exampleGerman = "Die Wohnung hat zwei Zimmer, eine Küche und ein Bad.",
                exampleRomanUrdu = "The flat has two rooms, a kitchen, and a bathroom.",
                characterReactionRomanUrdu = "Sara: In Germany, kitchens and bathrooms don't count as 'Zimmer'!",
                visualKey = WordVisualKey.HOME_KEY
            ),
            LearnWordSlide(
                id = "a1_4_kueche",
                speaker = Speaker.LENA,
                german = "Küche",
                gender = WordGender.DIE,
                plural = "Küchen",
                romanUrduMeaning = "kitchen",
                exampleGerman = "In der Küche gibt es einen Herd und einen Tisch.",
                exampleRomanUrdu = "In the kitchen there is a stove and a table.",
                characterReactionRomanUrdu = "Lena: Always check if a flat includes an 'Einbauküche' (fitted kitchen)!",
                visualKey = WordVisualKey.COFFEE_BREAKFAST
            ),
            LearnWordSlide(
                id = "a1_4_miete",
                speaker = Speaker.HERR_WEBER,
                german = "Miete",
                gender = WordGender.DIE,
                plural = "Mieten",
                romanUrduMeaning = "rent (Warmmiete = incl. heating & water)",
                exampleGerman = "Die Miete beträgt sechshundert Euro warm.",
                exampleRomanUrdu = "The rent is 600 euros with utilities.",
                characterReactionRomanUrdu = "Herr Weber: Always ask whether the price is 'kalt' or 'warm'!",
                visualKey = WordVisualKey.PRICE_TAG
            ),
            LearnWordSlide(
                id = "a1_4_balkon",
                speaker = Speaker.BRUNO,
                german = "Balkon",
                gender = WordGender.DER,
                plural = "Balkone",
                romanUrduMeaning = "balcony",
                exampleGerman = "Leider gibt es keinen Balkon in dieser Wohnung.",
                exampleRomanUrdu = "Unfortunately there is no balcony in this apartment.",
                characterReactionRomanUrdu = "Bruno: Brumm! No balcony, no sunny afternoon naps!",
                visualKey = WordVisualKey.SOFA_EVENING
            )
        ),

        grammarTip = ShortGrammarTip(
            id = "a1_4_tip_mein_kein",
            speaker = Speaker.SARA,
            title = "mein / dein / kein & es gibt",
            oneLineIdeaRomanUrdu = "'mein/dein/kein' follow the exact same ending rule as 'ein/eine/einen' — and 'es gibt' ALWAYS takes Akkusativ!",
            formula = "der → mein / kein (Akk: meinen/keinen)  •  die → meine / keine  •  das → mein / kein",
            examples = listOf(
                GrammarExample("Das ist mein Bruder.", "der Bruder → mein", "This is my brother."),
                GrammarExample("Das ist meine Schwester.", "die Schwester → meine", "This is my sister."),
                GrammarExample("Es gibt keinen Balkon.", "es gibt + Akkusativ!", "There is no balcony."),
                GrammarExample("Es gibt eine Küche.", "die Küche → eine", "There is a kitchen.")
            ),
            commonMistakeRomanUrdu = "Use 'kein' (not 'nicht') before nouns! Say 'Ich habe keinen Garten' — never 'nicht einen Garten'."
        ),

        dialogueTitle = "Episode 3: Omar & Ali Show Their Shared Flat",
        dialogueLines = listOf(
            DialogueLine(Speaker.OMAR, "Komm rein, Ali! Das ist unsere WG — die Wohnung hat drei Zimmer.", "Come in, Ali! This is our shared flat — it has three rooms."),
            DialogueLine(Speaker.ALI, "Wow, sehr schön! Gibt es eine große Küche?", "Wow, very nice! Is there a big kitchen?"),
            DialogueLine(Speaker.OMAR, "Ja, in der Küche gibt es einen Tisch und vier Stühle. Leider keinen Balkon.", "Yes, in the kitchen there is a table and four chairs. Unfortunately no balcony."),
            DialogueLine(Speaker.ALI, "Kein Problem! Wohnt deine Familie auch in Berlin?", "No problem! Does your family also live in Berlin?"),
            DialogueLine(Speaker.OMAR, "Nein, meine Eltern wohnen in München, aber meine Schwester studiert hier.", "No, my parents live in Munich, but my sister studies here."),
            DialogueLine(Speaker.ALI, "Wie hoch ist die Miete für mein Zimmer?", "How much is the rent for my room?"),
            DialogueLine(Speaker.OMAR, "Vierhundertfünfzig Euro warm — Internet inklusive!", "450 euros warm — internet included!"),
            DialogueLine(Speaker.BRUNO, "Brumm! Guter Preis für Berlin — sofort zuschlagen!", "Grumble! Good price for Berlin — take it right away!")
        ),

        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "a1_4_p1",
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.OMAR,
                audioGerman = "Die Wohnung hat zwei Zimmer und eine Küche, aber keinen Balkon.",
                promptRomanUrdu = "What is MISSING from the apartment?",
                options = listOf("A balcony", "A kitchen", "A bedroom"),
                correctIndex = 0,
                explanationRomanUrdu = "'aber keinen Balkon' = but no balcony."
            ),
            PracticeDrill.MatchingPairs(
                id = "a1_4_p2",
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.SARA,
                promptRomanUrdu = "Match the family & home words",
                pairs = listOf(
                    "die Eltern" to "parents",
                    "die Küche" to "kitchen",
                    "die Miete" to "rent",
                    "der Balkon" to "balcony"
                ),
                explanationRomanUrdu = "Plural 'die Eltern' (parents) always uses a plural verb like 'wohnen'."
            ),
            PracticeDrill.TapTheWords(
                id = "a1_4_p3",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.BRUNO,
                promptRomanUrdu = "Build: 'There is no balcony.'",
                targetSentenceTokens = listOf("Es", "gibt", "keinen", "Balkon."),
                wordBank = listOf("keinen", "Balkon.", "Es", "kein", "gibt"),
                explanationRomanUrdu = "After 'es gibt', masculine nouns always take '-en' (keinen Balkon)."
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "a1_4_p4",
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                targetGerman = "Meine Wohnung hat zwei Zimmer und eine Küche.",
                romanUrduMeaning = "My apartment has two rooms and a kitchen.",
                tipRomanUrdu = "Round your lips tightly for 'ü' in 'Küche'."
            )
        ),

        testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a1_4_ta1",
                speaker = Speaker.OMAR,
                audioGerman = "Die Miete für mein Zimmer ist vierhundertfünfzig Euro warm.",
                promptRomanUrdu = "What does 'warm' mean for German rent?",
                options = listOf("Heating and utilities included", "Only in summer", "No furniture included"),
                correctIndex = 0,
                explanationRomanUrdu = "'Warmmiete' includes heating, water, and building fees."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a1_4_ta2",
                speaker = Speaker.SARA,
                targetGerman = "Das ist meine Familie. Mein Bruder wohnt in Berlin.",
                romanUrduMeaning = "This is my family. My brother lives in Berlin.",
                pronunciationTip = "'meine' with 'e' for feminine 'Familie'; 'mein' for masculine 'Bruder'."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a1_4_ta3",
                speaker = Speaker.LENA,
                passageGerman = "Annas Wohnung ist klein, aber hell. Sie hat ein Schlafzimmer, eine Küche und ein Bad. Es gibt leider keinen Garten.",
                promptRomanUrdu = "How is Anna's apartment described?",
                options = listOf("Small, bright, no garden", "Big with a large garden", "Dark and noisy"),
                correctIndex = 0,
                explanationRomanUrdu = "'klein, aber hell' and 'keinen Garten'."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a1_4_ta4",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Write 1 short sentence describing your home or family using 'mein/meine' or 'es gibt'.",
                hintRomanUrdu = "Pattern: Meine Wohnung hat ... / Es gibt ...",
                requiredKeywordsAnyGroup = listOf(
                    listOf("mein", "meine", "es"),
                    listOf("zimmer", "küche", "kueche", "familie", "bruder", "schwester", "wohnung", "gibt")
                ),
                minWords = 4,
                sampleAnswerGerman = "Meine Wohnung hat zwei Zimmer und eine Küche.",
                explanationRomanUrdu = "Remember capital letters on all nouns!"
            )
        ),

        testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "a1_4_tb1",
                speaker = Speaker.ALI,
                audioGerman = "Meine Eltern wohnen in Lahore, aber meine Schwester studiert in München.",
                promptRomanUrdu = "Where does Ali's sister study?",
                options = listOf("Munich", "Lahore", "Hamburg"),
                correctIndex = 0,
                explanationRomanUrdu = "'studiert in München' = studies in Munich."
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "a1_4_tb2",
                speaker = Speaker.BRUNO,
                targetGerman = "In unserer Wohnung gibt es leider keinen Balkon.",
                romanUrduMeaning = "Unfortunately there is no balcony in our flat.",
                pronunciationTip = "Stress 'LEI-der' and 'KEI-nen'."
            ),
            ChapterTestItem.ReadingMcq(
                id = "a1_4_tb3",
                speaker = Speaker.HERR_WEBER,
                passageGerman = "Frage: Hast du einen Bruder? Antwort: Nein, ich habe keinen Bruder, aber eine Schwester.",
                promptRomanUrdu = "Which negation word is used before 'Bruder'?",
                options = listOf("keinen", "nicht", "ohne"),
                correctIndex = 0,
                explanationRomanUrdu = "Negate nouns with 'kein / keine / keinen'."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "a1_4_tb4",
                speaker = Speaker.OMAR,
                promptRomanUrdu = "Write a sentence saying what your flat does NOT have using 'kein/keine/keinen'.",
                hintRomanUrdu = "Example: Es gibt keinen Balkon.",
                requiredKeywordsAnyGroup = listOf(
                    listOf("kein", "keine", "keinen"),
                    listOf("balkon", "garten", "auto", "zimmer", "küche", "kueche", "fernseher")
                ),
                minWords = 3,
                sampleAnswerGerman = "Es gibt keinen Balkon.",
                explanationRomanUrdu = "Use 'keinen' for der-nouns after 'haben' or 'es gibt'."
            )
        ),

        reLessonsByTag = mapOf(
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = Speaker.OMAR,
                title = "Rooms & Rent Mini Guide",
                explanationRomanUrdu = "In German ads, '2-Zimmer-Wohnung' means 2 living/bedrooms plus kitchen & bath.",
                newExamples = listOf(
                    GrammarExample("Kaltmiete vs. Warmmiete", "Rent types", "Base rent vs. rent incl. utilities")
                ),
                quickTipRomanUrdu = "Try our Flat Viewing dialogue inside Speaking Studio!"
            ),
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.SARA,
                title = "mein / dein / kein Endings",
                explanationRomanUrdu = "Add '-e' for die and plural nouns; add '-en' for der in Akkusativ.",
                newExamples = listOf(
                    GrammarExample("meine Mutter / meine Eltern", "die / plural → -e", "my mother / parents"),
                    GrammarExample("keinen Balkon", "der + es gibt → -en", "no balcony")
                ),
                quickTipRomanUrdu = "Never use 'nicht' in place of 'kein' before a noun."
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = Speaker.LENA,
                title = "Catch 'leider' (unfortunately)",
                explanationRomanUrdu = "'Leider' warns you something is missing or negative in the sentence.",
                newExamples = listOf(
                    GrammarExample("Leider keinen Balkon.", "Negative clue", "Unfortunately no balcony.")
                ),
                quickTipRomanUrdu = "Spot 'kein' right after 'leider' or 'aber'."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = Speaker.ALI,
                title = "Describing Your Home",
                explanationRomanUrdu = "Combine 2 adjectives: 'klein, aber hell' or 'ruhig und modern'.",
                newExamples = listOf(
                    GrammarExample("Unsere Wohnung ist ruhig und hell.", "Natural description", "Our flat is quiet and bright.")
                ),
                quickTipRomanUrdu = "Focus on clear 'ch' in 'Küche' (soft whisper)."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = Speaker.SARA,
                title = "Flat Ad Abbreviations",
                explanationRomanUrdu = "You will often see: '2 Zi.' (2 rooms), 'EBK' (fitted kitchen), 'WM' (warm rent).",
                newExamples = listOf(
                    GrammarExample("2 Zi., EBK, Balkon", "Real German flat ad", "2 rooms, fitted kitchen, balcony")
                ),
                quickTipRomanUrdu = "Real-world German uses short codes in housing ads!"
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Simple Housing Pattern",
                explanationRomanUrdu = "Start with 'Es gibt ...' or 'Meine Wohnung hat ...' to stay clear.",
                newExamples = listOf(
                    GrammarExample("Meine Wohnung hat eine Küche.", "Clear A1 sentence", "My flat has a kitchen.")
                ),
                quickTipRomanUrdu = "Type 'ue' for ü in 'Kueche' if needed."
            )
        )
    )
}
