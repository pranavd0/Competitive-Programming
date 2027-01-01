class Solution {
    public boolean increasingTriplet(int[] nums) {
        int smallest = Integer.MAX_VALUE;
        int smallest2 = Integer.MAX_VALUE;

        for(int i = 0; i<nums.length; i++)
        {
            if(nums[i]<=smallest)
            {
                smallest = nums[i];
            }
            else if(nums[i]<=smallest2)
            {
                smallest2 = nums[i];
            }
            else
            {
                return true;
            }
        }

        return false;
        
    }
}
