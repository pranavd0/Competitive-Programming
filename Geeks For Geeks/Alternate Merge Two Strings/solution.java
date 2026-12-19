/*
 * Platform: GeeksforGeeks
 * Problem: Alternate Merge Two Strings
 * URL: https://www.geeksforgeeks.org/problems/merge-two-strings2736/1
 * Language: Java
 * Difficulty: Easy
 * Topics: Goldman Sachs, Strings
 * Runtime: 0.14 s
 * Memory: N/A
 * Synced: 2026-12-19T17:52:49.823Z
 */

class Solution {
    String merge(String s1, String s2) {
        // code here
        StringBuilder sAns = new StringBuilder();
        
        int iCnt = 0;
        
        while(iCnt<s1.length() || iCnt<s2.length())
        {
            if(iCnt<s1.length())
            {
                sAns.append(s1.charAt(iCnt));
            }
            
            if(iCnt<s2.length())
            {
                sAns.append(s2.charAt(iCnt));
            }
            
            iCnt++;
        }
        
        return sAns.toString();
    }
}
