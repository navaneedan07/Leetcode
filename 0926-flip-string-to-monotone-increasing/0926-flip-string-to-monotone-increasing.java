class Solution {
    public int minFlipsMonoIncr(String s) {
        int res = 0;
        int countOne = 0;
        for(int i=0; i<s.length(); i++) {
            if(s.charAt(i) == '1') {
                countOne++;
            }
            else {
                res = Math.min(res+1, countOne);
            }
        }
        return res;
    }
}