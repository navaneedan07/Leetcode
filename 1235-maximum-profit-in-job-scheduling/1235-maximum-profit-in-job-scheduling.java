class Solution {
    int n;
    int[][] jobs;
    int[] dp;
    int dfs(int i) {
        if(i==n)
            return 0;
        if(dp[i] != -1)
            return dp[i];
        int res = 0;
        res = dfs(i+1);
        int low = i+1;
        int high = n;
        while(low < high) {
            int mid = low + (high-low)/2;
            if(jobs[mid][0] >= jobs[i][1])
                high = mid;
            else
                low = mid+1;
        }
        res = Math.max(res,jobs[i][2]+dfs(low));
        dp[i] = res;
        return res;
    }
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        n = startTime.length;
        jobs = new int[n][3];
        dp = new int[n];
        Arrays.fill(dp,-1);
        for(int i=0; i<n; i++) {
            jobs[i][0] = startTime[i];
            jobs[i][1] = endTime[i];
            jobs[i][2] = profit[i];
        }
        Arrays.sort(jobs,(a,b)->Integer.compare(a[0],b[0]));
        return dfs(0);
    }
}