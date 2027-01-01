class Solution {
    public String predictPartyVictory(String senate) 
    {
        Deque<Integer> radient = new ArrayDeque<>();
        Deque<Integer> dire = new ArrayDeque<>();

        for(int i = 0; i<senate.length(); i++)
        {
            if(senate.charAt(i) == 'R')
            {
                radient.addLast(i);
            }
            else
            {
                dire.addLast(i);
            }
        }  
        
        while(!radient.isEmpty() && !dire.isEmpty())
        {
            int iR = radient.removeFirst();
            int iD = dire.removeFirst();
            int n = senate.length();

            if(iR<iD)
            {
                radient.addLast(n+iR);
            }
            else
            {
                dire.addLast(n+iR);
            }
        }

        if(radient.isEmpty())
        {
            return "Dire";
        }

        return "Radiant";
    }
}
