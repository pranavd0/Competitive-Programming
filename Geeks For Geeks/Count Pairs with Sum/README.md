# Count Pairs with Sum

- Platform: GeeksforGeeks
- Language: Java
- Difficulty: Medium
- Topics: Arrays, Hash, two-pointer-algorithm
- Runtime: 0.12 s
- Memory: N/A
- Problem URL: https://www.geeksforgeeks.org/problems/count-pairs-with-given-sum--150253/1
- Synced: 2026-12-24T03:34:23.760Z

## Problem Description

<p><span style="font-size: 18px;">You are given an array <strong>arr[]</strong> and an integer <strong>target</strong>. You have to count all pairs in the array such that their sum is equal to the given target.</span></p> <p><strong style="font-size: 18px;">Examples:</strong></p> <pre><span style="font-size: 18px;"><strong>Input: </strong></span><span style="font-size: 18px;">arr[] = [1, 5, 7, -1, 5], target = 6 </span><span style="font-size: 18px;"> <strong>Output: </strong>3<strong> Explanation: </strong></span><span style="font-size: 18px;">Pairs with sum 6 are (1, 5), (7, -1) and (1, 5). </span></pre> <pre><span style="font-size: 14pt;"><strong>Input: </strong>arr[] = [1, 1, 1, 1], target = 2 <strong>Output: </strong>6<strong> Explanation: </strong></span><span style="font-size: 18.6667px;">Pairs with sum 2 are (1, 1), (1, 1), (1, 1), (1, 1), (1, 1), (1, 1).</span></pre> <pre><span style="font-size: 18px;"><strong>Input: </strong>arr[] = [10, 12, 10, 15, -1],</span><span style="font-size: 18px;"> target = 125</span><span style="font-size: 18px;"> <strong style="font-size: 18px;">Output: </strong><span style="font-size: 18px;">0<br /><strong>Explanation:</strong> There is no pair with sum = target</span></span></pre>

## Explanation

This solution was accepted on GeeksforGeeks using Java. The detected topics are Arrays, Hash, two-pointer-algorithm. Review the synced source file for the implementation details.
