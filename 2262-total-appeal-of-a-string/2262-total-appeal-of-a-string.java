class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        long curr = 0;
        long res = 0;
        for(int i=0; i<s.length(); i++) {
            int ch = s.charAt(i)-'a';
            curr += i - last[ch] + 1;
            res += curr;
            last[ch] = i + 1;
        }
        return res;
    }
}