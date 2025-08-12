// Problem : Given a positive integer num, return true if num is a perfect square or false otherwise.

// A perfect square is an integer that is the square of an integer. In other words, it is the product of some integer with itself.

class Solution {
    public boolean isPerfectSquare(int num) {
       long low=1;
       long high=num;
       while(low<=high){
          long mid=(low+high)/2;
          if(mid*mid==num){
            return true;
          }
          else if(mid*mid>num){
            high=mid-1;
          }
          else{
            low=mid+1;
          }
        }
        return false;
    }
}