class Solution {
    List<Integer>[] adj;
    HashSet<Integer> visit;
    int dfs(int i) {
        if(visit.contains(i))
            return 0;
        visit.add(i);
        int count = 1;
        for(int j : adj[i]) {
            count += dfs(j);
        }
        return count;
    }
    public int maximumDetonation(int[][] bombs) {
        adj = new ArrayList[bombs.length];
        for(int i=0; i<bombs.length; i++) {
            adj[i] = new ArrayList<>();
        }
        for(int i=0; i<bombs.length; i++) {
            for(int j=0; j<bombs.length; j++) {
                if(i==j) continue;
                long dx = (long)bombs[i][0] - bombs[j][0];
                long dy = (long)bombs[i][1] - bombs[j][1];
                long d = dx*dx + dy*dy;
                if(d <= (long)bombs[i][2]*bombs[i][2])
                    adj[i].add(j);
            }
        }
        int ans = 0;
        for(int i=0; i<bombs.length; i++) {
            visit = new HashSet<>();
            ans = Math.max(dfs(i),ans);
        }
        return ans;
    }
}