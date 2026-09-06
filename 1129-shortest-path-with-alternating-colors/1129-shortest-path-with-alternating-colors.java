class Solution {
    public int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
        Map<Integer,List<Integer>> redLs = new HashMap<>();
        Map<Integer,List<Integer>> blueLs = new HashMap<>();
        for(int[] edge: redEdges) {
            redLs.computeIfAbsent(edge[0],k->new ArrayList<>()).add(edge[1]);
        }
        for(int[] edge: blueEdges) {
            blueLs.computeIfAbsent(edge[0],k->new ArrayList<>()).add(edge[1]);
        }
        boolean[][] visited = new boolean[n][2];
        Queue<int[]> q = new LinkedList<>();
        int[] ans = new int[n];
        Arrays.fill(ans,-1);
        q.offer(new int[]{0,0,-1});
        while(!q.isEmpty()) {
            int size = q.size();
            for(int i=0; i<size; i++) {
                int[] arr = q.poll();
                if(ans[arr[0]]==-1)
                    ans[arr[0]] = arr[1];
                if(arr[2] != 0) {
                    for(int nei: redLs.getOrDefault(arr[0],new ArrayList<>())) {
                        if(!visited[nei][0]) {
                            visited[nei][0] = true;
                            q.offer(new int[]{nei,arr[1]+1,0});
                        }
                    }
                }
                if(arr[2] != 1) {
                    for(int nei: blueLs.getOrDefault(arr[0],new ArrayList<>())) {
                        if(!visited[nei][1]) {
                            visited[nei][1] = true;
                            q.offer(new int[]{nei,arr[1]+1,1});
                        }
                    }
                }
            }
        }
        return ans;
    }
}