package com.github.xumeng.java.problems.medium.problem0082;

import com.github.xumeng.java.common.datastructure.ListNode;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Solution0082Test {

    private final Solution0082 solution = new Solution0082();

    @Test
    public void test1() {
        ListNode node6 = new ListNode(5);
        ListNode node5 = new ListNode(4, node6);
        ListNode node4 = new ListNode(4, node5);
        ListNode node3 = new ListNode(3, node4);
        ListNode node2 = new ListNode(3, node3);
        ListNode node1 = new ListNode(2, node2);
        ListNode originalHead = new ListNode(1, node1);
        ListNode head = solution.deleteDuplicates(originalHead);
        ListNode nodeB = new ListNode(5);
        ListNode nodeA = new ListNode(2, nodeB);
        ListNode expected = new ListNode(1, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head));
    }

    @Test
    public void test2() {
        ListNode node4 = new ListNode(3);
        ListNode node3 = new ListNode(2, node4);
        ListNode node2 = new ListNode(1, node3);
        ListNode node1 = new ListNode(1, node2);
        ListNode originalHead = new ListNode(1, node1);
        ListNode head = solution.deleteDuplicates(originalHead);
        ListNode nodeA = new ListNode(3);
        ListNode expected = new ListNode(2, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head));
    }

    @Test
    public void test3() {
        ListNode node1 = new ListNode(2);
        ListNode originalHead = new ListNode(1, node1);
        ListNode head = solution.deleteDuplicates(originalHead);
        ListNode nodeA = new ListNode(2);
        ListNode expected = new ListNode(1, nodeA);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head));
    }

    @Test
    public void test4() {
        ListNode node1 = new ListNode(1);
        ListNode originalHead = new ListNode(1, node1);
        ListNode head = solution.deleteDuplicates(originalHead);
        assertArrayEquals(convertLinkedListToArray(null), convertLinkedListToArray(head));
    }

    @Test
    public void test5() {
        ListNode originalHead = new ListNode(1);
        ListNode head = solution.deleteDuplicates(originalHead);
        ListNode expected = new ListNode(1);
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head));
    }

    @Test
    public void test6() {
        ListNode head = solution.deleteDuplicates(null);
        assertArrayEquals(convertLinkedListToArray(null), convertLinkedListToArray(head));
    }

    private Integer[] convertLinkedListToArray(ListNode head) {
        if (head == null) {
            return new Integer[0];
        }
        List<Integer> elements = new ArrayList<>();
        ListNode p = head;
        while (p != null) {
            elements.add(p.value);
            p = p.next;
        }
        return elements.toArray(new Integer[0]);
    }

}