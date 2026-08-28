class Solution {
    List<List<Integer>> ls = new ArrayList<>();
    void dfs(int i, int[] candidates, List<Integer> ls1, int total,int target) {
        if(total == target) {
            ls.add(new ArrayList<>(ls1));
            return;
        }
        if(i>=candidates.length || total > target)
            return;
        ls1.add(candidates[i]);
        dfs(i,candidates,ls1,total+candidates[i],target);
        ls1.removeLast();
        dfs(i+1,candidates,ls1,total,target);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> ls1 = new ArrayList<>();
        dfs(0,candidates,ls1,0,target);
        return ls;
    }
}