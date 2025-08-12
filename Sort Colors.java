// Problem : Given an array nums with n objects colored red, white, or blue, sort them in-place so that objects of the same color are adjacent, with the colors in the order red, white, and blue.

class Solution {
    public void sortColors(int[] nums) {
        int low=0; int mid=0; int high=nums.length-1;
        while(mid<=high){
            if(nums[mid]==0){
                int temp1=nums[low];
                nums[low]=nums[mid];
                nums[mid]=temp1;
                low++;
                mid++;
            }
            else if(nums[mid]==1){
                mid++;
            }
            else{
                int temp2=nums[mid];
                nums[mid]=nums[high];
                nums[high]=temp2;
                high--;
            }

        }
    }
}