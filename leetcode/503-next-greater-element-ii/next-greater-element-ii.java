class Solution {
    public int[] nextGreaterElements(int[] nums) 
    {
        int ans[] = new int[nums.length];
        Arrays.fill(ans, -1);
        Deque<Integer> stack =  new ArrayDeque<>();

        for(int i = 0; i< nums.length; i++)
        {
            while(!stack.isEmpty() && nums[i]>nums[stack.peek()])
            {
                ans[stack.pop()]= nums[i];
            }
            stack.push(i);
        }   

        for(int i = 0; i< nums.length; i++)
        {
            while(!stack.isEmpty() && nums[i]>nums[stack.peek()])
            {
                ans[stack.pop()]= nums[i];
            }
            stack.push(i);
        } 

        return ans;
    }
}
