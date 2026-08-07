class Solution {
    public int longestNiceSubarray(int[] nums) {
        int l=0;
        int ans=0;
        int used=0;
        if(nums.length==1) return 1;
        for(int r=0; r<nums.length; r++) {
            while((used & nums[r]) != 0) {
                used -= nums[l];
                l++;
            }
            used+=nums[r];
            ans = Math.max(r-l+1,ans);
        }
        return ans;
    }
}