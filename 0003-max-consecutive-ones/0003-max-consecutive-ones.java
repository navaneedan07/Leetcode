class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int res = 0;
        int l = 0;
        for(int r=0; r<nums.length; r++) {
            if(nums[r] == 1) {
                res = Math.max(res, r-l+1);
            } else {
                l=r+1;
            }
        }
        return res;
    }
}