class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<int[]>[] adj = new ArrayList[n+1];
        for(int i=0; i<n+1; i++) {
            adj[i] = new ArrayList<>();
        }
        for(int[] t : times) {
            adj[t[0]].add(new int[]{t[1],t[2]});
        }
        PriorityQueue<int[]> q = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        q.offer(new int[]{0,k});
        int time = 0;
        HashSet<Integer> set = new HashSet<>();
        while(!q.isEmpty()) {
            int[] curr = q.poll();
            if(set.contains(curr[1]))
                continue;
            set.add(curr[1]);
            time = Math.max(curr[0],time);
            for(int[] next : adj[curr[1]]) {
                if(set.contains(next[0]))
                    continue;
                q.offer(new int[]{curr[0]+next[1],next[0]});
            }
        }
        if(set.size() == n)
            return time;
        else
            return -1;
    }
}