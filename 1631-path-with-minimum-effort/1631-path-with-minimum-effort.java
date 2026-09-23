class Solution {
    public int minimumEffortPath(int[][] heights) {
        int n = heights.length, m = heights[0].length;
        PriorityQueue<int[]> q = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        int[][] dist = new int[n][m];
        for(int i=0; i<n; i++) {
            Arrays.fill(dist[i],Integer.MAX_VALUE);
        }
        q.offer(new int[]{0,0,0});
        boolean[][] visit = new boolean[n][m];
        int[][] dir = {{1,0},{0,1},{-1,0},{0,-1}};
        while(!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[1], c = curr[2];
            if(r==n-1 && c==m-1) return curr[0];
            if(visit[r][c])
                continue;
            visit[r][c] = true;
            for(int i=0; i<dir.length; i++) {
                int r1 = r+dir[i][0], c1 = c+dir[i][1];
                if(r1 < 0 || c1 < 0 || r1 >= n || c1 >= m || visit[r1][c1])
                    continue;
                int effort = Math.max(curr[0], Math.abs(heights[r1][c1]-heights[r][c]));
                if(effort < dist[r1][c1]) {
                    dist[r1][c1] = effort;
                    q.offer(new int[]{effort,r1,c1});
                }
            }
        }
        return dist[n-1][m-1];

    }
}