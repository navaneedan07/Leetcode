class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> st = new Stack<>();
        StringBuilder ans = new StringBuilder("");
        for(int i=0; i<num.length(); i++) {
            while(!st.isEmpty() && num.charAt(i)<st.peek() && k>0) {
                st.pop();
                k--;
            }
            st.push(num.charAt(i));
        }
        while(k > 0) {
            st.pop();
            k--;
        }
        for(char ch : st)
            ans.append(ch);
        int i = 0;
        while(i < ans.length() && ans.charAt(i) == '0') {
            i++;
        }
        if(i==ans.length())
            return "0";
        
        return ans.toString().substring(i);
    }
}