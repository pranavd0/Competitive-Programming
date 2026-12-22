class Solution {
    public String reverseWords(String s) 
    {
        ArrayList<String> main = new ArrayList<>();

        for (int i = 0; i < s.length(); i++)
        {
            if(s.charAt(i)!= ' ')
            {
                StringBuilder sb = new StringBuilder();
                while(i < s.length() && s.charAt(i)!= ' ')
                {
                    sb.append(s.charAt(i));
                    i++;
                }
                main.add(sb.toString());
            }
        } 

        StringBuilder ans = new StringBuilder();

        for (int i = main.size()-1; i >= 0; i--)
        {
            ans.append(main.get(i));
            if(i != 0)
            {
                ans.append(" ");
            }
        }   

        return ans.toString();
    }
}
