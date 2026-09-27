class Solution {
    public int trap(int[] height) {
        int sum = 0;
        int l = 0, r = height.length-1;
        int minL = 0;
        int minR = 0;
        int ans = 0;
        while(l<=r) {
            if(height[l] <= height[r]) {
                minL = Math.max(minL,height[l]);
                ans += minL-height[l];
                l++;
            }
            else {
                minR = Math.max(minR,height[r]);
                ans += minR-height[r];
                r--;
            }
        }
        return ans;
    }
}