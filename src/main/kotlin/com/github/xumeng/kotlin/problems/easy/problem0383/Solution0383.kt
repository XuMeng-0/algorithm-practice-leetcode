package com.github.xumeng.kotlin.problems.easy.problem0383

class Solution0383 {

    fun canConstruct(ransomNote: String, magazine: String): Boolean {
        var mutableMagazine: String = magazine
        for (i in ransomNote.indices) {
            val character: Char = ransomNote[i]
            val index = mutableMagazine.indexOf(character)
            if (index == -1) {
                return false
            }
            val maxIndex = mutableMagazine.length
            val startIndex = minOf(index + 1, maxIndex)
            mutableMagazine = mutableMagazine.substring(0, index) + mutableMagazine.substring(startIndex)
        }
        return true
    }

}