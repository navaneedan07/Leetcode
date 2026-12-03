class Solution {
    public int maxEvents(int[][] events) {
        PriorityQueue<Integer> avail = new PriorityQueue<>();
        Arrays.sort(events, (a,b)->Integer.compare(a[0],b[0]));
        int res = 0;
        int day = 1;
        int i = 0;
        int n = events.length;
        while(i < n || !avail.isEmpty()) {
            if(avail.isEmpty())
                day = events[i][0];
            while(i<n && events[i][0] <= day) {
                avail.offer(events[i][1]);
                i++;
            }
            while(!avail.isEmpty() && avail.peek() < day)
                avail.poll();
            if(!avail.isEmpty()) {
                avail.poll();
                res++;
            }
            day++;
        }
        return res;
    }
}