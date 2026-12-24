/*
 * Platform: GeeksforGeeks
 * Problem: Count Pairs with Sum
 * URL: https://www.geeksforgeeks.org/problems/count-pairs-with-given-sum--150253/1
 * Language: Java
 * Difficulty: Medium
 * Topics: Arrays, Hash, two-pointer-algorithm
 * Runtime: 0.12 s
 * Memory: N/A
 * Synced: 2026-12-24T03:34:23.760Z
 */

class Solution {
    int countPairs(int arr[], int target) {
        // code here
        HashMap<Integer, Integer> map = new HashMap<>();
        
        int iAns = 0;
        
        for(int i = 0; i< arr.length; i++)
        {
            int comp = target-arr[i];
            
            if(map.containsKey(comp))
            {
                iAns+=map.get(comp);
            }
            
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        
        return iAns;
    }
}
