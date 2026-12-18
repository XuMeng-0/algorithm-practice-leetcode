package com.github.xumeng.java.problems.easy.problem0383;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Solution0383Test {

    private final Solution0383 solution = new Solution0383();

    @Test
    public void test11() {
        String ransomNote = "a";
        String magazine = "a";
        boolean canConstruct = solution.canConstruct(ransomNote, magazine);
        assertTrue(canConstruct);
    }

    @Test
    public void test12() {
        String ransomNote = "a";
        String magazine = "b";
        boolean canConstruct = solution.canConstruct(ransomNote, magazine);
        assertFalse(canConstruct);
    }

    @Test
    public void test21() {
        String ransomNote = "aa";
        String magazine = "aa";
        boolean canConstruct = solution.canConstruct(ransomNote, magazine);
        assertTrue(canConstruct);
    }

    @Test
    public void test22() {
        String ransomNote = "aa";
        String magazine = "ab";
        boolean canConstruct = solution.canConstruct(ransomNote, magazine);
        assertFalse(canConstruct);
    }

    @Test
    public void test23() {
        String ransomNote = "aa";
        String magazine = "aab";
        boolean canConstruct = solution.canConstruct(ransomNote, magazine);
        assertTrue(canConstruct);
    }

    @Test
    public void test24() {
        String ransomNote = "aa";
        String magazine = "a";
        boolean canConstruct = solution.canConstruct(ransomNote, magazine);
        assertFalse(canConstruct);
    }

}