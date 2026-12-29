class Solution {
    List<Integer>[] adj;
    int[] dp;
    int dfs(int mask, int mul, int n, int[] score) {
        if(mask == ((1 << n) - 1))
            return 0;
        if(dp[mask] != -1)
            return dp[mask];
        dp[mask] = 0;
        for(int i=0; i<n; i++) {
            if(((1 << i) & mask) != 0)
                continue;
            boolean canPick = true;
            for(int j : adj[i]) {
                if(((1 << j) & mask) == 0) {
                    canPick = false;
                    break;
                }
            }
            if(canPick) {
                int newMask = mask | (1 << i);
                dp[mask] = Math.max(dp[mask], (score[i] * mul) + dfs(newMask, mul+1, n, score));
            }
        }
        return dp[mask];
    }
    public int maxProfit(int n, int[][] edges, int[] score) {
        adj = new ArrayList[n];
        dp = new int[1 << n];
        Arrays.fill(dp,-1);
        for(int i=0; i<n; i++) {
            adj[i] = new ArrayList<>();
        }
        for(int[] e : edges) {
            adj[e[1]].add(e[0]);
        }
        return dfs(0, 1, n, score);
    }
}