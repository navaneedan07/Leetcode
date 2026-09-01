class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(grid[i][j]==2)
                    q.offer(new int[]{i,j});
                if(grid[i][j]==1)
                    fresh++;
            }
        }
        if(fresh == 0) return 0;
        int min = -1;
        int[][] dir = {{1,0},{0,1},{-1,0},{0,-1}};
        while(!q.isEmpty()) {
            int size = q.size();
            for(int i=0; i<size; i++) {
                int[] a = q.poll();
                for(int[] d : dir) {
                    int r = d[0]+a[0];
                    int c = d[1]+a[1];
                    if(r>=0 && c>=0 && r<n && c<m && grid[r][c] == 1) {
                        grid[r][c] = 2;
                        q.offer(new int[]{r,c});
                        fresh--;
                    }
                }
            }
            min++;
        }
        if(fresh!=0) return -1;
        return min;
    }
}