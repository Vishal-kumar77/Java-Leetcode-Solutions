// Problem  : Given two strings needle and haystack, return the index of the first occurrence of needle in haystack, or -1 if needle is not part of haystack.

class Solution {
    public int strStr(String haystack, String needle) {
        int l=needle.length();
        int h=haystack.length();
        for(int i=0;i<=h-l;i++){
            String sub=haystack.substring(i,i+l);
            if(sub.equals(needle)){
              return i;
            }
        }
        return -1;
    }
}