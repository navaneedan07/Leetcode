class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        int l=0;
        int ans = 0;
        int max=0;
        for(int r=0; r<s.length(); r++) {
            map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)+1);
            max = Math.max(map.get(s.charAt(r)),max);
            if(r-l+1-max > k) {
                map.put(s.charAt(l),map.get(s.charAt(l))-1);
                l++;
            }
            ans = Math.max(ans,r-l+1);
        }
        return ans;
    }
}