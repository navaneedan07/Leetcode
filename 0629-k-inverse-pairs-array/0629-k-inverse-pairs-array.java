class Solution {
    public int kInversePairs(int n, int k) {
        int MOD = 1_000_000_007;
        long[] prev = new long[k+1];
        prev[0] = 1;
        for(int i=1; i<n+1; i++) {
            long[] curr = new long[k+1];
            long total = 0;
            for(int j=0; j<k+1; j++) {
                if(j >= i)
                    total -= prev[j-i];
                total = (total + prev[j] + MOD) % MOD;
                curr[j] = total;
            }
            prev = curr;
        }
        return (int)prev[k];
    }
}