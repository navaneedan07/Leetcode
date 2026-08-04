class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();
        int left = 0;
        long currSum=0, maxSum=0;
        for(int right = 0; right<nums.length; right++) {
            while(set.size()==k || set.contains(nums[right])) {
                currSum-=nums[left];
                set.remove(nums[left]);
                left++;
            }
            currSum+=nums[right];
            set.add(nums[right]);
            if(set.size() ==  k) {
                maxSum = Math.max(currSum, maxSum);
            }
        }
        return maxSum;
    }
}