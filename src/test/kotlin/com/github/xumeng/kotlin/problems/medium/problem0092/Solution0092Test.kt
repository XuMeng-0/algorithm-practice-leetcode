package com.github.xumeng.kotlin.problems.medium.problem0092

import com.github.xumeng.kotlin.common.datastructure.ListNode
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Solution0092Test {

    private val solution = Solution0092()

    @Test
    fun test11() {
        val originalHead = ListNode(5)
        val reversedHead: ListNode? = solution.reverseBetween(originalHead, 1, 1)
        val expected = ListNode(5)
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead))
    }

    @Test
    fun test21() {
        val originalHead = ListNode(1)
        val node1 = ListNode(2)
        originalHead.next = node1
        val reversedHead: ListNode? = solution.reverseBetween(originalHead, 1, 1)
        val expected = ListNode(1)
        val nodeA = ListNode(2)
        expected.next = nodeA
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead))
    }

    @Test
    fun test22() {
        val originalHead = ListNode(1)
        val node1 = ListNode(2)
        originalHead.next = node1
        val reversedHead: ListNode? = solution.reverseBetween(originalHead, 2, 2)
        val expected = ListNode(1)
        val nodeA = ListNode(2)
        expected.next = nodeA
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead))
    }

    @Test
    fun test23() {
        val originalHead = ListNode(1)
        val node1 = ListNode(2)
        originalHead.next = node1
        val reversedHead: ListNode? = solution.reverseBetween(originalHead, 1, 2)
        val expected = ListNode(2)
        val nodeA = ListNode(1)
        expected.next = nodeA
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead))
    }

    @Test
    fun test24() {
        val originalHead = ListNode(3)
        val node1 = ListNode(5)
        originalHead.next = node1
        val reversedHead: ListNode? = solution.reverseBetween(originalHead, 1, 2)
        val expected = ListNode(5)
        val nodeA = ListNode(3)
        expected.next = nodeA
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead))
    }

    @Test
    fun test31() {
        val originalHead = ListNode(1)
        val node1 = ListNode(2)
        val node2 = ListNode(3)
        originalHead.next = node1
        node1.next = node2
        val reversedHead: ListNode? = solution.reverseBetween(originalHead, 1, 1)
        val expected = ListNode(1)
        val nodeA = ListNode(2)
        val nodeB = ListNode(3)
        expected.next = nodeA
        nodeA.next = nodeB
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead))
    }

    @Test
    fun test32() {
        val originalHead = ListNode(1)
        val node1 = ListNode(2)
        val node2 = ListNode(3)
        originalHead.next = node1
        node1.next = node2
        val reversedHead: ListNode? = solution.reverseBetween(originalHead, 2, 2)
        val expected = ListNode(1)
        val nodeA = ListNode(2)
        val nodeB = ListNode(3)
        expected.next = nodeA
        nodeA.next = nodeB
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead))
    }

    @Test
    fun test33() {
        val originalHead = ListNode(1)
        val node1 = ListNode(2)
        val node2 = ListNode(3)
        originalHead.next = node1
        node1.next = node2
        val reversedHead: ListNode? = solution.reverseBetween(originalHead, 3, 3)
        val expected = ListNode(1)
        val nodeA = ListNode(2)
        val nodeB = ListNode(3)
        expected.next = nodeA
        nodeA.next = nodeB
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead))
    }

    @Test
    fun test34() {
        val originalHead = ListNode(1)
        val node1 = ListNode(2)
        val node2 = ListNode(3)
        originalHead.next = node1
        node1.next = node2
        val reversedHead: ListNode? = solution.reverseBetween(originalHead, 1, 3)
        val expected = ListNode(3)
        val nodeA = ListNode(2)
        val nodeB = ListNode(1)
        expected.next = nodeA
        nodeA.next = nodeB
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead))
    }

    @Test
    fun test35() {
        val originalHead = ListNode(1)
        val node1 = ListNode(2)
        val node2 = ListNode(3)
        originalHead.next = node1
        node1.next = node2
        val reversedHead: ListNode? = solution.reverseBetween(originalHead, 1, 2)
        val expected = ListNode(2)
        val nodeA = ListNode(1)
        val nodeB = ListNode(3)
        expected.next = nodeA
        nodeA.next = nodeB
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead))
    }

    @Test
    fun test36() {
        val originalHead = ListNode(1)
        val node1 = ListNode(2)
        val node2 = ListNode(3)
        originalHead.next = node1
        node1.next = node2
        val reversedHead: ListNode? = solution.reverseBetween(originalHead, 2, 3)
        val expected = ListNode(1)
        val nodeA = ListNode(3)
        val nodeB = ListNode(2)
        expected.next = nodeA
        nodeA.next = nodeB
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead))
    }

    @Test
    fun test41() {
        val originalHead = ListNode(1)
        val node1 = ListNode(2)
        val node2 = ListNode(3)
        val node3 = ListNode(4)
        val node4 = ListNode(5)
        originalHead.next = node1
        node1.next = node2
        node2.next = node3
        node3.next = node4
        val reversedHead: ListNode? = solution.reverseBetween(originalHead, 2, 4)
        val expected = ListNode(1)
        val nodeA = ListNode(4)
        val nodeB = ListNode(3)
        val nodeC = ListNode(2)
        val nodeD = ListNode(5)
        expected.next = nodeA
        nodeA.next = nodeB
        nodeB.next = nodeC
        nodeC.next = nodeD
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead))
    }

    @Test
    fun test42() {
        val originalHead = ListNode(1)
        val node1 = ListNode(2)
        val node2 = ListNode(3)
        val node3 = ListNode(4)
        val node4 = ListNode(5)
        originalHead.next = node1
        node1.next = node2
        node2.next = node3
        node3.next = node4
        val reversedHead: ListNode? = solution.reverseBetween(originalHead, 1, 5)
        val expected = ListNode(5)
        val nodeA = ListNode(4)
        val nodeB = ListNode(3)
        val nodeC = ListNode(2)
        val nodeD = ListNode(1)
        expected.next = nodeA
        nodeA.next = nodeB
        nodeB.next = nodeC
        nodeC.next = nodeD
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(reversedHead))
    }

    private fun convertLinkedListToArray(head: ListNode?): Array<Int> {
        val elements: MutableList<Int> = mutableListOf()
        var p: ListNode? = head
        while (p != null) {
            elements.add(p.value)
            p = p.next
        }
        return elements.toTypedArray()
    }


}