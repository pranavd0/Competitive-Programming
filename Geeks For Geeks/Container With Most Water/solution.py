# Platform: GeeksforGeeks
# Problem: Container With Most Water
# URL: https://www.geeksforgeeks.org/problems/container-with-most-water0535/1
# Language: Python 3
# Difficulty: Medium
# Topics: Flipkart, Amazon, Google, Arrays, Mathematics, two-pointer-algorithm
# Runtime: 0.1 s
# Memory: N/A
# Synced: 2026-12-23T04:28:09.617Z

class Solution:
    def maxWater(self, arr):
        # code here
        l = 0
        r = len(arr)-1
        Max = 0
        
        while(l<r):
            Area = min(arr[r],arr[l])*(r-l)
            
            Max = max(Max, Area)
            
            if(arr[r]>arr[l]):
                l=l+1
            else:
                r=r-1
                
        return Max
