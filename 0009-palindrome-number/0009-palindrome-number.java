class Solution {
    public boolean isPalindrome(int x) {
        int num = x;
        Stack<Integer> st = new Stack<>();
        if(num < 0) return false;
        while(num != 0) {
            st.push(num%10);
            num = num/10;
        }
        num = x;
        while(!st.isEmpty() && num != 0) {
            if(st.pop() != num%10)
                return false;
            num = num/10;
        }
        return true;
    }
}