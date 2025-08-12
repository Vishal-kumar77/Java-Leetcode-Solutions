// Problem : Given an integer n, return true if it is a power of two. Otherwise, return false.

// An integer n is a power of two, if there exists an integer x such that n == 2x.

class Solution {
    public boolean isPowerOfTwo(int n) {
        if (n<0){
            return false;
        }
        for(int i=0;i<31;i++){
            if(n==(int)(Math.pow(2,i))){
            
              return true;
                
            }
        }
        return false;
    }
}