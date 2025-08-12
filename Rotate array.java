// Problem : Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.

class Solution {
    public static void reverse (int low,int high,int[] arr){
        int f=low;
        int h=high;
        while(f<h){
            int temp=arr[f];
            arr[f]=arr[h];
            arr[h]=temp;
            f++;
            h--;
        }
    }
    public void rotate(int[] nums, int k) {
        k=k%nums.length;
        if(k<0){
            k=k+nums.length;
        }
        reverse(0,nums.length-k-1,nums);
        reverse(nums.length-k,nums.length-1,nums);
        reverse(0,nums.length-1,nums);
    }
}