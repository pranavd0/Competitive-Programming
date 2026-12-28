class Solution {
    public int singleNumber(int[] nums)     
    {
        int iAns = 0;

        for(int i =0; i<nums.length; i++)
        {
            iAns = iAns^nums[i];
        }

        return iAns;
    }
}
