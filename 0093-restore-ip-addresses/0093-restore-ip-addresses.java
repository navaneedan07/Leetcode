class Solution {
    List<String> res;
    void dfs(int i, int dots, StringBuilder str, String s) {
        if(dots == 4 && i==s.length()) {
            String ans = str.toString().substring(0,str.length()-1);
            res.add(ans);
            return;
        }
        if(dots > 4) return;
        int lim = i+3>=s.length() ? s.length() : i+3;
        for(int j=i; j<lim; j++) {
            int num = Integer.parseInt(s.substring(i,j+1));
            if(num < 256 && (i==j || !s.substring(i,i+1).equals("0"))) {
                int len = str.length();
                dfs(j+1, dots+1, str.append(s.substring(i,j+1) + "."), s);
                str.setLength(len);
            }
        }
    }
    public List<String> restoreIpAddresses(String s) {
        res = new ArrayList<>();
        if(s.length() > 12) return res;
        dfs(0,0,new StringBuilder(""),s);
        return res;
    }
}