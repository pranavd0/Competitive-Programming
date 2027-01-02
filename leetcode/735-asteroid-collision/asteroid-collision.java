class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> dq = new ArrayDeque<>();

        for(int i = 0; i <asteroids.length; i++)
        {
            if(!dq.isEmpty())
            {
                boolean bFlag = true;

                while(!dq.isEmpty() && ((asteroids[i]<0 && dq.peek()>0))) 
                {
                    if(Math.abs(dq.peek())<Math.abs(asteroids[i]))
                    {
                        dq.pop();
                    }
                    else if(Math.abs(dq.peek())==Math.abs(asteroids[i]))
                    {
                        dq.pop();
                        bFlag = false;
                        break;
                    }
                    else
                    {
                        bFlag = false;
                        break;
                    }
                }
                if(bFlag)
                {
                    dq.push(asteroids[i]);
                }
            }
            else
            {
                dq.push(asteroids[i]);
            }
        }

        int ans[] = new int[dq.size()];
        int iCnt = 0;
        while(dq.size()>0)
        {
            ans[iCnt] = dq.removeLast();
            iCnt++;
        }

        return ans;
    }
}
