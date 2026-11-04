class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] res = new int[nums.length];
        int l = 0, r = nums.length-1;
        int n = nums.length;
        int i=1;
        while(l<=r) {
            if(nums[l]*nums[l] >= nums[r]*nums[r]) {
                res[n-i] = nums[l]*nums[l];
                i++;
                l++;
            } else {
                res[n-i] = nums[r]*nums[r];
                i++;
                r--;
            }
        }
        return res;
    }
}