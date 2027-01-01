package com.example

import com.example.data.AiServiceClient
import com.example.data.ExerciseItem
import org.junit.Assert.assertEquals
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun normalizeGeminiBaseUrl_fixesMissingVersionAndTrailingModels() {
        assertEquals(
            "https://generativelanguage.googleapis.com/v1beta/",
            AiServiceClient.normalizeGeminiBaseUrl("https://generativelanguage.googleapis.com")
        )
        assertEquals(
            "https://generativelanguage.googleapis.com/v1beta/",
            AiServiceClient.normalizeGeminiBaseUrl("generativelanguage.googleapis.com/v1beta/models/gemini-3.8-flash:generateContent")
        )
        assertEquals(
            "https://generativelanguage.googleapis.com/v1beta/",
            AiServiceClient.normalizeGeminiBaseUrl("http://generativelanguage.googleapis.com/v1beta/openai/")
        )
        assertEquals(
            "https://generativelanguage.googleapis.com/v1beta/",
            AiServiceClient.normalizeGeminiBaseUrl("")
        )
    }

    @Test
    fun normalizeCustomBaseUrl_preservesClassicOpenAiCompatibleEndpoint() {
        assertEquals(
            "https://api.openai.com/v1",
            AiServiceClient.normalizeCustomBaseUrl("https://api.openai.com/v1/chat/completions")
        )
        assertEquals(
            "https://openrouter.ai/api/v1",
            AiServiceClient.normalizeCustomBaseUrl("openrouter.ai/api/v1/")
        )
    }

    @Test
    fun normalizeAndTokenize_handlesPunctuationAndCase() {
        assertEquals(
            listOf("I", "have", "never", "tasted", "this"),
            ExerciseItem.tokenizeSentence("I have never tasted this.")
        )
        assertEquals(
            "i have never tasted this",
            ExerciseItem.normalizeForCompare("I have never tasted this!")
        )
    }

    @Test
    fun detectLinkingPairs_identifiesConsonantToVowelAndSameConsonant() {
        val pairs = ExerciseItem.detectLinkingPairs(
            listOf("I", "have", "never", "tasted", "that", "imported", "coffee", "bean", "before.")
        )
        assertEquals(listOf(3, 4), pairs.map { it.afterWordIndex })
        assertEquals("tasted-that", pairs[0].displayLabel)
        assertEquals("tha-timported", pairs[1].displayLabel)
    }

    @Test
    fun endlessRoundEngine_enforcesSixQuestionsFiveTensesOneIdiomOnePassive() {
        val rng = kotlin.random.Random(42)
        val allowedTenses = ExerciseItem.FIVE_ENGLISH_TENSES.toSet()
        var themeId = 1
        repeat(15) { round ->
            val set = com.example.data.EndlessRoundEngine.buildShuffledRound(themeId, round + 1, rng)
            assertEquals(6, set.size)
            assertEquals(1, set.count { it.isIdiom })
            assertEquals(1, set.count { it.isPassive })
            val idiom = set.first { it.isIdiom }
            org.junit.Assert.assertTrue(!idiom.idiomExplanation.isNullOrBlank())
            org.junit.Assert.assertTrue(set.all { it.tenseLabel in allowedTenses })

            val nextThemeId = com.example.data.EndlessRoundEngine.pickNextThemeId(
                themeId,
                com.example.data.EndlessRoundEngine.rotatingThemeTemplates,
                rng
            )
            org.junit.Assert.assertNotEquals(themeId, nextThemeId)
            themeId = nextThemeId
        }
    }
}

