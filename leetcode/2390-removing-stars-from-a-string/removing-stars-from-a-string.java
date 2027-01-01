class Solution {
    public String removeStars(String s) 
    {
        StringBuilder ans =new StringBuilder();
        Deque<Character> stack = new ArrayDeque<>();

        for(int i = 0; i<s.length(); i++)
        {
            if(s.charAt(i)=='*')
            {
                stack.pop();
            }
            else
            {
                stack.push(s.charAt(i));
            }
        }


        for (Iterator<Character> it =stack.descendingIterator(); it.hasNext(); )
            ans.append(it.next());

        return ans.toString();
    }
}
