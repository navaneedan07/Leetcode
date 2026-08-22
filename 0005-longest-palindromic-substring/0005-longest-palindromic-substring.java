class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        StringBuilder res = new StringBuilder("");
        int len = 0;
        int i = 0;
        while(i < n) {
            int l = i, r = i;
            while(l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                int curLen = r-l+1;
                if(curLen > len) {
                    res = new StringBuilder(s.substring(l,r+1));
                    len = curLen;
                }
                l--;
                r++;
            }
            l = i;
            r = i+1;
            while(l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                int curLen = r-l+1;
                if(curLen > len) {
                    res = new StringBuilder(s.substring(l,r+1));
                    len = curLen;
                }
                l--;
                r++;
            }
            i++;
        }
        return new String(res);
    }
}