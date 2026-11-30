class Solution {
    public int knightDialer(int n) {
        if(n==1) return 10;
        int mod = 1_000_000_007;
        int[][] moves = {
            {4,6},{6,8},{7,9},{4,8},{0,3,9},{},{0,1,7},{2,6},{1,3},{2,4}
        };
        long[] dp = new long[10];
        Arrays.fill(dp,1);
        for(int i=0; i<n-1; i++) {
            long[] curr = new long[10];
            for(int j=0; j<10; j++) {
                for(int k : moves[j])
                    curr[k] = (curr[k]+dp[j])%mod;
            }
            dp = curr;
        }
        long sum = 0;
        for(long i : dp)
            sum = (sum + i)%mod;
        return (int)sum;
    }
}