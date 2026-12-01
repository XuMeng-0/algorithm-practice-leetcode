package com.github.xumeng.java.problems.medium.problem0082;

import com.github.xumeng.java.common.datastructure.ListNode;

import java.util.ArrayList;
import java.util.List;

public class Solution0082 {

    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) {
            return null;
        }
        List<Integer> duplicatedElements = new ArrayList<>();
        ListNode p = head;
        ListNode q = p.next;
        while (p != null && q != null) {
            if (p.value == q.value && !duplicatedElements.contains(p.value)) {
                duplicatedElements.add(p.value);
            }
            p = p.next;
            q = q.next;
        }
        ListNode distinctElementLinedList = head;
        for (Integer element : duplicatedElements) {
            distinctElementLinedList = deleteNode(distinctElementLinedList, element);
        }
        return distinctElementLinedList;
    }

    private ListNode deleteNode(ListNode head, int value) {
        while (head != null && head.value == value) {
            head = head.next;
        }
        if (head == null || head.next == null) {
            return head;
        }
        ListNode p = head;
        ListNode q = head.next;
        while (p != null && q != null) {
            if (q.value == value) {
                p.next = q.next;
            } else {
                p = p.next;
            }
            q = q.next;
        }
        return head;
    }

}
