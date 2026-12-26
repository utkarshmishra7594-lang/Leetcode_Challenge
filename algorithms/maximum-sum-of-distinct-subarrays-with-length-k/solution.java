class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int left=0;
        long windowSum=0;
        for(int i=0;i<k;i++){
            windowSum+=nums[i];
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        long maxSum=0;
        if(map.size()==k){
            maxSum=windowSum;
        }

        for(int right=k;right<nums.length;right++){
            windowSum=windowSum-nums[left]+nums[right];
            map.put(nums[left],map.get(nums[left])-1);
            if(map.get(nums[left])==0){
                map.remove(nums[left]);
            }

            map.put(nums[right],map.getOrDefault(nums[right],0)+1);
            left++;
            if(map.size()==k){
                maxSum=Math.max(maxSum,windowSum);
            }

        }
        return maxSum;

        
        
    }
}