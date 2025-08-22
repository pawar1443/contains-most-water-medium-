class Solution {
    public int maxArea(int[] height) {
        int mW = 0 , n = height.length , left = 0 , right = n-1;
        while(left<right){
            int w = right-left;
            int h = Math.min(height[left],height[right]); // takes minimum value , cause small wall is responsible for holding the water in container
            int area = w * h;
            mW = Math.max(mW,area); // takes maximum value
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return mW;
    }
}
