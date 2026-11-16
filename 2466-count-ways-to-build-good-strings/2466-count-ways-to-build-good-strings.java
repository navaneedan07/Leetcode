class Solution {
    int[] dp;
    int mod = 1_000_000_007;
    int dfs(int len, int low, int high, int zero, int one) {
        if(len > high)
            return 0;
        if(dp[len] != -1)
            return dp[len];
        if(len >= low)
            dp[len] = 1;
        else
            dp[len] = 0;
        dp[len] += dfs(len+zero, low, high, zero, one)%mod + dfs(len+one, low, high, zero, one)%mod;
        return dp[len]%mod;
    }
    public int countGoodStrings(int low, int high, int zero, int one) {
        dp = new int[high+1];
        Arrays.fill(dp,-1);
        return dfs(0, low, high, zero, one);
    }
}