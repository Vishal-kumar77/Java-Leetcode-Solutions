// Problem : Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
       Arrays.sort(nums);
       List<List<Integer>> ans=new ArrayList<>();
       
       for(int i=0;i<nums.length;i++){
          if(i>0 && nums[i]==nums[i-1]) continue;
          int j=i+1;
          int k=nums.length-1;
          while(j<k){
            if(nums[i]+nums[j]+nums[k]==0){
                List<Integer> list=new ArrayList<>();
                list.add(nums[i]);
                list.add(nums[j]);
                list.add(nums[k]);
                ans.add(list);
                j++;
                k--;
                while(j<k && nums[j]==nums[j-1]) j++;
                while(j<k && nums[k]==nums[k+1]) k--;
            }
            if(nums[i]+nums[j]+nums[k]<0){
                j++;
            }
            if(nums[i]+nums[j]+nums[k]>0){
                k--;
            }
          }
        }
        return ans;
    }
}