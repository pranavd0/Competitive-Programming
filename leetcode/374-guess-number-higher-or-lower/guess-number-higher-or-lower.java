public class Solution extends GuessGame {
    public int guessNumber(int n) {
        int l = 1;
        int r = n;

        int iAns = -1;

        while(l<=r)
        {
            int mid = l + (r - l) / 2;

            if(guess(mid)>0)
            {
                l = mid+1;
            }
            else if(guess(mid)<0)
            {
                r = mid-1;
            }
            else
            {
                iAns = mid;
                break;
            }
        }

        return iAns;
    }
}
