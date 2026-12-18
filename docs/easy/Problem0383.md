# 383. 赎金信

> &zwnj;**原题链接**&zwnj;: https://leetcode.cn/problems/ransom-note  
> &zwnj;**难度**&zwnj;: 简单

## 题目描述

给你两个字符串：ransomNote 和 magazine ，判断 ransomNote 能不能由 magazine 里面的字符构成。

如果可以，返回 true ；否则返回 false 。

magazine 中的每个字符只能在 ransomNote 中使用一次。

## 解题思路

1. 步骤一：取 ransomNote 的第一个字符，判断该字符是否存在于 ransomNote 中，若不存在返回 false，否则移除 ransomNote 中的第一个该字符
2. 步骤二：取 ransomNote 的第二个字符，判断该字符是否存在于 ransomNote 中，若不存在返回 false，否则移除 ransomNote 中的第一个该字符
3. 步骤三：对 ransomNote 其他字符执行相同操作，直到最后一个字符为止。当最后一个字符存在于 ransomNote 中时，返回 true