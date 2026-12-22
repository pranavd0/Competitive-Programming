# Platform: GeeksforGeeks
# Problem: Move All Zeroes to End
# URL: https://www.geeksforgeeks.org/problems/move-all-zeroes-to-end-of-array0751/1
# Language: Python 3
# Difficulty: Easy
# Topics: Paytm, Amazon, Microsoft, Samsung, SAP Labs, Linkedin, Bloomberg, NPCI
# Runtime: 0.74 s
# Memory: N/A
# Synced: 2026-12-22T08:01:20.949Z

class Solution:
    def pushZerosToEnd(self, arr: list[int]) -> None:
        # code here
        l = 0
        r = 0
        
        while(r < len(arr)):
            if arr[r] != 0:
                arr[l] = arr[r]
                l =  l+1
            r=r+1
            
        while l < len(arr) :
            arr[l] = 0
            l=l+1
