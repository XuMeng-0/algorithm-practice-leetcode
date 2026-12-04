package com.github.xumeng.kotlin.problems.medium.problem0089

import kotlin.math.pow

class Solution0089 {

    fun grayCode(n: Int): List<Int> {
        val binaryCode: List<List<Int>> = generateBinaryCode(n)
        val code: MutableList<Int> = mutableListOf()
        for (i in binaryCode.indices) {
            code.add(convertBinaryToDecimal(binaryCode[i]))
        }
        return code
    }

    private fun generateBinaryCode(n: Int): List<List<Int>> {
        if (n == 1) {
            return listOf(listOf(0), listOf(1))
        }
        val elements: MutableList<List<Int>> = generateBinaryCode(n - 1).toMutableList()
        val part1: MutableList<List<Int>> = mutableListOf()
        for (i in elements.indices) {
            val binaryCodePart1: MutableList<Int> = mutableListOf()
            binaryCodePart1.add(0)
            binaryCodePart1.addAll(elements[i])
            part1.add(binaryCodePart1)
        }
        val part2: MutableList<List<Int>> = mutableListOf()
        for (i in elements.size - 1 downTo 0) {
            val binaryCodePart2: MutableList<Int> = mutableListOf()
            binaryCodePart2.add(1)
            binaryCodePart2.addAll(elements[i])
            part2.add(binaryCodePart2)
        }
        val code: MutableList<List<Int>> = mutableListOf()
        code.addAll(part1)
        code.addAll(part2)
        return code
    }

    private fun convertBinaryToDecimal(elements: List<Int>): Int {
        var decimalNumber = 0
        val base = 2.0
        val maxExponent = elements.size - 1
        for (i in elements.size - 1 downTo 0) {
            decimalNumber += elements[i] * base.pow(maxExponent - i).toInt()
        }
        return decimalNumber
    }

}