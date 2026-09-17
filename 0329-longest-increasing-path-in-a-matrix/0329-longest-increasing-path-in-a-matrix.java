class Solution {
    int[][] dp;
    int dfs(int i, int j, int[][] matrix, int n, int m, int prev) {
        if(i<0 || j<0 || i>=n || j>=m || matrix[i][j]<=prev) {
            return 0;
        }
        if(dp[i][j] != -1)
            return dp[i][j];
        int ans = 1;
        ans = Math.max(ans,1+dfs(i+1,j,matrix,n,m,matrix[i][j]));
        ans = Math.max(ans,1+dfs(i-1,j,matrix,n,m,matrix[i][j]));
        ans = Math.max(ans,1+dfs(i,j+1,matrix,n,m,matrix[i][j]));
        ans = Math.max(ans,1+dfs(i,j-1,matrix,n,m,matrix[i][j]));
        dp[i][j] = ans;
        return ans;
    }
    public int longestIncreasingPath(int[][] matrix) {
        int n = matrix.length, m = matrix[0].length;
        dp = new int[n][m];
        for(int i=0; i<n; i++) {
            Arrays.fill(dp[i],-1);
        }
        int ans = 0;
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                ans = Math.max(ans,dfs(i,j,matrix,n,m,-1));
            }
        }
        return ans;
    }
}