class Solution {
    int robber(int l, int r, int[] nums) {
        int rob1 = 0;
        int rob2 = nums[l];
        for(int i=l+1; i<r; i++) {
            int rob = nums[i];
            rob = Math.max(rob2,rob1+rob);
            rob1 = rob2;
            rob2 = rob;
        }
        return rob2;
    }
    public int rob(int[] nums) {
        return Math.max(robber(0,nums.length-1,nums),robber(1,nums.length,nums));
    }
}