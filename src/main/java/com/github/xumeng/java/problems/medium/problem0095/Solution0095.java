package com.github.xumeng.java.problems.medium.problem0095;

import com.github.xumeng.java.common.datastructure.TreeNode;

import java.util.ArrayList;
import java.util.List;

public class Solution0095 {

    public List<TreeNode> generateTrees(int n) {
        if (n == 1) {
            return List.of(new TreeNode(1));
        }
        List<TreeNode> trees = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            List<TreeNode> targetRootTrees = generateTargetRootTrees(n, i);
            trees.addAll(targetRootTrees);
        }
        return trees;
    }

    private List<TreeNode> generateTargetRootTrees(int n, int root) {
        List<TreeNode> trees = new ArrayList<>();
        if (root == 1) {
            List<TreeNode> subtrees = generateTrees(n - 1);
            for (TreeNode originalTree : subtrees) {
                TreeNode subtree = incrementTreeNode(originalTree, 1);
                TreeNode tree = new TreeNode(1, null, subtree);
                trees.add(tree);
            }
            return trees;
        }
        if (root == n) {
            List<TreeNode> subtrees = generateTrees(n - 1);
            for (TreeNode subtree : subtrees) {
                TreeNode tree = new TreeNode(n, subtree, null);
                trees.add(tree);
            }
            return trees;
        }
        List<TreeNode> leftTrees = generateTrees(root - 1);
        List<TreeNode> rightTrees = generateRightSubtrees(n, root);
        for (TreeNode leftTree : leftTrees) {
            for (TreeNode rightTree : rightTrees) {
                TreeNode left = cloneTree(leftTree);
                TreeNode right = cloneTree(rightTree);
                trees.add(new TreeNode(root, left, right));
            }
        }
        return trees;
    }

    private List<TreeNode> generateRightSubtrees(int n, int root) {
        List<TreeNode> originalTrees = generateTrees(n - root);
        List<TreeNode> trees = new ArrayList<>();
        for (TreeNode originalTree : originalTrees) {
            TreeNode tree = incrementTreeNode(originalTree, root);
            trees.add(tree);
        }
        return trees;
    }

    private TreeNode incrementTreeNode(TreeNode tree, int increment) {
        if (tree == null) {
            return null;
        }
        tree.val += increment;
        tree.left = incrementTreeNode(tree.left, increment);
        tree.right = incrementTreeNode(tree.right, increment);
        return tree;
    }

    private TreeNode cloneTree(TreeNode origin) {
        if (origin == null) {
            return null;
        }
        TreeNode root = new TreeNode(origin.val);
        root.left = cloneTree(origin.left);
        root.right = cloneTree(origin.right);
        return root;
    }

}
