class Solution {
    public int strStr(String haystack, String needle) {
        int j = 0;
        int ans = -1;
        for(int i=0; i<haystack.length(); i++) {
            if(haystack.charAt(i)==needle.charAt(j)) {
                if(j==0)
                    ans = i;
                j++;
                if(j==needle.length())
                    return ans;
            }
            else if(j>0 && haystack.charAt(i)!=needle.charAt(j)) {
                i = ans;
                j = 0;
            }
        }
        return -1;
    }
}