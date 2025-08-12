// Problem : Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence.

class Solution {
    
    public int longestConsecutive(int[] nums) {
        int largest=0;
        int last_seq=Integer.MIN_VALUE;
        int count=0;
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            if(last_seq==nums[i]-1){
                last_seq=nums[i];
                count++;
            }
            else if(last_seq==nums[i]){
                continue;
            }
            else{
                last_seq=nums[i];
                count=1;
            }
            largest=Math.max(count,largest);
        }
        return largest;
    }
}