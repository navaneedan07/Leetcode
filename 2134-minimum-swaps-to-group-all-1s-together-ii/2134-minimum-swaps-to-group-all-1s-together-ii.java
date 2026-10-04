class Solution {
    public int minSwaps(int[] nums) {
        int n = nums.length;
        int countOne = 0;
        for(int i : nums)
            if(i==1) countOne++;
        int l = 0, r = 0;
        int maxOne = 0, curOne = 0;
        while(r<2*n) {
            if(nums[r%n]==1) {
                curOne++;
            }
            if(r-l+1 > countOne) {
                if(nums[l%n]==1) {
                    curOne--;
                }
                l++;
            }
            maxOne = Math.max(maxOne, curOne);
            r++;
        }
        return countOne-maxOne;
    }
}