class Solution {
    public int findNumberOfLIS(int[] nums) {
        int[] lis = new int[nums.length];
        Arrays.fill(lis,1);
        int[] cnt = new int[nums.length];
        Arrays.fill(cnt,1);
        int max = 0;
        for(int i=0; i<nums.length; i++) {
            for(int j=0; j<i; j++) {
                if(nums[j]<nums[i]) {
                    if(lis[i]<lis[j]+1) {
                        lis[i] = lis[j]+1;
                        cnt[i]=cnt[j];
                    }
                    else if(lis[i]==lis[j]+1)
                        cnt[i]+=cnt[j];
                }
            }
            max = Math.max(max,lis[i]);
        }
        int ans = 0;
        for(int i=0; i<nums.length; i++) {
            if(lis[i]==max) {
                ans += cnt[i];
            }
        }
        return ans;
    }
}