package com.github.xumeng.kotlin.problems.medium.problem0095

import com.github.xumeng.kotlin.common.datastructure.TreeNode
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Solution0095Test {

    private val solution = Solution0095()

    @Test
    fun test1() {
        val n = 1
        val trees: List<TreeNode?> = solution.generateTrees(n)
        val expected: List<TreeNode?> = listOf(TreeNode(1))
        assertTreeEquals(expected, trees)
    }

    @Test
    fun test2() {
        val n = 2
        val trees: List<TreeNode?> = solution.generateTrees(n)
        val expected: MutableList<TreeNode?> = mutableListOf()
        val node3 = TreeNode(2)
        val node2 = null
        val tree1 = TreeNode(1, node2, node3)
        expected.add(tree1)
        val node6 = null
        val node5 = TreeNode(1)
        val tree2 = TreeNode(2, node5, node6)
        expected.add(tree2)
        assertTreeEquals(expected, trees)
    }

    @Test
    fun test3() {
        val n = 3
        val trees: List<TreeNode?> = solution.generateTrees(n)
        val expected: MutableList<TreeNode?> = mutableListOf()
        val node15 = TreeNode(3)
        val node14 = null
        val node13 = TreeNode(2, node14, node15)
        val node12 = null
        val tree1 = TreeNode(1, node12, node13)
        expected.add(tree1)
        val node25 = null
        val node24 = TreeNode(2)
        val node23 = TreeNode(3, node24, node25)
        val node22 = null
        val tree2 = TreeNode(1, node22, node23)
        expected.add(tree2)
        val node33 = TreeNode(3)
        val node32 = TreeNode(1)
        val tree3 = TreeNode(2, node32, node33)
        expected.add(tree3)
        val node45 = TreeNode(2)
        val node44 = null
        val node43 = null
        val node42 = TreeNode(1, node44, node45)
        val tree4 = TreeNode(3, node42, node43)
        expected.add(tree4)
        val node55 = TreeNode(1)
        val node54 = null
        val node53 = null
        val node52 = TreeNode(2, node55, node54)
        val tree5 = TreeNode(3, node52, node53)
        expected.add(tree5)
        assertTreeEquals(expected, trees)
    }

    private fun assertTreeEquals(expected: List<TreeNode?>, trees: List<TreeNode?>) {
        assertEquals(expected.size, trees.size)
        for (i in expected.indices) {
            val e = convertTreeToList(expected[i])
            val t = convertTreeToList(trees[i])
            assertArrayEquals(e.toTypedArray(), t.toTypedArray())
        }
    }

    private fun convertTreeToList(tree: TreeNode?): List<Int?> {
        if (tree == null) {
            return listOf(null)
        }
        val elements: MutableList<Int?> = mutableListOf()
        elements.add(tree.value)
        elements.addAll(convertTreeToList(tree.left))
        elements.addAll(convertTreeToList(tree.right))
        return elements.toList()
    }

}