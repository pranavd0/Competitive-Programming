class Solution {
    public int compress(char[] chars) 
    {
        int l = 0;
        int r = 0;
        int iCount = 0;

        while(r<chars.length)
        {
            iCount++;
           
            if(r == chars.length-1 || chars[r] != chars[r+1])
            {
                chars[l]=chars[r];
                l++;
                if(iCount>1)
                {
                    String str = String.valueOf(iCount);
                    for(int i = 0; i < str.length(); i++)
                    {
                        chars[l++] = str.charAt(i);
                    }
                }
                iCount = 0;
            }
            r++;
        }

        return l;  
    }
}
