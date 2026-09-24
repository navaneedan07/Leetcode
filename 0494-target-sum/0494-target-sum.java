class Solution {
    HashMap<Map.Entry<Integer,Integer>,Integer> map;
    int dfs(int i, int sum, int[] nums, int target) {
        if(map.containsKey(Map.entry(i,sum)))
            return map.get(Map.entry(i,sum));
        if(i==nums.length) {
            if(sum == target)
                return 1;
            else
                return 0;
        }
        map.put(Map.entry(i,sum),dfs(i+1,sum+nums[i],nums,target)+dfs(i+1,sum-nums[i],nums,target));
        return map.get(Map.entry(i,sum));
    }
    public int findTargetSumWays(int[] nums, int target) {
        map = new HashMap<>();
        return dfs(0,0,nums,target);
    }
}