package com.github.xumeng.kotlin.problems.medium.problem0092

import com.github.xumeng.kotlin.common.datastructure.ListNode

class Solution0092 {

    fun reverseBetween(head: ListNode?, left: Int, right: Int): ListNode? {
        if (left == right) {
            return head
        }
        if (head == null) {
            return null
        }
        if (head.next == null) {
            return head
        }
        var mutableHead: ListNode? = head
        val parts: Array<ListNode?> = splitLinkedList(mutableHead, left, right)
        val headPart: ListNode? = parts[0]
        val middlePart: ListNode? = parts[1]
        val tailPart: ListNode? = parts[2]
        val reversedPart2 = reverseLinkedList(middlePart)
        mutableHead = concatLinkedList(headPart, reversedPart2)
        mutableHead = concatLinkedList(mutableHead, tailPart)
        return mutableHead
    }

    private fun splitLinkedList(head: ListNode?, left: Int, right: Int): Array<ListNode?> {
        val parts1: Array<ListNode?> = splitLinkedListLeft(head, left)
        val leftPart: ListNode? = parts1[0]
        val rightPart: ListNode? = parts1[1]
        val parts2 = splitLinkedListRight(rightPart, right)
        return arrayOf(leftPart, parts2[0], parts2[1])
    }

    private fun splitLinkedListLeft(head: ListNode?, left: Int): Array<ListNode?> {
        if (head == null) {
            return arrayOf(null, null)
        }
        if (head.value == left) {
            return arrayOf(null, head)
        }
        val part1: ListNode = head
        var part2: ListNode? = null
        var p: ListNode? = head
        var q: ListNode? = head.next
        while (p != null && q != null) {
            if (q.value == left) {
                p.next = null
                part2 = q
                break;
            }
            p = p.next
            q = q.next
        }
        return arrayOf(part1, part2)
    }

    private fun splitLinkedListRight(head: ListNode?, right: Int): Array<ListNode?> {
        if (head == null) {
            return arrayOf(null, null)
        }
        if (head.value == right) {
            return arrayOf(null, head)
        }
        val part1: ListNode = head
        var part2: ListNode? = null
        var p: ListNode? = head
        var q: ListNode? = head.next
        while (p != null && q != null) {
            if (p.value == right) {
                p.next = null
                part2 = q
                break;
            }
            p = p.next
            q = q.next
        }
        return arrayOf(part1, part2)
    }

    private fun reverseLinkedList(head: ListNode?): ListNode? {
        if (head == null) {
            return null
        }
        if (head.next == null) {
            return head
        }
        var mutableHead: ListNode? = head
        var p: ListNode? = mutableHead
        var q: ListNode? = mutableHead.next
        mutableHead.next = null
        while (p != null && q != null) {
            p = q
            q = q.next
            p.next = mutableHead
            mutableHead = p
        }
        return mutableHead
    }

    private fun concatLinkedList(head1: ListNode?, head2: ListNode?): ListNode? {
        if (head1 == null) {
            return head2
        }
        if (head2 == null) {
            return head1
        }
        var p: ListNode? = head1
        while (p != null) {
            if (p.next == null) {
                p.next = head2
                break
            }
            p = p.next
        }
        return head1
    }

}