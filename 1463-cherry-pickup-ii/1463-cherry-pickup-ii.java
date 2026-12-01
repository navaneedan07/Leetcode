class Solution {
    public int cherryPickup(int[][] grid) {
        int n = grid.length, m = grid[0].length;
        int[][] dp = new int[m][m];
        int[] dir = {-1,0,1};
        for(int r=n-1; r>=0; r--) {
            int[][] curr = new int[m][m];
            int res = 0;
            for(int c1=0; c1<m-1; c1++) {
                for(int c2=c1+1; c2<m; c2++) {
                    int cherries = grid[r][c1]+grid[r][c2];
                    int max = 0;
                    for(int d1 : dir) {
                        for(int d2 : dir) {
                            int nc1 = c1+d1, nc2 = c2+d2;
                            if(nc1 < 0 || nc2 == m)
                                continue;
                            max = Math.max(max, cherries + dp[nc1][nc2]);
                        }
                    }
                    curr[c1][c2] = max;
                }
            }
            dp = curr;
        }
        return dp[0][m-1];
    }
}