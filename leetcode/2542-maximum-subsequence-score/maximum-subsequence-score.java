class Solution {
    public long maxScore(int[] nums1, int[] nums2, int k) 
    {
        Integer indices[] = new Integer[nums2.length];

        for(int i = 0; i< nums2.length; i++)
        {
            indices[i]=i;
        }

        Arrays.sort(indices, (a,b)->Integer.compare(nums2[b],nums2[a]));

        long Max = 0;
        long iSum = 0;

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int i = 0; i<indices.length; i++)
        {
            iSum = iSum + nums1[indices[i]];

            pq.add(nums1[indices[i]]);

            if(pq.size()==k)
            {
                Max = Math.max(Max, iSum*nums2[indices[i]]);
                iSum = iSum - pq.poll();
            }
        }

        return Max;
    }
}
