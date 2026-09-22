class Solution {
    public boolean find132pattern(int[] nums) {
        Stack<Integer> st = new Stack<>();
        Stack<Integer> minSt = new Stack<>();
        int min = nums[0];
        for(int i=1; i<nums.length; i++) {
            while(!st.isEmpty() && st.peek() <= nums[i]) {
                st.pop();
                minSt.pop();
            }
            if(!st.isEmpty() && minSt.peek() < nums[i])
                return true;
            st.push(nums[i]);
            minSt.push(min);
            min = Math.min(min,nums[i]);
        }
        return false;
    }
}