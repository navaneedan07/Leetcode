class Solution {
    List<List<String>> res = new ArrayList<>();
    Stack<String> pal = new Stack<>();
    public boolean isPalindrome(int l, int r, String s) {
        while(l<r) {
            if(s.charAt(l)!=s.charAt(r))
                return false;
            l++;
            r--;
        }
        return true;
    }
    public void dfs(int i,String s) {
        if(i>=s.length()) {
            res.add(new ArrayList<>(pal));
        }
        for(int j=i; j<s.length(); j++) {
            if(isPalindrome(i,j,s)) {
                pal.push(s.substring(i,j+1));
                dfs(j+1,s);
                pal.pop();
            }  
        }
    }
    public List<List<String>> partition(String s) {
        dfs(0,s);
        return res;
    }
}