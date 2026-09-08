class Solution {
    boolean[][] dfs(int i, int j, int[][] heights, int h, int n, int m, boolean[][] visited) {
        if(i<0 || j<0 || i>=n || j>=m || heights[i][j] < h || visited[i][j])
            return visited;
        visited[i][j] = true;
        visited = dfs(i+1,j,heights,heights[i][j],n,m,visited);
        visited = dfs(i-1,j,heights,heights[i][j],n,m,visited);
        visited = dfs(i,j+1,heights,heights[i][j],n,m,visited);
        visited = dfs(i,j-1,heights,heights[i][j],n,m,visited);
        return visited;
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;
        List<List<Integer>> ls =  new ArrayList<>();
        boolean[][] pacific = new boolean[n][m];
        boolean[][] atlantic = new boolean[n][m];
        for(int i=0; i<m; i++) {
            pacific = dfs(0,i,heights,heights[0][i],n,m,pacific);
            atlantic = dfs(n-1,i,heights,heights[n-1][i],n,m,atlantic);
        }
        for(int j=0; j<n; j++) {
            pacific = dfs(j,0,heights,heights[j][0],n,m,pacific);
            atlantic = dfs(j,m-1,heights,heights[j][m-1],n,m,atlantic);
        }
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(pacific[i][j] && atlantic[i][j]) {
                    List<Integer> l = new ArrayList<>();
                    l.add(i);
                    l.add(j);
                    ls.add(l);
                }
            }
        }
        return ls;
    }
}