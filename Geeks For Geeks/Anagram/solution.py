# Platform: GeeksforGeeks
# Problem: Anagram
# URL: https://www.geeksforgeeks.org/problems/anagram-1587115620/1
# Language: Python 3
# Difficulty: Easy
# Topics: Flipkart, Directi, Adobe, Google, Nagarro, Media.net, Strings, Hash
# Runtime: 0.4 s
# Memory: N/A
# Synced: 2026-12-23T05:05:30.880Z

class Solution:
    def areAnagrams(self, s1, s2):
       # code here
       if(len(s1)!=len(s2)):
           return False
       
       Arr1 = [0] * 26
       Arr2 = [0] * 26
       
       for i in range (len(s1)):
           Arr1[ord(s1[i])-ord('a')]=Arr1[ord(s1[i])-ord('a')]+1
           Arr2[ord(s2[i])-ord('a')]=Arr2[ord(s2[i])-ord('a')]+1
       
       for i in range (len(Arr1)):
           if(Arr1[i] != Arr2[i]):
               return False
       
       return True
