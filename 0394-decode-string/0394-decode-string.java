class Solution {
    public String decodeString(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length(); i++) {
            if(s.charAt(i)!=']')
                st.push(s.charAt(i));
            else {
                StringBuilder str = new StringBuilder("");
                while(Character.isLetter(st.peek())) {
                    str.insert(0,st.pop());
                }
                st.pop();
                StringBuilder num = new StringBuilder("");
                while(!st.isEmpty() && Character.isDigit(st.peek())) {
                    num.insert(0,st.pop());
                }
                int cnt = Integer.parseInt(new String(num));
                for(int k=0; k<cnt; k++) {
                    for(int j=0; j<str.length(); j++) {
                        st.push(str.charAt(j));
                    }
                }
            }
        }
        StringBuilder ans = new StringBuilder("");
        for(char ch: st) {
            ans.append(ch);
        }
        
        return new String(ans);
    }
}