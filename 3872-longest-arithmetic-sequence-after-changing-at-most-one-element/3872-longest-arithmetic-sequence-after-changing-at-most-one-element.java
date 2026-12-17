class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        left[1] = 2;
        right[n-1] = 1;
        right[n-2] = 2;
        for (int i = 2; i < n; i++) {
            left[i] = (nums[i] - nums[i-1] == nums[i-1] - nums[i-2]) ? left[i-1] + 1 : 2;
        }
        for (int i = n - 3; i >= 0; i--) {
            right[i] = (nums[i+1] - nums[i] == nums[i+2] - nums[i+1]) ? right[i+1] + 1 : 2;
        }
        int res = 2;
        for (int i = 0; i < n; i++) {
            if (i > 0) res = Math.max(res, left[i-1] + 1);
            if (i < n-1) res = Math.max(res, right[i+1] + 1);

            if (i>0 && i<n-1 && (nums[i+1] - nums[i-1]) % 2 == 0) {
                int diff = (nums[i+1] - nums[i-1]) / 2;
                int l = (i>=2 && nums[i-1] - nums[i-2] == diff) ? left[i-1] : 1;
                int r = (i+2 < n && nums[i+2] - nums[i+1] == diff) ? right[i+1] : 1;
                res = Math.max(res, l+r+1);
            }
        }
        return res;
    }
}
