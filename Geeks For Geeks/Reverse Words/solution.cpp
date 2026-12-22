/*
 * Platform: GeeksforGeeks
 * Problem: Reverse Words
 * URL: https://www.geeksforgeeks.org/problems/reverse-words-in-a-given-string5459/1
 * Language: C++
 * Difficulty: Easy
 * Topics: Paytm, Accolite, Amazon, Microsoft, Samsung, MakeMyTrip, Goldman Sachs, Adobe
 * Runtime: 0.02 s
 * Memory: N/A
 * Synced: 2026-12-22T08:54:07.987Z
 */

class Solution {
  public:
    string reverseWords(string &s) 
    {
        string ans;
        
        for(int i = s.size()-1; i>=0; i--)
        {
            if(s[i] != '.')
            {
                int len = 0;
                while(i>=0 && s[i] != '.')
                {
                    len++;
                    i--;
                }
                if(!ans.empty())
                {
                    ans.push_back('.');
                }
                ans.append(s, i+1, len);
            }
        }
        
        return ans;
    }
};
