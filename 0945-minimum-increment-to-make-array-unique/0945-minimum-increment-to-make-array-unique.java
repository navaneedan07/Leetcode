class Solution {
    public int minIncrementForUnique(int[] nums) {
        int res = 0;
        int max = Integer.MIN_VALUE;
        for(int n : nums) {
            max = Math.max(n, max);
        }
        int[] count = new int[nums.length+max+1];
        for(int n : nums) {
            count[n] += 1;
        }
        for(int i=0; i<count.length-1; i++) {
            if(count[i] > 1) {
                res += count[i] - 1;
                count[i+1] +=  count[i] - 1;
            }
        }
        return res;
    }
}