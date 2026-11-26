class Solution {
    public boolean canAliceWin(int n) {
        int alice =10 ;
        int bob= 9;
        int count=0;

        while(n>=0 )
        {
            if(count%2==0)
            {
                if(n-alice<0) return false;
                else {n-=alice;alice-=2;}
            }
            if(count%2!=0)
            {
                if(n-bob<0) return true;
                else {n-=bob; bob-=2;}
            }

            count++;
        }

        return false;
    }
}