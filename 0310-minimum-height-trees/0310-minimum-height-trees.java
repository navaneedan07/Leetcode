class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if(n==1) return Collections.singletonList(0);
        List<Integer>[] adj = new ArrayList[n];
        for(int i=0;  i<n; i++)
            adj[i] = new ArrayList<>();
        for(int[] e : edges) {
            adj[e[0]].add(e[1]);
            adj[e[1]].add(e[0]);
        }
        int[] cnt = new int[n];
        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i<n; i++) {
            cnt[i] = adj[i].size();
            if(adj[i].size() == 1)
                q.offer(i);
        }
        while(!q.isEmpty()) {
            if(n <= 2) return new ArrayList<>(q);
            int size = q.size();
            for(int i=0; i<size; i++) {
                int v = q.poll();
                n--;
                for(int u : adj[v]) {
                    cnt[u]--;
                    if(cnt[u] == 1)
                        q.offer(u);
                }
            }
        }
        return new ArrayList<>();
    }
}