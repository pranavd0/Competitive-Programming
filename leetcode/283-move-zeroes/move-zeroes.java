class Solution {
    public void moveZeroes(int[] nums) {
        int l =0;
        int r = 0;

        int zeros = 0;

        while(r<nums.length)
        {
            if(nums[r]!=0)
            {
                zeros++;
                nums[l]=nums[r];
                l++;
            }
            r++;
        }

        while(zeros<nums.length)
        {
            nums[zeros]= 0;
            zeros++;
        }
        
    }
}
