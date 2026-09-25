class Solution {
    int[][] dp;
    int dfs(int i, int a, int amount, int[] coins) {
        if(a==amount)
            return 1;
        if(a>amount)
            return 0;
        if(i==coins.length)
            return 0;
        if(dp[i][a] != -1)
            return dp[i][a];
        dp[i][a] = dfs(i,a+coins[i],amount,coins) + dfs(i+1, a, amount, coins);
        return dp[i][a];
    }
    public int change(int amount, int[] coins) {
        dp = new int[coins.length][amount+1];
        for(int i=0; i<coins.length; i++) {
            Arrays.fill(dp[i],-1);
        }
        return dfs(0,0,amount,coins);   
    }
}