class Solution {
    public int rob(int[] nums) {
        int rob1 = 0, rob2 = nums[0];
        for(int i=1; i<nums.length; i++) {
            int rob = nums[i];
            rob = Math.max(rob2, rob1+rob);
            rob1 = rob2;
            rob2 = rob;
        }
        return rob2;
    }
}