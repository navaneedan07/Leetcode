class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0;
        for(int n : nums) {
            total += (long)n;
        }
        long leftSum = 0;
        long rightSum = 0;
        int res = -1;
        int n = nums.length;
        double minAbsDiff = Double.MAX_VALUE;
        for(int i=n-1; i>=0; i--) {
            leftSum = total - rightSum;
            double rightAvg = i == n-1 ? 0 : rightSum/(n-i-1);
            double absDiff = Math.abs(leftSum/(i+1) - rightAvg);
            if(minAbsDiff >= absDiff) {
                res = i;
                minAbsDiff = absDiff;
            }
            rightSum += nums[i];
        }
        return res;
    }
}
