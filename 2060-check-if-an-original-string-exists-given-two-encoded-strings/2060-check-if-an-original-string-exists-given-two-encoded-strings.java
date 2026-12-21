class Solution {
    HashSet<String> set;
    boolean dfs(int i, int j, int diff, String s1, String s2) {
        if(i==s1.length() && j==s2.length())
            return diff == 0;
        String key = i + "," + j + "," + diff;
        if(set.contains(key))
            return false;
        set.add(key);
        if(diff > 0) {
            if(j==s2.length())
                return false;
            if(Character.isLetter(s2.charAt(j)))
                return dfs(i,j+1,diff-1,s1,s2);
            if(Character.isDigit(s2.charAt(j))) {
                int num = 0;
                for(int k=j; k<s2.length() && Character.isDigit(s2.charAt(k)); k++) {
                    num = num*10 + (s2.charAt(k) - '0');
                    if(dfs(i,k+1,diff-num,s1,s2))
                        return true;
                }
            }
        }
        if(diff < 0) {
            if(i==s1.length())
                return false;
            if(Character.isLetter(s1.charAt(i)))
                return dfs(i+1, j, diff+1,s1,s2);
            if(Character.isDigit(s1.charAt(i))) {
                int num = 0;
                for(int k=i; k<s1.length() && Character.isDigit(s1.charAt(k)); k++) {
                    num = num*10 + (s1.charAt(k) - '0');
                    if(dfs(k+1, j, diff+num,s1,s2))
                        return true;
                }
            }
        }
        if(diff == 0) {
            if(i<s1.length() && j<s2.length() && Character.isLetter(s1.charAt(i)) && Character.isLetter(s2.charAt(j))) {
                if(s1.charAt(i) == s2.charAt(j))
                    return dfs(i+1, j+1, diff, s1, s2);
            }
            if(i<s1.length() && Character.isDigit(s1.charAt(i))) {
                int num = 0;
                for(int k=i; k<s1.length() && Character.isDigit(s1.charAt(k)); k++) {
                    num = num*10 + (s1.charAt(k) - '0');
                    if(dfs(k+1, j, diff+num,s1,s2))
                        return true;
                }
            }
            if(j<s2.length() && Character.isDigit(s2.charAt(j))) {
                int num = 0;
                for(int k=j; k<s2.length() && Character.isDigit(s2.charAt(k)); k++) {
                    num = num*10 + (s2.charAt(k) - '0');
                    if(dfs(i,k+1,diff-num,s1,s2))
                        return true;
                }
            }
        }
        return false;
    }
    public boolean possiblyEquals(String s1, String s2) {
        set = new HashSet<>();
        return dfs(0,0,0,s1,s2);
    }
}