class Solution {
    public int dfs(int i,int num, int[] nums) {
        if(i==nums.length)
            return num;
        return dfs(i+1,num^nums[i],nums)+dfs(i+1,num,nums);
    }
    public int subsetXORSum(int[] nums) {
        int ans = dfs(0,0,nums);
        return ans;
    }
}