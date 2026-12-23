class Solution {
    public void moveZeroes(int[] nums) {
        // int j=0;
        // for(int i=0;i<nums.length;i++){
        //     if(nums[i]!=0){
        //         nums[j]=nums[i];
        //         j++;
        //     }
        // }
        // while(j<nums.length){
        //     nums[j]=0;
        //     j++;
        // }

        int slow=0;
        for(int fast=0;fast<nums.length;fast++){
            if(nums[fast]!=0){
                nums[slow]=nums[fast];
                slow++;
            }
        }
        for(int i=slow;i<nums.length;i++){
            nums[i]=0;
        }
        
    }
}