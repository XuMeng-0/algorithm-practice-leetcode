# 92. 反转链表 II

> &zwnj;**原题链接**&zwnj;: https://leetcode.cn/problems/reverse-linked-list-ii  
> &zwnj;**难度**&zwnj;: 中等

## 题目描述

给你单链表的头指针 head 和两个整数 left 和 right ，其中 left <= right 。

请你反转从位置 left 到位置 right 的链表节点，返回 反转后的链表 。

## 解题思路

1. 步骤一：以 left 和 right 为界，将链表拆分为头部、中部和尾部三段，其中中部为需要反转的部分
2. 步骤二：反转中部链表
3. 步骤三：将头部、反转后的中部和尾部重新拼接起来