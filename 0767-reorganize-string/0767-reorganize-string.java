class Solution {
    public String reorganizeString(String s) {
        HashMap<Character, Integer> freq = new HashMap<>();
        for(char ch : s.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch,0)+1);
        }
        PriorityQueue<int[]> q = new PriorityQueue<>((a,b)->Integer.compare(b[1],a[1]));
        freq.forEach((key,val)-> {
            int[] a = new int[2];
            a[0] = key - 'a';
            a[1] = val;
            q.offer(a);
        });
        StringBuilder res = new StringBuilder("");
        int[] prev = null;
        while(!q.isEmpty() || prev != null) {
            if(prev != null &&  q.isEmpty()) {
                return "";
            }
            int[] a = q.poll();
            res.append((char)(a[0] + 'a'));
            a[1]--;
            if(prev != null) {
                q.offer(prev);
                prev = null;
            }
            if(a[1] != 0) {
                prev = a;
            }
        }
        return res.toString();
    }
}