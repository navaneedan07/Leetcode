class Solution {
    int count(int[][] grid, int start, int step) {
        int n = grid.length, m = grid[0].length;
        int[] dp = new int[m];
        int count = 0;
        for(int i=start; i>=0 && i<n; i+=step) {
            int prev = 0;
            for(int j=0; j<m; j++) {
                int curr = dp[j];
                if(grid[i][j] == 0)
                    dp[j] = 0;
                else {
                    if(j>0 && j<m-1)
                        dp[j] = Math.min(Math.min(curr, prev), dp[j+1])+1;
                    else
                        dp[j] = 1;
                    count += dp[j] - 1;
                }
                prev = curr;
            }
        }
        return count;
    }
    public int countPyramids(int[][] grid) {
        return count(grid, grid.length-1, -1) + count(grid, 0, 1);
    }
}