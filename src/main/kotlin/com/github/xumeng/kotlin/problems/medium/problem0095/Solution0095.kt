package com.github.xumeng.kotlin.problems.medium.problem0095

import com.github.xumeng.kotlin.common.datastructure.TreeNode

class Solution0095 {

    fun generateTrees(n: Int): List<TreeNode?> {
        if (n == 1) {
            return listOf(TreeNode(1))
        }
        val trees: MutableList<TreeNode?> = mutableListOf()
        for (i in 1..n) {
            val targetRootTrees: List<TreeNode?> = generateTargetRootTrees(n, i)
            trees.addAll(targetRootTrees)
        }
        return trees
    }

    private fun generateTargetRootTrees(n: Int, root: Int): List<TreeNode?> {
        val trees: MutableList<TreeNode?> = mutableListOf()
        if (root == 1) {
            val subtrees: List<TreeNode?> = generateTrees(n - 1)
            for (i in subtrees.indices) {
                val subtree = incrementTreeNodes(subtrees[i], 1)
                val tree = TreeNode(1, null, subtree)
                trees.add(tree)
            }
            return trees
        }
        if (root == n) {
            val subtrees: List<TreeNode?> = generateTrees(n - 1)
            for (i in subtrees.indices) {
                val subtree = subtrees[i]
                val tree = TreeNode(n, subtree, null)
                trees.add(tree)
            }
            return trees
        }
        val leftTrees: List<TreeNode?> = generateTrees(root - 1)
        val rightTrees: List<TreeNode?> = generateRightSubtrees(n, root)
        for (i in leftTrees.indices) {
            for (j in rightTrees.indices) {
                val tree = TreeNode(root)
                tree.left = cloneTree(leftTrees[i])
                tree.right = cloneTree(rightTrees[j])
                trees.add(tree)
            }
        }
        return trees
    }

    private fun generateRightSubtrees(n: Int, root: Int): List<TreeNode?> {
        val originalTrees: List<TreeNode?> = generateTrees(n - root)
        val trees: MutableList<TreeNode?> = mutableListOf()
        for (i in originalTrees.indices) {
            val tree = incrementTreeNodes(originalTrees[i], root)
            trees.add(tree)
        }
        return trees
    }

    private fun incrementTreeNodes(tree: TreeNode?, increment: Int): TreeNode? {
        if (tree == null) {
            return null
        }
        tree.value += increment
        tree.left = incrementTreeNodes(tree.left, increment)
        tree.right = incrementTreeNodes(tree.right, increment)
        return tree
    }

    private fun cloneTree(origin: TreeNode?): TreeNode? {
        if (origin == null) {
            return null
        }
        val root = TreeNode(origin.value)
        root.left = cloneTree(origin.left)
        root.right = cloneTree(origin.right)
        return root
    }

}