class Solution {
    public int waysToSplitArray(int[] nums) {
        long sum = 0;
        for(int i : nums) {
            sum += i;
        }
        int res = 0;
        long left = 0, right = sum;
        for(int i=0; i<nums.length-1; i++) {
            left += nums[i];
            right -= nums[i];
            if(left >= right)
                res++;
        }
        return res;
    }
}