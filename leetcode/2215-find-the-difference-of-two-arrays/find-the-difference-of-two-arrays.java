class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) 
    {
        List<List<Integer>> list = new ArrayList<>(2);

        list.add(new ArrayList<>());
        list.add(new ArrayList<>());

        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();

        for(int i = 0; i<nums1.length; i++)
        {
            set1.add(nums1[i]);
        }

        for(int i = 0; i<nums2.length; i++)
        {
            set2.add(nums2[i]);
        }

        for(Integer key : set1)
        {
            if(!set2.contains(key))
            {
                list.get(0).add(key);
            }
        }

        for(Integer key : set2)
        {
            if(!set1.contains(key))
            {
                list.get(1).add(key);
            }
        }

        return list;
    }
}
