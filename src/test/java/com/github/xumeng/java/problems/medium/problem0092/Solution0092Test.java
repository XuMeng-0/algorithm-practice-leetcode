package com.github.xumeng.java.problems.medium.problem0092;

import com.github.xumeng.java.common.datastructure.ListNode;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Solution0092Test {

    private final Solution0092 solution = new Solution0092();

    @Test
    public void test11() {
        ListNode originalHead = new ListNode(5);
        ListNode reversedHead = solution.reverseBetween(originalHead, 1, 1);
        ListNode expected = new ListNode(5);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead));
    }

    @Test
    public void test21() {
        ListNode node1 = new ListNode(2);
        ListNode originalHead = new ListNode(1, node1);
        ListNode reversedHead = solution.reverseBetween(originalHead, 1, 1);
        ListNode nodeA = new ListNode(2);
        ListNode expected = new ListNode(1, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead));
    }

    @Test
    public void test22() {
        ListNode node1 = new ListNode(2);
        ListNode originalHead = new ListNode(1, node1);
        ListNode reversedHead = solution.reverseBetween(originalHead, 1, 2);
        ListNode nodeA = new ListNode(1);
        ListNode expected = new ListNode(2, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead));
    }

    @Test
    public void test23() {
        ListNode node1 = new ListNode(3);
        ListNode originalHead = new ListNode(5, node1);
        ListNode reversedHead = solution.reverseBetween(originalHead, 1, 2);
        ListNode nodeA = new ListNode(5);
        ListNode expected = new ListNode(3, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead));
    }

    @Test
    public void test31() {
        ListNode node2 = new ListNode(3);
        ListNode node1 = new ListNode(2, node2);
        ListNode originalHead = new ListNode(1, node1);
        ListNode reversedHead = solution.reverseBetween(originalHead, 2, 2);
        ListNode nodeB = new ListNode(3);
        ListNode nodeA = new ListNode(2, nodeB);
        ListNode expected = new ListNode(1, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead));
    }

    @Test
    public void test32() {
        ListNode node2 = new ListNode(3);
        ListNode node1 = new ListNode(2, node2);
        ListNode originalHead = new ListNode(1, node1);
        ListNode reversedHead = solution.reverseBetween(originalHead, 1, 3);
        ListNode nodeB = new ListNode(1);
        ListNode nodeA = new ListNode(2, nodeB);
        ListNode expected = new ListNode(3, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead));
    }

    @Test
    public void test33() {
        ListNode node2 = new ListNode(3);
        ListNode node1 = new ListNode(2, node2);
        ListNode originalHead = new ListNode(1, node1);
        ListNode reversedHead = solution.reverseBetween(originalHead, 1, 2);
        ListNode nodeB = new ListNode(3);
        ListNode nodeA = new ListNode(1, nodeB);
        ListNode expected = new ListNode(2, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead));
    }

    @Test
    public void test34() {
        ListNode node2 = new ListNode(3);
        ListNode node1 = new ListNode(2, node2);
        ListNode originalHead = new ListNode(1, node1);
        ListNode reversedHead = solution.reverseBetween(originalHead, 2, 3);
        ListNode nodeB = new ListNode(2);
        ListNode nodeA = new ListNode(3, nodeB);
        ListNode expected = new ListNode(1, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead));
    }

    @Test
    public void test41() {
        ListNode node4 = new ListNode(5);
        ListNode node3 = new ListNode(4, node4);
        ListNode node2 = new ListNode(3, node3);
        ListNode node1 = new ListNode(2, node2);
        ListNode originalHead = new ListNode(1, node1);
        ListNode reversedHead = solution.reverseBetween(originalHead, 2, 4);
        ListNode nodeD = new ListNode(5);
        ListNode nodeC = new ListNode(2, nodeD);
        ListNode nodeB = new ListNode(3, nodeC);
        ListNode nodeA = new ListNode(4, nodeB);
        ListNode expected = new ListNode(1, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead));
    }

    @Test
    public void test42() {
        ListNode node4 = new ListNode(5);
        ListNode node3 = new ListNode(4, node4);
        ListNode node2 = new ListNode(3, node3);
        ListNode node1 = new ListNode(2, node2);
        ListNode originalHead = new ListNode(1, node1);
        ListNode reversedHead = solution.reverseBetween(originalHead, 1, 5);
        ListNode nodeD = new ListNode(1);
        ListNode nodeC = new ListNode(2, nodeD);
        ListNode nodeB = new ListNode(3, nodeC);
        ListNode nodeA = new ListNode(4, nodeB);
        ListNode expected = new ListNode(5, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead));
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