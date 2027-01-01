class Solution {
    public int[] finalPrices(int[] prices) 
    {
        int ans[] = new int[prices.length];

        Deque<Integer> stack = new ArrayDeque<>();

        for(int i = 0; i < prices.length; i++)
        {
            ans[i]=prices[i];
            while(!stack.isEmpty() && prices[i]<=prices[stack.peek()])
            {
                ans[stack.peek()]=prices[stack.peek()]-prices[i];
                stack.pop();
            }

            stack.push(i);
        }    

        return ans;
    }
}
