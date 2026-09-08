class Solution {
    public int mincostTickets(int[] days, int[] costs) {
        int[] dp = new int[days.length+1];
        int ans = 0;
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[days.length] = 0;
        for(int i=days.length-1; i>=0; i--) {
            int j = i;
            int k = 0;
            for(int d: new int[]{1,7,30}) {
                while(j<days.length && days[i]+d>days[j])
                    j++;
                dp[i] = Math.min(dp[i],costs[k]+dp[j]);
                k++;
            }
        }
        return dp[0];
    }
}