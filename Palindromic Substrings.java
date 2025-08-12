// Problem : Given a string s, return the number of palindromic substrings in it.

// A string is a palindrome when it reads the same backward as forward.

// A substring is a contiguous sequence of characters within the string.

class Solution {
    public static boolean is_Palindrome(String str){
        int f=0;
        int l=str.length()-1;
        while(f<=l){
            char ch1=str.charAt(f);
            char ch2=str.charAt(l);
            if(ch1!=ch2){
                return false;
            }
            else{
                f++;
                l--;
            }
        }
        return true;

    }
    public int countSubstrings(String s) {
        int count=0;
        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<=s.length();j++){
                String str=s.substring(i,j);
                if(is_Palindrome(str)==true){
                    count++;
                }
            }
        }
        return count;
    }
}