class Solution {
    public int minSwaps(String s) {
        int extra = 0;
        int max = 0;
        for(int i=0; i<s.length(); i++) {
            if(s.charAt(i)=='[') {
                extra--;
            } else {
                extra++;
            }
            max = Math.max(max, extra);
        }
        return (max+1)/2;
    }
}