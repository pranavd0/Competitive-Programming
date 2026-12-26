class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) 
    {
        int total = 0;
        int i = 0;

        while(i < flowerbed.length)
        {
            if(flowerbed[i] == 0)
            {
                boolean leftEmpty = (i == 0 || flowerbed[i-1] == 0);
                boolean rightEmpty = (i == flowerbed.length-1 || flowerbed[i+1] == 0);

                if(leftEmpty && rightEmpty)
                {
                    flowerbed[i] = 1;
                    total++;

                    if(total >= n)
                    {
                        return true;
                    }

                    i += 2;
                }
                else
                {
                    i++;
                }
            }
            else
            {
                i++;
            }
        }

        return total >= n;
    }
}
