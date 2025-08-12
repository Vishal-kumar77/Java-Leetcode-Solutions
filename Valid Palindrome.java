// Problem : A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                sb.append(ch);
            }
            if(ch>='a' && ch <='z'){
                sb.append(ch);
            }
            else if(ch>='A' && ch <='Z'){
                char ch1=(char)('a'+ch-'A');
                sb.append(ch1);
            }
        }
        int f=0;
        int l=sb.length()-1;
        while(f<=l){
            if(sb.charAt(f)!=sb.charAt(l)){
                return false;
            }
            else{
                f++;
                l--;
            }
        }
        return true;
    }
}