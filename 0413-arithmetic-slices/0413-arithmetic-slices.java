class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        if(nums.length < 3) return 0;
        int streak = 0;
        int ans = 0;
        for(int i=2; i<nums.length; i++) {
            if(nums[i-1] - nums[i] == nums[i-2] - nums[i-1]) {
                streak++;
                ans += streak;
            } else {
                streak = 0;
            }
        }
        return ans;
    }
}


// 1,2 - 0
// 3 - 1
// 4 - 3
// 5 - 6
// 6 - 10
// 7 - 15

// 1 2 3
// 123

// 1 2 3 4
// 123
// 234
// 1234

// 1 2 3 4 5
// 123
// 234
// 345
// 1234
// 2345
// 12345

// 1 2 3 4 5 6
// 123
// 234
// 345
// 456
// 1234
// 2345
// 3456
// 12345
// 23456
// 123456

// 1 2 3 4 5 6 7
// 123
// 234
// 345
// 456
// 567
// 1234
// 2345
// 3456
// 4567
// 12345
// 23456
// 34567
// 123456
// 234567
// 1234567

