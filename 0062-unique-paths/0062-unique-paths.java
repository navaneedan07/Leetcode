class Solution {
    int[][] ways;
    int dfs(int i, int j, int m, int n) {
        if(i>=m || j>=n)
            return 0;
        if(i==m-1 && j==n-1)
            return 1;
        if(ways[i][j] != -1)
            return ways[i][j];
        ways[i][j] = dfs(i,j+1,m,n) + dfs(i+1,j,m,n);
        return ways[i][j];
    }
    public int uniquePaths(int m, int n) {
        ways = new int[m+1][n+1];
        for(int i=0; i<m+1; i++) {
            Arrays.fill(ways[i],-1);
        }
        return dfs(0,0,m,n);
    }
}