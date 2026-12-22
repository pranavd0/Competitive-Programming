class Solution {
    public int minDeletion(String s, int k) 
    {
        HashMap<Character, Integer> set = new HashMap<>();

        for(int i = 0; i<s.length(); i++)
        {
            set.put(s.charAt(i), set.getOrDefault(s.charAt(i), 0)+1);
        } 

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(Integer v : set.values())
        {
            pq.add(v);
        }

        int iAns = 0;

        while(pq.size()>k)
        {
            iAns += pq.poll();
        }

        return iAns;  
    }
}
