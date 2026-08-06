class Solution {
    public int lengthOfLongestSubstring(String s) {
        Queue<Character> q = new LinkedList<>();
        int ans = 0;
        for(int i=0; i<s.length(); i++) {
            while(q.contains(s.charAt(i))) {
                q.poll();
            }
            q.offer(s.charAt(i));
            ans = Math.max(q.size(),ans);
        }
        return ans;
    }
}