/*
 * Platform: GeeksforGeeks
 * Problem: Max Consecutive 1's with K Flips
 * URL: https://www.geeksforgeeks.org/problems/maximize-number-of-1s0905/1
 * Language: C++
 * Difficulty: Medium
 * Topics: Accolite, Amazon, Microsoft, MakeMyTrip, Ola Cabs, Arrays, Binary Search, sliding-window
 * Runtime: 0.02 s
 * Memory: N/A
 * Synced: 2026-12-22T09:33:49.463Z
 */

class Solution {
  public:
    int maxOnes(vector<int>& arr, int k) 
    {
        int l = 0;
        int r = 0;
        int Max = 0;
        int zeros = 0;
        
        for( r = 0; r<arr.size(); r++)
        {
            if(arr[r]==0)
            {
                zeros++;
            }
            
            while(zeros>k)
            {
                if(arr[l]==0)
                {
                    zeros--;
                }
                l++;
            }
            
            Max=max(Max, r-l+1);
        }
        
        return Max;
    }
};
