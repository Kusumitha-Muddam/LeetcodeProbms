class Solution {
    public boolean checkDivisibility(int n) {
       long p=1;
       int s=0;
       int num=n;
       while(n>0)
       {
            int r=n%10;
            s+=r;
            p*=r;
            n/=10;
       } 
       return num%(p+s)==0;
    }
}