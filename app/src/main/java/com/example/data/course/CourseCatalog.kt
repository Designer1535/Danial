package com.example.data.course

import com.example.data.course.ankommo.AnkommoCurriculumCatalog
import com.example.data.course.units.UnitA1_0ChapterFlowData
import com.example.data.course.units.UnitA1_1ChapterFlowData
import com.example.data.course.units.UnitA1_2ChapterFlowData
import com.example.data.course.units.UnitA1_3ChapterFlowData
import com.example.data.course.units.UnitA1_4ChapterFlowData
import com.example.data.course.units.UnitA1_5ChapterFlowData
import com.example.data.course.units.UnitA2_1ChapterFlowData
import com.example.data.course.units.UnitA2_1Data
import com.example.data.course.units.UnitA2_2ChapterFlowData
import com.example.data.course.units.UnitA2_3ChapterFlowData
import com.example.data.course.units.UnitA2_4ChapterFlowData
import com.example.data.course.units.UnitA2_5ChapterFlowData
import com.example.data.course.units.UnitA2_6ChapterFlowData
import com.example.data.course.units.UnitA2_7ChapterFlowData
import com.example.data.course.units.UnitB1_1ChapterFlowData
import com.example.data.course.units.UnitB1_2ChapterFlowData
import com.example.data.course.units.UnitB1_3ChapterFlowData
import com.example.data.course.units.UnitB1_4ChapterFlowData
import com.example.data.course.units.UnitB1_5ChapterFlowData
import com.example.data.course.units.UnitB1_6ChapterFlowData
import com.example.data.course.units.UnitB2_1ChapterFlowData
import com.example.data.course.units.UnitB2_2ChapterFlowData
import com.example.data.course.units.UnitB2_3ChapterFlowData
import com.example.data.course.units.UnitB2_4ChapterFlowData
import com.example.data.course.units.UnitB2_5ChapterFlowData

object CourseCatalog {
    val allUnits: List<UnitSummary> = listOf(
        // A1 From Zero (Extra Easy Starter)
        UnitSummary(
            id = "A1_0",
            code = "A1-0",
            level = CefrLevel.A1,
            titleGerman = "Alphabet, Laute & Hallo!",
            subtitleRomanUrdu = "Start from zero: German sounds, greetings and numbers 1–10",
            grammarFocus = "Alphabet • ä/ö/ü/ß • ei/ie/sch • Numbers 1–10",
            estimatedMinutes = 12,
            isBuiltInCurrentPhase = true
        ),
        // A1 Quick Revision
        UnitSummary(
            id = "A1_1",
            code = "A1-1",
            level = CefrLevel.A1,
            titleGerman = "Grundlagen & Alltag",
            subtitleRomanUrdu = "Articles, sein/haben, Akkusativ and basic questions",
            grammarFocus = "der/die/das • Präsens • Akkusativ",
            estimatedMinutes = 20,
            isBuiltInCurrentPhase = true
        ),
        // Nicos Weg–style Episodic A1 Story Units
        UnitSummary(
            id = "A1_2",
            code = "A1-2",
            level = CefrLevel.A1,
            titleGerman = "Ankunft in Berlin",
            subtitleRomanUrdu = "Episode 1: Airport, passport, introducing yourself & W-Fragen",
            grammarFocus = "W-Fragen • kommen aus / wohnen in • Sie vs. du",
            estimatedMinutes = 25,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "A1_3",
            code = "A1-3",
            level = CefrLevel.A1,
            titleGerman = "Zahlen, Uhrzeit & Café",
            subtitleRomanUrdu = "Episode 2: Numbers 11–100, prices, telling time & ordering food",
            grammarFocus = "möchten • kosten • ein/eine/einen (Akkusativ)",
            estimatedMinutes = 25,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "A1_4",
            code = "A1-4",
            level = CefrLevel.A1,
            titleGerman = "Meine Familie & Wohnung",
            subtitleRomanUrdu = "Episode 3: Family, roommates, rooms, rent & furniture",
            grammarFocus = "mein/dein • kein/keine/keinen • es gibt + Akkusativ",
            estimatedMinutes = 25,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "A1_5",
            code = "A1-5",
            level = CefrLevel.A1,
            titleGerman = "Unterwegs in der Stadt",
            subtitleRomanUrdu = "Episode 4: Directions, bus/U-Bahn, days & weekend plans",
            grammarFocus = "links/rechts/geradeaus • am + day • können",
            estimatedMinutes = 25,
            isBuiltInCurrentPhase = true
        ),
        *AnkommoCurriculumCatalog.a1Units.toTypedArray(),
        // A2 Units
        UnitSummary(
            id = "A2_1",
            code = "A2-1",
            level = CefrLevel.A2,
            titleGerman = "Alltag & Tagesablauf",
            subtitleRomanUrdu = "Your daily routine, telling time, mornings and office life",
            grammarFocus = "Trennbare Verben • Reflexivverben • um/am/von...bis",
            estimatedMinutes = 35,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "A2_2",
            code = "A2-2",
            level = CefrLevel.A2,
            titleGerman = "Wohnen & Stadt",
            subtitleRomanUrdu = "Finding a flat, rooms and asking for directions",
            grammarFocus = "Wechselpräpositionen (Dativ/Akkusativ)",
            estimatedMinutes = 35,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "A2_3",
            code = "A2-3",
            level = CefrLevel.A2,
            titleGerman = "Einkaufen & Geld",
            subtitleRomanUrdu = "Shopping, comparing items and making store complaints",
            grammarFocus = "Komparativ & Superlativ • Adjektivdeklination",
            estimatedMinutes = 35,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "A2_4",
            code = "A2-4",
            level = CefrLevel.A2,
            titleGerman = "Gesundheit & Arzt",
            subtitleRomanUrdu = "Doctor appointments, symptoms and giving health advice",
            grammarFocus = "Modalverben (sollen/dürfen/müssen) • Imperativ",
            estimatedMinutes = 35,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "A2_5",
            code = "A2-5",
            level = CefrLevel.A2,
            titleGerman = "Arbeit & Beruf",
            subtitleRomanUrdu = "Office emails and talking with your boss Herr Weber",
            grammarFocus = "Perfekt • Präteritum (sein/haben/Modal)",
            estimatedMinutes = 40,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "A2_6",
            code = "A2-6",
            level = CefrLevel.A2,
            titleGerman = "Reisen & Verkehr",
            subtitleRomanUrdu = "Train tickets, hotel bookings and travel stories",
            grammarFocus = "Nebensätze: weil, dass, wenn",
            estimatedMinutes = 40,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "A2_7",
            code = "A2-7",
            level = CefrLevel.A2,
            titleGerman = "Freizeit, Freunde & Medien",
            subtitleRomanUrdu = "Invitations, hobbies, likes and dislikes",
            grammarFocus = "Dativ-Verben (helfen/gefallen/gehören)",
            estimatedMinutes = 35,
            isBuiltInCurrentPhase = true
        ),
        *AnkommoCurriculumCatalog.a2Units.toTypedArray(),
        // B1 Units
        UnitSummary(
            id = "B1_1",
            code = "B1-1",
            level = CefrLevel.B1,
            titleGerman = "Zukunft & Pläne",
            subtitleRomanUrdu = "Future goals, study plans and career choices",
            grammarFocus = "Futur I • um...zu / ohne...zu",
            estimatedMinutes = 40,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B1_2",
            code = "B1-2",
            level = CefrLevel.B1,
            titleGerman = "Medien & Umwelt",
            subtitleRomanUrdu = "News, social media and talking about the environment",
            grammarFocus = "Passiv • obwohl / trotzdem / deshalb",
            estimatedMinutes = 45,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B1_3",
            code = "B1-3",
            level = CefrLevel.B1,
            titleGerman = "Gesellschaft & Beziehungen",
            subtitleRomanUrdu = "Advice, polite requests and relationships",
            grammarFocus = "Relativsätze • Konjunktiv II",
            estimatedMinutes = 45,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B1_4",
            code = "B1-4",
            level = CefrLevel.B1,
            titleGerman = "Bewerbung & Interview",
            subtitleRomanUrdu = "CV, cover letter and job interview prep",
            grammarFocus = "Plusquamperfekt • nachdem / bevor / während",
            estimatedMinutes = 45,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B1_5",
            code = "B1-5",
            level = CefrLevel.B1,
            titleGerman = "Meinung & Diskussion",
            subtitleRomanUrdu = "Sharing your opinion and B1 Speaking Part 2",
            grammarFocus = "Zweiteilige Konnektoren • Vortrag struktur",
            estimatedMinutes = 45,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B1_6",
            code = "B1-6",
            level = CefrLevel.B1,
            titleGerman = "Goethe B1 Prüfungstraining",
            subtitleRomanUrdu = "Exam strategies and final Goethe B1 revision",
            grammarFocus = "Alle 4 Module • Prüfungs-Tipps",
            estimatedMinutes = 50,
            isBuiltInCurrentPhase = true
        ),
        *AnkommoCurriculumCatalog.b1Units.toTypedArray(),
        // B2 Units
        UnitSummary(
            id = "B2_1",
            code = "B2-1",
            level = CefrLevel.B2,
            titleGerman = "Beruf & Verhandlungen",
            subtitleRomanUrdu = "Work negotiations, meetings and formal emails",
            grammarFocus = "Nomen-Verb-Verbindungen • Konjunktiv II Vergangenheit",
            estimatedMinutes = 50,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B2_2",
            code = "B2-2",
            level = CefrLevel.B2,
            titleGerman = "Wissenschaft & Technik",
            subtitleRomanUrdu = "AI, technology and reading science articles",
            grammarFocus = "Passiversatzformen • Partizipialattribute",
            estimatedMinutes = 50,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B2_3",
            code = "B2-3",
            level = CefrLevel.B2,
            titleGerman = "Gesellschaft & Kultur",
            subtitleRomanUrdu = "Media reports, news summaries and cultural debates",
            grammarFocus = "Indirekte Rede (Konjunktiv I) • Subjektive Modalverben",
            estimatedMinutes = 50,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B2_4",
            code = "B2-4",
            level = CefrLevel.B2,
            titleGerman = "Argumentation & Schreiben",
            subtitleRomanUrdu = "Opinions, formal complaints and structured essays",
            grammarFocus = "Komplexe Konnektoren • Nominalstil",
            estimatedMinutes = 55,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B2_5",
            code = "B2-5",
            level = CefrLevel.B2,
            titleGerman = "Goethe B2 Prüfungstraining",
            subtitleRomanUrdu = "Full B2 exam strategies and final mock prep",
            grammarFocus = "Alle 4 Module • B2 Prüfungs-Strategien",
            estimatedMinutes = 60,
            isBuiltInCurrentPhase = true
        ),
        *AnkommoCurriculumCatalog.b2Units.toTypedArray()
    )

    private val builtLessons: Map<String, UnitLessonContent> = mapOf(
        UnitA2_1Data.content.summary.id to UnitA2_1Data.content
    )

    private val builtChapterFlows: Map<String, ChapterFlowContent> = mapOf(
        UnitA1_0ChapterFlowData.content.unitId to UnitA1_0ChapterFlowData.content,
        UnitA1_1ChapterFlowData.content.unitId to UnitA1_1ChapterFlowData.content,
        UnitA1_2ChapterFlowData.content.unitId to UnitA1_2ChapterFlowData.content,
        UnitA1_3ChapterFlowData.content.unitId to UnitA1_3ChapterFlowData.content,
        UnitA1_4ChapterFlowData.content.unitId to UnitA1_4ChapterFlowData.content,
        UnitA1_5ChapterFlowData.content.unitId to UnitA1_5ChapterFlowData.content,
        UnitA2_1ChapterFlowData.content.unitId to UnitA2_1ChapterFlowData.content,
        UnitA2_2ChapterFlowData.content.unitId to UnitA2_2ChapterFlowData.content,
        UnitA2_3ChapterFlowData.content.unitId to UnitA2_3ChapterFlowData.content,
        UnitA2_4ChapterFlowData.content.unitId to UnitA2_4ChapterFlowData.content,
        UnitA2_5ChapterFlowData.content.unitId to UnitA2_5ChapterFlowData.content,
        UnitA2_6ChapterFlowData.content.unitId to UnitA2_6ChapterFlowData.content,
        UnitA2_7ChapterFlowData.content.unitId to UnitA2_7ChapterFlowData.content,
        UnitB1_1ChapterFlowData.content.unitId to UnitB1_1ChapterFlowData.content,
        UnitB1_2ChapterFlowData.content.unitId to UnitB1_2ChapterFlowData.content,
        UnitB1_3ChapterFlowData.content.unitId to UnitB1_3ChapterFlowData.content,
        UnitB1_4ChapterFlowData.content.unitId to UnitB1_4ChapterFlowData.content,
        UnitB1_5ChapterFlowData.content.unitId to UnitB1_5ChapterFlowData.content,
        UnitB1_6ChapterFlowData.content.unitId to UnitB1_6ChapterFlowData.content,
        UnitB2_1ChapterFlowData.content.unitId to UnitB2_1ChapterFlowData.content,
        UnitB2_2ChapterFlowData.content.unitId to UnitB2_2ChapterFlowData.content,
        UnitB2_3ChapterFlowData.content.unitId to UnitB2_3ChapterFlowData.content,
        UnitB2_4ChapterFlowData.content.unitId to UnitB2_4ChapterFlowData.content,
        UnitB2_5ChapterFlowData.content.unitId to UnitB2_5ChapterFlowData.content
    )

    fun lessonFor(unitId: String): UnitLessonContent? = builtLessons[unitId]

    fun chapterFlowFor(unitId: String): ChapterFlowContent? {
        builtChapterFlows[unitId]?.let { return it }
        val nextSummary = nextUnitIdAfter(unitId)?.let { summaryFor(it) }
        val nextTitle = nextSummary?.let { "${it.code}: ${it.titleGerman}" } ?: "Course Complete!"
        return AnkommoCurriculumCatalog.buildFlowFor(unitId, nextTitle)
    }

    fun summaryFor(unitId: String): UnitSummary? = allUnits.firstOrNull { it.id == unitId }

    fun nextUnitIdAfter(unitId: String): String? {
        val idx = allUnits.indexOfFirst { it.id == unitId }
        return if (idx >= 0 && idx < allUnits.lastIndex) allUnits[idx + 1].id else null
    }
}
