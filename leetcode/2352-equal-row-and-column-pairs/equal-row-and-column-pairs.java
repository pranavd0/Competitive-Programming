class Solution {
    public int equalPairs(int[][] grid) 
    {
        HashMap<ArrayList<Integer>, Integer> map = new HashMap<>();

        for(int i = 0; i<grid.length; i++)
        {
            ArrayList<Integer> list = new ArrayList<>();
            for(int j =0; j<grid[0].length; j++)
            {
                list.add(grid[i][j]);
            }
            map.put(list, map.getOrDefault(list, 0)+1);
        }   

        int iAns = 0;

        for(int i = 0; i<grid.length; i++)
        {
            ArrayList<Integer> list = new ArrayList<>();
            for(int j =0; j<grid[0].length; j++)
            {
                list.add(grid[j][i]);
            }

            if(map.containsKey(list))
            {
                iAns+=map.get(list);
            }
        } 

        return iAns;
    }

}
