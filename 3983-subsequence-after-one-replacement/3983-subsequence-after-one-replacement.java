class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int p1 = 0, p2 = 0;
        for(char ch : t.toCharArray()) {
            if(p1 < n && s.charAt(p1) == ch)
                p1++;
            p1 = Math.max(p1,p2+1);
            if(p2 < n && s.charAt(p2) == ch)
                p2++;
        }
        if(p1 >= n)
            return true;
        return false;
    }
}
