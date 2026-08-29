class Solution {
    List<List<Integer>> ls = new ArrayList<>();
    List<Integer> ls1 = new ArrayList<>();
    void dfs(int i, int n, int k) {
        if(i>n) {
            if(ls1.size()==k)
                ls.add(new ArrayList<>(ls1));
            return;
        }
        ls1.add(i);
        dfs(i+1,n,k);
        ls1.removeLast();
        dfs(i+1,n,k);
    }
    public List<List<Integer>> combine(int n, int k) {
        dfs(1,n,k);
        return ls;
    }
}