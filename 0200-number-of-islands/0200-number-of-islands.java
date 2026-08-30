class Solution {
    void bfs(int i, int j, char[][] grid, boolean[][] visited) {
        Queue<int[]> q = new LinkedList<>();
        visited[i][j] = true;
        q.offer(new int[]{i,j});
        while(!q.isEmpty()) {
            int[] a = q.poll();
            int[][] dir = {{1,0},{0,1},{0,-1},{-1,0}};
            for(int k=0; k<dir.length; k++) {
                int r = a[0]+dir[k][0];
                int c = a[1]+dir[k][1];
                if(r>=0 && c>=0 && r<grid.length && c<grid[0].length && grid[r][c]=='1' && !visited[r][c]) {
                    q.offer(new int[]{r,c});
                    visited[r][c] = true;
                }
            }
        }
    }
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int islands = 0;
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(grid[i][j]=='1' && !visited[i][j]) {
                    bfs(i,j,grid,visited);
                    islands++;
                }
            }
        }
        return islands;
    }
}