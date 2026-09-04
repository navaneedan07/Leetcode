class Solution {
    public int climbStairs(int n, int[] costs) {
        if(n==1) return costs[0]+1;
        int[] dp = new int[n+1];
        dp[n] = 0;
        for(int i=n-1; i>=0; i--) {
            dp[i] = Integer.MAX_VALUE;
            for(int j=1; j<=3 && i+j<=n; j++) {
                int cost = costs[i+j-1]+j*j+dp[i+j];
                dp[i] = Math.min(dp[i],cost);
            }
        }
        return dp[0];
    }
}