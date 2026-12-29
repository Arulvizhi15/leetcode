class Solution {
    public int maxArea(int[] height) {
        int start =0, end= height.length-1, area=0, maxArea=0, width=0, ht=0;
        while(start<end){
            width=end-start;
            ht = Math.min(height[start], height[end]);
            area = ht*width;
            maxArea=Math.max(maxArea, area);
            if(height[start]<height[end]) start++;
            else end--;
        }
        return maxArea;
    }
}