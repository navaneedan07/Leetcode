class Solution {
    public int climbStairs(int n) {
        int one = 1, two = 2;
        int ans = 0;
        if(n==1) return 1;
        if(n==2) return 2;
        for(int i=n-2; i>0; i--) {
            ans = one + two;
            int temp = one;
            one = two;
            two = ans;
        }
        return ans;
    }
}