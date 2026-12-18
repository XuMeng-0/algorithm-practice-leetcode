package com.github.xumeng.kotlin.problems.easy.problem0383

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Solution0383Test {

    private val solution = Solution0383()

    @Test
    fun test11() {
        val ransomNote = "a"
        val magazine = "a"
        val canConstruct: Boolean = solution.canConstruct(ransomNote, magazine)
        assertTrue(canConstruct)
    }

    @Test
    fun test12() {
        val ransomNote = "a"
        val magazine = "b"
        val canConstruct: Boolean = solution.canConstruct(ransomNote, magazine)
        assertFalse(canConstruct)
    }

    @Test
    fun test21() {
        val ransomNote = "aa"
        val magazine = "aa"
        val canConstruct: Boolean = solution.canConstruct(ransomNote, magazine)
        assertTrue(canConstruct)
    }

    @Test
    fun test22() {
        val ransomNote = "aa"
        val magazine = "ab"
        val canConstruct: Boolean = solution.canConstruct(ransomNote, magazine)
        assertFalse(canConstruct)
    }

    @Test
    fun test23() {
        val ransomNote = "aa"
        val magazine = "aab"
        val canConstruct: Boolean = solution.canConstruct(ransomNote, magazine)
        assertTrue(canConstruct)
    }

    @Test
    fun test24() {
        val ransomNote = "aa"
        val magazine = "a"
        val canConstruct: Boolean = solution.canConstruct(ransomNote, magazine)
        assertFalse(canConstruct)
    }

}