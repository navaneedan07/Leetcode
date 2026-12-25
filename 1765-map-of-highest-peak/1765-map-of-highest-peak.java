class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int n = isWater.length, m = isWater[0].length;
        int[][] res = new int[n][m];
        for(int i=0; i<n; i++)
            Arrays.fill(res[i],-1);
        Queue<int[]> q = new LinkedList<>();
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(isWater[i][j] == 1) {
                    res[i][j] = 0;
                    q.offer(new int[]{i,j});
                }
            }
        }
        while(!q.isEmpty()) {
            int[] k = q.poll();
            int[][] dir = {{1,0},{0,1},{-1,0},{0,-1}};
            for(int[] d : dir) {
                int r = k[0] + d[0];
                int c = k[1] + d[1];
                if(r < 0 || c < 0 || r == n || c == m || res[r][c] != -1)
                    continue;
                res[r][c] = res[k[0]][k[1]] + 1;
                q.offer(new int[]{r,c});
            }
        }
        return res;
    }
}