class Solution {
    public int square(int num) {
            int sum=0;
            while(num>0) {
                int n=num%10;
                sum+=n*n;
                num=num/10;
            }
            return sum;
        }
    public boolean isHappy(int n) {
        int slow = square(n);
        int fast = square(square(n));
        while(slow!=fast) {
            slow = square(slow);
            fast = square(square(fast));
            if(slow == 1 || fast == 1)
                return true;
        }
        return slow==1;
    }
}