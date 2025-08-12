// Problem : Implement pow(x, n), which calculates x raised to the power n (i.e., xn).

class Solution {
    public double myPow(double x, int n) {
        if(n==0){
            return 1;
        }
        long m=n;
        if(m<0){
            x=1/x;
            m=-m;
        }
        double xpnb2=myPow(x,(int)(m/2));
        double xn=xpnb2*xpnb2;
        if(m%2!=0){
            xn=xn*x;
        }
        return xn;
    }
}