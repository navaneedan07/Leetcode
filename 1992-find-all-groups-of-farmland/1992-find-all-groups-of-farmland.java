class Solution {
    int minx, miny, maxx, maxy, n, m;
    boolean[][] visit;
    void dfs(int i, int j, int[][] land) {
        if(i<0 || i>=n || j<0 || j>=m || land[i][j] == 0 ||visit[i][j])
            return;
        visit[i][j] =  true;
        minx = Math.min(minx, i);
        miny = Math.min(miny, j);
        maxx = Math.max(maxx, i);
        maxy = Math.max(maxy, j);
        if(land[i][j] == 1) {
            dfs(i+1,j,land);
            dfs(i-1,j,land);
            dfs(i,j+1,land);
            dfs(i,j-1,land);
        }
    }
    public int[][] findFarmland(int[][] land) {
        n=land.length;
        m = land[0].length;
        visit = new boolean[n][m];
        List<int[]> res = new ArrayList<>();
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(land[i][j] == 1 && !visit[i][j]) {
                    minx=Integer.MAX_VALUE;
                    miny=Integer.MAX_VALUE;
                    maxx=Integer.MIN_VALUE;
                    maxy=Integer.MIN_VALUE;
                    dfs(i,j,land);
                    res.add(new int[]{minx,miny,maxx,maxy});
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}