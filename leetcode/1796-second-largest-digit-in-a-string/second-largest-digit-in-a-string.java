class Solution {
    public int secondHighest(String s) 
    {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int i = 0 ; i < s.length(); i++)
        {
            if(s.charAt(i)>='0' && s.charAt(i)<='9')
            {
                if(!pq.contains(Character.getNumericValue(s.charAt(i))))
                {
                    pq.add(Character.getNumericValue(s.charAt(i)));
                }
            }

            if(pq.size()>2)
            {
                pq.poll();
            }
        } 

        if(pq.size()==2)
        {
            return pq.peek();
        }   

        return -1;
    }
}
