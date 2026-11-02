class Solution {
    public int numSquares(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp,n);
        dp[0] = 0;
        for(int i=1; i<n+1; i++) {
            for(int j=1; j<i+1; j++) {
                int square = j*j;
                int rem = i-square;
                if(rem < 0) break;
                dp[i] = Math.min(dp[i], 1+dp[rem]);
            }
        }
        return dp[n];
    }
}