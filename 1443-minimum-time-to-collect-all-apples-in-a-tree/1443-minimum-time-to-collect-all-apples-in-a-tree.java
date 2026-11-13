class Solution {
    List<Integer>[] adj;
    HashSet<Integer> visit;
    int dfs(int i, List<Boolean> hasApple) {
        visit.add(i);
        int time = 0;
        for(int nei : adj[i]) {
            if(visit.contains(nei)) continue;
            int neiTime = dfs(nei, hasApple);
            if(neiTime > 0 || hasApple.get(nei))
                time += neiTime + 2;
        }
        return time;
    }
    public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
        adj = new ArrayList[n];
        visit = new HashSet<>();
        for(int i=0; i<n; i++) {
            adj[i] = new ArrayList<>();
        }
        for(int[] e : edges) {
            adj[e[0]].add(e[1]);
            adj[e[1]].add(e[0]);
        }
        return dfs(0,hasApple);
    }
}