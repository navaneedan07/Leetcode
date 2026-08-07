class Solution {
    public int minSizeSubarray(int[] nums, int target) {
        int total=0;
        for(int i=0; i<nums.length; i++) {
            total+=nums[i];
        }
        int cnt = target/total;
        int rem = target%total;
        int sum = 0;
        int len = Integer.MAX_VALUE;
        int l=0;
        for(int r=0; r<2*nums.length; r++) {
            sum+=nums[r%nums.length];
            while(sum>rem) {
                sum -= nums[l%nums.length];
                l++;
            }
            if(sum == rem)
                len = Math.min(r-l+1,len); 
        }
        if(len == Integer.MAX_VALUE) return -1;
        return len+cnt*nums.length;
    }
}