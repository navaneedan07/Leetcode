class Solution {
    public int minCost(String colors, int[] neededTime) {
        int cost = 0;
        int l = 0, r = 1;
        while(r < colors.length()) {
            if(colors.charAt(l) == colors.charAt(r))  {
                if(neededTime[l] < neededTime[r]) {
                    cost += neededTime[l];
                    l = r;
                } else {
                    cost += neededTime[r];
                }
            } else {
                l = r;
            }
            r++;
        }
        return cost;
    }
}