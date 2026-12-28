class Solution {
    public String reverseVowels(String s) 
    {
        StringBuilder sans = new StringBuilder(s);

        int l = 0;
        int r = s.length()-1;

        while(l<=r)
        {
            char lc = s.charAt(l);
            char rc = s.charAt(r);

            if((lc == 'a' || lc == 'A' || lc == 'e' || lc == 'E' || lc == 'i' || lc == 'I' || lc == 'o' || lc == 'O' || lc == 'u' || lc == 'U'))
            {
                if((rc == 'a' || rc == 'A' || rc == 'e' || rc == 'E' || rc == 'i' || rc == 'I' || rc == 'o' || rc == 'O' || rc == 'u' || rc == 'U'))
                {
                    sans.setCharAt(l, rc);
                    sans.setCharAt(r, lc);
                    l++;
                    r--;
                }
                else
                {
                    r--;
                }
            }
            else
            {
                l++;
            }
        }

        return sans.toString();
    }
}
