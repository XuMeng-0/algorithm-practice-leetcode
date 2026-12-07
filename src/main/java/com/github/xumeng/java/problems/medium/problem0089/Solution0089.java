package com.github.xumeng.java.problems.medium.problem0089;

import java.util.ArrayList;
import java.util.List;

public class Solution0089 {

    public List<Integer> grayCode(int n) {
        List<List<Integer>> binaryCodeList = generateBinaryCode(n);
        List<Integer> code = new ArrayList<>();
        for (List<Integer> binaryCode : binaryCodeList) {
            code.add(convertBinaryToDecimal(binaryCode));
        }
        return code;
    }

    private List<List<Integer>> generateBinaryCode(int n) {
        if (n == 1) {
            return List.of(List.of(0), List.of(1));
        }
        List<List<Integer>> elements = generateBinaryCode(n - 1);
        List<List<Integer>> part1 = new ArrayList<>();
        for (List<Integer> element : elements) {
            List<Integer> binaryCodePart1 = new ArrayList<>();
            binaryCodePart1.add(0);
            binaryCodePart1.addAll(element);
            part1.add(binaryCodePart1);
        }
        List<List<Integer>> part2 = new ArrayList<>();
        for (int i = elements.size() - 1; i >= 0; i--) {
            List<Integer> binaryCodePart2 = new ArrayList<>();
            binaryCodePart2.add(1);
            binaryCodePart2.addAll(elements.get(i));
            part2.add(binaryCodePart2);
        }
        List<List<Integer>> code = new ArrayList<>();
        code.addAll(part1);
        code.addAll(part2);
        return code;
    }

    private int convertBinaryToDecimal(List<Integer> binaryNumber) {
        int decimalNumber = 0;
        double base = 2.0d;
        double maxExponent = binaryNumber.size() - 1;
        for (int i = binaryNumber.size() - 1; i >= 0; i--) {
            decimalNumber += (int) (binaryNumber.get(i) * Math.pow(base, maxExponent - i));
        }
        return decimalNumber;
    }

}
