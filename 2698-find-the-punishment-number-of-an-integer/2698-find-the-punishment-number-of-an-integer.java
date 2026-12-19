class Solution {
    boolean partition(int i, int curr, int target, String str) {
        if(i==str.length() && curr == target)
            return true;
        for(int j=i; j<str.length(); j++) {
            String s = str.substring(i,j+1);
            if(partition(j+1, curr + Integer.parseInt(s), target, str))
                return true;
        }
        return false;
    }
    public int punishmentNumber(int n) {
        int res = 0;
        for(int i=1; i<=n; i++) {
            if(partition(0, 0, i, String.valueOf(i*i)))
                res += i*i;
        }
        return res;
    }
}