class Solution {
    public int longestOnes(int[] nums, int k) {
        int[] cnt = {0,0};
        int l=0;
        int ans = 0;
        int max = 0;
        for(int r=0; r<nums.length; r++) {
            cnt[nums[r]]++;
            if(cnt[0] > k) {
                cnt[nums[l]]--;
                l++;
            }
            ans = Math.max(r-l+1,ans);
        }
        return ans;
    }
}