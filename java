class Solution {
    public int maxArea(int[] height) {
        int mW = 0 , n = height.length , left = 0 , right = n-1;
        while(left<right){
            int w = right-left;
            int h = Math.min(height[left],height[right]);
            int area = w * h;
            mW = Math.max(mW,area);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return mW;
    }
}
