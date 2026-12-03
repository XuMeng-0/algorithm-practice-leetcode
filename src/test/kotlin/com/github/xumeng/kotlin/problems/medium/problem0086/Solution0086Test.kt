package com.github.xumeng.kotlin.problems.medium.problem0086

import com.github.xumeng.kotlin.common.datastructure.ListNode
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Solution0086Test {

    private val solution = Solution0086()

    @Test
    fun test1() {
        val node5 = ListNode(2)
        val node4 = ListNode(5)
        val node3 = ListNode(2)
        val node2 = ListNode(3)
        val node1 = ListNode(4)
        val originalHead = ListNode(1)
        originalHead.next = node1
        node1.next = node2
        node2.next = node3
        node3.next = node4
        node4.next = node5
        val head: ListNode? = solution.partition(originalHead, 3)
        val nodeE = ListNode(5)
        val nodeD = ListNode(3)
        val nodeC = ListNode(4)
        val nodeB = ListNode(2)
        val nodeA = ListNode(2)
        val expected = ListNode(1)
        expected.next = nodeA
        nodeA.next = nodeB
        nodeB.next = nodeC
        nodeC.next = nodeD
        nodeD.next = nodeE
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head))
    }

    @Test
    fun test2() {
        val node1 = ListNode(1)
        val originalHead = ListNode(2)
        originalHead.next = node1
        val head: ListNode? = solution.partition(originalHead, 2)
        val nodeA = ListNode(2)
        val expected = ListNode(1)
        expected.next = nodeA
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head))
    }

    @Test
    fun test3() {
        val originalHead = null
        val head: ListNode? = solution.partition(originalHead, 2)
        val expected = null
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head))
    }

    @Test
    fun test4() {
        val originalHead = ListNode(2)
        val head: ListNode? = solution.partition(originalHead, 2)
        val expected = ListNode(2)
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head))
    }

    @Test
    fun test5() {
        val originalHead = ListNode(2)
        val head: ListNode? = solution.partition(originalHead, 3)
        val expected = ListNode(2)
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head))
    }

    @Test
    fun test6() {
        val node1 = ListNode(2)
        val originalHead = ListNode(4)
        originalHead.next = node1
        val head: ListNode? = solution.partition(originalHead, 3)
        val nodeA = ListNode(4)
        val expected = ListNode(2)
        expected.next = nodeA
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head))
    }

    @Test
    fun test7() {
        val node2 = ListNode(3)
        val node1 = ListNode(2)
        val originalHead = ListNode(1)
        originalHead.next = node1
        node1.next = node2
        val head: ListNode? = solution.partition(originalHead, 4)
        val nodeB = ListNode(3)
        val nodeA = ListNode(2)
        val expected = ListNode(1)
        expected.next = nodeA
        nodeA.next = nodeB
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head))
    }

    @Test
    fun test8() {
        val node2 = ListNode(3)
        val node1 = ListNode(2)
        val originalHead = ListNode(1)
        originalHead.next = node1
        node1.next = node2
        val head: ListNode? = solution.partition(originalHead, 0)
        val nodeB = ListNode(3)
        val nodeA = ListNode(2)
        val expected = ListNode(1)
        expected.next = nodeA
        nodeA.next = nodeB
        assertArrayEquals(convertLinkedListToArray(expected), convertLinkedListToArray(head))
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