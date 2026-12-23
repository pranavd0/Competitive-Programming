/*
 * Platform: GeeksforGeeks
 * Problem: Run Length Encoding
 * URL: https://www.geeksforgeeks.org/problems/run-length-encoding/1
 * Language: Java
 * Difficulty: Easy
 * Topics: VMWare, Zoho, Amazon, Microsoft, FactSet, Goldman Sachs, CouponDunia, Strings
 * Runtime: 0.22 s
 * Memory: N/A
 * Synced: 2026-12-23T06:56:20.271Z
 */

class Solution {
    public static String encode(String s) {
        // code here
        StringBuilder sAns = new StringBuilder();
        
        int iCount = 0;
        
        for(int i = 0; i<s.length();i++)
        {
            iCount++;
            
            if(i==s.length()-1 || s.charAt(i)!=s.charAt(i+1))
            {
                sAns.append(s.charAt(i));
                
                String str = String.valueOf(iCount);
                
                for(int j = 0; j<str.length();j++)
                {
                    sAns.append(str.charAt(j));
                }
                
                iCount = 0;
            }
        }
        
        return sAns.toString();
    }
}
