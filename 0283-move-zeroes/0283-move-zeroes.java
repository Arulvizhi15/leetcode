class Solution {
    public void moveZeroes(int[] nums) {
        int index=0, valid=0, size=nums.length,third=0;
        while(index<size){
            if(nums[index]!=0){
                third=nums[index];
                nums[index] = nums[valid];
                nums[valid] = third;
                valid++;
            }
            index++;
        }
    }
}