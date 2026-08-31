class Solution {
    int ans = 0;
    int dfs(int i,int j, int[][] grid, int n,int m,boolean[][] visited) {
        if(i<0 || j<0 || i>=n || j>=m || visited[i][j] || grid[i][j]==0)
            return 0;
        visited[i][j] = true;
        int area = 1+dfs(i+1,j,grid,n,m,visited) +
                dfs(i-1,j,grid,n,m,visited) +
                dfs(i,j+1,grid,n,m,visited) +
                dfs(i,j-1,grid,n,m,visited);
        return area;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(grid[i][j]==1) {
                    ans = Math.max(ans,dfs(i,j,grid,n,m,visited));
                }
            }
        }
        return ans;
    }
}