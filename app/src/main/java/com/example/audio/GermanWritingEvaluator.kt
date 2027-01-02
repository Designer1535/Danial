package com.example.audio

import java.util.Locale

data class WritingEvaluationResult(
    val passed: Boolean,
    val wordCount: Int,
    val uniqueWordCount: Int,
    val matchedGroups: List<Boolean>,
    val matchedKeywords: List<String>,
    val missingGroupHints: List<String>,
    val reasons: List<String>
)

/**
 * Deterministic, whole-word German writing evaluator used across Chapter Tests,
 * Mock Exams, and Unit Writing exercises so unrelated substrings, gibberish,
 * repeated spam, or English-only answers are never falsely marked correct.
 */
object GermanWritingEvaluator {

    private val englishStopWords = setOf(
        "the", "and", "are", "you", "your", "this", "that", "have", "has",
        "with", "from", "what", "where", "when", "which", "would", "could", "should",
        "because", "very", "good", "nice", "please", "thank", "thanks", "hello",
        "about", "today", "tomorrow", "going", "want", "like", "know", "speak",
        "live", "work", "they", "their", "them", "been", "were", "does",
        "doing", "not", "for", "but", "his", "her", "our", "who", "how", "why",
        "is", "my", "me", "he", "she", "we", "it", "of", "to", "do", "yes",
        "can", "need", "think", "really", "always", "never", "every", "sorry",
        "here", "there", "then", "than", "some", "much", "more", "only", "just",
        "make", "give", "take", "went", "came", "said", "didn"
    )

    private val commonGermanWords = setOf(
        "ich", "du", "er", "sie", "es", "wir", "ihr", "und", "oder", "aber", "denn",
        "weil", "dass", "wenn", "als", "obwohl", "trotzdem", "deshalb", "bevor",
        "nachdem", "waehrend", "indem", "sofern", "falls", "bin", "bist", "ist",
        "sind", "seid", "war", "waren", "habe", "hast", "hat", "haben", "hatte",
        "wird", "werden", "werde", "kann", "kannst", "koennen", "muss", "musst",
        "muessen", "moechte", "moechten", "will", "wollen", "soll", "sollen",
        "sollte", "solltest", "darf", "duerfen", "koennte", "koennten", "wuerde",
        "haette", "waere", "der", "die", "das", "den", "dem", "des", "ein", "eine",
        "einen", "einem", "einer", "kein", "keine", "keinen", "mein", "meine",
        "meinem", "meiner", "dein", "deine", "sein", "seine", "unser", "unsere",
        "nicht", "auch", "noch", "schon", "sehr", "gut", "gern", "gerne", "bitte",
        "danke", "hallo", "guten", "morgen", "abend", "tag", "nacht", "tschuess",
        "auf", "aus", "bei", "fuer", "in", "im", "ins", "mit", "nach", "ueber",
        "um", "unter", "von", "vom", "vor", "zu", "zum", "zur", "an", "am"
    )

    private val obviousJunkTokens = setOf(
        "asdf", "asdfg", "asdfgh", "qwer", "qwerty", "zxcv", "hjkl", "bla",
        "blabla", "blah", "test", "testing", "xyz", "abc", "abcd", "foo", "bar",
        "baz", "lorem", "ipsum", "haha", "hahaha", "lol", "idk", "none", "null"
    )

    fun tokenize(text: String): List<String> {
        val folded = foldGerman(text)
        return folded
            .split(Regex("[^a-z0-9]+"))
            .filter { it.isNotEmpty() }
    }

    fun foldGerman(input: String): String {
        return input
            .lowercase(Locale.GERMAN)
            .replace("ß", "ss")
            .replace("ä", "ae")
            .replace("ö", "oe")
            .replace("ü", "ue")
            .replace("é", "e")
            .replace("è", "e")
            .replace("ê", "e")
            .replace("á", "a")
            .replace("à", "a")
            .trim()
    }

    /**
     * Checks whether a required keyword or multi-word phrase appears as whole word(s)
     * inside the tokenized answer (never as a substring of an unrelated word).
     */
    fun containsKeyword(tokens: List<String>, rawKeyword: String): Boolean {
        val kwTokens = tokenize(rawKeyword)
        if (kwTokens.isEmpty() || tokens.isEmpty()) return false

        if (kwTokens.size > 1) {
            if (kwTokens.size > tokens.size) return false
            for (start in 0..(tokens.size - kwTokens.size)) {
                val allMatch = kwTokens.indices.all { offset ->
                    tokenMatchesKeyword(tokens[start + offset], kwTokens[offset])
                }
                if (allMatch) return true
            }
            return false
        }

        val target = kwTokens[0]
        return tokens.any { tok -> tokenMatchesKeyword(tok, target) }
    }

    private val allowedInflectionSuffixes = setOf("e", "en", "er", "es", "s", "n", "t", "st", "se", "sen", "keit", "heit", "ung")

    private fun stripUmlautDigraphs(s: String): String =
        s.replace("ae", "a").replace("oe", "o").replace("ue", "u")

    private fun tokenMatchesKeyword(token: String, target: String): Boolean {
        if (token == target) return true
        // Keep short words (len < 4, e.g. "ich", "am", "um", "in", "aus", "ist", "es")
        // strictly exact-match so they never pass inside unrelated words like "nicht" or "name".
        if (target.length < 4) return false

        // Allow simple German inflection suffixes on stems (len >= 4)
        if (token.startsWith(target)) {
            val suffix = token.removePrefix(target)
            if (suffix in allowedInflectionSuffixes) return true
        }

        // Allow genuine German compound nouns containing a content keyword (len >= 4),
        // e.g. "Telefonnummer" -> "nummer", "Sportverein" -> "verein", "Bruttogehalt" -> "gehalt".
        if (token.length >= target.length + 2) {
            if (token.startsWith(target) || token.endsWith(target)) return true
        }

        // Handle German umlaut plurals & compounds (e.g. "Stühle" <-> "Stuhl", "Fachkräfte" <-> "Fachkraft",
        // "Ergebnisse" <-> "Ergebnis", "Bedürfnisse" <-> "Bedürfnis").
        val normToken = stripUmlautDigraphs(token)
        val normTarget = stripUmlautDigraphs(target)
        if (normToken == normTarget) return true
        if (normTarget.length >= 4 && normToken.startsWith(normTarget)) {
            val suffix = normToken.removePrefix(normTarget)
            if (suffix in allowedInflectionSuffixes) return true
        }
        if (normTarget.length >= 5 && normToken.length >= normTarget.length + 2) {
            if (normToken.startsWith(normTarget) || normToken.endsWith(normTarget)) return true
        }

        return false
    }

    private fun isJunkToken(token: String): Boolean {
        if (token in obviousJunkTokens) return true
        if (Regex("(.)\\1{3,}").containsMatchIn(token)) return true // e.g. "aaaa", "zzzz"
        val isAllLetters = token.all { it in 'a'..'z' }
        if (isAllLetters && token.length >= 5 && !token.any { it in "aeiouy" }) return true // e.g. "xkqzj"
        return false
    }

    /**
     * Used by Chapter Test WritingPromptItem: ALL keyword groups must match as whole words,
     * with minimum length, uniqueness, junk rejection, and English-only guard.
     */
    fun evaluateGroups(
        text: String,
        requiredGroups: List<List<String>>,
        minWords: Int
    ): WritingEvaluationResult {
        val tokens = tokenize(text)
        val wordCount = tokens.size
        val uniqueWordCount = tokens.toSet().size
        val reasons = mutableListOf<String>()

        if (wordCount < minWords) {
            reasons.add("Too short ($wordCount/$minWords words). Write a complete German sentence.")
        }

        val requiredUnique = when {
            minWords <= 2 -> minWords
            minWords <= 4 -> minWords - 1
            else -> 3
        }
        if (wordCount >= minWords && uniqueWordCount < requiredUnique) {
            reasons.add("Too many repeated words — avoid repeating the same word.")
        } else if (wordCount >= 4) {
            val maxFreq = tokens.groupingBy { it }.eachCount().values.maxOrNull() ?: 0
            if (maxFreq > wordCount / 2) {
                reasons.add("Avoid repeating the same word to fill the word count.")
            }
        }

        val junkTokens = tokens.filter { isJunkToken(it) }.distinct()
        if (junkTokens.isNotEmpty()) {
            reasons.add("Contains invalid/nonsense word(s): ${junkTokens.take(3).joinToString(", ")}.")
        }

        val englishHits = tokens.count { it in englishStopWords && it !in commonGermanWords }
        val germanHits = tokens.count { it in commonGermanWords }
        if ((englishHits >= 2 && englishHits > germanHits) || (englishHits >= 3 && englishHits >= germanHits)) {
            reasons.add("Please write your answer in German (looks mostly English).")
        }

        val matchedGroupFlags = mutableListOf<Boolean>()
        val missingHints = mutableListOf<String>()
        val matchedKeywords = mutableListOf<String>()

        requiredGroups.forEach { group ->
            val hit = group.firstOrNull { kw -> containsKeyword(tokens, kw) }
            if (hit != null) {
                matchedGroupFlags.add(true)
                matchedKeywords.add(hit)
            } else {
                matchedGroupFlags.add(false)
                val hint = group.take(3).joinToString(" / ")
                if (hint.isNotBlank()) missingHints.add(hint)
            }
        }

        if (missingHints.isNotEmpty()) {
            reasons.add("Missing required word(s): ${missingHints.joinToString("; ")}.")
        }

        return WritingEvaluationResult(
            passed = reasons.isEmpty(),
            wordCount = wordCount,
            uniqueWordCount = uniqueWordCount,
            matchedGroups = matchedGroupFlags,
            matchedKeywords = matchedKeywords,
            missingGroupHints = missingHints,
            reasons = reasons
        )
    }

    /**
     * Used by Mock Exams and Unit Schreiben: checks whole-word keyword matches,
     * anti-spam/gibberish checks, and English-only rejection.
     */
    fun evaluateFlat(
        text: String,
        requiredKeywords: List<String>,
        minWords: Int,
        requireAllKeywords: Boolean = false
    ): WritingEvaluationResult {
        val tokens = tokenize(text)
        val wordCount = tokens.size
        val uniqueWordCount = tokens.toSet().size
        val reasons = mutableListOf<String>()

        if (wordCount < minWords) {
            reasons.add("Too short ($wordCount/$minWords words).")
        }

        val requiredUnique = minOf(minWords, 3).coerceAtLeast(1)
        if (wordCount >= minWords && uniqueWordCount < requiredUnique) {
            reasons.add("Too many repeated words — write a real sentence.")
        } else if (wordCount >= 4) {
            val maxFreq = tokens.groupingBy { it }.eachCount().values.maxOrNull() ?: 0
            if (maxFreq > wordCount / 2) {
                reasons.add("Avoid repeating the same word repeatedly.")
            }
        }

        val junkTokens = tokens.filter { isJunkToken(it) }.distinct()
        if (junkTokens.isNotEmpty()) {
            reasons.add("Contains invalid/nonsense word(s): ${junkTokens.take(3).joinToString(", ")}.")
        }

        val englishHits = tokens.count { it in englishStopWords && it !in commonGermanWords }
        val germanHits = tokens.count { it in commonGermanWords }
        if ((englishHits >= 2 && englishHits > germanHits) || (englishHits >= 3 && englishHits >= germanHits)) {
            reasons.add("Please write in German (detected mostly English words).")
        }

        val matched = requiredKeywords.filter { kw -> containsKeyword(tokens, kw) }
        val missing = requiredKeywords.filterNot { kw -> matched.contains(kw) }

        if (requiredKeywords.isNotEmpty()) {
            val pronounOnly = matched.all { foldGerman(it) in setOf("ich", "du", "er", "sie", "es", "wir") }
            val neededHits = when {
                requireAllKeywords -> requiredKeywords.size
                requiredKeywords.size <= 2 -> 1
                else -> 2
            }
            if (matched.size < neededHits || pronounOnly) {
                reasons.add(
                    if (requireAllKeywords) {
                        "Missing required word(s): ${missing.joinToString(", ")}."
                    } else {
                        "Include at least $neededHits topic keyword(s) (e.g., ${missing.take(3).joinToString(", ")})."
                    }
                )
            }
        }

        return WritingEvaluationResult(
            passed = reasons.isEmpty(),
            wordCount = wordCount,
            uniqueWordCount = uniqueWordCount,
            matchedGroups = listOf(matched.isNotEmpty()),
            matchedKeywords = matched,
            missingGroupHints = missing,
            reasons = reasons
        )
    }
}
