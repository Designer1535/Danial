package com.example.audio

import com.example.data.course.ChapterTestItem
import com.example.data.course.CourseCatalog
import com.example.data.course.MockExamCatalog
import com.example.data.course.MockQuestionType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CourseAndGradingIntegrityTest {

    @Test
    fun writingRejectsSubstringCheatAndGarbage() {
        val groups = listOf(listOf("hallo", "guten"), listOf("ich"), listOf("bin", "heiße", "heisse"))

        // Substring trap: "nicht" contains "ich", "am" in "name", etc.
        val sub = GermanWritingEvaluator.evaluateGroups("hallo nicht name bin", groups, 3)
        assertFalse("Substring 'ich' inside 'nicht' must NOT pass", sub.passed)

        // Too short
        val short = GermanWritingEvaluator.evaluateGroups("hallo ich", groups, 3)
        assertFalse(short.passed)

        // Repeated spam
        val spam = GermanWritingEvaluator.evaluateGroups("hallo ich bin bin bin bin", groups, 3)
        assertFalse("Repeated word spam must NOT pass", spam.passed)

        // Junk / gibberish
        val junk = GermanWritingEvaluator.evaluateGroups("hallo ich bin asdfgh", groups, 3)
        assertFalse("Junk token must NOT pass", junk.passed)

        // English sentence trap
        val eng = GermanWritingEvaluator.evaluateGroups("hello this is my name hallo ich bin", groups, 3)
        assertFalse("Mostly English text must NOT pass", eng.passed)

        // Genuine German answers pass (including umlaut folding)
        assertTrue(GermanWritingEvaluator.evaluateGroups("Hallo, ich bin Danial.", groups, 3).passed)
        assertTrue(GermanWritingEvaluator.evaluateGroups("Guten Tag, ich heisse Ali.", groups, 3).passed)
        assertTrue(GermanWritingEvaluator.evaluateGroups("Hallo, ich heiße Sara.", groups, 3).passed)
    }

    @Test
    fun speakingRejectsExtraWordStuffing() {
        val clean = evaluateSpokenMatch("Ich trinke Kaffee.", "Ich trinke Kaffee")
        assertEquals(100, clean.scorePercent)

        val stuffed = evaluateSpokenMatch(
            "Ich trinke Kaffee.",
            "Ich trinke Kaffee eins zwei drei vier fuenf sechs sieben acht"
        )
        assertTrue("Stuffed transcript should score well below 70%, got ${stuffed.scorePercent}", stuffed.scorePercent < 70)
    }

    @Test
    fun all135ChaptersBuildAndSampleAnswersPassStrictGrader() {
        val units = CourseCatalog.allUnits
        assertEquals("Course must match Ankommo exact total of 135 chapters", 135, units.size)
        assertEquals(units.size, units.map { it.id }.toSet().size)

        val failures = mutableListOf<String>()
        units.forEach { unit ->
            val flow = CourseCatalog.chapterFlowFor(unit.id)
            if (flow == null) {
                failures.add("Chapter flow missing for ${unit.id}")
                return@forEach
            }
            if (flow.learnWords.isEmpty()) failures.add("Empty learnWords in ${unit.id}")
            if (flow.practiceDrills.isEmpty()) failures.add("Empty practiceDrills in ${unit.id}")
            if (flow.testSetA.isEmpty()) failures.add("Empty testSetA in ${unit.id}")
            if (flow.testSetB.isEmpty()) failures.add("Empty testSetB in ${unit.id}")

            (flow.testSetA + flow.testSetB).forEach { item ->
                when (item) {
                    is ChapterTestItem.ListeningMcq -> {
                        if (item.correctIndex !in item.options.indices) {
                            failures.add("Bad ListeningMcq index in ${unit.id}/${item.id}")
                        }
                    }
                    is ChapterTestItem.ReadingMcq -> {
                        if (item.correctIndex !in item.options.indices) {
                            failures.add("Bad ReadingMcq index in ${unit.id}/${item.id}")
                        }
                    }
                    is ChapterTestItem.WritingPromptItem -> {
                        val res = GermanWritingEvaluator.evaluateGroups(
                            text = item.sampleAnswerGerman,
                            requiredGroups = item.requiredKeywordsAnyGroup,
                            minWords = item.minWords
                        )
                        if (!res.passed) {
                            failures.add("${unit.id}/${item.id}: ${res.reasons} | sample='${item.sampleAnswerGerman}'")
                        }
                    }
                    is ChapterTestItem.SpeakingPromptItem -> {
                        if (item.targetGerman.isBlank()) {
                            failures.add("Blank targetGerman in ${unit.id}/${item.id}")
                        }
                    }
                }
            }
        }
        assertTrue(
            "Found ${failures.size} chapter integrity failure(s):\n" + failures.joinToString("\n"),
            failures.isEmpty()
        )
    }

    @Test
    fun allMockExamSampleAnswersAndIndicesAreValid() {
        val exams = MockExamCatalog.allMocks
        assertTrue("Expected mock exams to exist", exams.isNotEmpty())
        val failures = mutableListOf<String>()
        exams.forEach { exam ->
            if (exam.questions.isEmpty()) failures.add("Empty exam questions for ${exam.id}")
            exam.questions.forEach { q ->
                when (q.type) {
                    MockQuestionType.MCQ -> {
                        if (q.correctIndex !in q.options.indices) {
                            failures.add("Bad MCQ index in ${exam.id}/${q.id}")
                        }
                    }
                    MockQuestionType.WRITING_TEXT -> {
                        val sample = q.sampleAnswerGerman.orEmpty()
                        val res = GermanWritingEvaluator.evaluateFlat(
                            text = sample,
                            requiredKeywords = q.requiredKeywords,
                            minWords = q.minWords,
                            requireAllKeywords = false
                        )
                        if (!res.passed) {
                            failures.add("${exam.id}/${q.id}: ${res.reasons} | sample='$sample'")
                        }
                    }
                    MockQuestionType.SPEAKING_MIC -> {
                        if (q.targetSpeakGerman.isNullOrBlank()) {
                            failures.add("Blank targetSpeakGerman in ${exam.id}/${q.id}")
                        }
                    }
                }
            }
        }
        assertTrue(
            "Found ${failures.size} mock exam failure(s):\n" + failures.joinToString("\n"),
            failures.isEmpty()
        )
    }

    @Test
    fun falouSpeakingRejectsExtraWordStuffingAnd3dScenesAreValid() {
        val clean = com.example.data.speaking.FalouSpeakingData.scorePronunciation(
            targetGerman = "Ich möchte einen Kaffee, bitte.",
            spokenText = "Ich möchte einen Kaffee bitte"
        )
        assertEquals(100, clean.scorePercent)

        val stuffed = com.example.data.speaking.FalouSpeakingData.scorePronunciation(
            targetGerman = "Ich möchte einen Kaffee, bitte.",
            spokenText = "Ich möchte einen Kaffee bitte eins zwei drei vier fuenf sechs sieben"
        )
        assertTrue(
            "Falou speaking stuffed transcript must score < 70%, got ${stuffed.scorePercent}",
            stuffed.scorePercent < 70
        )

        val scenes = com.example.data.course.Scene3dCatalog.allScenes
        assertTrue("Expected 3D scenes to exist", scenes.isNotEmpty())
        scenes.forEach { scene ->
            assertTrue("Empty test questions in scene ${scene.id}", scene.testQuestions.isNotEmpty())
            scene.testQuestions.forEach { q ->
                if (q.options.isNotEmpty()) {
                    assertTrue(
                        "Bad 3D scene MCQ index in ${scene.id}/${q.id}",
                        q.correctIndex in q.options.indices
                    )
                }
            }
        }
    }

    @Test
    fun parseCallReplyHandlesMarkdownAliasesAndFallbacks() {
        val md = com.example.ui.screens.call.parseCallReply(
            """
            **German:** Hallo! Wie geht es dir heute?
            **English:** Hello! How are you today?
            **Correction:** Perfekt! Keine Korrektur nötig.
            """.trimIndent()
        )
        assertEquals("Hallo! Wie geht es dir heute?", md.german)
        assertEquals("Hello! How are you today?", md.english)
        assertEquals("Perfekt! Keine Korrektur nötig.", md.correction)

        val multiline = com.example.ui.screens.call.parseCallReply(
            """
            - Deutsch:
            Super, das klingt sehr gut!
            Was machst du morgen?
            - Englisch: Great, that sounds very good!
            - Korrektur: Sag lieber "ich gehe nach Hause".
            """.trimIndent()
        )
        assertEquals("Super, das klingt sehr gut! Was machst du morgen?", multiline.german)
        assertEquals("Great, that sounds very good!", multiline.english)
        assertEquals("Sag lieber \"ich gehe nach Hause\".", multiline.correction)

        val tipOnly = com.example.ui.screens.call.parseCallReply(
            "German: Wunderbar!\nTip: Gut gemacht!"
        )
        assertEquals("Wunderbar!", tipOnly.german)
        assertEquals("", tipOnly.english)
        assertEquals("Gut gemacht!", tipOnly.correction)

        val bare = com.example.ui.screens.call.parseCallReply("Guten Tag! Wie kann ich helfen?")
        assertEquals("Guten Tag! Wie kann ich helfen?", bare.german)
        assertEquals("", bare.english)
        assertEquals("", bare.correction)

        val emptyBold = com.example.ui.screens.call.parseCallReply("**\nGerman: Hallo!")
        assertEquals("Hallo!", emptyBold.german)

        val coachExplicit = com.example.ui.screens.call.parseCallReply(
            """
            German: Mir geht es gut, danke! Und dir?
            English: I am doing well, thank you! And you?
            Correction: Don't say "mix do"! Say "Wie geht es dir?" — that is how you ask "How are you?"
            Better: Wie geht es dir?
            """.trimIndent()
        )
        assertEquals("Wie geht es dir?", coachExplicit.betterGerman)

        val coachQuotedFallback = com.example.ui.screens.call.parseCallReply(
            """
            German: Alles klar!
            English: All right!
            Correction: Don't say "mix do"! Say "Wie geht es dir?" — simple and natural.
            """.trimIndent()
        )
        assertEquals("Wie geht es dir?", coachQuotedFallback.betterGerman)

        val perfectNoBetter = com.example.ui.screens.call.parseCallReply(
            """
            German: Super!
            English: Great!
            Correction: Perfekt! Keine Korrektur nötig.
            Better: -
            """.trimIndent()
        )
        assertEquals("", perfectNoBetter.betterGerman)
    }
}

