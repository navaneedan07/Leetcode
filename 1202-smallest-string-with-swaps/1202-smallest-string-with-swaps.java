class Solution {
    int[] par;
    int[] rank;
    int find(int n) {
        if(par[n] != n) {
            par[n] = find(par[n]);
        }
        return par[n];
    }
    void union(int u, int v) {
        int p1 = find(u);
        int p2 = find(v);
        if(p1 == p2) return;
        if(rank[p1] > rank[p2]) {
            par[p2] = p1;
            rank[p1] += rank[p2];
        } else {
            par[p1] = p2;
            rank[p2] += rank[p1];
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        par = new int[n];
        rank = new int[n];
        for(int i=0; i<n; i++) {
            par[i] = i;
            rank[i] = 1;
        }
        for(List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();
        for(int i=0; i<n; i++) {
            int root = find(i);
            map.computeIfAbsent(root, k->new PriorityQueue<>()).offer(s.charAt(i));
        }
        StringBuilder res = new StringBuilder("");
        for(int i=0; i<n; i++) {
            int root = find(i);
            res.append(map.get(root).poll());
        }
        return res.toString();
    }
}
