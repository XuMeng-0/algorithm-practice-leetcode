package com.github.xumeng.java.problems.medium.problem0086;

import com.github.xumeng.java.common.datastructure.ListNode;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Solution0086Test {

    private final Solution0086 solution = new Solution0086();

    @Test
    public void test1() {
        ListNode node5 = new ListNode(2);
        ListNode node4 = new ListNode(5, node5);
        ListNode node3 = new ListNode(2, node4);
        ListNode node2 = new ListNode(3, node3);
        ListNode node1 = new ListNode(4, node2);
        ListNode originalHead = new ListNode(1, node1);
        ListNode head = solution.partition(originalHead, 3);
        ListNode nodeE = new ListNode(5);
        ListNode nodeD = new ListNode(3, nodeE);
        ListNode nodeC = new ListNode(4, nodeD);
        ListNode nodeB = new ListNode(2, nodeC);
        ListNode nodeA = new ListNode(2, nodeB);
        ListNode expected = new ListNode(1, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head));
    }

    @Test
    public void test2() {
        ListNode node1 = new ListNode(1);
        ListNode originalHead = new ListNode(2, node1);
        ListNode head = solution.partition(originalHead, 2);
        ListNode nodeA = new ListNode(2);
        ListNode expected = new ListNode(1, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head));
    }

    @Test
    public void test3() {
        ListNode head = solution.partition(null, 2);
        assertArrayEquals(convertLinkedListToArray(null), convertLinkedListToArray(head));
    }

    @Test
    public void test4() {
        ListNode originalHead = new ListNode(2);
        ListNode head = solution.partition(originalHead, 2);
        ListNode expected = new ListNode(2);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head));
    }

    @Test
    public void test5() {
        ListNode originalHead = new ListNode(2);
        ListNode head = solution.partition(originalHead, 3);
        ListNode expected = new ListNode(2);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head));
    }

    @Test
    public void test6() {
        ListNode node1 = new ListNode(2);
        ListNode originalHead = new ListNode(4, node1);
        ListNode head = solution.partition(originalHead, 3);
        ListNode nodeA = new ListNode(4);
        ListNode expected = new ListNode(2, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head));
    }

    @Test
    public void test7() {
        ListNode node2 = new ListNode(3);
        ListNode node1 = new ListNode(2, node2);
        ListNode originalHead = new ListNode(1, node1);
        ListNode head = solution.partition(originalHead, 4);
        ListNode nodeB = new ListNode(3);
        ListNode nodeA = new ListNode(2, nodeB);
        ListNode expected = new ListNode(1, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head));
    }


    @Test
    public void test8() {
        ListNode node2 = new ListNode(3);
        ListNode node1 = new ListNode(2, node2);
        ListNode originalHead = new ListNode(1, node1);
        ListNode head = solution.partition(originalHead, 0);
        ListNode nodeB = new ListNode(3);
        ListNode nodeA = new ListNode(2, nodeB);
        ListNode expected = new ListNode(1, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head));
    }

    private Integer[] convertLinkedListToArray(ListNode head) {
        List<Integer> elements = new ArrayList<>();
        ListNode p = head;
        while (p != null) {
            elements.add(p.value);
            p = p.next;
        }
        return elements.toArray(new Integer[0]);
    }

}