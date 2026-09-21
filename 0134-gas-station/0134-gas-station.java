class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        int gasSum = 0, costSum  = 0;
        for(int i=0; i<n; i++) {
            gasSum += gas[i];
            costSum += cost[i];
        }
        if(costSum > gasSum) return -1;
        int[] arr = new int[n];
        for(int i=0; i<n; i++) {
            arr[i] = gas[i] - cost[i];
        }
        int total = 0, idx = 0;
        for(int i=0; i<n; i++) {
            total += arr[i];
            if(total < 0) {
                idx = i+1;
                total = 0;
            }
        }
        return idx;
    }
}