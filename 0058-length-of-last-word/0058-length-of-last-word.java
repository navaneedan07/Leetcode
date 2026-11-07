class Solution {
    public int lengthOfLastWord(String s) {
        int len = 0;
        for(int i=s.length()-1; i>=0; i--) {
            if(s.charAt(i)!=' ') {
                len++;
                for(int j=i-1; j>=0; j--) {
                    if(s.charAt(j) != ' ') {
                        len++;
                    } else {
                        break;
                    }
                }
                break;
            }
        }
        return len;
    }
}