package com.github.xumeng.kotlin.problems.medium.problem0082

import com.github.xumeng.kotlin.common.datastructure.ListNode
import org.junit.jupiter.api.Assertions.assertArrayEquals
import org.junit.jupiter.api.Test

class Solution0082Test {

    private val solution = Solution0082()

    @Test
    fun test1() {
        val node6 = ListNode(5)
        val node5 = ListNode(4)
        val node4 = ListNode(4)
        val node3 = ListNode(3)
        val node2 = ListNode(3)
        val node1 = ListNode(2)
        val originalHead = ListNode(1)
        originalHead.next = node1
        node1.next = node2
        node2.next = node3
        node3.next = node4
        node4.next = node5
        node5.next = node6
        val head: ListNode? = solution.deleteDuplicates(originalHead)
        val expected = ListNode(1)
        val nodeA = ListNode(2)
        val nodeB = ListNode(5)
        expected.next = nodeA
        nodeA.next = nodeB
        assertArrayEquals(covertLinkedListToArray(expected), covertLinkedListToArray(head))
    }

    @Test
    fun test2() {
        val node4 = ListNode(3)
        val node3 = ListNode(2)
        val node2 = ListNode(1)
        val node1 = ListNode(1)
        val originalHead = ListNode(1)
        originalHead.next = node1
        node1.next = node2
        node2.next = node3
        node3.next = node4
        val head: ListNode? = solution.deleteDuplicates(originalHead)
        val expected = ListNode(2)
        val nodeA = ListNode(3)
        expected.next = nodeA
        assertArrayEquals(covertLinkedListToArray(expected), covertLinkedListToArray(head))
    }

    @Test
    fun test3() {
        val node1 = ListNode(2)
        val originalHead = ListNode(1)
        originalHead.next = node1
        val head: ListNode? = solution.deleteDuplicates(originalHead)
        val expected = ListNode(1)
        val nodeA = ListNode(2)
        expected.next = nodeA
        assertArrayEquals(covertLinkedListToArray(expected), covertLinkedListToArray(head))
    }

    @Test
    fun test4() {
        val node1 = ListNode(1)
        val originalHead = ListNode(1)
        originalHead.next = node1
        val head: ListNode? = solution.deleteDuplicates(originalHead)
        val expected = null
        assertArrayEquals(covertLinkedListToArray(expected), covertLinkedListToArray(head))
    }

    @Test
    fun test5() {
        val originalHead = ListNode(1)
        val head: ListNode? = solution.deleteDuplicates(originalHead)
        val expected = ListNode(1)
        assertArrayEquals(covertLinkedListToArray(expected), covertLinkedListToArray(head))
    }

    @Test
    fun test6() {
        val originalHead = null
        val head: ListNode? = solution.deleteDuplicates(originalHead)
        val expected = null
        assertArrayEquals(covertLinkedListToArray(expected), covertLinkedListToArray(head))
    }

    private fun covertLinkedListToArray(head: ListNode?): Array<Int> {
        if (head == null) {
            return emptyArray()
        }
        val elements: MutableList<Int> = mutableListOf()
        var p = head
        while (p != null) {
            elements.add(p.value)
            p = p.next
        }
        return elements.toTypedArray()
    }

}