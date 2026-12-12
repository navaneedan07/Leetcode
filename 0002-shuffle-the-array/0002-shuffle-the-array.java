class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] res = new int[nums.length];
        int idx = 0;
        for(int i=0; i<n; i++) {
            res[idx] = nums[i];
            res[idx+1] = nums[i+n];
            idx += 2;
        }
        return res;
    }
}