# Platform: GeeksforGeeks
# Problem: Decimal to Binary
# URL: https://www.geeksforgeeks.org/problems/decimal-to-binary-1587115620/1
# Language: Python 3
# Difficulty: Easy
# Topics: Adobe, Practice-Problems, Bit Magic
# Runtime: 0.04 s
# Memory: N/A
# Synced: 2026-12-22T11:57:40.119Z

class Solution:
    def decToBinary(self, A):
        # code here
        iSum = 0
        iPlace = 1

        while(A>0):
            no = A % 2
            iSum=iPlace * no + iSum
            iPlace = iPlace*10
            A = A // 2

        return iSum
