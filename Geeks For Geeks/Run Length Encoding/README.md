# Run Length Encoding

- Platform: GeeksforGeeks
- Language: Java
- Difficulty: Easy
- Topics: VMWare, Zoho, Amazon, Microsoft, FactSet, Goldman Sachs, CouponDunia, Strings
- Runtime: 0.22 s
- Memory: N/A
- Problem URL: https://www.geeksforgeeks.org/problems/run-length-encoding/1
- Synced: 2026-12-23T06:56:20.271Z

## Problem Description

<p><span style="font-size: 18px;">Given a string <strong>s</strong>, implement a function encode that performs run-length encoding on the string.&nbsp;</span><span style="font-size: 18px;">Run-length encoding is a form of compression where consecutive occurrences of the same character are replaced by the character followed by the count of its occurrences.</span></p><p><span style="font-size: 18px;"><strong>Examples:</strong></span></p><pre><span style="font-size: 18px;"><strong>Input: </strong>s = aaaabbbccc <strong>Output: </strong>a4b3c3<strong> Explanation: </strong>The character 'a' repeated 4 times consecutively and 'b' 3 times, 'c' also 3 times, so answer for this test case is a4b3c3. </span></pre><pre><span style="font-size: 18px;"><strong>Input: </strong>s = abbbcdddd <strong>Output: </strong>a1b3c1d4<br /><strong style="font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;">Explanation: </strong></span><span style="font-size: 18px;">The character 'a' is</span><span style="font-size: 18px;"><span style="font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;"> repeated 1 time, 'b' 3 times, 'c' 1 time and 'd' repeated 4 times, so answer for this test case is a1b3c1d4.</span></span></pre><pre><span style="font-size: 18px;"><strong>Input: </strong>s = g <strong>Output: </strong>g1</span></pre>

## Explanation

This solution was accepted on GeeksforGeeks using Java. The detected topics are VMWare, Zoho, Amazon, Microsoft, FactSet, Goldman Sachs, CouponDunia, Strings. Review the synced source file for the implementation details.
