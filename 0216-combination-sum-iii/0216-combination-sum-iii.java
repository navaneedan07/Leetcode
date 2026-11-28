class Solution {
    List<List<Integer>> res;
    void dfs(int i, int k, int target, List<Integer> curr) {
        if(curr.size() > k || target < 0)
            return;
        if(curr.size() == k && target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }
        if(i>9)
            return;
        curr.add(i);
        dfs(i+1, k, target - i, curr);
        curr.remove(curr.size()-1);
        dfs(i+1, k, target, curr);
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        res = new ArrayList<>();
        dfs(1,k,n, new ArrayList<>());
        return res;
    }
}