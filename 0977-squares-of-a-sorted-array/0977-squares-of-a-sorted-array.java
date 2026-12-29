class Solution {
    public int[] sortedSquares(int[] nums) {
        int size = nums.length, start=0, end=size-1,index =size-1;
        int[] result = new int[size];
        while(start<=end){
            if(Math.abs(nums[start])>Math.abs(nums[end])){
                result[index] = nums[start]*nums[start];
                start++;
            }else{
                result[index] = nums[end]*nums[end];
                end--;
            }
            index--;
        }
        return result;
    }
}