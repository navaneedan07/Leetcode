class Solution {
    public boolean checkPossibility(int[] nums) {
        boolean changed = false;
        for(int i=0; i<nums.length-1; i++) {
            if(nums[i] <= nums[i+1])
                continue;
            if(!changed) {
                if(i==0 || nums[i-1] <= nums[i+1]) {
                    nums[i] = nums[i+1];
                } else {
                    nums[i+1] = nums[i];
                }
            } else {
                return false;
            }
            changed = true;
        }
        return true;
    }
}