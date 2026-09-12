class Solution {
    String str;
    int points;
    void remove(String p, int pt) {
        Stack<Character> st = new Stack<>();
        for(int i=0; i<str.length(); i++) {
            if(!st.isEmpty() && st.peek()==p.charAt(0) && str.charAt(i)==p.charAt(1)) {
                st.pop();
                points += pt;
            }
            else
                st.push(str.charAt(i));
        }
        StringBuilder rem = new StringBuilder("");
        for(char ch: st) {
            rem.append(ch);
        }
        str = rem.toString();
    }
    public int maximumGain(String s, int x, int y) {
        points = 0;
        str = new String(s);
        if(x>y) {
            remove("ab",x);
            remove("ba",y);
        } else {
            remove("ba",y);
            remove("ab",x);
        }
        return points;
    }
}