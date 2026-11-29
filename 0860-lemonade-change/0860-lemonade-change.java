class Solution {
    public boolean lemonadeChange(int[] bills) {
        int f=0;
        int ten=0;
        for(int b:bills)
        {
            if(b==5) f++;
            else if(b==10)
            {
                if(f>0) {
                    f--;
                    ten++;
                }
                else return false;
            }
            else
            {
                if(ten>0 && f>0)
                {
                    ten--;
                    f--;
                }
                else if(f>=3)
                {
                    f-=3;
                }
                else return false;
            }
        }
        return true;
    }
}