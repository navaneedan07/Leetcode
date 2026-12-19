class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int i = 0;
        for(String word : words) {
            int m = word.length();
            int j = 0;
            while(i<n && j<m) {
                if(s.charAt(i) != word.charAt(j))
                    return false;
                i++;
                j++;
            }
            if(j<m) return false;
            if(i==n) return true;
        }
        return false;
    }
}