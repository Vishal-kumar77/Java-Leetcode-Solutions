// Problem : Given an integer x, return true if x is a palindrome, and false otherwise.

class Solution {
    public boolean isPalindrome(int x) {
        int temp=x;
        int result=0;
        while(temp>0){
            int ans=temp%10;
            result=result*10+ans;
            temp=temp/10;
        }
        if(result==x){
            return true;
        }
        else{
            return false;
        }
    }
}