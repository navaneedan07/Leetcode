class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length % groupSize != 0)
            return false;
        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int i: hand) {
            freq.put(i, freq.getOrDefault(i,0)+1);
        }
        PriorityQueue<Integer> q = new PriorityQueue<>();
        for(int key : freq.keySet()) {
            q.offer(key);
        }
        while(!q.isEmpty()) {
            int first = q.peek();
            if(freq.get(first) == 0) {
                q.poll();
                continue;
            }
            for(int i=0; i<groupSize; i++) {
                int val = first+i;
                if(freq.getOrDefault(val,0) <= 0)
                    return false;
                freq.put(val, freq.get(val)-1);
            }
        }
        return true;
    }
}