class Solution {
    List<String> ls = new ArrayList<>();
    Stack<Character> st = new Stack<>();
    void dfs(int open,int close,int n) {
        if(open==n && close==n) {
            StringBuilder str = new StringBuilder("");
            st.forEach(x->{
                str.append(x);
            });
            ls.add(str.toString());
        }
        if(open<n) {
            st.push('(');
            dfs(open+1,close,n);
            st.pop();
        }
        if(close<open) {
            st.push(')');
            dfs(open,close+1,n);
            st.pop();
        }
    }
    public List<String> generateParenthesis(int n) {
        dfs(0,0,n);
        return ls;
    }
}

// 3
// ()()() ()(()) (()()) (())() ((()))