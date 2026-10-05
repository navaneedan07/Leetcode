class Solution {
    int[][] dp;
    int dfs(int l, int r, int[] arr) {
        if(l>r)
            return 0;
        if(dp[l][r] != -1)
            return dp[l][r];
        dp[l][r] = 0;
        for(int i=l; i<r+1; i++) {
            int coins = arr[l-1] * arr[i] * arr[r+1];
            coins += dfs(l,i-1, arr) + dfs(i+1, r, arr);
            dp[l][r] = Math.max(dp[l][r], coins);
        }
        return dp[l][r];
    }
    public int maxCoins(int[] nums) {
        int[] arr = new int[nums.length+2];
        arr[0] = 1;
        for(int i=0; i<nums.length; i++) {
            arr[i+1] = nums[i];
        }
        arr[nums.length+1] = 1;
        dp = new int[nums.length+2][nums.length+2];
        for(int i=0; i<dp.length; i++) {
            Arrays.fill(dp[i],-1);
        }
        return dfs(1,arr.length-2, arr);
    }
}