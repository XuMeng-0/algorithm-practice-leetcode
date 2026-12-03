package com.github.xumeng.java.problems.medium.problem0086;

import com.github.xumeng.java.common.datastructure.ListNode;

public class Solution0086 {

    public ListNode partition(ListNode head, int x) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode lessThanXHead = new ListNode(0);
        ListNode n = lessThanXHead;
        while (head != null && head.value < x) {
            n.next = head;
            n = n.next;
            head = head.next;
        }
        if (head == null) {
            lessThanXHead = lessThanXHead.next;
            return lessThanXHead;
        }
        ListNode p = head;
        ListNode q = head.next;
        while (p != null && q != null) {
            if (q.value < x) {
                n.next = p.next;
                n = n.next;
                p.next = q.next;
                q = p.next;
            } else {
                p = p.next;
                q = q.next;
            }
        }
        n.next = head;
        lessThanXHead = lessThanXHead.next;
        return lessThanXHead;
    }

}
