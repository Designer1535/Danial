package com.example.data.course.ankommo

import com.example.data.course.ChapterFlowContent
import com.example.data.course.UnitSummary

/**
 * Aggregator for the 111 additional chapters bringing Falcon Deutsch to Ankommo's exact
 * 135-chapter A1–B2 structure: A1 (27), A2 (34), B1 (37), B2 (37).
 */
object AnkommoCurriculumCatalog {
    val a1Units: List<UnitSummary> = AnkommoA1Specs.chapters.map { it.toUnitSummary() }
    val a2Units: List<UnitSummary> = AnkommoA2Specs.chapters.map { it.toUnitSummary() }
    val b1Units: List<UnitSummary> = AnkommoB1Specs.chapters.map { it.toUnitSummary() }
    val b2Units: List<UnitSummary> = AnkommoB2Specs.chapters.map { it.toUnitSummary() }

    private val specsById: Map<String, AnkommoTopicSpec> = buildMap {
        AnkommoA1Specs.chapters.forEach { put(it.id, it) }
        AnkommoA2Specs.chapters.forEach { put(it.id, it) }
        AnkommoB1Specs.chapters.forEach { put(it.id, it) }
        AnkommoB2Specs.chapters.forEach { put(it.id, it) }
    }

    private val cachedFlows: MutableMap<String, ChapterFlowContent> = mutableMapOf()

    fun buildFlowFor(unitId: String, nextUnitTitle: String): ChapterFlowContent? {
        cachedFlows[unitId]?.let { return it }
        val spec = specsById[unitId] ?: return null
        return AnkommoChapterFlowFactory.build(spec, nextUnitTitle).also {
            cachedFlows[unitId] = it
        }
    }
}
