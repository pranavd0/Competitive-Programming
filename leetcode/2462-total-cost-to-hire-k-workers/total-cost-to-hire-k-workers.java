class Solution {
    public long totalCost(int[] costs, int k, int candidates) 
    {
        int l = 0;
        int r = costs.length-1;
        int iCount = 0;
        long cost = 0;

        PriorityQueue<Integer> pql = new PriorityQueue<>();

        PriorityQueue<Integer> pqr = new PriorityQueue<>();

        while(l <= r && pql.size() < candidates)
        pql.add(costs[l++]);

        while(l <= r && pqr.size() < candidates)
        pqr.add(costs[r--]);

        while(iCount<k)
        {
            if(pql.size()==0)
            {
                cost+=pqr.poll();
                iCount++;
            }
            else if(pqr.size()==0)
            {
                cost+=pql.poll();
                iCount++;
            }
            else 
            {
                if(pql.peek()<=pqr.peek())
                {
                    cost+=pql.poll();
                    iCount++;
                    if(l<=r)
                    {
                        pql.add(costs[l]);
                        l++;
                    }
                }
                else if((pql.peek()>pqr.peek()))
                {
                    cost+=pqr.poll();
                    iCount++;
                    if(l<=r)
                    {
                        pqr.add(costs[r]);
                        r--;
                    }
                }
            }
        }
        return cost; 
    }
}
