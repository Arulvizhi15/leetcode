class Solution {
    public int trap(int[] height) {
        int start=0, end=height.length-1, sMax=0, eMax=0, count=0;
        while(start<end){
            if(height[start]<=height[end]){
                if(sMax<=height[start]) sMax=height[start];
                else count+= sMax-height[start];
                start++;
            }
            else {
                if(eMax<=height[end]) eMax=height[end];
                else count += eMax-height[end];
                end--;
            }
        }
        return count;
    }
}