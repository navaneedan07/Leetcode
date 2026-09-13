class Solution {
    int n;
    boolean[] visited;
    void dfs(int i, int[][] isConnected) {
        visited[i] = true;
        for(int j=0; j<n; j++) {
            if(!visited[j] && isConnected[i][j]==1) {
                dfs(j,isConnected);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        n = isConnected.length;
        visited = new boolean[n];
        int ans = 0;
        for(int i=0; i<n; i++) {
            if(!visited[i]) {
                dfs(i,isConnected);
                ans++;
            }
        }
        return ans;
    }
}

// 1 1 0
// 1 1 0
// 0 0 1

// 1 0 0 1
// 0 1 1 0
// 0 1 1 1
// 1 0 1 1