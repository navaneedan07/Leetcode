class Solution {
    public int mostBooked(int n, int[][] meetings) {
        PriorityQueue<long[]> used = new PriorityQueue<>((a,b)-> a[0] != b[0] ? Long.compare(a[0],b[0]) : Long.compare(a[1],b[1]));
        PriorityQueue<Integer> avail = new PriorityQueue<>();
        for(int i=0; i<n; i++)
            avail.offer(i);
        Arrays.sort(meetings, (a,b)->Integer.compare(a[0],b[0]));
        int[] count = new int[n];
        for(int[] meet : meetings) {
            long start = meet[0];
            long end = meet[1];
            while(!used.isEmpty() && used.peek()[0] <= start) {
                int room = (int) used.poll()[1];
                avail.offer(room);
            }
            if(avail.isEmpty()) {
                long[] temp = used.poll();
                end = temp[0]+end-start;
                avail.offer((int) temp[1]);
            }
            int room = avail.poll();
            used.offer(new long[]{end, (long) room});
            count[room]++;
        }
        int maxIndex = -1;
        int max = 0;
        for(int i=count.length-1; i>=0; i--) {
            if(count[i] >= max) {
                maxIndex = i;
                max = count[i];
            }
        }
        return maxIndex;
    }
}