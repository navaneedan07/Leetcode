class Solution {
    int[] par;
    int[] rank;
    int find(int n) {
        int p = par[n];
        while(p != par[p]) {
            par[p] = par[par[p]];
            p = par[p];
        }
        return p;
    }
    boolean union(int u, int v) {
        int p1 = find(u), p2 = find(v);
        if(p1 == p2)
            return false;
        if(rank[p1] > rank[p2]) {
            par[p2] = p1;
            rank[p1] += rank[p2];
        }
        else {
            par[p1] = p2;
            rank[p2] += rank[p1];
        }
        return true;
    }
    public int[] findRedundantConnection(int[][] edges) {
        par = new int[edges.length+1];
        rank = new int[edges.length+1];
        for(int i=0; i<par.length; i++) {
            par[i] = i;
            rank[i] = i;
        }
        for(int[] e : edges) {
            if(!union(e[0],e[1]))
                return new int[]{e[0],e[1]};
        }
        return new int[0];
    }
}