package com.github.xumeng.kotlin.problems.medium.problem0082

import com.github.xumeng.kotlin.common.datastructure.ListNode

class Solution0082 {

    fun deleteDuplicates(head: ListNode?): ListNode? {
        if (head == null) {
            return head
        }
        val duplicatedElements: MutableList<Int> = mutableListOf()
        var p: ListNode? = head
        var q: ListNode? = p.next
        while (p != null && q != null) {
            if (p.value == q.value && !duplicatedElements.contains(p.value)) {
                duplicatedElements.add(p.value)
            }
            p = p.next
            q = q.next
        }
        var distinctElementLinkedList: ListNode? = head
        for (i in duplicatedElements.indices) {
            distinctElementLinkedList = deleteNode(distinctElementLinkedList, duplicatedElements[i])
        }
        return distinctElementLinkedList
    }

    private fun deleteNode(head: ListNode?, value: Int): ListNode? {
        var distinctElementHead: ListNode? = head
        while (distinctElementHead != null && distinctElementHead.value == value) {
            distinctElementHead = distinctElementHead.next
        }
        if (distinctElementHead == null || distinctElementHead.next == null) {
            return distinctElementHead
        }
        var p: ListNode? = distinctElementHead
        var q: ListNode? = distinctElementHead.next
        while (p != null && q != null) {
            if (q.value == value) {
                p.next = q.next
            } else {
                p = p.next
            }
            q = q.next
        }
        return distinctElementHead
    }

}