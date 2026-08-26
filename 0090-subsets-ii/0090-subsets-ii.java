class Solution {
    List<List<Integer>> res = new ArrayList<>();
    Stack<Integer> subset = new Stack<>();
    public void dfs(int i, int[] nums) {
        if(i>=nums.length) {
            res.add(new ArrayList<>(subset));
            return;
        }
        subset.push(nums[i]);
        dfs(i+1,nums);
        subset.pop();
        while(i+1<nums.length && nums[i+1]==nums[i])
            i++;
        dfs(i+1,nums);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        dfs(0,nums);
        return res;
    }
}