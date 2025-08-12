// Problem : Given a signed 32-bit integer x, return x with its digits reversed. If reversing x causes the value to go outside the signed 32-bit integer range [-231, 231 - 1], then return 0.

class Solution {
    public int reverse(int x) {
        int res=0;
        while(x!=0){
            int las_dig=x%10;
            if(res>Integer.MAX_VALUE/10 || res< Integer.MIN_VALUE/10){
                return 0;
            }
            res=res*10+ las_dig;
            x=x/10;
        }
        System.out.println(res);
        return res;
    }
}