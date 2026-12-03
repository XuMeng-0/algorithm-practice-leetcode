package com.github.xumeng.kotlin.problems.medium.problem0086

import com.github.xumeng.kotlin.common.datastructure.ListNode

class Solution0086 {

    fun partition(head: ListNode?, x: Int): ListNode? {
        if (head == null || head.next == null) {
            return head
        }
        var originalHead = head
        var lessThanXHead: ListNode? = ListNode(0)
        var n: ListNode? = lessThanXHead
        while (originalHead != null && originalHead.value < x && n != null) {
            n.next = originalHead
            n = n.next
            originalHead = originalHead.next
        }
        if (originalHead == null) {
            if (lessThanXHead == null) {
                return null
            }
            lessThanXHead = lessThanXHead.next
            return lessThanXHead
        }
        var p: ListNode? = originalHead
        var q: ListNode? = originalHead.next
        while (p != null && q != null && n != null) {
            if (q.value < x) {
                n.next = p.next
                n = n.next
                p.next = q.next
                q = p.next
            } else {
                p = p.next
                q = q.next
            }
        }
        if (n != null) {
            n.next = originalHead
        }
        if (lessThanXHead == null) {
            return null
        }
        lessThanXHead = lessThanXHead.next
        return lessThanXHead
    }

}