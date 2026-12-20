class Solution {
    public long subArrayRanges(int[] nums) {
        Stack<Integer> min = new Stack<>();
        Stack<Integer> max = new Stack<>();
        long res = 0L;
        int n = nums.length;
        for(int i=0; i<=n; i++) {
            while(!min.isEmpty() && (i==n || nums[i] < nums[min.peek()])) {
                int j = min.pop();
                long l = min.isEmpty() ? j+1 : j - min.peek();
                long r = i-j;
                res -= (long)nums[j]*l*r;
            }
            min.push(i);
            while(!max.isEmpty() && (i==n || nums[i] > nums[max.peek()])) {
                int j = max.pop();
                long l = max.isEmpty() ? j+1 : j - max.peek();
                long r = i-j;
                res += (long)nums[j]*l*r;
            }
            max.push(i);
        }
        return res;
    }
}