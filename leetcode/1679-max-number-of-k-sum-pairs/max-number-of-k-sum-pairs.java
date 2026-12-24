class Solution {
    public int maxOperations(int[] nums, int k) 
    {
        HashMap<Integer, Integer> map = new HashMap<>();

        int iAns = 0;

        for(int i = 0; i < nums.length; i++)
        {
            int comp = k-nums[i];

            if(map.containsKey(comp))
            {
                iAns++;
                
                map.put(comp,map.get(comp)-1);
                
                if(map.get(comp)==0)
                {
                    map.remove(comp);
                }
            }
            else
            {
                map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            }
        } 

        return iAns; 
    }
}
