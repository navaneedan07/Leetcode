class Solution {
    public long maxProduct(int[] nums) {
        long firstMax = Math.abs(nums[0]);
        long secondMax = Math.abs(nums[1]);
        if(firstMax < secondMax) {
            long temp = firstMax;
            firstMax = secondMax;
            secondMax = temp;
        }
        for(int i=2; i<nums.length; i++) {
            long n = (long)Math.abs(nums[i]);
            if(secondMax < n)
                secondMax = n;
            if(firstMax < secondMax) {
                long temp = firstMax;
                firstMax = secondMax;
                secondMax = temp;
            }
        }
        if(firstMax == 0 || secondMax == 0)
            return 0L;
        return firstMax*secondMax*100000L;
    }
}