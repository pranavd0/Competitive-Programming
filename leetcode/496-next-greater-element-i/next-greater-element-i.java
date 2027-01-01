class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) 
    {
        int ans[]= new int[nums1.length];
        Arrays.fill(ans,-1);

        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i  = 0; i< nums1.length; i++)
        {
            map.put(nums1[i], i);
        }

        Deque<Integer> stack = new ArrayDeque<>();

        for(int i = 0; i < nums2.length; i++)
        {
            while(!stack.isEmpty() && nums2[i]>stack.peek())
            {
                if(map.containsKey(stack.peek()))
                {
                    ans[map.get(stack.peek())]=nums2[i];
                }
                stack.poll();
            }

            if (map.containsKey(nums2[i])) {
                stack.push(nums2[i]);
            }
        }

        return ans;
        
    }
}
