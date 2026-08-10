class Solution {
    public int mySqrt(int x) {
        if(x==0 || x==1) return x;
        if(x==2 || x==3) return (int)x/2;
        int low = 0;
        int high = x/2;
        while(low <= high) {
            int mid = low + (high-low)/2;
            if((long)mid*mid == x)
                return mid;
            else if((long)mid*mid > x) {
                high = mid-1;
            }
            else {
                low = mid+1;
            }
        }
        return high;
    }
}