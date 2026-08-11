class Solution {
    public boolean canShip(int cap,int[] weights, int days) {
        int dayCount = 1;
        int temp = 0;
        for(int i=0; i<weights.length; i++) {
            if(temp+weights[i] > cap) {
                dayCount++;
                temp = 0;
            }
            temp += weights[i];
        }
        if(dayCount <= days) return true;
        else return false;
    }
    public int shipWithinDays(int[] weights, int days) {
        int max = Integer.MIN_VALUE;
        int sum = 0;
        for(int i: weights) {
            max = Math.max(i,max);
            sum += i;
        }
        int low = max;
        int high = sum;
        int ans = 0;
        while(low < high) {
            int mid = low + (high-low)/2;
            if(canShip(mid,weights,days)) {
                ans = mid;
                high = mid;
            }
            else {
                low = mid+1;
            }
        }
        return low;
    }
}