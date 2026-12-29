class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        HashSet<Integer> set = new HashSet<>();

        boolean bFlag = true;

        for(int i = 0; i < arr.length; i++)
        {
            map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
        }


        for(Integer val : map.values())
        {
            if(set.contains(val))
            {
                bFlag = false;
                break;
            }

            set.add(val);
        }

        return bFlag;
        
    }
}
