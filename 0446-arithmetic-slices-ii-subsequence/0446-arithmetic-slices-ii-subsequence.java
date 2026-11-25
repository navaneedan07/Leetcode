class Solution {
    record Key(int i, long diff) {}
    public int numberOfArithmeticSlices(int[] nums) {
        int res = 0;
        HashMap<Key,Integer> dp = new HashMap<>();
        for(int i=0; i<nums.length; i++) {
            for(int j=i-1; j>=0; j--) {
                long diff = (long) nums[i] - nums[j];
                Key ki = new Key(i,diff);
                Key kj = new Key(j,diff);
                dp.put(ki,dp.getOrDefault(ki,0)+dp.getOrDefault(kj,0)+1);
                res += dp.getOrDefault(kj,0);
            }
        }
        return res;
    }
}