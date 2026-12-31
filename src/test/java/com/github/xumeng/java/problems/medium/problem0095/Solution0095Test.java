package com.github.xumeng.java.problems.medium.problem0095;

import com.github.xumeng.java.common.datastructure.TreeNode;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Solution0095Test {

    private final Solution0095 solution = new Solution0095();
    private final Integer[] targetType = new Integer[0];

    @Test
    public void test1() {
        int n = 1;
        List<TreeNode> trees = solution.generateTrees(n);
        List<TreeNode> expected = List.of(new TreeNode(1));
        assertTreesEquals(expected, trees);
    }

    @Test
    public void test2() {
        int n = 2;
        List<TreeNode> trees = solution.generateTrees(n);
        List<TreeNode> expected = new ArrayList<>();
        TreeNode node3 = new TreeNode(2);
        TreeNode tree1 = new TreeNode(1, null, node3);
        expected.add(tree1);
        TreeNode node5 = new TreeNode(1);
        TreeNode tree2 = new TreeNode(2, node5, null);
        expected.add(tree2);
        assertTreesEquals(expected, trees);
    }

    @Test
    public void test3() {
        int n = 3;
        List<TreeNode> trees = solution.generateTrees(n);
        List<TreeNode> expected = new ArrayList<>();
        TreeNode node15 = new TreeNode(3);
        TreeNode node13 = new TreeNode(2, null, node15);
        TreeNode tree1 = new TreeNode(1, null, node13);
        expected.add(tree1);
        TreeNode node24 = new TreeNode(2);
        TreeNode node23 = new TreeNode(3, node24, null);
        TreeNode tree2 = new TreeNode(1, null, node23);
        expected.add(tree2);
        TreeNode node33 = new TreeNode(3);
        TreeNode node32 = new TreeNode(1);
        TreeNode tree3 = new TreeNode(2, node32, node33);
        expected.add(tree3);
        TreeNode node45 = new TreeNode(2);
        TreeNode node42 = new TreeNode(1, null, node45);
        TreeNode tree4 = new TreeNode(3, node42, null);
        expected.add(tree4);
        TreeNode node55 = new TreeNode(1);
        TreeNode node52 = new TreeNode(2, node55, null);
        TreeNode tree5 = new TreeNode(3, node52, null);
        expected.add(tree5);
        assertTreesEquals(expected, trees);
    }

    private void assertTreesEquals(List<TreeNode> expected, List<TreeNode> trees) {
        assertEquals(expected.size(), trees.size());
        for (int i = 0; i < expected.size(); i++) {
            List<Integer> e = convertTreeToList(expected.get(i));
            List<Integer> t = convertTreeToList(trees.get(i));
            assertArrayEquals(e.toArray(targetType), t.toArray(targetType));
        }
    }

    private List<Integer> convertTreeToList(TreeNode tree) {
        List<Integer> elements = new ArrayList<>();
        if (tree == null) {
            elements.add(null);
            return elements;
        }
        elements.add(tree.val);
        elements.addAll(convertTreeToList(tree.left));
        elements.addAll(convertTreeToList(tree.right));
        return elements;
    }

}