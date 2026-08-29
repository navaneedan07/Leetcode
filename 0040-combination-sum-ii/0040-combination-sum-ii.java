class Solution {
    List<List<Integer>> ls = new ArrayList<>();
    List<Integer> ls1 = new ArrayList<>();
    void dfs(int i,int[] candidates,int total,int target) {
        if(total == target) {
            ls.add(new ArrayList<>(ls1));
            return;
        }
        if(i>=candidates.length || total > target)
            return;
        ls1.add(candidates[i]);
        dfs(i+1,candidates,total+candidates[i],target);
        ls1.removeLast();
        while(i+1 < candidates.length && candidates[i]==candidates[i+1])
            i++;
        dfs(i+1,candidates,total,target);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        dfs(0,candidates,0,target);
        return ls;
    }
}