class Solution {
    public String convert(String s, int numRows) {
        if(numRows == 1 || s.length()<=numRows)
            return s;
        StringBuilder ans = new StringBuilder("");
        int inc = 2*(numRows-1);
        for(int r=0; r<numRows; r++) {
            for(int i=r; i<s.length(); i+=inc) {
                ans.append(s.charAt(i));
                if(r>0 && r<numRows-1 && (inc - 2*r + i) < s.length()) {
                    ans.append(s.charAt(inc - 2*r + i));
                }
            }
        }
        return new String(ans);
    }
}