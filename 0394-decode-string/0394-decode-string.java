class Solution {
    public int i = 0;
    public String decode(String s) {
        StringBuilder str = new StringBuilder("");
        int k = 0;
        while(i<s.length()) {
            char ch = s.charAt(i);
            if(Character.isDigit(ch)) {
                k = k*10 + (ch-'0');
            }
            else if(ch == '[') {
                i++;
                StringBuilder sub = new StringBuilder(decode(s));
                while(k>0) {
                    str.append(sub);
                    k--;
                }
            }
            else if(ch == ']') {
                return new String(str);
            }
            else {
                str.append(ch);
            }
            i++;
        }
        
        return new String(str);
    }
    public String decodeString(String s) {
        return decode(s);
    }
}