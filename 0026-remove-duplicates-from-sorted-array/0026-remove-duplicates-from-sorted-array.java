class Solution {
    public int removeDuplicates(int[] nums) {
        int ai =0;
        for(int i=1; i<nums.length;i++){
            if(nums[ai] != nums[i])
                ai++;
            nums[ai] = nums[i];
        }
        return ai+1;
    }
}