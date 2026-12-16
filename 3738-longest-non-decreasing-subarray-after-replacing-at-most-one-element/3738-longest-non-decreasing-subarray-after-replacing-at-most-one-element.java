class Solution { 
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] dp0 = new int[n];
        int[] dp1 = new int[n];
        dp0[0] = 1;
        dp1[0] = 1;
        int ans = 1;
        for(int i=1; i<n; i++) {
            if(nums[i-1] <= nums[i])
                dp0[i] = dp0[i-1]+1;
            else
                dp0[i] = 1;
            
            dp1[i] = 2;
            if(nums[i-1] <= nums[i])
                dp1[i] = Math.max(dp1[i], dp1[i-1]+1);
            if(i>=2 && nums[i-2] <= nums[i])
                dp1[i] = Math.max(dp1[i], dp0[i-2]+2);

            ans = Math.max(ans, Math.max(dp0[i-1]+1, Math.max(dp0[i], dp1[i])));
        }
        return ans;
    }
}