class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> incr = new ArrayDeque<>();
        Deque<Integer> decr = new ArrayDeque<>();
        int len = 0;
        int l = 0;
        for(int r=0; r<nums.length; r++) {
            while(!incr.isEmpty() && nums[r] < incr.peekLast()) {
                incr.pollLast();
            }
            incr.offerLast(nums[r]);
            while(!decr.isEmpty() && nums[r] > decr.peekLast()) {
                decr.pollLast();
            }
            decr.offerLast(nums[r]);
            while(decr.peekFirst() - incr.peekFirst() > limit) { 
                if(incr.peekFirst() == nums[l])
                    incr.pollFirst();
                if(decr.peekFirst() == nums[l])
                    decr.pollFirst();
                l++;
            }
            len = Math.max(len, r-l+1);
        }
        return len;
    }
}