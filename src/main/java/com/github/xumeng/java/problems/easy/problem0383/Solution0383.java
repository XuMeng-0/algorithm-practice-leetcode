package com.github.xumeng.java.problems.easy.problem0383;

public class Solution0383 {

    public boolean canConstruct(String ransomNote, String magazine) {
        for (int i = 0; i < ransomNote.length(); i++) {
            char character = ransomNote.charAt(i);
            int index = magazine.indexOf(character);
            if (index == -1) {
                return false;
            }
            int maxIndex = magazine.length();
            magazine = magazine.substring(0, index) + magazine.substring(Math.min(index + 1, maxIndex));
        }
        return true;
    }

}
