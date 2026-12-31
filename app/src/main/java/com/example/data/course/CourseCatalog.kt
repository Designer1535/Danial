package com.example.data.course

import com.example.data.course.units.UnitA1_1ChapterFlowData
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
        // A1 Quick Revision
        UnitSummary(
            id = "A1_1",
            code = "A1-1",
            level = CefrLevel.A1,
            titleGerman = "Grundlagen & Alltag",
            subtitleRomanUrdu = "Articles, sein/haben, Akkusativ aur basic sawal",
            grammarFocus = "der/die/das • Präsens • Akkusativ",
            estimatedMinutes = 20,
            isBuiltInCurrentPhase = true
        ),
        // A2 Units
        UnitSummary(
            id = "A2_1",
            code = "A2-1",
            level = CefrLevel.A2,
            titleGerman = "Alltag & Tagesablauf",
            subtitleRomanUrdu = "Apna din, waqt, office ki routine aur subah ki tayari",
            grammarFocus = "Trennbare Verben • Reflexivverben • um/am/von...bis",
            estimatedMinutes = 35,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "A2_2",
            code = "A2-2",
            level = CefrLevel.A2,
            titleGerman = "Wohnen & Stadt",
            subtitleRomanUrdu = "Ghar dhoondhna, kamre aur raasta poochna",
            grammarFocus = "Wechselpräpositionen (Dativ/Akkusativ)",
            estimatedMinutes = 35,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "A2_3",
            code = "A2-3",
            level = CefrLevel.A2,
            titleGerman = "Einkaufen & Geld",
            subtitleRomanUrdu = "Shopping, comparison aur dukan par reklamation",
            grammarFocus = "Komparativ & Superlativ • Adjektivdeklination",
            estimatedMinutes = 35,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "A2_4",
            code = "A2-4",
            level = CefrLevel.A2,
            titleGerman = "Gesundheit & Arzt",
            subtitleRomanUrdu = "Doctor appointment, bimari aur mashwara dena",
            grammarFocus = "Modalverben (sollen/dürfen/müssen) • Imperativ",
            estimatedMinutes = 35,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "A2_5",
            code = "A2-5",
            level = CefrLevel.A2,
            titleGerman = "Arbeit & Beruf",
            subtitleRomanUrdu = "Office emails aur Herr Weber se guftagu",
            grammarFocus = "Perfekt • Präteritum (sein/haben/Modal)",
            estimatedMinutes = 40,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "A2_6",
            code = "A2-6",
            level = CefrLevel.A2,
            titleGerman = "Reisen & Verkehr",
            subtitleRomanUrdu = "Train ticket, hotel booking aur safar ki kahani",
            grammarFocus = "Nebensätze: weil, dass, wenn",
            estimatedMinutes = 40,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "A2_7",
            code = "A2-7",
            level = CefrLevel.A2,
            titleGerman = "Freizeit, Freunde & Medien",
            subtitleRomanUrdu = "Dawat dena, hobbies aur pasand-napasand",
            grammarFocus = "Dativ-Verben (helfen/gefallen/gehören)",
            estimatedMinutes = 35,
            isBuiltInCurrentPhase = true
        ),
        // B1 Units
        UnitSummary(
            id = "B1_1",
            code = "B1-1",
            level = CefrLevel.B1,
            titleGerman = "Zukunft & Pläne",
            subtitleRomanUrdu = "Mustaqbil ke goals, study aur career planning",
            grammarFocus = "Futur I • um...zu / ohne...zu",
            estimatedMinutes = 40,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B1_2",
            code = "B1-2",
            level = CefrLevel.B1,
            titleGerman = "Medien & Umwelt",
            subtitleRomanUrdu = "News, social media aur environment par behas",
            grammarFocus = "Passiv • obwohl / trotzdem / deshalb",
            estimatedMinutes = 45,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B1_3",
            code = "B1-3",
            level = CefrLevel.B1,
            titleGerman = "Gesellschaft & Beziehungen",
            subtitleRomanUrdu = "Mashwaray, polite requests aur rishton par baat",
            grammarFocus = "Relativsätze • Konjunktiv II",
            estimatedMinutes = 45,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B1_4",
            code = "B1-4",
            level = CefrLevel.B1,
            titleGerman = "Bewerbung & Interview",
            subtitleRomanUrdu = "CV, cover letter aur job interview ki tayari",
            grammarFocus = "Plusquamperfekt • nachdem / bevor / während",
            estimatedMinutes = 45,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B1_5",
            code = "B1-5",
            level = CefrLevel.B1,
            titleGerman = "Meinung & Diskussion",
            subtitleRomanUrdu = "Apni rai rakhna aur B1 Sprechen Teil 2",
            grammarFocus = "Zweiteilige Konnektoren • Vortrag struktur",
            estimatedMinutes = 45,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B1_6",
            code = "B1-6",
            level = CefrLevel.B1,
            titleGerman = "Goethe B1 Prüfungstraining",
            subtitleRomanUrdu = "Imtehan ki strategies aur final revision",
            grammarFocus = "Alle 4 Module • Prüfungs-Tipps",
            estimatedMinutes = 50,
            isBuiltInCurrentPhase = true
        ),
        // B2 Units
        UnitSummary(
            id = "B2_1",
            code = "B2-1",
            level = CefrLevel.B2,
            titleGerman = "Beruf & Verhandlungen",
            subtitleRomanUrdu = "Office negotiations, meetings aur professional emails",
            grammarFocus = "Nomen-Verb-Verbindungen • Konjunktiv II Vergangenheit",
            estimatedMinutes = 50,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B2_2",
            code = "B2-2",
            level = CefrLevel.B2,
            titleGerman = "Wissenschaft & Technik",
            subtitleRomanUrdu = "AI, technology aur science articles par guftagu",
            grammarFocus = "Passiversatzformen • Partizipialattribute",
            estimatedMinutes = 50,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B2_3",
            code = "B2-3",
            level = CefrLevel.B2,
            titleGerman = "Gesellschaft & Kultur",
            subtitleRomanUrdu = "Media reports, news summary aur cultural debates",
            grammarFocus = "Indirekte Rede (Konjunktiv I) • Subjektive Modalverben",
            estimatedMinutes = 50,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B2_4",
            code = "B2-4",
            level = CefrLevel.B2,
            titleGerman = "Argumentation & Schreiben",
            subtitleRomanUrdu = "Stellungnahme, Beschwerde aur structured essays",
            grammarFocus = "Komplexe Konnektoren • Nominalstil",
            estimatedMinutes = 55,
            isBuiltInCurrentPhase = true
        ),
        UnitSummary(
            id = "B2_5",
            code = "B2-5",
            level = CefrLevel.B2,
            titleGerman = "Goethe B2 Prüfungstraining",
            subtitleRomanUrdu = "Full B2 exam strategies aur final mock prep",
            grammarFocus = "Alle 4 Module • B2 Prüfungs-Strategien",
            estimatedMinutes = 60,
            isBuiltInCurrentPhase = true
        )
    )

    private val builtLessons: Map<String, UnitLessonContent> = mapOf(
        UnitA2_1Data.content.summary.id to UnitA2_1Data.content
    )

    private val builtChapterFlows: Map<String, ChapterFlowContent> = mapOf(
        UnitA1_1ChapterFlowData.content.unitId to UnitA1_1ChapterFlowData.content,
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

    fun chapterFlowFor(unitId: String): ChapterFlowContent? = builtChapterFlows[unitId]

    fun summaryFor(unitId: String): UnitSummary? = allUnits.firstOrNull { it.id == unitId }

    fun nextUnitIdAfter(unitId: String): String? {
        val idx = allUnits.indexOfFirst { it.id == unitId }
        return if (idx >= 0 && idx < allUnits.lastIndex) allUnits[idx + 1].id else null
    }
}
