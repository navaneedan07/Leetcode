class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character, HashSet<Character>> map = new HashMap<>();
        for(char[] ch : mappings) {
            map.computeIfAbsent(ch[0], k->new HashSet<>()).add(ch[1]);
        }
        int n = s.length();
        int m = sub.length();
        for(int i=0; i<=n-m; i++) {
            boolean found = true;
            for(int j=0; j<m; j++) {
                char subCh = sub.charAt(j);
                char sCh = s.charAt(i+j);
                if(subCh != sCh && (!map.containsKey(subCh) || !map.get(subCh).contains(sCh))) {
                    found = false;
                    break;
                }
            }
            if(found)
                return true;
        }
        return false;
    }
}