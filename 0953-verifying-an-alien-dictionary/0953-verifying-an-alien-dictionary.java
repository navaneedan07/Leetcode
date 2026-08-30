class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        HashMap<Character,Integer> map = new HashMap<>();
        int ind=0;
        for(char c: order.toCharArray()) {
            map.put(c,ind++);
        }
        for(int i=1; i<words.length; i++) {
            String w1 = words[i-1];
            String w2 = words[i];
            int p1=0,p2=0;
            while(p1!=w1.length() && p2!=w2.length()) {
                if(w1.charAt(p1) != w2.charAt(p2)) {
                    if(map.get(w1.charAt(p1)) > map.get(w2.charAt(p2)))
                        return false;
                    break;
                }
                p1++;
                p2++;
            }
            if(p2==w2.length() && p1!=w1.length()) return false; 
        }
        return true;
    }
}