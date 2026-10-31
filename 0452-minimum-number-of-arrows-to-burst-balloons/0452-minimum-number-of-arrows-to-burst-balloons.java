class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a,b)->Integer.compare(a[0],b[0]));
        int[] prev = points[0];
        int cnt = points.length;
        for(int i=1; i<points.length; i++) {
            int[] curr = points[i];
            if(curr[0] <= prev[1]) {
                cnt--;
                prev = new int[]{curr[0], Math.min(curr[1], prev[1])};
            } else {
                prev = curr;
            }
        }
        return cnt;
    }
}