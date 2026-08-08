class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int l=0;
        List<Integer> ls = new ArrayList<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->{
            if(Math.abs(a-x)!=Math.abs(b-x))
                return Integer.compare(Math.abs(b-x),Math.abs(a-x));
            else
                return Integer.compare(b,a);
        });
        
        for(int n: arr) {
            pq.offer(n);
            if(pq.size()>k) {
                pq.poll();
            }
        }
        while(!pq.isEmpty()) {
            ls.add(pq.poll());
        }
        Collections.sort(ls);
        return ls;
    }
}