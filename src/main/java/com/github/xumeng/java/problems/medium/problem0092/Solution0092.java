package com.github.xumeng.java.problems.medium.problem0092;

import com.github.xumeng.java.common.datastructure.ListNode;

public class Solution0092 {

    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (left == right) {
            return head;
        }
        if (head == null) {
            return null;
        }
        if (head.next == null) {
            return head;
        }
        ListNode[] parts = splitLinkedList(head, left, right);
        ListNode headPart = parts[0];
        ListNode middlePart = parts[1];
        ListNode tailPart = parts[2];
        ListNode reversedMiddlePart = reverseLinkedList(middlePart);
        head = concatLinkedList(headPart, reversedMiddlePart);
        head = concatLinkedList(head, tailPart);
        return head;
    }

    private ListNode[] splitLinkedList(ListNode head, int left, int right) {
        ListNode[] parts1 = splitLinkedListAtTargetPositon(head, left);
        ListNode leftPart = parts1[0];
        ListNode rightPart = parts1[1];
        ListNode[] parts2 = splitLinkedListAtTargetPositon(rightPart, right - left + 2);
        return new ListNode[]{leftPart, parts2[0], parts2[1]};
    }

    private ListNode[] splitLinkedListAtTargetPositon(ListNode head, int targetPositon) {
        if (head == null) {
            return new ListNode[]{null, null};
        }
        if (targetPositon == 1) {
            return new ListNode[]{null, head};
        }
        int position = 2;
        ListNode part2 = null;
        ListNode p = head;
        ListNode q = head.next;
        while (p != null && q != null) {
            if (position == targetPositon) {
                p.next = null;
                part2 = q;
                break;
            }
            p = p.next;
            q = q.next;
            position++;
        }
        return new ListNode[]{head, part2};
    }

    private ListNode reverseLinkedList(ListNode head) {
        if (head == null) {
            return null;
        }
        if (head.next == null) {
            return head;
        }
        ListNode p;
        ListNode q = head.next;
        head.next = null;
        while (q != null) {
            p = q;
            q = q.next;
            p.next = head;
            head = p;
        }
        return head;
    }

    private ListNode concatLinkedList(ListNode head1, ListNode head2) {
        if (head1 == null) {
            return head2;
        }
        if (head2 == null) {
            return head1;
        }
        ListNode p = head1;
        while (true) {
            if (p.next == null) {
                p.next = head2;
                break;
            }
            p = p.next;
        }
        return head1;
    }

}
