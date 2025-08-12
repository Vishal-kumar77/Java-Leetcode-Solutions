// Problem : Given an array nums of n integers, return an array of all the unique quadruplets [nums[a], nums[b], nums[c], nums[d]] such that:

// 0 <= a, b, c, d < n
// a, b, c, and d are distinct.
// nums[a] + nums[b] + nums[c] + nums[d] == target

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        Set<List<Integer>> unique_set=new HashSet<>();
        for(int i=0;i<nums.length ;i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            for(int j=i+1;j<nums.length ;j++){
                if(j>i+1 && nums[j]==nums[j-1]) continue;
                int k=j+1;
                int l=nums.length-1;
                while(k<l){
                    long sum3=nums[i]+nums[j];
                    sum3+=nums[k];
                    sum3+=nums[l];
                    if(sum3==target){
                        List<Integer> list=new ArrayList<>();
                        list.add(nums[i]);
                        list.add(nums[j]);
                        list.add(nums[k]);
                        list.add(nums[l]);
                        unique_set.add(list);
                        k++;
                        l--;
                        while(k<l && nums[k]==nums[k-1]) {k++;}
                        while(k<l && (nums[l]==nums[l+1])) {l--;}
                    }
                    else if(nums[i]+nums[j]+nums[k]+nums[l]<target){
                        k++;
                    }
                    else {
                        l--;
                    }

                }
            }
        }
        return new ArrayList<>(unique_set);
    }
}