class Solution {
    public int maximumSafenessFactor(List<List<Integer>> grid) {
        int n = grid.size(), m = grid.get(0).size();
        boolean[][] visit = new boolean[n][m];
        Queue<int[]> q = new LinkedList<>();
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(grid.get(i).get(j) == 1) {
                    q.offer(new int[]{i,j});
                    visit[i][j] = true;
                }
            }
        }
        int[][] dir = {{1,0},{0,1},{-1,0},{0,-1}};
        int dist = 0;
        while(!q.isEmpty()) {
            int size = q.size();
            for(int i=0; i<size; i++) {
                int[] idx = q.poll();
                grid.get(idx[0]).set(idx[1],dist);
                for(int[] d : dir) {
                    int r = d[0]+idx[0];
                    int c = d[1]+idx[1];
                    if(r>=0 && c>=0 && r<n && c<m && !visit[r][c]) {
                        q.offer(new int[]{r,c});
                        visit[r][c] = true;
                    }
                }
            }
            dist++;
        }
        visit = new boolean[n][m];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(b[2],a[2]));
        pq.offer(new int[]{0,0,grid.get(0).get(0)});
        while(!pq.isEmpty()) {
            int[] idx = pq.poll();
            if(idx[0] == n-1 && idx[1] == m-1)
                return idx[2];
            for(int[] d : dir) {
                int r = d[0]+idx[0];
                int c = d[1]+idx[1];
                if(r>=0 && c>=0 && r<n && c<m && !visit[r][c]) {
                    int distance = grid.get(r).get(c);
                    int min = Math.min(idx[2],distance);
                    pq.offer(new int[]{r,c,min});
                    visit[r][c] = true;
                }
            }
        }
        return -1;
    }
}