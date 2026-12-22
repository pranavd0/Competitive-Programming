class Solution {
    public String convertDateToBinary(String date) 
    {
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i<date.length(); i++)
        {
            int iNo = 0;
            while(i<date.length() && date.charAt(i)!='-')
            {
                iNo = iNo * 10 + (date.charAt(i) - '0');
                i++;
            }
            sb.append(Integer.toBinaryString(iNo));
            if(i<date.length())
            {
                sb.append('-');
            }
        }

        return sb.toString();
    }
}
