class Solution {
    public boolean isPalindrome(int x) {
        int num = 0;
        int x1 = x;
        Stack<Integer> st = new Stack<>();
        if(x1 < 0) return false;
        while(x1 != 0) {
            num = (num*10) + (x1%10);
            x1=x1/10;
        }
        return x==num;
    }
}