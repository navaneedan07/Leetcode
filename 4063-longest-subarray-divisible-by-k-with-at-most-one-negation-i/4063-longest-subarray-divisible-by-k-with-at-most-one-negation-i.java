class Solution {
    public int longestSubarray(int[] nums, int k) {
        int n = nums.length;
        int ans = 0;
        for(int l=0; l<n; l++) {
            HashSet<Integer> set = new HashSet<>();
            long sum = 0;
            for(int r=l; r<n; r++) {
                sum += nums[r];
                int rem = (int)((2L*nums[r])%k + k)%k;
                set.add(rem);
                int sumRem = (int)(sum%k + k)%k;
                if(sumRem == 0 || set.contains(sumRem))
                    ans = Math.max(ans, r-l+1);
            }
        }
        return ans;
    }
}